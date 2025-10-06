package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.e.c */
/* loaded from: classes.dex */
public final class C1091c implements InterfaceC1192v {

    /* renamed from: fH */
    private final long f2797fH;

    /* renamed from: fR */
    public final int f2798fR;

    /* renamed from: tR */
    public final int[] f2799tR;

    /* renamed from: tS */
    public final long[] f2800tS;

    /* renamed from: tT */
    public final long[] f2801tT;

    /* renamed from: tU */
    public final long[] f2802tU;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return true;
    }

    public C1091c(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f2799tR = iArr;
        this.f2800tS = jArr;
        this.f2801tT = jArr2;
        this.f2802tU = jArr3;
        int length = iArr.length;
        this.f2798fR = length;
        if (length > 0) {
            this.f2797fH = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f2797fH = 0L;
        }
    }

    /* renamed from: ak */
    public int m3887ak(long j2) {
        return C1392ai.m5853a(this.f2802tU, j2, true, true);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f2797fH;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        int m3887ak = m3887ak(j2);
        C1193w c1193w = new C1193w(this.f2802tU[m3887ak], this.f2800tS[m3887ak]);
        if (c1193w.f3738rJ >= j2 || m3887ak == this.f2798fR - 1) {
            return new InterfaceC1192v.a(c1193w);
        }
        int i2 = m3887ak + 1;
        return new InterfaceC1192v.a(c1193w, new C1193w(this.f2802tU[i2], this.f2800tS[i2]));
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f2798fR + ", sizes=" + Arrays.toString(this.f2799tR) + ", offsets=" + Arrays.toString(this.f2800tS) + ", timeUs=" + Arrays.toString(this.f2802tU) + ", durationsUs=" + Arrays.toString(this.f2801tT) + ")";
    }
}
