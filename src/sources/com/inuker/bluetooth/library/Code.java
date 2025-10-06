package com.inuker.bluetooth.library;

/* loaded from: classes3.dex */
public class Code {
    public static final int BLE_NOT_SUPPORTED = -4;
    public static final int BLUETOOTH_DISABLED = -5;
    public static final int ILLEGAL_ARGUMENT = -3;
    public static final int REQUEST_CANCELED = -2;
    public static final int REQUEST_DENIED = -9;
    public static final int REQUEST_EXCEPTION = -10;
    public static final int REQUEST_FAILED = -1;
    public static final int REQUEST_OVERFLOW = -8;
    public static final int REQUEST_SUCCESS = 0;
    public static final int REQUEST_TIMEDOUT = -7;
    public static final int REQUEST_UNKNOWN = -11;
    public static final int SERVICE_UNREADY = -6;

    public static String toString(int i2) {
        if (i2 == -9) {
            return "REQUEST_DENIED";
        }
        if (i2 == -7) {
            return "REQUEST_TIMEDOUT";
        }
        if (i2 == -6) {
            return "SERVICE_UNREADY";
        }
        if (i2 == -5) {
            return "BLUETOOTH_DISABLED";
        }
        if (i2 == -4) {
            return "BLE_NOT_SUPPORTED";
        }
        if (i2 == -3) {
            return "ILLEGAL_ARGUMENT";
        }
        if (i2 == -1) {
            return "REQUEST_FAILED";
        }
        if (i2 == 0) {
            return "REQUEST_SUCCESS";
        }
        return "unknown code: " + i2;
    }
}
