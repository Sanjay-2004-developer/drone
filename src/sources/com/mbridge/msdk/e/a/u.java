package com.mbridge.msdk.e.a;

/* compiled from: VolleyError.java */
/* loaded from: classes3.dex */
public class u extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final k f13132a;

    /* renamed from: b, reason: collision with root package name */
    private long f13133b;

    public u() {
        this.f13132a = null;
    }

    public u(k kVar) {
        this.f13132a = kVar;
    }

    public u(Throwable th) {
        super(th);
        this.f13132a = null;
    }

    final void a(long j2) {
        this.f13133b = j2;
    }
}
