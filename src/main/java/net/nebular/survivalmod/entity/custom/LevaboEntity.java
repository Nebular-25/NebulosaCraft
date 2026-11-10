package net.nebular.survivalmod.entity.custom;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.nebular.survivalmod.entity.variant.LevaboVariant;
import org.jetbrains.annotations.Nullable;

public class LevaboEntity extends TamableAnimal implements PlayerRideableJumping, OwnableEntity{
    private static final EntityDataAccessor<Integer> VARIANT =
            SynchedEntityData.defineId(LevaboEntity.class, EntityDataSerializers.INT);
    protected float playerJumpPendingScale;

    public final AnimationState fallingAnimationState = new AnimationState();
    public int falling_old = 0;
    public int falling = 0;

    public LevaboEntity(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));

        this.goalSelector.addGoal(2, new BreedGoal(this, 1.1D));
        this.goalSelector.addGoal(2, new TemptGoal(this, 1.2D, (i) -> i.is(ItemTags.CHICKEN_FOOD), false));

        this.goalSelector.addGoal(3, new FollowOwnerGoal(this, 1.1D, 10f, 3f));
        this.goalSelector.addGoal(3, new FollowParentGoal(this, 1.1D));


        this.goalSelector.addGoal(4, new PanicGoal(this, 1.1f));
        this.goalSelector.addGoal(5, new AvoidEntityGoal<>(this, Zombie.class, 6.0F, 1.0F, 1.1));
        this.goalSelector.addGoal(5, new AvoidEntityGoal<>(this, Skeleton.class, 6.0F, 1.0F, 1.1));
        this.goalSelector.addGoal(5, new AvoidEntityGoal<>(this, Creeper.class, 6.0F, 1.0F, 1.1));

        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1f));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 10f));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    //ANIMATION
    private void setupAnimationStates() {
        this.falling_old = this.falling;
        Vec3 movement = this.getDeltaMovement();
        if(!this.onGround() && movement.y < (double)0.0F) {
            this.fallingAnimationState.startIfStopped(this.tickCount);
        }else{
            this.fallingAnimationState.stop();
            this.falling = 0;
        }
    }

    @Override
    public void tick() {
        super.tick();

        if(this.level().isClientSide()) {
            this.setupAnimationStates();
        }
        Vec3 movement = this.getDeltaMovement();
        if (!this.onGround() && movement.y < (double)0.0F) {
            this.setDeltaMovement(movement.multiply(1.0F, 0.6, 1.0F));
        }
    }

    //ATTRIBUTE
    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 20d)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.TEMPT_RANGE, 16d)
                .add(Attributes.FOLLOW_RANGE, 40D)
                .add(Attributes.FALL_DAMAGE_MULTIPLIER, 0)
                .add(Attributes.STEP_HEIGHT, 1)
                .add(Attributes.JUMP_STRENGTH, 0.6);
    }

    /* VARIANT */
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(VARIANT, 0);
    }

    private int getTypeVariant() {
        return this.entityData.get(VARIANT);
    }

    public LevaboVariant getVariant() {
        return LevaboVariant.byId(this.getTypeVariant());
    }

    private void setVariant(LevaboVariant variant) {
        this.entityData.set(VARIANT, variant.getId());
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("Variant", this.getTypeVariant());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.entityData.set(VARIANT, input.getIntOr("Variant", 0));
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                                  EntitySpawnReason spawnReason, @Nullable SpawnGroupData groupData) {
        LevaboVariant variant = Util.getRandom(LevaboVariant.values(), this.random);
        this.setVariant(variant);
        return super.finalizeSpawn(level, difficulty, spawnReason, groupData);
    }

    /* BREEDABLE */

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(ItemTags.CHICKEN_FOOD);
    }

    @Override
    public @org.jspecify.annotations.Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return null;
    }

    /* RIGHT-CLICKING */
    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getMainHandItem();

        if(this.isFood(itemStack) && !isTame()) {
            if(this.level().isClientSide()) {
                return InteractionResult.CONSUME;
            }

            if(!player.getAbilities().instabuild) {
                itemStack.shrink(1);
            }

            this.tryToTame(player);
            return InteractionResult.SUCCESS;
        }

        if(isTame() && hand == InteractionHand.MAIN_HAND && !isFood(itemStack)) {
            this.doPlayerRide(player);
            return InteractionResult.SUCCESS;
        }

        return super.mobInteract(player, hand);
    }

    private void tryToTame(final Player player) {
        if (this.random.nextInt(3) == 0) {
            this.tame(player);
            this.navigation.recomputePath();
            this.setTarget(null);
            this.level().broadcastEntityEvent(this, (byte)7);
        } else {
            this.level().broadcastEntityEvent(this, (byte)6);
        }

    }

    //SOUND
    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.PARROT_HURT;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return SoundEvents.PARROT_AMBIENT;
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return SoundEvents.PARROT_DEATH;
    }

    //rideable
    protected void doPlayerRide(final Player player) {
        if (!this.level().isClientSide()) {
            player.setYRot(this.getYRot());
            player.setXRot(this.getXRot());
            player.startRiding(this);
        }

    }

    public void onPlayerJump(int jumpAmount) {
        if (jumpAmount < 0) {
            jumpAmount = 0;
        }
        this.playerJumpPendingScale = this.getPlayerJumpPendingScale(jumpAmount);
    }

    public boolean canJump() {
        return true;
    }

    public void handleStartJump(final int jumpScale) {
    }

    public void handleStopJump() {
    }

    @Override
    protected Vec3 getRiddenInput(Player controller, Vec3 selfInput) {
        float sideways = controller.xxa * 0.5F;
        float forward = controller.zza;
        if (forward <= 0.0F) {
            forward *= 0.25F;
        }

        return new Vec3(sideways, 0.0F, forward);
    }

    protected Vec3 getPassengerAttachmentPoint(final Entity passenger, final EntityDimensions dimensions, final float scale) {
        return super.getPassengerAttachmentPoint(passenger, dimensions, scale).add((new Vec3(0.0F, -0.4 * (double)scale, -0.3 * (double)scale)).yRot(-this.getYRot() * ((float)Math.PI / 180F)));
    }

    protected void executeRidersJump(final float amount, final Vec3 input) {
        double impulse = this.getJumpPower(amount);
        Vec3 movement = this.getDeltaMovement();
        this.setDeltaMovement(movement.x, impulse * 1.3, movement.z);
        this.needsSync = true;
        if (input.z > (double)0.0F) {
            float sin = Mth.sin(this.getYRot() * ((float)Math.PI / 180F));
            float cos = Mth.cos(this.getYRot() * ((float)Math.PI / 180F));
            this.setDeltaMovement(this.getDeltaMovement().add(-0.4F * sin * amount, 0.0F, 0.4F * cos * amount));
        }

    }

    protected Vec2 getRiddenRotation(final LivingEntity controller) {
        return new Vec2(controller.getXRot()  * 0.2F, controller.getYRot());
    }

    @Override
    protected void tickRidden(Player controller, Vec3 riddenInput) {
        super.tickRidden(controller, riddenInput);
        Vec2 rotation = this.getRiddenRotation(controller);
        this.setRot(rotation.y, rotation.x);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
        if (this.isLocalInstanceAuthoritative()) {

            if (this.onGround()) {
                if (this.playerJumpPendingScale > 0.0F && !this.isJumping()) {
                    this.executeRidersJump(this.playerJumpPendingScale, riddenInput);
                }

                this.playerJumpPendingScale = 0.0F;

                this.moveRelative((float) this.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() / 1.2f, riddenInput);
            }else{
                this.moveRelative((float) this.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() / 10, riddenInput);
            }
        }
    }

    public @org.jspecify.annotations.Nullable LivingEntity getControllingPassenger() {
        Entity var2 = this.getFirstPassenger();
        if (var2 instanceof Player) {
               Player passenger = (Player)var2;
               return passenger;
        }

        return super.getControllingPassenger();
    }
}
