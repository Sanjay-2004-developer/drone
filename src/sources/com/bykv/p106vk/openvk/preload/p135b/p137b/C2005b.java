package com.bykv.p106vk.openvk.preload.p135b.p137b;

import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: EventListenerWrapper.java */
/* renamed from: com.bykv.vk.openvk.preload.b.b.b */
/* loaded from: classes.dex */
public final class C2005b extends AbstractC2004a {

    /* renamed from: a */
    private List<AbstractC2004a> f6526a;

    public C2005b(AbstractC2004a... abstractC2004aArr) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f6526a = copyOnWriteArrayList;
        copyOnWriteArrayList.addAll(Arrays.asList(abstractC2004aArr));
    }

    /* renamed from: a */
    public final void m10925a(AbstractC2004a abstractC2004a) {
        if (abstractC2004a == null) {
            return;
        }
        this.f6526a.add(abstractC2004a);
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
    /* renamed from: a */
    public final <T> void mo10919a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
        for (AbstractC2004a abstractC2004a : this.f6526a) {
            if (abstractC2004a != null) {
                abstractC2004a.mo10919a(interfaceC2003b, abstractC2007d);
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
    /* renamed from: b */
    public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
        for (AbstractC2004a abstractC2004a : this.f6526a) {
            if (abstractC2004a != null) {
                abstractC2004a.mo10921b(interfaceC2003b, abstractC2007d);
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
    /* renamed from: c */
    public final <T> void mo10923c(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
        for (AbstractC2004a abstractC2004a : this.f6526a) {
            if (abstractC2004a != null) {
                abstractC2004a.mo10923c(interfaceC2003b, abstractC2007d);
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
    /* renamed from: a */
    public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
        for (AbstractC2004a abstractC2004a : this.f6526a) {
            if (abstractC2004a != null) {
                abstractC2004a.mo10920a(interfaceC2003b, abstractC2007d, th);
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
    /* renamed from: c */
    public final <T> void mo10924c(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
        for (AbstractC2004a abstractC2004a : this.f6526a) {
            if (abstractC2004a != null) {
                abstractC2004a.mo10924c(interfaceC2003b, abstractC2007d, th);
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
    /* renamed from: b */
    public final <T> void mo10922b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
        for (AbstractC2004a abstractC2004a : this.f6526a) {
            if (abstractC2004a != null) {
                abstractC2004a.mo10922b(interfaceC2003b, abstractC2007d, th);
            }
        }
    }
}
