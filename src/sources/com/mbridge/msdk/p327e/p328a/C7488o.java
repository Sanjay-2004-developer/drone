package com.mbridge.msdk.p327e.p328a;

import com.mbridge.msdk.p327e.p328a.InterfaceC7463a;

/* compiled from: Response.java */
/* renamed from: com.mbridge.msdk.e.a.o */
/* loaded from: classes3.dex */
public final class C7488o<T> {

    /* renamed from: a */
    public final T f19937a;

    /* renamed from: b */
    public final InterfaceC7463a.a f19938b;

    /* renamed from: c */
    public final C7494u f19939c;

    /* renamed from: d */
    public boolean f19940d;

    /* compiled from: Response.java */
    /* renamed from: com.mbridge.msdk.e.a.o$a */
    public interface a {
        /* renamed from: a */
        void mo24883a(C7494u c7494u);
    }

    /* compiled from: Response.java */
    /* renamed from: com.mbridge.msdk.e.a.o$b */
    public interface b<T> {
        /* renamed from: a */
        void mo24884a(T t);
    }

    /* renamed from: a */
    public static <T> C7488o<T> m24881a(T t, InterfaceC7463a.a aVar) {
        return new C7488o<>(t, aVar);
    }

    /* renamed from: a */
    public static <T> C7488o<T> m24880a(C7494u c7494u) {
        return new C7488o<>(c7494u);
    }

    /* renamed from: a */
    public final boolean m24882a() {
        return this.f19939c == null;
    }

    private C7488o(T t, InterfaceC7463a.a aVar) {
        this.f19940d = false;
        this.f19937a = t;
        this.f19938b = aVar;
        this.f19939c = null;
    }

    private C7488o(C7494u c7494u) {
        this.f19940d = false;
        this.f19937a = null;
        this.f19938b = null;
        this.f19939c = c7494u;
    }
}
