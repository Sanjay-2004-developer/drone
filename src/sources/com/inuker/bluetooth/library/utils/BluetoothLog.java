package com.inuker.bluetooth.library.utils;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;

/* loaded from: classes3.dex */
public class BluetoothLog {
    private static final String LOG_TAG = "miio-bluetooth";

    /* renamed from: i */
    public static void m20502i(String str) {
        Log.i(LOG_TAG, str);
    }

    /* renamed from: e */
    public static void m20500e(String str) {
        Log.e(LOG_TAG, str);
    }

    /* renamed from: v */
    public static void m20503v(String str) {
        Log.v(LOG_TAG, str);
    }

    /* renamed from: d */
    public static void m20499d(String str) {
        Log.d(LOG_TAG, str);
    }

    /* renamed from: w */
    public static void m20504w(String str) {
        Log.w(LOG_TAG, str);
    }

    /* renamed from: e */
    public static void m20501e(Throwable th) {
        m20500e(getThrowableString(th));
    }

    /* renamed from: w */
    public static void m20505w(Throwable th) {
        m20504w(getThrowableString(th));
    }

    private static String getThrowableString(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        while (th != null) {
            th.printStackTrace(printWriter);
            th = th.getCause();
        }
        String obj = stringWriter.toString();
        printWriter.close();
        return obj;
    }
}
