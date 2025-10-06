package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;

/* compiled from: SameLogTool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.aa */
/* loaded from: classes3.dex */
public final class C7712aa {

    /* renamed from: a */
    public static boolean f21060a = true;

    /* renamed from: b */
    public static boolean f21061b = true;

    /* renamed from: c */
    public static boolean f21062c = true;

    /* renamed from: d */
    public static boolean f21063d = true;

    /* renamed from: e */
    public static boolean f21064e = true;

    /* renamed from: f */
    public static boolean f21065f = false;

    /* renamed from: g */
    public static boolean f21066g = true;

    /* renamed from: h */
    public static boolean f21067h = false;

    static {
        if (MBridgeConstans.DEBUG) {
            return;
        }
        f21060a = false;
        f21061b = false;
        f21062c = false;
        f21063d = false;
        f21064e = false;
        f21065f = false;
        f21066g = false;
        f21067h = false;
    }

    /* renamed from: a */
    public static void m26192a(String str, String str2) {
        if (!f21061b || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(m26191a(str), str2);
    }

    /* renamed from: b */
    public static void m26195b(String str, String str2) {
        if (!f21062c || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(m26191a(str), str2);
    }

    /* renamed from: c */
    public static void m26197c(String str, String str2) {
        if (!f21063d || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(m26191a(str), str2);
    }

    /* renamed from: a */
    public static void m26193a(String str, String str2, Throwable th) {
        if (!f21063d || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(m26191a(str), str2, th);
    }

    /* renamed from: a */
    public static void m26194a(String str, Throwable th) {
        if (!f21063d || th == null) {
            return;
        }
        Log.w(m26191a(str), th);
    }

    /* renamed from: d */
    public static void m26198d(String str, String str2) {
        if (!f21064e || str2 == null) {
            return;
        }
        Log.e(m26191a(str), str2);
    }

    /* renamed from: b */
    public static void m26196b(String str, String str2, Throwable th) {
        if (!f21064e || str2 == null || th == null) {
            return;
        }
        Log.e(m26191a(str), str2, th);
    }

    /* renamed from: a */
    private static String m26191a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return "MBRIDGE_" + str;
    }
}
