package com.apm.insight.p020l;

import android.util.Log;
import com.apm.insight.C0790i;

/* renamed from: com.apm.insight.l.q */
/* loaded from: classes.dex */
public final class C0828q {
    /* renamed from: a */
    public static void m1772a(Object obj) {
        if (C0790i.m1488i().isDebugMode()) {
            Log.i("npth", String.valueOf(obj));
        }
    }

    /* renamed from: a */
    public static void m1773a(String str) {
        if (C0790i.m1488i().isDebugMode()) {
            Log.w("npth", str);
        }
    }

    /* renamed from: a */
    public static void m1774a(String str, Object obj) {
        if (C0790i.m1488i().isDebugMode()) {
            Log.i("npth", str + " " + obj);
        }
    }

    /* renamed from: a */
    public static void m1775a(String str, Object obj, Throwable th) {
        if (C0790i.m1488i().isDebugMode()) {
            Log.e("npth", str + " " + obj, th);
        }
    }

    /* renamed from: a */
    public static void m1776a(String str, Throwable th) {
        if (C0790i.m1488i().isDebugMode()) {
            Log.e("npth", str + " NPTH Catch Error", th);
        }
    }

    /* renamed from: a */
    public static void m1777a(Throwable th) {
        if (C0790i.m1488i().isDebugMode()) {
            Log.e("npth", "NPTH Catch Error", th);
        }
    }

    /* renamed from: b */
    public static void m1778b(Object obj) {
        if (C0790i.m1488i().isDebugMode()) {
            Log.d("npth", String.valueOf(obj));
        }
    }

    /* renamed from: b */
    public static void m1779b(Throwable th) {
        if (C0790i.m1488i().isDebugMode()) {
            Log.w("npth", "NPTH Catch Error", th);
        }
    }
}
