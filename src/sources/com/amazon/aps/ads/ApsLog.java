package com.amazon.aps.ads;

import android.util.Log;
import com.amazon.aps.ads.model.ApsLogLevel;

/* loaded from: classes.dex */
public class ApsLog {
    private static String DEFAULT_TAG = "APSAndroidShared";
    static boolean isLoggable;
    private static ApsLogLevel logLevel = ApsLogLevel.Warn;

    private ApsLog() {
    }

    static {
        initIsLoggable();
    }

    static void initIsLoggable() {
        try {
            isLoggable = Log.isLoggable("test", 7);
        } catch (Throwable unused) {
            isLoggable = false;
        }
    }

    static boolean isOkToLog(ApsLogLevel apsLogLevel) {
        return isLoggable && logLevel.getValue() <= apsLogLevel.getValue() && logLevel != ApsLogLevel.Off;
    }

    public static ApsLogLevel getLogLevel() {
        return logLevel;
    }

    public static void setLogLevel(ApsLogLevel apsLogLevel) {
        logLevel = apsLogLevel;
    }

    /* renamed from: d */
    public static void m1096d(String str, String str2) {
        if (isOkToLog(ApsLogLevel.Debug)) {
            Log.d(str, str2);
        }
    }

    /* renamed from: d */
    public static void m1095d(String str) {
        m1096d(DEFAULT_TAG, str);
    }

    /* renamed from: i */
    public static void m1100i(String str, String str2) {
        if (logLevel.getValue() >= ApsLogLevel.Warn.getValue()) {
            Log.i(str, str2);
        }
    }

    /* renamed from: i */
    public static void m1099i(String str) {
        m1100i(DEFAULT_TAG, str);
    }

    /* renamed from: e */
    public static void m1098e(String str, String str2) {
        if (logLevel.getValue() != ApsLogLevel.Off.getValue()) {
            Log.e(str, str2);
        }
    }

    /* renamed from: e */
    public static void m1097e(String str) {
        m1098e(DEFAULT_TAG, str);
    }
}
