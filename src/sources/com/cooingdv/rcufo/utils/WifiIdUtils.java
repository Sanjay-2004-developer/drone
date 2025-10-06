package com.cooingdv.rcufo.utils;

import com.cooingdv.rcufo.tools.IConstants;

/* loaded from: classes2.dex */
public class WifiIdUtils implements IConstants {
    private static final int CHANGE_PASSWORD_8K = 80;
    private static final int CHANGE_PASSWORD_DOUBLE_8K = 81;
    private static final int CHANGE_PASSWORD_FLOW_480 = 85;
    private static final int CHANGE_PASSWORD_FLOW_8K = 82;
    private static final int DOUBLE_RESOLUTION_1080 = 43;
    private static final int DOUBLE_RESOLUTION_4K = 44;
    private static final int DOUBLE_RESOLUTION_720 = 41;
    private static final int DOUBLE_RESOLUTION_8K = 45;
    private static final int FLOW_RESOLUTION_1080 = 91;
    private static final int FLOW_RESOLUTION_4K = 92;
    private static final int FLOW_RESOLUTION_4K_NO_ROTATE = 94;
    private static final int FLOW_RESOLUTION_720 = 90;
    private static final int FLOW_RESOLUTION_8K = 93;
    private static final int FLOW_RESOLUTION_8K_NO_ROTATE = 99;
    private static final int FLOW_RESOLUTION_8K_ORIENTATION_CAMERA = 101;
    private static final int FLOW_RESOLUTION_8K_ORIENTATION_CAMERA_1080 = 103;
    private static final int FLOW_RESOLUTION_8K_ORIENTATION_CAMERA_1080_SCREEN = 105;
    private static final int FLOW_RESOLUTION_8K_THREE_CAMERA = 100;
    private static final int HAIQU_KL41_8K = 86;
    private static final int HAIQU_KL42_8K = 87;
    private static final int KY_DOUBLE_RESOLUTION_1080 = 23;
    private static final int KY_DOUBLE_RESOLUTION_4K = 24;
    private static final int KY_DOUBLE_RESOLUTION_720 = 21;
    private static final int KY_DOUBLE_RESOLUTION_8K = 51;
    private static final int KY_RESOLUTION_1080 = 12;
    private static final int KY_RESOLUTION_480 = 5;
    private static final int KY_RESOLUTION_4k = 19;
    private static final int KY_RESOLUTION_720 = 9;
    private static final int KY_RESOLUTION_8k = 20;
    private static final int KY_SPI_RESOLUTION_1080 = 65;
    private static final int KY_SPI_RESOLUTION_480 = 63;
    private static final int KY_SPI_RESOLUTION_4K = 66;
    private static final int KY_SPI_RESOLUTION_720 = 64;
    private static final int KY_SPI_RESOLUTION_8K = 67;
    private static final int RESOLUTION_1080 = 29;
    private static final int RESOLUTION_480 = 26;
    private static final int RESOLUTION_4k = 30;
    private static final int RESOLUTION_720 = 27;
    private static final int RESOLUTION_8k = 31;
    private static final int SPI_KL41_8K = 84;
    private static final int SPI_KL42_8K = 83;
    private static final int SPI_RESOLUTION_1080 = 70;
    private static final int SPI_RESOLUTION_480 = 68;
    private static final int SPI_RESOLUTION_4K = 71;
    private static final int SPI_RESOLUTION_720 = 69;
    private static final int SPI_RESOLUTION_8K = 72;

    public static boolean isFakeResolution1080(int i2) {
        return i2 == 12 || i2 == 23 || i2 == 65 || i2 == 91 || i2 == 29 || i2 == 43 || i2 == 70;
    }

    public static boolean isFakeResolution480(int i2) {
        return i2 == 5 || i2 == 63 || i2 == 85 || i2 == 26 || i2 == 68;
    }

    public static boolean isFakeResolution4K(int i2) {
        return i2 == 92 || i2 == 94 || i2 == 30 || i2 == 44 || i2 == 71;
    }

    public static boolean isFakeResolution640720(int i2) {
        return false;
    }

    public static boolean isFakeResolution720(int i2) {
        return i2 == 9 || i2 == 21 || i2 == 64 || i2 == 90 || i2 == 27 || i2 == 41 || i2 == 69;
    }

    public static boolean isFakeResolution8K(int i2) {
        return i2 == 20 || i2 == 51 || i2 == 67 || i2 == 19 || i2 == 24 || i2 == 66 || i2 == 80 || i2 == 93 || i2 == 99 || i2 == 100 || i2 == 101 || i2 == 103 || i2 == 81 || i2 == 82 || i2 == 83 || i2 == 84 || i2 == 31 || i2 == 45 || i2 == 72 || i2 == 105 || i2 == 87 || i2 == 86;
    }

    public static boolean isGL(int i2) {
        return (i2 >= 90 && i2 <= 101) || i2 == 103 || i2 == 82 || i2 == 85;
    }

    public static boolean isNoRotate(int i2) {
        return i2 == 94 || i2 == 99;
    }

    public static boolean isPasswordWifi(int i2) {
        return i2 == 80 || i2 == 81 || i2 == 82 || i2 == 85;
    }

    public static int getFakeResolution(int i2) {
        if (isFakeResolution480(i2)) {
            return 1;
        }
        if (isFakeResolution640720(i2)) {
            return 2;
        }
        if (isFakeResolution720(i2)) {
            return 3;
        }
        if (isFakeResolution1080(i2)) {
            return 4;
        }
        if (isFakeResolution4K(i2)) {
            return 5;
        }
        return isFakeResolution8K(i2) ? 6 : 0;
    }

    public static boolean isSupport(int i2) {
        return isFakeResolution480(i2) || isFakeResolution720(i2) || isFakeResolution1080(i2) || isFakeResolution4K(i2) || isFakeResolution8K(i2);
    }
}
