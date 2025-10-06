package com.applovin.exoplayer2;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
final class ap extends a {
    private final int ha;
    private final int hb;
    private final int[] hc;
    private final int[] hd;
    private final ba[] he;
    private final Object[] hf;
    private final HashMap<Object, Integer> hg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(Collection<? extends ag> collection, com.applovin.exoplayer2.h.z zVar) {
        super(false, zVar);
        int i2 = 0;
        int size = collection.size();
        this.hc = new int[size];
        this.hd = new int[size];
        this.he = new ba[size];
        this.hf = new Object[size];
        this.hg = new HashMap<>();
        int i3 = 0;
        int i4 = 0;
        for (ag agVar : collection) {
            this.he[i4] = agVar.bf();
            this.hd[i4] = i2;
            this.hc[i4] = i3;
            i2 += this.he[i4].cP();
            i3 += this.he[i4].cQ();
            this.hf[i4] = agVar.be();
            this.hg.put(this.hf[i4], Integer.valueOf(i4));
            i4++;
        }
        this.ha = i2;
        this.hb = i3;
    }

    List<ba> cO() {
        return Arrays.asList(this.he);
    }

    @Override // com.applovin.exoplayer2.a
    protected int c(int i2) {
        return com.applovin.exoplayer2.l.ai.a(this.hc, i2 + 1, false, false);
    }

    @Override // com.applovin.exoplayer2.a
    protected int d(int i2) {
        return com.applovin.exoplayer2.l.ai.a(this.hd, i2 + 1, false, false);
    }

    @Override // com.applovin.exoplayer2.a
    protected int d(Object obj) {
        Integer num = this.hg.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.applovin.exoplayer2.a
    protected ba e(int i2) {
        return this.he[i2];
    }

    @Override // com.applovin.exoplayer2.a
    protected int f(int i2) {
        return this.hc[i2];
    }

    @Override // com.applovin.exoplayer2.a
    protected int g(int i2) {
        return this.hd[i2];
    }

    @Override // com.applovin.exoplayer2.a
    protected Object h(int i2) {
        return this.hf[i2];
    }

    @Override // com.applovin.exoplayer2.ba
    public int cP() {
        return this.ha;
    }

    @Override // com.applovin.exoplayer2.ba
    public int cQ() {
        return this.hb;
    }
}
