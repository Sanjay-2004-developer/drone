package com.bykv.p106vk.openvk.preload.geckox.p151e;

import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a;
import com.bykv.p106vk.openvk.preload.p135b.p137b.C2005b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ListenerProvider.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.e.b */
/* loaded from: classes.dex */
public final class C2071b {

    /* renamed from: a */
    private final Map<Class<? extends AbstractC2007d<?, ?>>, C2005b> f6680a = new HashMap();

    /* renamed from: a */
    public final void m11000a(Class<? extends AbstractC2007d<?, ?>> cls, AbstractC2004a abstractC2004a) {
        synchronized (this.f6680a) {
            C2005b c2005b = this.f6680a.get(cls);
            if (c2005b == null) {
                c2005b = new C2005b(new AbstractC2004a[0]);
                this.f6680a.put(cls, c2005b);
            }
            c2005b.m10925a(abstractC2004a);
        }
    }

    /* renamed from: a */
    public final AbstractC2004a m10999a(Class<? extends AbstractC2007d<?, ?>> cls) {
        C2005b c2005b;
        synchronized (this.f6680a) {
            c2005b = this.f6680a.get(cls);
        }
        return c2005b;
    }
}
