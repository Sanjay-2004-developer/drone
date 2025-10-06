package com.ironsource.sdk.utils;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.sdk.data.C7246d;

/* loaded from: classes3.dex */
public class Logger {

    /* renamed from: a */
    private static boolean f18569a;

    /* renamed from: d */
    public static void m23804d(String str, String str2) {
        if (f18569a) {
            Log.d(str, str2);
        }
    }

    /* renamed from: d */
    public static void m23805d(String str, String str2, Throwable th) {
        if (f18569a) {
            Log.d(str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m23806e(String str, String str2) {
        if (f18569a) {
            Log.e(str, str2);
        }
    }

    /* renamed from: e */
    public static void m23807e(String str, String str2, Throwable th) {
        if (f18569a) {
            Log.e(str, str2, th);
        }
    }

    public static void enableLogging(int i2) {
        f18569a = C7246d.d.MODE_0.m23523a() != i2;
    }

    /* renamed from: i */
    public static void m23808i(String str, String str2) {
        if (f18569a) {
            Log.i(str, str2);
        }
    }

    /* renamed from: i */
    public static void m23809i(String str, String str2, Throwable th) {
        if (!f18569a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, str2, th);
    }

    /* renamed from: v */
    public static void m23810v(String str, String str2) {
        if (f18569a) {
            Log.v(str, str2);
        }
    }

    /* renamed from: v */
    public static void m23811v(String str, String str2, Throwable th) {
        if (f18569a) {
            Log.v(str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m23812w(String str, String str2) {
        if (f18569a) {
            Log.w(str, str2);
        }
    }

    /* renamed from: w */
    public static void m23813w(String str, String str2, Throwable th) {
        if (f18569a) {
            Log.w(str, str2, th);
        }
    }
}
