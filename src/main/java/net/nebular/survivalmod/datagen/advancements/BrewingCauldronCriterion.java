package net.nebular.survivalmod.datagen.advancements;

import com.mojang.serialization.Codec;
import net.minecraft.advancements.predicates.ContextAwarePredicate;
import net.minecraft.advancements.triggers.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class BrewingCauldronCriterion extends SimpleCriterionTrigger<BrewingCauldronCriterion.Conditions> {
    @Override
    public Codec<Conditions> codec() {
        return Conditions.CODEC;
    }

    public record Conditions(
            Optional<ContextAwarePredicate> playerPredicate) implements net.minecraft.advancements.triggers.SimpleCriterionTrigger.SimpleInstance {
        public static Codec<Conditions> CODEC = net.minecraft.advancements.predicates.ContextAwarePredicate.CODEC.optionalFieldOf("player")
                .xmap(Conditions::new, Conditions::player).codec();

        @Override
        public Optional<net.minecraft.advancements.predicates.ContextAwarePredicate> player() {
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