package com.applovin.exoplayer2.p061j;

import com.applovin.exoplayer2.C0902at;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.j.k */
/* loaded from: classes.dex */
public final class C1352k {

    /* renamed from: VD */
    public final C0902at[] f4927VD;

    /* renamed from: VE */
    public final InterfaceC1345d[] f4928VE;

    /* renamed from: VF */
    public final Object f4929VF;

    /* renamed from: fR */
    public final int f4930fR;

    public C1352k(C0902at[] c0902atArr, InterfaceC1345d[] interfaceC1345dArr, Object obj) {
        this.f4927VD = c0902atArr;
        this.f4928VE = (InterfaceC1345d[]) interfaceC1345dArr.clone();
        this.f4929VF = obj;
        this.f4930fR = c0902atArr.length;
    }

    /* renamed from: eW */
    public boolean m5660eW(int i2) {
        return this.f4927VD[i2] != null;
    }

    /* renamed from: b */
    public boolean m5659b(C1352k c1352k) {
        if (c1352k == null || c1352k.f4928VE.length != this.f4928VE.length) {
            return false;
        }
        for (int i2 = 0; i2 < this.f4928VE.length; i2++) {
            if (!m5658a(c1352k, i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public boolean m5658a(C1352k c1352k, int i2) {
        return c1352k != null && C1392ai.m5926r(this.f4927VD[i2], c1352k.f4927VD[i2]) && C1392ai.m5926r(this.f4928VE[i2], c1352k.f4928VE[i2]);
    }
}
