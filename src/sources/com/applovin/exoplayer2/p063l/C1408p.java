package com.applovin.exoplayer2.p063l;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.p063l.C1405m;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.applovin.exoplayer2.l.p */
/* loaded from: classes.dex */
public final class C1408p<T> {
    private final b<T> acd;
    private final ArrayDeque<Runnable> ace;
    private final ArrayDeque<Runnable> acf;

    /* renamed from: bR */
    private final InterfaceC1396d f5091bR;

    /* renamed from: cm */
    private final InterfaceC1407o f5092cm;

    /* renamed from: cw */
    private boolean f5093cw;

    /* renamed from: hv */
    private final CopyOnWriteArraySet<c<T>> f5094hv;

    /* renamed from: com.applovin.exoplayer2.l.p$a */
    public interface a<T> {
        void invoke(T t);
    }

    /* renamed from: com.applovin.exoplayer2.l.p$b */
    public interface b<T> {
        void invoke(T t, C1405m c1405m);
    }

    public C1408p(Looper looper, InterfaceC1396d interfaceC1396d, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC1396d, bVar);
    }

    private C1408p(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, InterfaceC1396d interfaceC1396d, b<T> bVar) {
        this.f5091bR = interfaceC1396d;
        this.f5094hv = copyOnWriteArraySet;
        this.acd = bVar;
        this.ace = new ArrayDeque<>();
        this.acf = new ArrayDeque<>();
        this.f5092cm = interfaceC1396d.mo5802a(looper, new Handler.Callback() { // from class: com.applovin.exoplayer2.l.p$$ExternalSyntheticLambda0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                boolean handleMessage;
                handleMessage = C1408p.this.handleMessage(message);
                return handleMessage;
            }
        });
    }

    /* renamed from: a */
    public C1408p<T> m5988a(Looper looper, b<T> bVar) {
        return new C1408p<>(this.f5094hv, looper, this.f5091bR, bVar);
    }

    public void add(T t) {
        if (this.f5093cw) {
            return;
        }
        C1383a.checkNotNull(t);
        this.f5094hv.add(new c<>(t));
    }

    /* renamed from: O */
    public void m5987O(T t) {
        Iterator<c<T>> it = this.f5094hv.iterator();
        while (it.hasNext()) {
            c<T> next = it.next();
            if (next.acg.equals(t)) {
                next.m5992a(this.acd);
                this.f5094hv.remove(next);
            }
        }
    }

    /* renamed from: a */
    public void m5989a(final int i2, final a<T> aVar) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f5094hv);
        this.acf.add(new Runnable() { // from class: com.applovin.exoplayer2.l.p$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1408p.m5986a(copyOnWriteArraySet, i2, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m5986a(CopyOnWriteArraySet copyOnWriteArraySet, int i2, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m5994c(i2, aVar);
        }
    }

    /* renamed from: oZ */
    public void m5991oZ() {
        if (this.acf.isEmpty()) {
            return;
        }
        if (!this.f5092cm.mo5814fq(0)) {
            InterfaceC1407o interfaceC1407o = this.f5092cm;
            interfaceC1407o.mo5811a(interfaceC1407o.mo5815fr(0));
        }
        boolean z = !this.ace.isEmpty();
        this.ace.addAll(this.acf);
        this.acf.clear();
        if (z) {
            return;
        }
        while (!this.ace.isEmpty()) {
            this.ace.peekFirst().run();
            this.ace.removeFirst();
        }
    }

    /* renamed from: b */
    public void m5990b(int i2, a<T> aVar) {
        m5989a(i2, aVar);
        m5991oZ();
    }

    public void release() {
        Iterator<c<T>> it = this.f5094hv.iterator();
        while (it.hasNext()) {
            it.next().m5992a(this.acd);
        }
        this.f5094hv.clear();
        this.f5093cw = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMessage(Message message) {
        Iterator<c<T>> it = this.f5094hv.iterator();
        while (it.hasNext()) {
            it.next().m5993b(this.acd);
            if (this.f5092cm.mo5814fq(0)) {
                return true;
            }
        }
        return true;
    }

    /* renamed from: com.applovin.exoplayer2.l.p$c */
    private static final class c<T> {
        public final T acg;
        private boolean ach;

        /* renamed from: cw */
        private boolean f5095cw;

        /* renamed from: gJ */
        private C1405m.a f5096gJ = new C1405m.a();

        public c(T t) {
            this.acg = t;
        }

        /* renamed from: a */
        public void m5992a(b<T> bVar) {
            this.f5095cw = true;
            if (this.ach) {
                bVar.invoke(this.acg, this.f5096gJ.m5977oV());
            }
        }

        /* renamed from: c */
        public void m5994c(int i2, a<T> aVar) {
            if (this.f5095cw) {
                return;
            }
            if (i2 != -1) {
                this.f5096gJ.m5974fo(i2);
            }
            this.ach = true;
            aVar.invoke(this.acg);
        }

        /* renamed from: b */
        public void m5993b(b<T> bVar) {
            if (this.f5095cw || !this.ach) {
                return;
            }
            C1405m m5977oV = this.f5096gJ.m5977oV();
            this.f5096gJ = new C1405m.a();
            this.ach = false;
            bVar.invoke(this.acg, m5977oV);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.acg.equals(((c) obj).acg);
        }

        public int hashCode() {
            return this.acg.hashCode();
        }
    }
}
