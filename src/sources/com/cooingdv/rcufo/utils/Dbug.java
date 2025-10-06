package com.cooingdv.rcufo.utils;

import android.util.Log;

/* loaded from: classes2.dex */
public class Dbug {

    /* renamed from: a */
    private static boolean f13311a = true;

    public static void openOrCloseDebug(boolean z) {
        f13311a = z;
    }

    /* renamed from: v */
    public static void m18534v(String str, String str2) {
        if (f13311a) {
            Log.v(str, str2);
        }
    }

    /* renamed from: d */
    public static void m18531d(String str, String str2) {
        if (f13311a) {
            Log.d(str, str2);
        }
    }

    /* renamed from: i */
    public static void m18533i(String str, String str2) {
        if (f13311a) {
            Log.i(str, str2);
        }
    }

    /* renamed from: w */
    public static void m18535w(String str, String str2) {
        if (f13311a) {
            Log.w(str, str2);
        }
    }

    /* renamed from: e */
    public static void m18532e(String str, String str2) {
        if (f13311a) {
            Log.e(str, str2);
        }
    }
}
