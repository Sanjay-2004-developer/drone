package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;

/* compiled from: SameLogTool.java */
/* loaded from: classes3.dex */
public final class aa {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f14151a = true;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f14152b = true;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f14153c = true;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f14154d = true;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f14155e = true;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f14156f = false;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f14157g = true;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f14158h = false;

    static {
        if (MBridgeConstans.DEBUG) {
            return;
        }
        f14151a = false;
        f14152b = false;
        f14153c = false;
        f14154d = false;
        f14155e = false;
        f14156f = false;
        f14157g = false;
        f14158h = false;
    }

    public static void a(String str, String str2) {
        if (!f14152b || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(a(str), str2);
    }

    public static void b(String str, String str2) {
        if (!f14153c || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(a(str), str2);
    }

    public static void c(String str, String str2) {
        if (!f14154d || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(a(str), str2);
    }

    public static void a(String str, String str2, Throwable th) {
        if (!f14154d || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(a(str), str2, th);
    }

    public static void a(String str, Throwable th) {
        if (!f14154d || th == null) {
            return;
        }
        Log.w(a(str), th);
    }

    public static void d(String str, String str2) {
        if (!f14155e || str2 == null) {
            return;
        }
        Log.e(a(str), str2);
    }

    public static void b(String str, String str2, Throwable th) {
        if (!f14155e || str2 == null || th == null) {
            return;
        }
        Log.e(a(str), str2, th);
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return "MBRIDGE_" + str;
    }
}
