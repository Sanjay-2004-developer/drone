package com.applovin.exoplayer2.p048h.p049a;

import android.net.Uri;
import android.os.Bundle;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.p048h.p049a.C1255a;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.h.a.a */
/* loaded from: classes.dex */
public final class C1255a implements InterfaceC1211g {

    /* renamed from: NI */
    public static final C1255a f4086NI = new C1255a(null, new a[0], 0, C7963C.TIME_UNSET, 0);

    /* renamed from: NJ */
    private static final a f4087NJ = new a(0).m4913ee(0);

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1255a> f4088br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.h.a.a$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C1255a m4904x;
            m4904x = C1255a.m4904x(bundle);
            return m4904x;
        }
    };

    /* renamed from: NK */
    public final int f4089NK;

    /* renamed from: NM */
    public final long f4090NM;

    /* renamed from: NN */
    public final long f4091NN;

    /* renamed from: NO */
    public final int f4092NO;

    /* renamed from: NP */
    private final a[] f4093NP;

    /* renamed from: ee */
    public final Object f4094ee;

    /* renamed from: com.applovin.exoplayer2.h.a.a$a */
    public static final class a implements InterfaceC1211g {

        /* renamed from: br */
        public static final InterfaceC1211g.a<a> f4095br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.h.a.a$a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.InterfaceC1211g.a
            public final InterfaceC1211g fromBundle(Bundle bundle) {
                C1255a.a m4911y;
                m4911y = C1255a.a.m4911y(bundle);
                return m4911y;
            }
        };

        /* renamed from: NQ */
        public final int f4096NQ;

        /* renamed from: NR */
        public final Uri[] f4097NR;

        /* renamed from: NS */
        public final int[] f4098NS;

        /* renamed from: NT */
        public final long f4099NT;

        /* renamed from: NU */
        public final boolean f4100NU;

        /* renamed from: rJ */
        public final long f4101rJ;

        /* renamed from: tT */
        public final long[] f4102tT;

        public a(long j2) {
            this(j2, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        private a(long j2, int i2, int[] iArr, Uri[] uriArr, long[] jArr, long j3, boolean z) {
            C1383a.checkArgument(iArr.length == uriArr.length);
            this.f4101rJ = j2;
            this.f4096NQ = i2;
            this.f4098NS = iArr;
            this.f4097NR = uriArr;
            this.f4102tT = jArr;
            this.f4099NT = j3;
            this.f4100NU = z;
        }

        /* renamed from: lM */
        public int m4914lM() {
            return m4912ed(-1);
        }

        /* renamed from: ed */
        public int m4912ed(int i2) {
            int i3;
            int i4 = i2 + 1;
            while (true) {
                int[] iArr = this.f4098NS;
                if (i4 >= iArr.length || this.f4100NU || (i3 = iArr[i4]) == 0 || i3 == 1) {
                    break;
                }
                i4++;
            }
            return i4;
        }

        /* renamed from: lN */
        public boolean m4915lN() {
            return this.f4096NQ == -1 || m4914lM() < this.f4096NQ;
        }

        /* renamed from: lO */
        public boolean m4916lO() {
            if (this.f4096NQ == -1) {
                return true;
            }
            for (int i2 = 0; i2 < this.f4096NQ; i2++) {
                int i3 = this.f4098NS[i2];
                if (i3 == 0 || i3 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4101rJ == aVar.f4101rJ && this.f4096NQ == aVar.f4096NQ && Arrays.equals(this.f4097NR, aVar.f4097NR) && Arrays.equals(this.f4098NS, aVar.f4098NS) && Arrays.equals(this.f4102tT, aVar.f4102tT) && this.f4099NT == aVar.f4099NT && this.f4100NU == aVar.f4100NU;
        }

        public int hashCode() {
            int i2 = this.f4096NQ * 31;
            long j2 = this.f4101rJ;
            int hashCode = (((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.f4097NR)) * 31) + Arrays.hashCode(this.f4098NS)) * 31) + Arrays.hashCode(this.f4102tT)) * 31;
            long j3 = this.f4099NT;
            return ((hashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f4100NU ? 1 : 0);
        }

        /* renamed from: ee */
        public a m4913ee(int i2) {
            int[] m4909b = m4909b(this.f4098NS, i2);
            long[] m4908a = m4908a(this.f4102tT, i2);
            return new a(this.f4101rJ, i2, m4909b, (Uri[]) Arrays.copyOf(this.f4097NR, i2), m4908a, this.f4099NT, this.f4100NU);
        }

        /* renamed from: b */
        private static int[] m4909b(int[] iArr, int i2) {
            int length = iArr.length;
            int max = Math.max(i2, length);
            int[] copyOf = Arrays.copyOf(iArr, max);
            Arrays.fill(copyOf, length, max, 0);
            return copyOf;
        }

        /* renamed from: a */
        private static long[] m4908a(long[] jArr, int i2) {
            int length = jArr.length;
            int max = Math.max(i2, length);
            long[] copyOf = Arrays.copyOf(jArr, max);
            Arrays.fill(copyOf, length, max, C7963C.TIME_UNSET);
            return copyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: y */
        public static a m4911y(Bundle bundle) {
            long j2 = bundle.getLong(m4910t(0));
            int i2 = bundle.getInt(m4910t(1), -1);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(m4910t(2));
            int[] intArray = bundle.getIntArray(m4910t(3));
            long[] longArray = bundle.getLongArray(m4910t(4));
            long j3 = bundle.getLong(m4910t(5));
            boolean z = bundle.getBoolean(m4910t(6));
            if (intArray == null) {
                intArray = new int[0];
            }
            return new a(j2, i2, intArray, parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, j3, z);
        }

        /* renamed from: t */
        private static String m4910t(int i2) {
            return Integer.toString(i2, 36);
        }
    }

    private C1255a(Object obj, a[] aVarArr, long j2, long j3, int i2) {
        this.f4094ee = obj;
        this.f4090NM = j2;
        this.f4091NN = j3;
        this.f4089NK = aVarArr.length + i2;
        this.f4093NP = aVarArr;
        this.f4092NO = i2;
    }

    /* renamed from: ec */
    public a m4905ec(int i2) {
        int i3 = this.f4092NO;
        if (i2 < i3) {
            return f4087NJ;
        }
        return this.f4093NP[i2 - i3];
    }

    /* renamed from: x */
    public int m4906x(long j2, long j3) {
        int i2 = this.f4089NK - 1;
        while (i2 >= 0 && m4902b(j2, j3, i2)) {
            i2--;
        }
        if (i2 < 0 || !m4905ec(i2).m4916lO()) {
            return -1;
        }
        return i2;
    }

    /* renamed from: y */
    public int m4907y(long j2, long j3) {
        if (j2 == Long.MIN_VALUE) {
            return -1;
        }
        if (j3 != C7963C.TIME_UNSET && j2 >= j3) {
            return -1;
        }
        int i2 = this.f4092NO;
        while (i2 < this.f4089NK && ((m4905ec(i2).f4101rJ != Long.MIN_VALUE && m4905ec(i2).f4101rJ <= j2) || !m4905ec(i2).m4915lN())) {
            i2++;
        }
        if (i2 < this.f4089NK) {
            return i2;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1255a c1255a = (C1255a) obj;
        return C1392ai.m5926r(this.f4094ee, c1255a.f4094ee) && this.f4089NK == c1255a.f4089NK && this.f4090NM == c1255a.f4090NM && this.f4091NN == c1255a.f4091NN && this.f4092NO == c1255a.f4092NO && Arrays.equals(this.f4093NP, c1255a.f4093NP);
    }

    public int hashCode() {
        int i2 = this.f4089NK * 31;
        Object obj = this.f4094ee;
        return ((((((((i2 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f4090NM)) * 31) + ((int) this.f4091NN)) * 31) + this.f4092NO) * 31) + Arrays.hashCode(this.f4093NP);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=");
        sb.append(this.f4094ee);
        sb.append(", adResumePositionUs=");
        sb.append(this.f4090NM);
        sb.append(", adGroups=[");
        for (int i2 = 0; i2 < this.f4093NP.length; i2++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f4093NP[i2].f4101rJ);
            sb.append(", ads=[");
            for (int i3 = 0; i3 < this.f4093NP[i2].f4098NS.length; i3++) {
                sb.append("ad(state=");
                int i4 = this.f4093NP[i2].f4098NS[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append('S');
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 == 4) {
                    sb.append('!');
                } else {
                    sb.append('?');
                }
                sb.append(", durationUs=");
                sb.append(this.f4093NP[i2].f4102tT[i3]);
                sb.append(')');
                if (i3 < this.f4093NP[i2].f4098NS.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < this.f4093NP.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }

    /* renamed from: b */
    private boolean m4902b(long j2, long j3, int i2) {
        if (j2 == Long.MIN_VALUE) {
            return false;
        }
        long j4 = m4905ec(i2).f4101rJ;
        return j4 == Long.MIN_VALUE ? j3 == C7963C.TIME_UNSET || j2 < j3 : j2 < j4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public static C1255a m4904x(Bundle bundle) {
        a[] aVarArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(m4903t(1));
        if (parcelableArrayList == null) {
            aVarArr = new a[0];
        } else {
            a[] aVarArr2 = new a[parcelableArrayList.size()];
            for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                aVarArr2[i2] = a.f4095br.fromBundle((Bundle) parcelableArrayList.get(i2));
            }
            aVarArr = aVarArr2;
        }
        return new C1255a(null, aVarArr, bundle.getLong(m4903t(2), 0L), bundle.getLong(m4903t(3), C7963C.TIME_UNSET), bundle.getInt(m4903t(4)));
    }

    /* renamed from: t */
    private static String m4903t(int i2) {
        return Integer.toString(i2, 36);
    }
}
