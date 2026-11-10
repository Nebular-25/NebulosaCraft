package net.nebular.survivalmod.datagen.advancements;

import com.mojang.serialization.Codec;
import net.minecraft.advancements.predicates.BlockPredicate;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Optional;

public class EchoPortalCriterion extends net.minecraft.advancements.triggers.SimpleCriterionTrigger<EchoPortalCriterion.Conditions> {
    @Override
    public Codec<EchoPortalCriterion.Conditions> codec() {
        return EchoPortalCriterion.Conditions.CODEC;
    }

    public record Conditions(Optional<Holder<LootItemCondition>>  playerPredicate) implements SimpleInstance {
        public static Codec<EchoPortalCriterion.Conditions> CODEC = LootItemCondition.CODEC.optionalFieldOf("player")
                .xmap(EchoPortalCriterion.Conditions::new, EchoPortalCriterion.Conditions::player).codec();

        @Override
        public Optional<Holder<LootItemCondition>> player() {
            return this.playerPredicate;
        }

        public boolean requirementsMet() {
            return true;
        }
    }

    public void trigger(ServerPlayer player) {
        trigger(player, EchoPortalCriterion.Conditions::requirementsMet);
    }
}
