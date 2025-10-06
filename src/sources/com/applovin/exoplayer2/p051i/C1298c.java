package com.applovin.exoplayer2.p051i;

import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p024c.AbstractC0947i;
import com.applovin.exoplayer2.p063l.C1383a;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.c */
/* loaded from: classes.dex */
public final class C1298c implements InterfaceC1315g {

    /* renamed from: On */
    private final C1294b f4539On = new C1294b();

    /* renamed from: Oo */
    private final C1337j f4540Oo = new C1337j();

    /* renamed from: Op */
    private final Deque<AbstractC1338k> f4541Op = new ArrayDeque();

    /* renamed from: Oq */
    private int f4542Oq;

    /* renamed from: cw */
    private boolean f4543cw;

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1315g
    /* renamed from: bd */
    public void mo5186bd(long j2) {
    }

    public C1298c() {
        for (int i2 = 0; i2 < 2; i2++) {
            this.f4541Op.addFirst(new C1307e(new AbstractC0947i.a() { // from class: com.applovin.exoplayer2.i.c$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.p024c.AbstractC0947i.a
                public final void releaseOutputBuffer(AbstractC0947i abstractC0947i) {
                    C1298c.this.m5292a((AbstractC1338k) abstractC0947i);
                }
            }));
        }
        this.f4542Oq = 0;
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: lV, reason: merged with bridge method [inline-methods] */
    public C1337j mo3271hc() throws C1324h {
        C1383a.checkState(!this.f4543cw);
        if (this.f4542Oq != 0) {
            return null;
        }
        this.f4542Oq = 1;
        return this.f4540Oo;
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo3269D(C1337j c1337j) throws C1324h {
        C1383a.checkState(!this.f4543cw);
        C1383a.checkState(this.f4542Oq == 1);
        C1383a.checkArgument(this.f4540Oo == c1337j);
        this.f4542Oq = 2;
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: lW, reason: merged with bridge method [inline-methods] */
    public AbstractC1338k mo3272hd() throws C1324h {
        C1383a.checkState(!this.f4543cw);
        if (this.f4542Oq != 2 || this.f4541Op.isEmpty()) {
            return null;
        }
        AbstractC1338k removeFirst = this.f4541Op.removeFirst();
        if (this.f4540Oo.m3261gY()) {
            removeFirst.m3257bt(4);
        } else {
            removeFirst.m5510a(this.f4540Oo.f2304rJ, new a(this.f4540Oo.f2304rJ, this.f4539On.m5270F(((ByteBuffer) C1383a.checkNotNull(this.f4540Oo.f2302rH)).array())), 0L);
        }
        this.f4540Oo.clear();
        this.f4542Oq = 0;
        return removeFirst;
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    /* renamed from: dI */
    public void mo3270dI() {
        C1383a.checkState(!this.f4543cw);
        this.f4540Oo.clear();
        this.f4542Oq = 0;
    }

    @Override // com.applovin.exoplayer2.p024c.InterfaceC0942d
    public void release() {
        this.f4543cw = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5292a(AbstractC1338k abstractC1338k) {
        C1383a.checkState(this.f4541Op.size() < 2);
        C1383a.checkArgument(!this.f4541Op.contains(abstractC1338k));
        abstractC1338k.clear();
        this.f4541Op.addFirst(abstractC1338k);
    }

    /* renamed from: com.applovin.exoplayer2.i.c$a */
    private static final class a implements InterfaceC1312f {

        /* renamed from: Or */
        private final AbstractC0992s<C1289a> f4544Or;

        /* renamed from: rJ */
        private final long f4545rJ;

        @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
        /* renamed from: lX */
        public int mo5269lX() {
            return 1;
        }

        public a(long j2, AbstractC0992s<C1289a> abstractC0992s) {
            this.f4545rJ = j2;
            this.f4544Or = abstractC0992s;
        }

        @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
        /* renamed from: be */
        public int mo5266be(long j2) {
            return this.f4545rJ > j2 ? 0 : -1;
        }

        @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
        /* renamed from: ej */
        public long mo5268ej(int i2) {
            C1383a.checkArgument(i2 == 0);
            return this.f4545rJ;
        }

        @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
        /* renamed from: bf */
        public List<C1289a> mo5267bf(long j2) {
            return j2 >= this.f4545rJ ? this.f4544Or : AbstractC0992s.m3514ga();
        }
    }
}
