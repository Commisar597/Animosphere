package org.aei.animosphere.util;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

public class AeRandom {

    public static float nextSkewedBell(float min, float max, float peak, RandomSource rand) {
        float bell = (rand.nextFloat() + rand.nextFloat() + rand.nextFloat()) / 3.0f;
        float normalizedPeak = (peak - min) / (max - min);
        normalizedPeak = Mth.clamp(normalizedPeak, 0.01f, 0.99f);
        double gamma = Math.log(normalizedPeak) / Math.log(0.5);
        float skewed = (float) Math.pow(bell, gamma);

        return min + skewed * (max - min);
    }

}
