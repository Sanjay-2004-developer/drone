package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p043c.C1220a;
import com.applovin.exoplayer2.p040g.p043c.C1221b;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1416x;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.e.p */
/* loaded from: classes.dex */
public final class C1186p {

    /* renamed from: dM */
    public final int f3709dM;

    /* renamed from: dx */
    private final C1212a f3710dx;

    /* renamed from: mI */
    public final int f3711mI;

    /* renamed from: uB */
    public final int f3712uB;

    /* renamed from: uC */
    public final int f3713uC;

    /* renamed from: uD */
    public final int f3714uD;

    /* renamed from: uE */
    public final int f3715uE;

    /* renamed from: uF */
    public final int f3716uF;

    /* renamed from: uG */
    public final int f3717uG;

    /* renamed from: uH */
    public final int f3718uH;

    /* renamed from: uI */
    public final long f3719uI;

    /* renamed from: uJ */
    public final a f3720uJ;

    /* renamed from: bN */
    private static int m4496bN(int i2) {
        switch (i2) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* renamed from: bO */
    private static int m4497bO(int i2) {
        if (i2 == 8) {
            return 1;
        }
        if (i2 == 12) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 != 20) {
            return i2 != 24 ? -1 : 6;
        }
        return 5;
    }

    /* renamed from: com.applovin.exoplayer2.e.p$a */
    public static class a {

        /* renamed from: uK */
        public final long[] f3721uK;

        /* renamed from: uL */
        public final long[] f3722uL;

        public a(long[] jArr, long[] jArr2) {
            this.f3721uK = jArr;
            this.f3722uL = jArr2;
        }
    }

    public C1186p(byte[] bArr, int i2) {
        C1416x c1416x = new C1416x(bArr);
        c1416x.m6056fx(i2 * 8);
        this.f3712uB = c1416x.m6054bQ(16);
        this.f3713uC = c1416x.m6054bQ(16);
        this.f3714uD = c1416x.m6054bQ(24);
        this.f3715uE = c1416x.m6054bQ(24);
        int m6054bQ = c1416x.m6054bQ(20);
        this.f3709dM = m6054bQ;
        this.f3716uF = m4496bN(m6054bQ);
        this.f3711mI = c1416x.m6054bQ(3) + 1;
        int m6054bQ2 = c1416x.m6054bQ(5) + 1;
        this.f3717uG = m6054bQ2;
        this.f3718uH = m4497bO(m6054bQ2);
        this.f3719uI = c1416x.m6057fy(36);
        this.f3720uJ = null;
        this.f3710dx = null;
    }

    private C1186p(int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, a aVar, C1212a c1212a) {
        this.f3712uB = i2;
        this.f3713uC = i3;
        this.f3714uD = i4;
        this.f3715uE = i5;
        this.f3709dM = i6;
        this.f3716uF = m4496bN(i6);
        this.f3711mI = i7;
        this.f3717uG = i8;
        this.f3718uH = m4497bO(i8);
        this.f3719uI = j2;
        this.f3720uJ = aVar;
        this.f3710dx = c1212a;
    }

    /* renamed from: dd */
    public long m4502dd() {
        long j2 = this.f3719uI;
        return j2 == 0 ? C7963C.TIME_UNSET : (j2 * 1000000) / this.f3709dM;
    }

    /* renamed from: an */
    public long m4500an(long j2) {
        return C1392ai.m5879b((j2 * this.f3709dM) / 1000000, 0L, this.f3719uI - 1);
    }

    /* renamed from: ii */
    public long m4505ii() {
        long j2;
        long j3;
        int i2 = this.f3715uE;
        if (i2 > 0) {
            j2 = (i2 + this.f3714uD) / 2;
            j3 = 1;
        } else {
            int i3 = this.f3712uB;
            j2 = ((((i3 != this.f3713uC || i3 <= 0) ? 4096L : i3) * this.f3711mI) * this.f3717uG) / 8;
            j3 = 64;
        }
        return j2 + j3;
    }

    /* renamed from: a */
    public C1468v m4499a(byte[] bArr, C1212a c1212a) {
        bArr[4] = Byte.MIN_VALUE;
        int i2 = this.f3715uE;
        if (i2 <= 0) {
            i2 = -1;
        }
        return new C1468v.a().m6711m(MimeTypes.AUDIO_FLAC).m6686I(i2).m6691N(this.f3711mI).m6692O(this.f3709dM).m6703c(Collections.singletonList(bArr)).m6701b(m4501d(c1212a)).m6702bT();
    }

    /* renamed from: d */
    public C1212a m4501d(C1212a c1212a) {
        C1212a c1212a2 = this.f3710dx;
        return c1212a2 == null ? c1212a : c1212a2.m4754g(c1212a);
    }

    /* renamed from: a */
    public C1186p m4498a(a aVar) {
        return new C1186p(this.f3712uB, this.f3713uC, this.f3714uD, this.f3715uE, this.f3709dM, this.f3711mI, this.f3717uG, this.f3719uI, aVar, this.f3710dx);
    }

    /* renamed from: g */
    public C1186p m4503g(List<String> list) {
        return new C1186p(this.f3712uB, this.f3713uC, this.f3714uD, this.f3715uE, this.f3709dM, this.f3711mI, this.f3717uG, this.f3719uI, this.f3720uJ, m4501d(m4495a(list, (List<C1220a>) Collections.emptyList())));
    }

    /* renamed from: h */
    public C1186p m4504h(List<C1220a> list) {
        return new C1186p(this.f3712uB, this.f3713uC, this.f3714uD, this.f3715uE, this.f3709dM, this.f3711mI, this.f3717uG, this.f3719uI, this.f3720uJ, m4501d(m4495a((List<String>) Collections.emptyList(), list)));
    }

    /* renamed from: a */
    private static C1212a m4495a(List<String> list, List<C1220a> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = list.get(i2);
            String[] m5915m = C1392ai.m5915m(str, C7198a.i.f17663b);
            if (m5915m.length != 2) {
                C1409q.m6001h("FlacStreamMetadata", "Failed to parse Vorbis comment: " + str);
            } else {
                arrayList.add(new C1221b(m5915m[0], m5915m[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1212a(arrayList);
    }
}
