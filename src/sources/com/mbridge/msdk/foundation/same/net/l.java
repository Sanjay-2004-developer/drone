package com.mbridge.msdk.foundation.same.net;

/* compiled from: Response.java */
/* loaded from: classes3.dex */
public final class l<T> {

    /* renamed from: a, reason: collision with root package name */
    public T f13923a;

    /* renamed from: b, reason: collision with root package name */
    public com.mbridge.msdk.foundation.same.net.b.a f13924b;

    /* renamed from: c, reason: collision with root package name */
    public com.mbridge.msdk.foundation.same.net.f.c f13925c;

    public static <T> l<T> a(T t, com.mbridge.msdk.foundation.same.net.f.c cVar) {
        return new l<>(t, cVar);
    }

    public static <T> l<T> a(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        return new l<>(aVar);
    }

    private l(T t, com.mbridge.msdk.foundation.same.net.f.c cVar) {
        this.f13924b = null;
        this.f13923a = t;
        this.f13925c = cVar;
    }

    private l(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        this.f13923a = null;
        this.f13925c = null;
        this.f13924b = aVar;
    }
}
