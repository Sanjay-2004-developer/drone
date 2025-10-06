package com.bytedance.sdk.openadsdk.p270l;

/* compiled from: PlayableLog.java */
/* renamed from: com.bytedance.sdk.openadsdk.l.g */
/* loaded from: classes2.dex */
public class C3112g {

    /* renamed from: a */
    private static a f12764a;

    /* compiled from: PlayableLog.java */
    /* renamed from: com.bytedance.sdk.openadsdk.l.g$a */
    public interface a {
        /* renamed from: a */
        void mo13879a(String str, String str2);

        /* renamed from: a */
        void mo13880a(String str, String str2, Throwable th);
    }

    /* renamed from: a */
    public static void m17885a(a aVar) {
        f12764a = aVar;
    }

    /* renamed from: a */
    public static boolean m17888a() {
        return f12764a != null;
    }

    /* renamed from: a */
    public static void m17886a(String str, String str2) {
        a aVar = f12764a;
        if (aVar == null) {
            return;
        }
        aVar.mo13879a(str, str2);
    }

    /* renamed from: a */
    public static void m17887a(String str, String str2, Throwable th) {
        if (f12764a == null) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        f12764a.mo13880a(str, str2, th);
    }
}
