package com.bykv.vk.openvk.preload.b;

/* compiled from: Pipe.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    Class<? extends d> f2038a;

    /* renamed from: b, reason: collision with root package name */
    com.bykv.vk.openvk.preload.b.b.a f2039b;

    /* renamed from: c, reason: collision with root package name */
    Object[] f2040c;

    /* synthetic */ h(a aVar, byte b2) {
        this(aVar);
    }

    private h(a aVar) {
        this.f2038a = aVar.f2041a;
        this.f2039b = aVar.f2042b;
        this.f2040c = aVar.f2043c;
        if (this.f2038a == null) {
            throw new IllegalArgumentException("Interceptor class == null");
        }
    }

    /* compiled from: Pipe.java */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        Class<? extends d> f2041a;

        /* renamed from: b, reason: collision with root package name */
        public com.bykv.vk.openvk.preload.b.b.a f2042b;

        /* renamed from: c, reason: collision with root package name */
        public Object[] f2043c;

        public final a a(Class<? extends d> cls) {
            if (cls == null) {
                throw new IllegalArgumentException("interceptor class == null");
            }
            this.f2041a = cls;
            return this;
        }

        public final h a() {
            return new h(this, (byte) 0);
        }
    }
}
