package com.bykv.vk.openvk.preload.geckox.h;

/* compiled from: GeckoLogger.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f2196a = false;

    /* renamed from: b, reason: collision with root package name */
    private static c f2197b = new a();

    public static void a(String str, Object... objArr) {
        c cVar;
        if (!f2196a || (cVar = f2197b) == null) {
            return;
        }
        cVar.a(str, objArr);
    }

    public static void a(String str, String str2, Throwable th) {
        c cVar;
        if (!f2196a || (cVar = f2197b) == null) {
            return;
        }
        cVar.a(str, str2, th);
    }

    public static void b(String str, String str2, Throwable th) {
        c cVar;
        if (!f2196a || (cVar = f2197b) == null) {
            return;
        }
        cVar.b(str, str2, th);
    }
}
