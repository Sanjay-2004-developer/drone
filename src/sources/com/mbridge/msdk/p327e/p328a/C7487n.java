package com.mbridge.msdk.p327e.p328a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RequestQueue.java */
/* renamed from: com.mbridge.msdk.e.a.n */
/* loaded from: classes3.dex */
public final class C7487n {

    /* renamed from: e */
    private final InterfaceC7463a f19931e;

    /* renamed from: f */
    private final InterfaceC7481h f19932f;

    /* renamed from: g */
    private final InterfaceC7490q f19933g;

    /* renamed from: h */
    private final C7482i[] f19934h;

    /* renamed from: i */
    private C7475b f19935i;

    /* renamed from: a */
    private final AtomicInteger f19927a = new AtomicInteger();

    /* renamed from: b */
    private final Set<AbstractC7486m<?>> f19928b = new HashSet();

    /* renamed from: c */
    private final PriorityBlockingQueue<AbstractC7486m<?>> f19929c = new PriorityBlockingQueue<>();

    /* renamed from: d */
    private final PriorityBlockingQueue<AbstractC7486m<?>> f19930d = new PriorityBlockingQueue<>();

    /* renamed from: j */
    private final List<a> f19936j = new ArrayList();

    /* compiled from: RequestQueue.java */
    /* renamed from: com.mbridge.msdk.e.a.n$a */
    public interface a {
        /* renamed from: a */
        void m24879a(AbstractC7486m<?> abstractC7486m, int i2);
    }

    public C7487n(InterfaceC7481h interfaceC7481h, InterfaceC7490q interfaceC7490q, int i2, InterfaceC7463a interfaceC7463a) {
        this.f19931e = interfaceC7463a;
        this.f19932f = interfaceC7481h;
        this.f19934h = new C7482i[i2];
        this.f19933g = interfaceC7490q;
    }

    /* renamed from: a */
    public final <T> AbstractC7486m<T> m24874a(AbstractC7486m<T> abstractC7486m) {
        abstractC7486m.m24838a(this);
        synchronized (this.f19928b) {
            this.f19928b.add(abstractC7486m);
        }
        abstractC7486m.m24849b(this.f19927a.incrementAndGet());
        m24876a(abstractC7486m, 0);
        if (!abstractC7486m.m24865o()) {
            m24878c(abstractC7486m);
        } else {
            this.f19929c.add(abstractC7486m);
        }
        return abstractC7486m;
    }

    /* renamed from: b */
    final <T> void m24877b(AbstractC7486m<T> abstractC7486m) {
        synchronized (this.f19928b) {
            this.f19928b.remove(abstractC7486m);
        }
        m24876a(abstractC7486m, 5);
    }

    /* renamed from: a */
    final void m24876a(AbstractC7486m<?> abstractC7486m, int i2) {
        synchronized (this.f19936j) {
            Iterator<a> it = this.f19936j.iterator();
            while (it.hasNext()) {
                it.next().m24879a(abstractC7486m, i2);
            }
        }
    }

    /* renamed from: c */
    final <T> void m24878c(AbstractC7486m<T> abstractC7486m) {
        this.f19930d.add(abstractC7486m);
    }

    /* renamed from: a */
    public final void m24875a() {
        C7475b c7475b = this.f19935i;
        if (c7475b != null) {
            c7475b.m24825a();
        }
        for (C7482i c7482i : this.f19934h) {
            if (c7482i != null) {
                c7482i.m24834a();
            }
        }
        C7475b c7475b2 = new C7475b(this.f19929c, this.f19930d, this.f19931e, this.f19933g);
        this.f19935i = c7475b2;
        c7475b2.start();
        for (int i2 = 0; i2 < this.f19934h.length; i2++) {
            C7482i c7482i2 = new C7482i(this.f19930d, this.f19932f, this.f19931e, this.f19933g);
            this.f19934h[i2] = c7482i2;
            c7482i2.start();
        }
    }
}
