package com.bykv.p106vk.openvk.preload.p135b;

import com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: Interceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.b.d */
/* loaded from: classes.dex */
public abstract class AbstractC2007d<IN, OUT> {

    /* renamed from: g */
    private static AtomicLong f6527g = new AtomicLong();

    /* renamed from: a */
    AbstractC2007d f6528a;

    /* renamed from: b */
    IN f6529b;

    /* renamed from: c */
    public OUT f6530c;

    /* renamed from: d */
    AbstractC2004a f6531d;

    /* renamed from: e */
    InterfaceC2003b f6532e;

    /* renamed from: f */
    public long f6533f;

    /* renamed from: a */
    public abstract Object mo10913a(InterfaceC2003b<OUT> interfaceC2003b, IN in) throws Throwable;

    /* renamed from: a */
    protected void mo10928a(Object... objArr) {
    }

    /* renamed from: a */
    final void m10927a(InterfaceC2003b interfaceC2003b, AbstractC2007d abstractC2007d, IN in, AbstractC2004a abstractC2004a, Object[] objArr) {
        this.f6532e = new C2016m(interfaceC2003b);
        this.f6528a = abstractC2007d;
        this.f6529b = in;
        this.f6531d = abstractC2004a;
        if (abstractC2007d != null) {
            this.f6533f = abstractC2007d.f6533f;
        } else {
            long andIncrement = f6527g.getAndIncrement();
            this.f6533f = andIncrement;
            if (andIncrement < 0) {
                throw new RuntimeException("Pipeline ID use up!");
            }
        }
        mo10928a(objArr);
    }

    /* renamed from: b */
    protected final void m10929b(Throwable th) {
        AbstractC2004a abstractC2004a = this.f6531d;
        if (abstractC2004a == null) {
            return;
        }
        abstractC2004a.mo10924c(this.f6532e, this, th);
    }
}
