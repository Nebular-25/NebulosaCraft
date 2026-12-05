package net.nebular.nebulosacraft.datagen.advancements;

import com.mojang.serialization.Codec;
import net.minecraft.advancements.triggers.SimpleCriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Optional;

public class WarpCriterion extends net.minecraft.advancements.triggers.SimpleCriterionTrigger<WarpCriterion.Conditions> {
    @Override
    public Codec<Conditions> codec() {
        return Conditions.CODEC;
    }

    public record Conditions(Optional<Holder<LootItemCondition>> playerPredicate) implements SimpleCriterionTrigger.SimpleInstance {
        public static Codec<WarpCriterion.Conditions> CODEC = LootItemCondition.CODEC.optionalFieldOf("player")
                .xmap(Conditions::new, Conditions::player).codec();

        @Override
        public Optional<Holder<LootItemCondition>> player() {
            return this.playerPredicate;
        }

        public boolean requirementsMet() {
            return true;
        }
    }

    public void trigger(ServerPlayer player) {
        trigger(player, Conditions::requirementsMet);
    }
}
