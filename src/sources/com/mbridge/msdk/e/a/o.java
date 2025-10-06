package com.mbridge.msdk.e.a;

import com.mbridge.msdk.e.a.a;

/* compiled from: Response.java */
/* loaded from: classes3.dex */
public final class o<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f13128a;

    /* renamed from: b, reason: collision with root package name */
    public final a.C0257a f13129b;

    /* renamed from: c, reason: collision with root package name */
    public final u f13130c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13131d;

    /* compiled from: Response.java */
    public interface a {
        void a(u uVar);
    }

    /* compiled from: Response.java */
    public interface b<T> {
        void a(T t);
    }

    public static <T> o<T> a(T t, a.C0257a c0257a) {
        return new o<>(t, c0257a);
    }

    public static <T> o<T> a(u uVar) {
        return new o<>(uVar);
    }

    public final boolean a() {
        return this.f13130c == null;
    }

    private o(T t, a.C0257a c0257a) {
        this.f13131d = false;
        this.f13128a = t;
        this.f13129b = c0257a;
        this.f13130c = null;
    }

    private o(u uVar) {
        this.f13131d = false;
        this.f13128a = null;
        this.f13129b = null;
        this.f13130c = uVar;
    }
}
