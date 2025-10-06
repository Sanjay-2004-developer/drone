package com.applovin.exoplayer2.p028e.p034f;

import android.util.Pair;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.p028e.C1193w;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p040g.p045e.C1236j;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.f.c */
/* loaded from: classes.dex */
final class C1113c implements InterfaceC1115e {

    /* renamed from: fH */
    private final long f3021fH;

    /* renamed from: yR */
    private final long[] f3022yR;

    /* renamed from: yS */
    private final long[] f3023yS;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return true;
    }

    @Override // com.applovin.exoplayer2.p028e.p034f.InterfaceC1115e
    /* renamed from: iF */
    public long mo4031iF() {
        return -1L;
    }

    /* renamed from: a */
    public static C1113c m4036a(long j2, C1236j c1236j, long j3) {
        int length = c1236j.f4004JY.length;
        int i2 = length + 1;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        jArr[0] = j2;
        long j4 = 0;
        jArr2[0] = 0;
        for (int i3 = 1; i3 <= length; i3++) {
            int i4 = i3 - 1;
            j2 += c1236j.f4002JW + c1236j.f4004JY[i4];
            j4 += c1236j.f4003JX + c1236j.f4005JZ[i4];
            jArr[i3] = j2;
            jArr2[i3] = j4;
        }
        return new C1113c(jArr, jArr2, j3);
    }

    private C1113c(long[] jArr, long[] jArr2, long j2) {
        this.f3022yR = jArr;
        this.f3023yS = jArr2;
        this.f3021fH = j2 == C7963C.TIME_UNSET ? C1253h.m4880g(jArr2[jArr2.length - 1]) : j2;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        Pair<Long, Long> m4035a = m4035a(C1253h.m4879f(C1392ai.m5879b(j2, 0L, this.f3021fH)), this.f3023yS, this.f3022yR);
        return new InterfaceC1192v.a(new C1193w(C1253h.m4880g(((Long) m4035a.first).longValue()), ((Long) m4035a.second).longValue()));
    }

    @Override // com.applovin.exoplayer2.p028e.p034f.InterfaceC1115e
    /* renamed from: aq */
    public long mo4030aq(long j2) {
        return C1253h.m4880g(((Long) m4035a(j2, this.f3022yR, this.f3023yS).second).longValue());
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f3021fH;
    }

    /* renamed from: a */
    private static Pair<Long, Long> m4035a(long j2, long[] jArr, long[] jArr2) {
        int m5853a = C1392ai.m5853a(jArr, j2, true, true);
        long j3 = jArr[m5853a];
        long j4 = jArr2[m5853a];
        int i2 = m5853a + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j3), Long.valueOf(j4));
        }
        return Pair.create(Long.valueOf(j2), Long.valueOf(((long) ((jArr[i2] == j3 ? 0.0d : (j2 - j3) / (r6 - j3)) * (jArr2[i2] - j4))) + j4));
    }
}
