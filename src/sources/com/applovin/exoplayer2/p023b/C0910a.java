package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1416x;

/* renamed from: com.applovin.exoplayer2.b.a */
/* loaded from: classes.dex */
public final class C0910a {

    /* renamed from: jq */
    private static final int[] f1943jq = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: jr */
    private static final int[] f1944jr = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: b */
    public static byte[] m2892b(int i2, int i3, int i4) {
        return new byte[]{(byte) (((i2 << 3) & 248) | ((i3 >> 1) & 7)), (byte) (((i3 << 7) & 128) | ((i4 << 3) & 120))};
    }

    /* renamed from: com.applovin.exoplayer2.b.a$a */
    public static final class a {

        /* renamed from: dL */
        public final int f1948dL;

        /* renamed from: dw */
        public final String f1949dw;

        /* renamed from: js */
        public final int f1950js;

        private a(int i2, int i3, String str) {
            this.f1950js = i2;
            this.f1948dL = i3;
            this.f1949dw = str;
        }
    }

    /* renamed from: b */
    public static a m2891b(byte[] bArr) throws C0891ai {
        return m2888a(new C1416x(bArr), false);
    }

    /* renamed from: a */
    public static a m2888a(C1416x c1416x, boolean z) throws C0891ai {
        int m2887a = m2887a(c1416x);
        int m2890b = m2890b(c1416x);
        int m6054bQ = c1416x.m6054bQ(4);
        String str = "mp4a.40." + m2887a;
        if (m2887a == 5 || m2887a == 29) {
            m2890b = m2890b(c1416x);
            m2887a = m2887a(c1416x);
            if (m2887a == 22) {
                m6054bQ = c1416x.m6054bQ(4);
            }
        }
        if (z) {
            if (m2887a != 1 && m2887a != 2 && m2887a != 3 && m2887a != 4 && m2887a != 6 && m2887a != 7 && m2887a != 17) {
                switch (m2887a) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw C0891ai.m2646p("Unsupported audio object type: " + m2887a);
                }
            }
            m2889a(c1416x, m2887a, m6054bQ);
            switch (m2887a) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int m6054bQ2 = c1416x.m6054bQ(2);
                    if (m6054bQ2 == 2 || m6054bQ2 == 3) {
                        throw C0891ai.m2646p("Unsupported epConfig: " + m6054bQ2);
                    }
            }
        }
        int i2 = f1944jr[m6054bQ];
        if (i2 == -1) {
            throw C0891ai.m2645c(null, null);
        }
        return new a(m2890b, i2, str);
    }

    /* renamed from: a */
    private static int m2887a(C1416x c1416x) {
        int m6054bQ = c1416x.m6054bQ(5);
        return m6054bQ == 31 ? c1416x.m6054bQ(6) + 32 : m6054bQ;
    }

    /* renamed from: b */
    private static int m2890b(C1416x c1416x) throws C0891ai {
        int m6054bQ = c1416x.m6054bQ(4);
        if (m6054bQ == 15) {
            return c1416x.m6054bQ(24);
        }
        if (m6054bQ < 13) {
            return f1943jq[m6054bQ];
        }
        throw C0891ai.m2645c(null, null);
    }

    /* renamed from: a */
    private static void m2889a(C1416x c1416x, int i2, int i3) {
        if (c1416x.m6059ik()) {
            C1409q.m6001h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (c1416x.m6059ik()) {
            c1416x.m6055bR(14);
        }
        boolean m6059ik = c1416x.m6059ik();
        if (i3 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i2 == 6 || i2 == 20) {
            c1416x.m6055bR(3);
        }
        if (m6059ik) {
            if (i2 == 22) {
                c1416x.m6055bR(16);
            }
            if (i2 == 17 || i2 == 19 || i2 == 20 || i2 == 23) {
                c1416x.m6055bR(3);
            }
            c1416x.m6055bR(1);
        }
    }
}
