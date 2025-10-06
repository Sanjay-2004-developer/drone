package com.amazon.device.ads;

import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.util.HashSet;

/* loaded from: classes.dex */
class AdUtils {
    public static final String REQUIRED_ACTIVITY = "com.amazon.device.ads.AdActivity";
    private static AdUtilsExecutor executor = new AdUtilsExecutor();

    private AdUtils() {
    }

    public static double calculateScalingMultiplier(int i2, int i3, int i4, int i5) {
        return executor.calculateScalingMultiplier(i2, i3, i4, i5);
    }

    public static int pixelToDeviceIndependentPixel(int i2) {
        return executor.pixelToDeviceIndependentPixel(i2);
    }

    public static int deviceIndependentPixelToPixel(int i2) {
        return executor.deviceIndependentPixelToPixel(i2);
    }

    public static float getScalingFactorAsFloat() {
        return executor.getScalingFactorAsFloat();
    }

    static class AdUtilsExecutor {
        private boolean hasRequiredActivities;
        private final HashSet<String> requiredActivities;

        double calculateScalingMultiplier(int i2, int i3, int i4, int i5) {
            double d2 = i4 / i2;
            double d3 = i5 / i3;
            if ((d3 < d2 || d2 == 0.0d) && d3 != 0.0d) {
                d2 = d3;
            }
            if (d2 == 0.0d) {
                return 1.0d;
            }
            return d2;
        }

        AdUtilsExecutor() {
            HashSet<String> hashSet = new HashSet<>();
            this.requiredActivities = hashSet;
            this.hasRequiredActivities = false;
            hashSet.add(AdUtils.REQUIRED_ACTIVITY);
        }

        int pixelToDeviceIndependentPixel(int i2) {
            return (int) (i2 / getScalingFactorAsFloat());
        }

        int deviceIndependentPixelToPixel(int i2) {
            return (int) (i2 == -1 ? i2 : i2 * getScalingFactorAsFloat());
        }

        float getScalingFactorAsFloat() {
            WindowManager windowManager = (WindowManager) AdRegistration.getContext().getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.scaledDensity;
        }
    }
}
