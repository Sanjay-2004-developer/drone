package com.applovin.exoplayer2.p051i.p052a;

import com.applovin.exoplayer2.p024c.AbstractC0947i;
import com.applovin.exoplayer2.p051i.AbstractC1338k;
import com.applovin.exoplayer2.p051i.C1324h;
import com.applovin.exoplayer2.p051i.C1337j;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p051i.InterfaceC1315g;
import com.applovin.exoplayer2.p051i.p052a.AbstractC1292c;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* renamed from: com.applovin.exoplayer2.i.a.c */
/* loaded from: classes.dex */
abstract class AbstractC1292c implements InterfaceC1315g {

    /* renamed from: KL */
    private long f4474KL;

    /* renamed from: Qg */
    private final ArrayDeque<a> f4475Qg = new ArrayDeque<>();

    /* renamed from: Qh */
    private final ArrayDeque<AbstractC1338k> f4476Qh;

    /* renamed from: Qi */
    private final PriorityQueue<a> f4477Qi;

    /* renamed from: Qj */
    private a f4478Qj;

    /* renamed from: Qk */
    private long f4479Qk;

    /* renamed from: b */
    protected abstract void mo5185b(C1337j c1337j);

    /* renamed from: mg */
    protected abstract boolean mo5189mg();

    /* renamed from: mh */
    protected abstract InterfaceC1312f mo5190mh();

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    public void release() {
    }

    public AbstractC1292c() {
        for (int i2 = 0; i2 < 10; i2++) {
            this.f4475Qg.add(new a());
        }
        this.f4476Qh = new ArrayDeque<>();
        for (int i3 = 0; i3 < 2; i3++) {
            this.f4476Qh.add(new b(new AbstractC0947i.a() { // from class: com.applovin.exoplayer2.i.a.c$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.p024c.AbstractC0947i.a
                public final void releaseOutputBuffer(AbstractC0947i abstractC0947i) {
                    AbstractC1292c.this.m5261a((AbstractC1292c.b) abstractC0947i);
                }
            }));
        }
        this.f4477Qi = new PriorityQueue<>();
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1315g
    /* renamed from: bd */
    public void mo5186bd(long j2) {
        this.f4474KL = j2;
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: lV, reason: merged with bridge method [inline-methods] */
    public C1337j mo3271hc() throws C1324h {
        C1383a.checkState(this.f4478Qj == null);
        if (this.f4475Qg.isEmpty()) {
            return null;
        }
        a pollFirst = this.f4475Qg.pollFirst();
        this.f4478Qj = pollFirst;
        return pollFirst;
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo3269D(C1337j c1337j) throws C1324h {
        C1383a.checkArgument(c1337j == this.f4478Qj);
        a aVar = (a) c1337j;
        if (aVar.m3260gX()) {
            m5260a(aVar);
        } else {
            long j2 = this.f4479Qk;
            this.f4479Qk = 1 + j2;
            aVar.f4480Qk = j2;
            this.f4477Qi.add(aVar);
        }
        this.f4478Qj = null;
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: lW, reason: merged with bridge method [inline-methods] */
    public AbstractC1338k mo3272hd() throws C1324h {
        if (this.f4476Qh.isEmpty()) {
            return null;
        }
        while (!this.f4477Qi.isEmpty() && ((a) C1392ai.m5848R(this.f4477Qi.peek())).f2304rJ <= this.f4474KL) {
            a aVar = (a) C1392ai.m5848R(this.f4477Qi.poll());
            if (aVar.m3261gY()) {
                AbstractC1338k abstractC1338k = (AbstractC1338k) C1392ai.m5848R(this.f4476Qh.pollFirst());
                abstractC1338k.m3257bt(4);
                m5260a(aVar);
                return abstractC1338k;
            }
            mo5185b(aVar);
            if (mo5189mg()) {
                InterfaceC1312f mo5190mh = mo5190mh();
                AbstractC1338k abstractC1338k2 = (AbstractC1338k) C1392ai.m5848R(this.f4476Qh.pollFirst());
                abstractC1338k2.m5510a(aVar.f2304rJ, mo5190mh, Long.MAX_VALUE);
                m5260a(aVar);
                return abstractC1338k2;
            }
            m5260a(aVar);
        }
        return null;
    }

    /* renamed from: a */
    private void m5260a(a aVar) {
        aVar.clear();
        this.f4475Qg.add(aVar);
    }

    /* renamed from: a */
    protected void m5261a(AbstractC1338k abstractC1338k) {
        abstractC1338k.clear();
        this.f4476Qh.add(abstractC1338k);
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: dI */
    public void mo3270dI() {
        this.f4479Qk = 0L;
        this.f4474KL = 0L;
        while (!this.f4477Qi.isEmpty()) {
            m5260a((a) C1392ai.m5848R(this.f4477Qi.poll()));
        }
        a aVar = this.f4478Qj;
        if (aVar != null) {
            m5260a(aVar);
            this.f4478Qj = null;
        }
    }

    /* renamed from: mA */
    protected final AbstractC1338k m5263mA() {
        return this.f4476Qh.pollFirst();
    }

    /* renamed from: au */
    protected final long m5262au() {
        return this.f4474KL;
    }

    /* renamed from: com.applovin.exoplayer2.i.a.c$a */
    private static final class a extends C1337j implements Comparable<a> {

        /* renamed from: Qk */
        private long f4480Qk;

        private a() {
        }

        @Override // java.lang.Comparable
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            if (m3261gY() != aVar.m3261gY()) {
                return m3261gY() ? 1 : -1;
            }
            long j2 = this.f2304rJ - aVar.f2304rJ;
            if (j2 == 0) {
                j2 = this.f4480Qk - aVar.f4480Qk;
                if (j2 == 0) {
                    return 0;
                }
            }
            return j2 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.i.a.c$b */
    static final class b extends AbstractC1338k {

        /* renamed from: Os */
        private AbstractC0947i.a<b> f4481Os;

        public b(AbstractC0947i.a<b> aVar) {
            this.f4481Os = aVar;
        }

        @Override // com.applovin.exoplayer2.p024c.AbstractC0947i
        public final void release() {
            this.f4481Os.releaseOutputBuffer(this);
        }
    }
}
