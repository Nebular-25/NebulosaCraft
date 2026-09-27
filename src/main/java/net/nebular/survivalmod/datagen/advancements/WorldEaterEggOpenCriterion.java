package net.nebular.survivalmod.datagen.advancements;

import com.mojang.serialization.Codec;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class WorldEaterEggOpenCriterion extends net.minecraft.advancements.triggers.SimpleCriterionTrigger<WorldEaterEggOpenCriterion.Conditions> {
    @Override
    public Codec<WorldEaterEggOpenCriterion.Conditions> codec() {
        return WorldEaterEggOpenCriterion.Conditions.CODEC;
    }

    public record Conditions(Optional<net.minecraft.advancements.predicates.ContextAwarePredicate> playerPredicate) implements net.minecraft.advancements.triggers.SimpleCriterionTrigger.SimpleInstance {
        public static Codec<WorldEaterEggOpenCriterion.Conditions> CODEC = net.minecraft.advancements.predicates.ContextAwarePredicate.CODEC.optionalFieldOf("player")
                .xmap(WorldEaterEggOpenCriterion.Conditions::new, WorldEaterEggOpenCriterion.Conditions::player).codec();

        @Override
        public Optional<net.minecraft.advancements.predicates.ContextAwarePredicate> player() {
            return this.playerPredicate;
        }

        public boolean requirementsMet() {
            return true;
        }
    }

    public void trigger(ServerPlayer player) {
        trigger(player, WorldEaterEggOpenCriterion.Conditions::requirementsMet);
    }
}
