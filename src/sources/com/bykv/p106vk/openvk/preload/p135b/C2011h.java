package com.bykv.p106vk.openvk.preload.p135b;

import com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a;

/* compiled from: Pipe.java */
/* renamed from: com.bykv.vk.openvk.preload.b.h */
/* loaded from: classes.dex */
public final class C2011h {

    /* renamed from: a */
    Class<? extends AbstractC2007d> f6541a;

    /* renamed from: b */
    AbstractC2004a f6542b;

    /* renamed from: c */
    Object[] f6543c;

    /* synthetic */ C2011h(a aVar, byte b2) {
        this(aVar);
    }

    private C2011h(a aVar) {
        this.f6541a = aVar.f6544a;
        this.f6542b = aVar.f6545b;
        this.f6543c = aVar.f6546c;
        if (this.f6541a == null) {
            throw new IllegalArgumentException("Interceptor class == null");
        }
    }

    /* compiled from: Pipe.java */
    /* renamed from: com.bykv.vk.openvk.preload.b.h$a */
    public static final class a {

        /* renamed from: a */
        Class<? extends AbstractC2007d> f6544a;

        /* renamed from: b */
        public AbstractC2004a f6545b;

        /* renamed from: c */
        public Object[] f6546c;

        /* renamed from: a */
        public final a m10931a(Class<? extends AbstractC2007d> cls) {
            if (cls == null) {
                throw new IllegalArgumentException("interceptor class == null");
            }
            this.f6544a = cls;
            return this;
        }

        /* renamed from: a */
        public final C2011h m10932a() {
            return new C2011h(this, (byte) 0);
        }
    }
}
