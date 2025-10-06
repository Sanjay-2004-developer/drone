package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.e.z */
/* loaded from: classes.dex */
public final class C1196z {
    /* renamed from: bS */
    public static int m4521bS(int i2) {
        int i3 = 0;
        while (i2 > 0) {
            i3++;
            i2 >>>= 1;
        }
        return i3;
    }

    /* renamed from: com.applovin.exoplayer2.e.z$b */
    public static final class b {

        /* renamed from: fR */
        public final int f3753fR;

        /* renamed from: ve */
        public final String f3754ve;

        /* renamed from: vf */
        public final String[] f3755vf;

        public b(String str, String[] strArr, int i2) {
            this.f3754ve = str;
            this.f3755vf = strArr;
            this.f3753fR = i2;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.z$d */
    public static final class d {

        /* renamed from: dM */
        public final int f3760dM;

        /* renamed from: mH */
        public final int f3761mH;

        /* renamed from: mI */
        public final int f3762mI;

        /* renamed from: tf */
        public final byte[] f3763tf;

        /* renamed from: vk */
        public final int f3764vk;

        /* renamed from: vl */
        public final int f3765vl;

        /* renamed from: vm */
        public final int f3766vm;

        /* renamed from: vn */
        public final int f3767vn;

        /* renamed from: vo */
        public final int f3768vo;

        /* renamed from: vp */
        public final boolean f3769vp;

        public d(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, byte[] bArr) {
            this.f3761mH = i2;
            this.f3762mI = i3;
            this.f3760dM = i4;
            this.f3764vk = i5;
            this.f3765vl = i6;
            this.f3766vm = i7;
            this.f3767vn = i8;
            this.f3768vo = i9;
            this.f3769vp = z;
            this.f3763tf = bArr;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.z$c */
    public static final class c {

        /* renamed from: vg */
        public final boolean f3756vg;

        /* renamed from: vh */
        public final int f3757vh;

        /* renamed from: vi */
        public final int f3758vi;

        /* renamed from: vj */
        public final int f3759vj;

        public c(boolean z, int i2, int i3, int i4) {
            this.f3756vg = z;
            this.f3757vh = i2;
            this.f3758vi = i3;
            this.f3759vj = i4;
        }
    }

    /* renamed from: c */
    public static d m4522c(C1417y c1417y) throws C0891ai {
        m4518a(1, c1417y, false);
        int m6086pE = c1417y.m6086pE();
        int m6098po = c1417y.m6098po();
        int m6086pE2 = c1417y.m6086pE();
        int m6108py = c1417y.m6108py();
        if (m6108py <= 0) {
            m6108py = -1;
        }
        int m6108py2 = c1417y.m6108py();
        if (m6108py2 <= 0) {
            m6108py2 = -1;
        }
        int m6108py3 = c1417y.m6108py();
        if (m6108py3 <= 0) {
            m6108py3 = -1;
        }
        int m6098po2 = c1417y.m6098po();
        return new d(m6086pE, m6098po, m6086pE2, m6108py, m6108py2, m6108py3, (int) Math.pow(2.0d, m6098po2 & 15), (int) Math.pow(2.0d, (m6098po2 & PsExtractor.VIDEO_STREAM_MASK) >> 4), (c1417y.m6098po() & 1) > 0, Arrays.copyOf(c1417y.m6079hO(), c1417y.m6094pk()));
    }

    /* renamed from: d */
    public static b m4525d(C1417y c1417y) throws C0891ai {
        return m4516a(c1417y, true, true);
    }

    /* renamed from: a */
    public static b m4516a(C1417y c1417y, boolean z, boolean z2) throws C0891ai {
        if (z) {
            m4518a(3, c1417y, false);
        }
        String m6075fB = c1417y.m6075fB((int) c1417y.m6106pw());
        int length = 11 + m6075fB.length();
        long m6106pw = c1417y.m6106pw();
        String[] strArr = new String[(int) m6106pw];
        int i2 = length + 4;
        for (int i3 = 0; i3 < m6106pw; i3++) {
            String m6075fB2 = c1417y.m6075fB((int) c1417y.m6106pw());
            strArr[i3] = m6075fB2;
            i2 = i2 + 4 + m6075fB2.length();
        }
        if (z2 && (c1417y.m6098po() & 1) == 0) {
            throw C0891ai.m2645c("framing bit expected to be set", null);
        }
        return new b(m6075fB, strArr, i2 + 1);
    }

    /* renamed from: a */
    public static boolean m4518a(int i2, C1417y c1417y, boolean z) throws C0891ai {
        if (c1417y.m6093pj() < 7) {
            if (z) {
                return false;
            }
            throw C0891ai.m2645c("too short header: " + c1417y.m6093pj(), null);
        }
        if (c1417y.m6098po() != i2) {
            if (z) {
                return false;
            }
            throw C0891ai.m2645c("expected header type " + Integer.toHexString(i2), null);
        }
        if (c1417y.m6098po() == 118 && c1417y.m6098po() == 111 && c1417y.m6098po() == 114 && c1417y.m6098po() == 98 && c1417y.m6098po() == 105 && c1417y.m6098po() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw C0891ai.m2645c("expected characters 'vorbis'", null);
    }

    /* renamed from: d */
    public static c[] m4526d(C1417y c1417y, int i2) throws C0891ai {
        m4518a(5, c1417y, false);
        int m6098po = c1417y.m6098po() + 1;
        C1195y c1195y = new C1195y(c1417y.m6079hO());
        c1195y.m4513bR(c1417y.m6080il() * 8);
        for (int i3 = 0; i3 < m6098po; i3++) {
            m4524d(c1195y);
        }
        int m4512bQ = c1195y.m4512bQ(6) + 1;
        for (int i4 = 0; i4 < m4512bQ; i4++) {
            if (c1195y.m4512bQ(16) != 0) {
                throw C0891ai.m2645c("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m4523c(c1195y);
        m4520b(c1195y);
        m4517a(i2, c1195y);
        c[] m4519a = m4519a(c1195y);
        if (c1195y.m4514ik()) {
            return m4519a;
        }
        throw C0891ai.m2645c("framing bit after modes not set as expected", null);
    }

    /* renamed from: a */
    private static c[] m4519a(C1195y c1195y) {
        int m4512bQ = c1195y.m4512bQ(6) + 1;
        c[] cVarArr = new c[m4512bQ];
        for (int i2 = 0; i2 < m4512bQ; i2++) {
            cVarArr[i2] = new c(c1195y.m4514ik(), c1195y.m4512bQ(16), c1195y.m4512bQ(16), c1195y.m4512bQ(8));
        }
        return cVarArr;
    }

    /* renamed from: a */
    private static void m4517a(int i2, C1195y c1195y) throws C0891ai {
        int m4512bQ = c1195y.m4512bQ(6) + 1;
        for (int i3 = 0; i3 < m4512bQ; i3++) {
            int m4512bQ2 = c1195y.m4512bQ(16);
            if (m4512bQ2 != 0) {
                C1409q.m6002i("VorbisUtil", "mapping type other than 0 not supported: " + m4512bQ2);
            } else {
                int m4512bQ3 = c1195y.m4514ik() ? c1195y.m4512bQ(4) + 1 : 1;
                if (c1195y.m4514ik()) {
                    int m4512bQ4 = c1195y.m4512bQ(8) + 1;
                    for (int i4 = 0; i4 < m4512bQ4; i4++) {
                        int i5 = i2 - 1;
                        c1195y.m4513bR(m4521bS(i5));
                        c1195y.m4513bR(m4521bS(i5));
                    }
                }
                if (c1195y.m4512bQ(2) != 0) {
                    throw C0891ai.m2645c("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (m4512bQ3 > 1) {
                    for (int i6 = 0; i6 < i2; i6++) {
                        c1195y.m4513bR(4);
                    }
                }
                for (int i7 = 0; i7 < m4512bQ3; i7++) {
                    c1195y.m4513bR(8);
                    c1195y.m4513bR(8);
                    c1195y.m4513bR(8);
                }
            }
        }
    }

    /* renamed from: b */
    private static void m4520b(C1195y c1195y) throws C0891ai {
        int m4512bQ = c1195y.m4512bQ(6) + 1;
        for (int i2 = 0; i2 < m4512bQ; i2++) {
            if (c1195y.m4512bQ(16) > 2) {
                throw C0891ai.m2645c("residueType greater than 2 is not decodable", null);
            }
            c1195y.m4513bR(24);
            c1195y.m4513bR(24);
            c1195y.m4513bR(24);
            int m4512bQ2 = c1195y.m4512bQ(6) + 1;
            c1195y.m4513bR(8);
            int[] iArr = new int[m4512bQ2];
            for (int i3 = 0; i3 < m4512bQ2; i3++) {
                iArr[i3] = ((c1195y.m4514ik() ? c1195y.m4512bQ(5) : 0) * 8) + c1195y.m4512bQ(3);
            }
            for (int i4 = 0; i4 < m4512bQ2; i4++) {
                for (int i5 = 0; i5 < 8; i5++) {
                    if ((iArr[i4] & (1 << i5)) != 0) {
                        c1195y.m4513bR(8);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private static void m4523c(C1195y c1195y) throws C0891ai {
        int m4512bQ = c1195y.m4512bQ(6) + 1;
        for (int i2 = 0; i2 < m4512bQ; i2++) {
            int m4512bQ2 = c1195y.m4512bQ(16);
            if (m4512bQ2 == 0) {
                c1195y.m4513bR(8);
                c1195y.m4513bR(16);
                c1195y.m4513bR(16);
                c1195y.m4513bR(6);
                c1195y.m4513bR(8);
                int m4512bQ3 = c1195y.m4512bQ(4) + 1;
                for (int i3 = 0; i3 < m4512bQ3; i3++) {
                    c1195y.m4513bR(8);
                }
            } else {
                if (m4512bQ2 != 1) {
                    throw C0891ai.m2645c("floor type greater than 1 not decodable: " + m4512bQ2, null);
                }
                int m4512bQ4 = c1195y.m4512bQ(5);
                int[] iArr = new int[m4512bQ4];
                int i4 = -1;
                for (int i5 = 0; i5 < m4512bQ4; i5++) {
                    int m4512bQ5 = c1195y.m4512bQ(4);
                    iArr[i5] = m4512bQ5;
                    if (m4512bQ5 > i4) {
                        i4 = m4512bQ5;
                    }
                }
                int i6 = i4 + 1;
                int[] iArr2 = new int[i6];
                for (int i7 = 0; i7 < i6; i7++) {
                    iArr2[i7] = c1195y.m4512bQ(3) + 1;
                    int m4512bQ6 = c1195y.m4512bQ(2);
                    if (m4512bQ6 > 0) {
                        c1195y.m4513bR(8);
                    }
                    for (int i8 = 0; i8 < (1 << m4512bQ6); i8++) {
                        c1195y.m4513bR(8);
                    }
                }
                c1195y.m4513bR(2);
                int m4512bQ7 = c1195y.m4512bQ(4);
                int i9 = 0;
                int i10 = 0;
                for (int i11 = 0; i11 < m4512bQ4; i11++) {
                    i9 += iArr2[iArr[i11]];
                    while (i10 < i9) {
                        c1195y.m4513bR(m4512bQ7);
                        i10++;
                    }
                }
            }
        }
    }

    /* renamed from: d */
    private static a m4524d(C1195y c1195y) throws C0891ai {
        if (c1195y.m4512bQ(24) != 5653314) {
            throw C0891ai.m2645c("expected code book to start with [0x56, 0x43, 0x42] at " + c1195y.m4515il(), null);
        }
        int m4512bQ = c1195y.m4512bQ(16);
        int m4512bQ2 = c1195y.m4512bQ(24);
        long[] jArr = new long[m4512bQ2];
        boolean m4514ik = c1195y.m4514ik();
        long j2 = 0;
        if (!m4514ik) {
            boolean m4514ik2 = c1195y.m4514ik();
            for (int i2 = 0; i2 < m4512bQ2; i2++) {
                if (m4514ik2) {
                    if (c1195y.m4514ik()) {
                        jArr[i2] = c1195y.m4512bQ(5) + 1;
                    } else {
                        jArr[i2] = 0;
                    }
                } else {
                    jArr[i2] = c1195y.m4512bQ(5) + 1;
                }
            }
        } else {
            int m4512bQ3 = c1195y.m4512bQ(5) + 1;
            int i3 = 0;
            while (i3 < m4512bQ2) {
                int m4512bQ4 = c1195y.m4512bQ(m4521bS(m4512bQ2 - i3));
                for (int i4 = 0; i4 < m4512bQ4 && i3 < m4512bQ2; i4++) {
                    jArr[i3] = m4512bQ3;
                    i3++;
                }
                m4512bQ3++;
            }
        }
        int m4512bQ5 = c1195y.m4512bQ(4);
        if (m4512bQ5 > 2) {
            throw C0891ai.m2645c("lookup type greater than 2 not decodable: " + m4512bQ5, null);
        }
        if (m4512bQ5 == 1 || m4512bQ5 == 2) {
            c1195y.m4513bR(32);
            c1195y.m4513bR(32);
            int m4512bQ6 = c1195y.m4512bQ(4) + 1;
            c1195y.m4513bR(1);
            if (m4512bQ5 != 1) {
                j2 = m4512bQ2 * m4512bQ;
            } else if (m4512bQ != 0) {
                j2 = m4527q(m4512bQ2, m4512bQ);
            }
            c1195y.m4513bR((int) (j2 * m4512bQ6));
        }
        return new a(m4512bQ, m4512bQ2, jArr, m4512bQ5, m4514ik);
    }

    /* renamed from: q */
    private static long m4527q(long j2, long j3) {
        return (long) Math.floor(Math.pow(j2, 1.0d / j3));
    }

    /* renamed from: com.applovin.exoplayer2.e.z$a */
    private static final class a {

        /* renamed from: uZ */
        public final int f3748uZ;

        /* renamed from: va */
        public final int f3749va;

        /* renamed from: vb */
        public final long[] f3750vb;

        /* renamed from: vc */
        public final int f3751vc;

        /* renamed from: vd */
        public final boolean f3752vd;

        public a(int i2, int i3, long[] jArr, int i4, boolean z) {
            this.f3748uZ = i2;
            this.f3749va = i3;
            this.f3750vb = jArr;
            this.f3751vc = i4;
            this.f3752vd = z;
        }
    }
}
