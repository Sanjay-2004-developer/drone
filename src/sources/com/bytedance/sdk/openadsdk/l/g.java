package com.bytedance.sdk.openadsdk.l;

/* compiled from: PlayableLog.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static a f7485a;

    /* compiled from: PlayableLog.java */
    public interface a {
        void a(String str, String str2);

        void a(String str, String str2, Throwable th);
    }

    public static void a(a aVar) {
        f7485a = aVar;
    }

    public static boolean a() {
        return f7485a != null;
    }

    public static void a(String str, String str2) {
        a aVar = f7485a;
        if (aVar == null) {
            return;
        }
        aVar.a(str, str2);
    }

    public static void a(String str, String str2, Throwable th) {
        if (f7485a == null) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        f7485a.a(str, str2, th);
    }
}
