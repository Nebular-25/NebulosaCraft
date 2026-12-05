package net.nebular.nebulosacraft.specialTasks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class GlobalTasks {
    public static String toRoman(int number) {
        if (number < 1 || number > 3999) {
            throw new IllegalArgumentException("Number out of range (1–3999): " + number);
        }

        int[] values =    {1000, 900, 500, 400, 100, 90,  50,  40,  10,  9,   5,   4,   1};
        String[] symbols ={"M",  "CM","D", "CD","C", "XC","L", "XL","X", "IX","V", "IV","I"};

        StringBuilder result = new StringBuilder();
        int i = 0;
        while (number > 0) {
            while (number >= values[i]) {
                number -= values[i];
                result.append(symbols[i]);
            }
            i++;
        }
        return result.toString();
    }

    public static void spawnParticleLine(Level level, BlockPos start, BlockPos end, double spacing,
                                         boolean useMainParticle, ParticleOptions mainParticle, ParticleOptions secondParticle) {
        Vec3 startVec = Vec3.atCenterOf(start);
        Vec3 endVec = Vec3.atCenterOf(end);

        Vec3 diff = endVec.subtract(startVec);
        double distance = diff.length();
        Vec3 step = diff.normalize().multiply(spacing, spacing, spacing);

        int steps = (int) (distance / spacing);
        ParticleOptions particle;

        if(useMainParticle){
            particle = mainParticle;
        }else{
            particle = secondParticle;
        }

        for (int i = 0; i <= steps; i++) {
            Vec3 pos = startVec.add(step.multiply(i, i, i));
            level.addParticle(
                    particle,
                    pos.x, pos.y, pos.z,
                    0, 0, 0 // offset
            );
        }
    }
}
