package com.bytedance.sdk.component.p206f.p210d;

/* compiled from: Logger.java */
/* renamed from: com.bytedance.sdk.component.f.d.c */
/* loaded from: classes2.dex */
public class C2497c {

    /* renamed from: a */
    private a f8635a;

    /* renamed from: b */
    private b f8636b;

    /* compiled from: Logger.java */
    /* renamed from: com.bytedance.sdk.component.f.d.c$a */
    public enum a {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    /* compiled from: Logger.java */
    /* renamed from: com.bytedance.sdk.component.f.d.c$b */
    public interface b {
        /* renamed from: a */
        void mo13338a(String str, String str2);

        /* renamed from: b */
        void mo13339b(String str, String str2);
    }

    private C2497c() {
        this.f8635a = a.OFF;
        this.f8636b = new C2496b();
    }

    /* compiled from: Logger.java */
    /* renamed from: com.bytedance.sdk.component.f.d.c$c */
    private static class c {

        /* renamed from: a */
        private static final C2497c f8642a = new C2497c();
    }

    /* renamed from: a */
    public static void m13340a(a aVar) {
        synchronized (C2497c.class) {
            c.f8642a.f8635a = aVar;
        }
    }

    /* renamed from: a */
    public static void m13341a(String str, String str2) {
        if (c.f8642a.f8635a.compareTo(a.ERROR) <= 0) {
            c.f8642a.f8636b.mo13338a(str, str2);
        }
    }

    /* renamed from: b */
    public static void m13342b(String str, String str2) {
        if (c.f8642a.f8635a.compareTo(a.DEBUG) <= 0) {
            c.f8642a.f8636b.mo13339b(str, str2);
        }
    }
}
