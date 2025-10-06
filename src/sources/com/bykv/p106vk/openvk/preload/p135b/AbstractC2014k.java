package com.bykv.p106vk.openvk.preload.p135b;

import com.bykv.p106vk.openvk.preload.p135b.C2012i;

/* compiled from: RetryInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.b.k */
/* loaded from: classes.dex */
public abstract class AbstractC2014k<IN, OUT> extends AbstractC2007d<IN, OUT> {

    /* renamed from: g */
    protected IN f6552g;

    /* renamed from: a */
    protected abstract boolean mo10938a(Throwable th);

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final Object mo10913a(InterfaceC2003b<OUT> interfaceC2003b, IN in) throws Throwable {
        this.f6552g = in;
        try {
            return interfaceC2003b.mo10917a((InterfaceC2003b<OUT>) mo10937a());
        } catch (C2012i.a e2) {
            return m10936a((InterfaceC2003b) interfaceC2003b, e2.getCause());
        } catch (Throwable th) {
            return m10936a((InterfaceC2003b) interfaceC2003b, th);
        }
    }

    /* renamed from: a */
    private Object m10936a(InterfaceC2003b<OUT> interfaceC2003b, Throwable th) throws Throwable {
        while (mo10938a(th)) {
            try {
                return interfaceC2003b.mo10917a((InterfaceC2003b<OUT>) mo10937a());
            } catch (C2012i.a e2) {
                th = e2.getCause();
            } catch (Throwable th2) {
                th = th2;
            }
        }
        throw th;
    }

    /* renamed from: a */
    protected OUT mo10937a() {
        return this.f6552g;
    }
}
