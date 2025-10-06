package com.bytedance.sdk.component.f.d;

/* compiled from: Logger.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private a f3937a;

    /* renamed from: b, reason: collision with root package name */
    private b f3938b;

    /* compiled from: Logger.java */
    public enum a {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    /* compiled from: Logger.java */
    public interface b {
        void a(String str, String str2);

        void b(String str, String str2);
    }

    private c() {
        this.f3937a = a.OFF;
        this.f3938b = new com.bytedance.sdk.component.f.d.b();
    }

    /* compiled from: Logger.java */
    /* renamed from: com.bytedance.sdk.component.f.d.c$c, reason: collision with other inner class name */
    private static class C0125c {

        /* renamed from: a, reason: collision with root package name */
        private static final c f3944a = new c();
    }

    public static void a(a aVar) {
        synchronized (c.class) {
            C0125c.f3944a.f3937a = aVar;
        }
    }

    public static void a(String str, String str2) {
        if (C0125c.f3944a.f3937a.compareTo(a.ERROR) <= 0) {
            C0125c.f3944a.f3938b.a(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (C0125c.f3944a.f3937a.compareTo(a.DEBUG) <= 0) {
            C0125c.f3944a.f3938b.b(str, str2);
        }
    }
}
