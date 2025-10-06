package com.bykv.p106vk.openvk.preload.p135b;

import com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a;
import java.util.List;

/* compiled from: RealInterceptorChain.java */
/* renamed from: com.bykv.vk.openvk.preload.b.i */
/* loaded from: classes.dex */
final class C2012i implements InterfaceC2003b {

    /* renamed from: a */
    protected InterfaceC2008e f6547a;

    /* renamed from: b */
    private int f6548b;

    /* renamed from: c */
    private List<C2011h> f6549c;

    /* renamed from: d */
    private AbstractC2007d f6550d;

    C2012i(List<C2011h> list, int i2, InterfaceC2008e interfaceC2008e, AbstractC2007d abstractC2007d) {
        this.f6549c = list;
        this.f6548b = i2;
        this.f6547a = interfaceC2008e;
        this.f6550d = abstractC2007d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b
    /* renamed from: a */
    public final Object mo10917a(Object obj) throws Exception {
        AbstractC2007d abstractC2007d = this.f6550d;
        if (abstractC2007d != null) {
            abstractC2007d.f6530c = obj;
            AbstractC2007d abstractC2007d2 = this.f6550d;
            if (abstractC2007d2.f6531d != null) {
                abstractC2007d2.f6531d.mo10921b(abstractC2007d2.f6532e, abstractC2007d2);
            }
        }
        if (this.f6548b >= this.f6549c.size()) {
            return obj;
        }
        C2011h c2011h = this.f6549c.get(this.f6548b);
        Class<? extends AbstractC2007d> cls = c2011h.f6541a;
        AbstractC2007d abstractC2007d3 = (AbstractC2007d) this.f6547a.mo10930a(cls);
        if (abstractC2007d3 == null) {
            throw new IllegalArgumentException("interceptor == null , index = " + obj + " , class: " + cls);
        }
        AbstractC2004a abstractC2004a = c2011h.f6542b;
        C2012i c2012i = new C2012i(this.f6549c, this.f6548b + 1, this.f6547a, abstractC2007d3);
        abstractC2007d3.m10927a(c2012i, this.f6550d, obj, abstractC2004a, c2011h.f6543c);
        if (abstractC2007d3.f6531d != null) {
            abstractC2007d3.f6531d.mo10919a(abstractC2007d3.f6532e, abstractC2007d3);
        }
        try {
            Object mo10913a = abstractC2007d3.mo10913a(c2012i, obj);
            if (abstractC2007d3.f6531d != null) {
                abstractC2007d3.f6531d.mo10923c(abstractC2007d3.f6532e, abstractC2007d3);
            }
            return mo10913a;
        } catch (a e2) {
            Throwable cause = e2.getCause();
            if (abstractC2007d3.f6531d != null) {
                abstractC2007d3.f6531d.mo10922b(abstractC2007d3.f6532e, abstractC2007d3, cause);
            }
            throw e2;
        } catch (Throwable th) {
            if (abstractC2007d3.f6531d != null) {
                abstractC2007d3.f6531d.mo10920a(abstractC2007d3.f6532e, abstractC2007d3, th);
            }
            throw new a(th);
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b
    /* renamed from: a */
    public final Object mo10916a(Class cls) {
        AbstractC2007d m10933c = m10933c(cls);
        if (m10933c == null) {
            throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
        }
        return m10933c.f6529b;
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b
    /* renamed from: b */
    public final Object mo10918b(Class cls) {
        AbstractC2007d m10933c = m10933c(cls);
        if (m10933c == null) {
            throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
        }
        return m10933c.f6530c;
    }

    /* renamed from: c */
    private AbstractC2007d m10933c(Class cls) {
        AbstractC2007d abstractC2007d = this.f6550d;
        while (abstractC2007d != null && abstractC2007d.getClass() != cls) {
            abstractC2007d = abstractC2007d.f6528a;
        }
        return abstractC2007d;
    }

    /* compiled from: RealInterceptorChain.java */
    /* renamed from: com.bykv.vk.openvk.preload.b.i$a */
    static final class a extends Exception {
        a(Throwable th) {
            super(th);
        }
    }
}
