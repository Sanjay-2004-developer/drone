package com.applovin.exoplayer2.p061j;

import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.common.p025a.AbstractC0953ad;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.common.p025a.InterfaceC0952ac;
import com.applovin.exoplayer2.p048h.C1258ac;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.p050b.AbstractC1263b;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p062k.InterfaceC1359d;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.InterfaceC1396d;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.j.a */
/* loaded from: classes.dex */
public class C1342a extends AbstractC1343b {

    /* renamed from: TO */
    private final long f4761TO;

    /* renamed from: TP */
    private final long f4762TP;

    /* renamed from: TQ */
    private final long f4763TQ;

    /* renamed from: TR */
    private final float f4764TR;

    /* renamed from: TS */
    private final float f4765TS;

    /* renamed from: TT */
    private final AbstractC0992s<a> f4766TT;

    /* renamed from: TU */
    private float f4767TU;

    /* renamed from: TV */
    private int f4768TV;

    /* renamed from: TW */
    private long f4769TW;

    /* renamed from: TX */
    private AbstractC1263b f4770TX;

    /* renamed from: bO */
    private final InterfaceC1359d f4771bO;

    /* renamed from: bR */
    private final InterfaceC1396d f4772bR;

    /* renamed from: tA */
    private int f4773tA;

    /* renamed from: com.applovin.exoplayer2.j.a$b */
    public static class b implements InterfaceC1345d.b {

        /* renamed from: TR */
        private final float f4776TR;

        /* renamed from: TS */
        private final float f4777TS;

        /* renamed from: Ua */
        private final int f4778Ua;

        /* renamed from: Ub */
        private final int f4779Ub;

        /* renamed from: Uc */
        private final int f4780Uc;

        /* renamed from: bR */
        private final InterfaceC1396d f4781bR;

        public b() {
            this(10000, 25000, 25000, 0.7f, 0.75f, InterfaceC1396d.abJ);
        }

        public b(int i2, int i3, int i4, float f2, float f3, InterfaceC1396d interfaceC1396d) {
            this.f4778Ua = i2;
            this.f4779Ub = i3;
            this.f4780Uc = i4;
            this.f4776TR = f2;
            this.f4777TS = f3;
            this.f4781bR = interfaceC1396d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.p061j.InterfaceC1345d.b
        /* renamed from: a */
        public final InterfaceC1345d[] mo5531a(InterfaceC1345d.a[] aVarArr, InterfaceC1359d interfaceC1359d, InterfaceC1277p.a aVar, AbstractC0935ba abstractC0935ba) {
            InterfaceC1345d m5530a;
            AbstractC0992s m5522a = C1342a.m5522a(aVarArr);
            InterfaceC1345d[] interfaceC1345dArr = new InterfaceC1345d[aVarArr.length];
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                InterfaceC1345d.a aVar2 = aVarArr[i2];
                if (aVar2 != null && aVar2.f4861Ue.length != 0) {
                    if (aVar2.f4861Ue.length == 1) {
                        m5530a = new C1346e(aVar2.f4860Ud, aVar2.f4861Ue[0], aVar2.f4862bs);
                    } else {
                        m5530a = m5530a(aVar2.f4860Ud, aVar2.f4861Ue, aVar2.f4862bs, interfaceC1359d, (AbstractC0992s) m5522a.get(i2));
                    }
                    interfaceC1345dArr[i2] = m5530a;
                }
            }
            return interfaceC1345dArr;
        }

        /* renamed from: a */
        protected C1342a m5530a(C1258ac c1258ac, int[] iArr, int i2, InterfaceC1359d interfaceC1359d, AbstractC0992s<a> abstractC0992s) {
            return new C1342a(c1258ac, iArr, i2, interfaceC1359d, this.f4778Ua, this.f4779Ub, this.f4780Uc, this.f4776TR, this.f4777TS, abstractC0992s, this.f4781bR);
        }
    }

    protected C1342a(C1258ac c1258ac, int[] iArr, int i2, InterfaceC1359d interfaceC1359d, long j2, long j3, long j4, float f2, float f3, List<a> list, InterfaceC1396d interfaceC1396d) {
        super(c1258ac, iArr, i2);
        if (j4 < j2) {
            C1409q.m6001h("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j4 = j2;
        }
        this.f4771bO = interfaceC1359d;
        this.f4761TO = j2 * 1000;
        this.f4762TP = j3 * 1000;
        this.f4763TQ = j4 * 1000;
        this.f4764TR = f2;
        this.f4765TS = f3;
        this.f4766TT = AbstractC0992s.m3512d(list);
        this.f4772bR = interfaceC1396d;
        this.f4767TU = 1.0f;
        this.f4773tA = 0;
        this.f4769TW = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p061j.AbstractC1343b, com.applovin.exoplayer2.p061j.InterfaceC1345d
    public void enable() {
        this.f4769TW = C7963C.TIME_UNSET;
        this.f4770TX = null;
    }

    @Override // com.applovin.exoplayer2.p061j.AbstractC1343b, com.applovin.exoplayer2.p061j.InterfaceC1345d
    /* renamed from: X */
    public void mo5527X() {
        this.f4770TX = null;
    }

    @Override // com.applovin.exoplayer2.p061j.AbstractC1343b, com.applovin.exoplayer2.p061j.InterfaceC1345d
    /* renamed from: v */
    public void mo5529v(float f2) {
        this.f4767TU = f2;
    }

    @Override // com.applovin.exoplayer2.p061j.InterfaceC1345d
    /* renamed from: ne */
    public int mo5528ne() {
        return this.f4768TV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static AbstractC0992s<AbstractC0992s<a>> m5522a(InterfaceC1345d.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1345d.a aVar : aVarArr) {
            if (aVar != null && aVar.f4861Ue.length > 1) {
                AbstractC0992s.a m3515gc = AbstractC0992s.m3515gc();
                m3515gc.mo3504t(new a(0L, 0L));
                arrayList.add(m3515gc);
            } else {
                arrayList.add(null);
            }
        }
        long[][] m5525b = m5525b(aVarArr);
        int[] iArr = new int[m5525b.length];
        long[] jArr = new long[m5525b.length];
        for (int i2 = 0; i2 < m5525b.length; i2++) {
            long[] jArr2 = m5525b[i2];
            jArr[i2] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        m5524a(arrayList, jArr);
        AbstractC0992s<Integer> m5523a = m5523a(m5525b);
        for (int i3 = 0; i3 < m5523a.size(); i3++) {
            int intValue = m5523a.get(i3).intValue();
            int i4 = iArr[intValue] + 1;
            iArr[intValue] = i4;
            jArr[intValue] = m5525b[intValue][i4];
            m5524a(arrayList, jArr);
        }
        for (int i5 = 0; i5 < aVarArr.length; i5++) {
            if (arrayList.get(i5) != null) {
                jArr[i5] = jArr[i5] * 2;
            }
        }
        m5524a(arrayList, jArr);
        AbstractC0992s.a m3515gc2 = AbstractC0992s.m3515gc();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            AbstractC0992s.a aVar2 = (AbstractC0992s.a) arrayList.get(i6);
            m3515gc2.mo3504t(aVar2 == null ? AbstractC0992s.m3514ga() : aVar2.m3522gd());
        }
        return m3515gc2.m3522gd();
    }

    /* renamed from: b */
    private static long[][] m5525b(InterfaceC1345d.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            InterfaceC1345d.a aVar = aVarArr[i2];
            if (aVar == null) {
                jArr[i2] = new long[0];
            } else {
                jArr[i2] = new long[aVar.f4861Ue.length];
                for (int i3 = 0; i3 < aVar.f4861Ue.length; i3++) {
                    jArr[i2][i3] = aVar.f4860Ud.m4928dZ(aVar.f4861Ue[i3]).f5535dv;
                }
                Arrays.sort(jArr[i2]);
            }
        }
        return jArr;
    }

    /* renamed from: a */
    private static AbstractC0992s<Integer> m5523a(long[][] jArr) {
        InterfaceC0952ac mo3336gL = AbstractC0953ad.m3333gI().m3338gM().mo3336gL();
        for (int i2 = 0; i2 < jArr.length; i2++) {
            long[] jArr2 = jArr[i2];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i3 = 0;
                while (true) {
                    long[] jArr3 = jArr[i2];
                    double d2 = 0.0d;
                    if (i3 >= jArr3.length) {
                        break;
                    }
                    long j2 = jArr3[i3];
                    if (j2 != -1) {
                        d2 = Math.log(j2);
                    }
                    dArr[i3] = d2;
                    i3++;
                }
                int i4 = length - 1;
                double d3 = dArr[i4] - dArr[0];
                int i5 = 0;
                while (i5 < i4) {
                    double d4 = dArr[i5];
                    i5++;
                    mo3336gL.mo3327c(Double.valueOf(d3 == 0.0d ? 1.0d : (((d4 + dArr[i5]) * 0.5d) - dArr[0]) / d3), Integer.valueOf(i2));
                }
            }
        }
        return AbstractC0992s.m3512d(mo3336gL.values());
    }

    /* renamed from: a */
    private static void m5524a(List<AbstractC0992s.a<a>> list, long[] jArr) {
        long j2 = 0;
        for (long j3 : jArr) {
            j2 += j3;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            AbstractC0992s.a<a> aVar = list.get(i2);
            if (aVar != null) {
                aVar.mo3504t(new a(j2, jArr[i2]));
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.j.a$a */
    public static final class a {

        /* renamed from: TY */
        public final long f4774TY;

        /* renamed from: TZ */
        public final long f4775TZ;

        public a(long j2, long j3) {
            this.f4774TY = j2;
            this.f4775TZ = j3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4774TY == aVar.f4774TY && this.f4775TZ == aVar.f4775TZ;
        }

        public int hashCode() {
            return (((int) this.f4774TY) * 31) + ((int) this.f4775TZ);
        }
    }
}
