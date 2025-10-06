package com.mbridge.msdk.e.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RequestQueue.java */
/* loaded from: classes3.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    private final com.mbridge.msdk.e.a.a f13122e;

    /* renamed from: f, reason: collision with root package name */
    private final h f13123f;

    /* renamed from: g, reason: collision with root package name */
    private final q f13124g;

    /* renamed from: h, reason: collision with root package name */
    private final i[] f13125h;

    /* renamed from: i, reason: collision with root package name */
    private b f13126i;

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f13118a = new AtomicInteger();

    /* renamed from: b, reason: collision with root package name */
    private final Set<m<?>> f13119b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    private final PriorityBlockingQueue<m<?>> f13120c = new PriorityBlockingQueue<>();

    /* renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue<m<?>> f13121d = new PriorityBlockingQueue<>();

    /* renamed from: j, reason: collision with root package name */
    private final List<a> f13127j = new ArrayList();

    /* compiled from: RequestQueue.java */
    public interface a {
        void a(m<?> mVar, int i2);
    }

    public n(h hVar, q qVar, int i2, com.mbridge.msdk.e.a.a aVar) {
        this.f13122e = aVar;
        this.f13123f = hVar;
        this.f13125h = new i[i2];
        this.f13124g = qVar;
    }

    public final <T> m<T> a(m<T> mVar) {
        mVar.a(this);
        synchronized (this.f13119b) {
            this.f13119b.add(mVar);
        }
        mVar.b(this.f13118a.incrementAndGet());
        a(mVar, 0);
        if (!mVar.o()) {
            c(mVar);
        } else {
            this.f13120c.add(mVar);
        }
        return mVar;
    }

    final <T> void b(m<T> mVar) {
        synchronized (this.f13119b) {
            this.f13119b.remove(mVar);
        }
        a(mVar, 5);
    }

    final void a(m<?> mVar, int i2) {
        synchronized (this.f13127j) {
            Iterator<a> it = this.f13127j.iterator();
            while (it.hasNext()) {
                it.next().a(mVar, i2);
            }
        }
    }

    final <T> void c(m<T> mVar) {
        this.f13121d.add(mVar);
    }

    public final void a() {
        b bVar = this.f13126i;
        if (bVar != null) {
            bVar.a();
        }
        for (i iVar : this.f13125h) {
            if (iVar != null) {
                iVar.a();
            }
        }
        b bVar2 = new b(this.f13120c, this.f13121d, this.f13122e, this.f13124g);
        this.f13126i = bVar2;
        bVar2.start();
        for (int i2 = 0; i2 < this.f13125h.length; i2++) {
            i iVar2 = new i(this.f13121d, this.f13123f, this.f13122e, this.f13124g);
            this.f13125h[i2] = iVar2;
            iVar2.start();
        }
    }
}
