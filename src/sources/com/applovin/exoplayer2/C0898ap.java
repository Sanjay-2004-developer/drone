package com.applovin.exoplayer2;

import com.applovin.exoplayer2.p048h.InterfaceC1287z;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.ap */
/* loaded from: classes.dex */
final class C0898ap extends AbstractC0880a {

    /* renamed from: ha */
    private final int f1835ha;

    /* renamed from: hb */
    private final int f1836hb;

    /* renamed from: hc */
    private final int[] f1837hc;

    /* renamed from: hd */
    private final int[] f1838hd;

    /* renamed from: he */
    private final AbstractC0935ba[] f1839he;

    /* renamed from: hf */
    private final Object[] f1840hf;

    /* renamed from: hg */
    private final HashMap<Object, Integer> f1841hg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0898ap(Collection<? extends InterfaceC0889ag> collection, InterfaceC1287z interfaceC1287z) {
        super(false, interfaceC1287z);
        int i2 = 0;
        int size = collection.size();
        this.f1837hc = new int[size];
        this.f1838hd = new int[size];
        this.f1839he = new AbstractC0935ba[size];
        this.f1840hf = new Object[size];
        this.f1841hg = new HashMap<>();
        int i3 = 0;
        int i4 = 0;
        for (InterfaceC0889ag interfaceC0889ag : collection) {
            this.f1839he[i4] = interfaceC0889ag.mo2612bf();
            this.f1838hd[i4] = i2;
            this.f1837hc[i4] = i3;
            i2 += this.f1839he[i4].mo2748cP();
            i3 += this.f1839he[i4].mo2749cQ();
            this.f1840hf[i4] = interfaceC0889ag.mo2611be();
            this.f1841hg.put(this.f1840hf[i4], Integer.valueOf(i4));
            i4++;
        }
        this.f1835ha = i2;
        this.f1836hb = i3;
    }

    /* renamed from: cO */
    List<AbstractC0935ba> m2747cO() {
        return Arrays.asList(this.f1839he);
    }

    @Override // com.applovin.exoplayer2.AbstractC0880a
    /* renamed from: c */
    protected int mo2221c(int i2) {
        return C1392ai.m5852a(this.f1837hc, i2 + 1, false, false);
    }

    @Override // com.applovin.exoplayer2.AbstractC0880a
    /* renamed from: d */
    protected int mo2224d(int i2) {
        return C1392ai.m5852a(this.f1838hd, i2 + 1, false, false);
    }

    @Override // com.applovin.exoplayer2.AbstractC0880a
    /* renamed from: d */
    protected int mo2225d(Object obj) {
        Integer num = this.f1841hg.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.applovin.exoplayer2.AbstractC0880a
    /* renamed from: e */
    protected AbstractC0935ba mo2227e(int i2) {
        return this.f1839he[i2];
    }

    @Override // com.applovin.exoplayer2.AbstractC0880a
    /* renamed from: f */
    protected int mo2228f(int i2) {
        return this.f1837hc[i2];
    }

    @Override // com.applovin.exoplayer2.AbstractC0880a
    /* renamed from: g */
    protected int mo2229g(int i2) {
        return this.f1838hd[i2];
    }

    @Override // com.applovin.exoplayer2.AbstractC0880a
    /* renamed from: h */
    protected Object mo2230h(int i2) {
        return this.f1840hf[i2];
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: cP */
    public int mo2748cP() {
        return this.f1835ha;
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: cQ */
    public int mo2749cQ() {
        return this.f1836hb;
    }
}
