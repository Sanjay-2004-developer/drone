package com.applovin.exoplayer2.e.f;

import android.util.Pair;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.g.e.j;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
final class c implements e {
    private final long fH;
    private final long[] yR;
    private final long[] yS;

    @Override // com.applovin.exoplayer2.e.v
    public boolean hU() {
        return true;
    }

    @Override // com.applovin.exoplayer2.e.f.e
    public long iF() {
        return -1L;
    }

    public static c a(long j2, j jVar, long j3) {
        int length = jVar.JY.length;
        int i2 = length + 1;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        jArr[0] = j2;
        long j4 = 0;
        jArr2[0] = 0;
        for (int i3 = 1; i3 <= length; i3++) {
            int i4 = i3 - 1;
            j2 += jVar.JW + jVar.JY[i4];
            j4 += jVar.JX + jVar.JZ[i4];
            jArr[i3] = j2;
            jArr2[i3] = j4;
        }
        return new c(jArr, jArr2, j3);
    }

    private c(long[] jArr, long[] jArr2, long j2) {
        this.yR = jArr;
        this.yS = jArr2;
        this.fH = j2 == C.TIME_UNSET ? h.g(jArr2[jArr2.length - 1]) : j2;
    }

    @Override // com.applovin.exoplayer2.e.v
    public v.a ai(long j2) {
        Pair<Long, Long> a2 = a(h.f(ai.b(j2, 0L, this.fH)), this.yS, this.yR);
        return new v.a(new w(h.g(((Long) a2.first).longValue()), ((Long) a2.second).longValue()));
    }

    @Override // com.applovin.exoplayer2.e.f.e
    public long aq(long j2) {
        return h.g(((Long) a(j2, this.yR, this.yS).second).longValue());
    }

    @Override // com.applovin.exoplayer2.e.v
    public long dd() {
        return this.fH;
    }

    private static Pair<Long, Long> a(long j2, long[] jArr, long[] jArr2) {
        int a2 = ai.a(jArr, j2, true, true);
        long j3 = jArr[a2];
        long j4 = jArr2[a2];
        int i2 = a2 + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j3), Long.valueOf(j4));
        }
        return Pair.create(Long.valueOf(j2), Long.valueOf(((long) ((jArr[i2] == j3 ? 0.0d : (j2 - j3) / (r6 - j3)) * (jArr2[i2] - j4))) + j4));
    }
}
