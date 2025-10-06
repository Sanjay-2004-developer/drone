package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.ai;

/* loaded from: classes.dex */
public final class a {
    private static final int[] jq = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] jr = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static byte[] b(int i2, int i3, int i4) {
        return new byte[]{(byte) (((i2 << 3) & 248) | ((i3 >> 1) & 7)), (byte) (((i3 << 7) & 128) | ((i4 << 3) & 120))};
    }

    /* renamed from: com.applovin.exoplayer2.b.a$a, reason: collision with other inner class name */
    public static final class C0020a {
        public final int dL;
        public final String dw;
        public final int js;

        private C0020a(int i2, int i3, String str) {
            this.js = i2;
            this.dL = i3;
            this.dw = str;
        }
    }

    public static C0020a b(byte[] bArr) throws ai {
        return a(new com.applovin.exoplayer2.l.x(bArr), false);
    }

    public static C0020a a(com.applovin.exoplayer2.l.x xVar, boolean z) throws ai {
        int a2 = a(xVar);
        int b2 = b(xVar);
        int bQ = xVar.bQ(4);
        String str = "mp4a.40." + a2;
        if (a2 == 5 || a2 == 29) {
            b2 = b(xVar);
            a2 = a(xVar);
            if (a2 == 22) {
                bQ = xVar.bQ(4);
            }
        }
        if (z) {
            if (a2 != 1 && a2 != 2 && a2 != 3 && a2 != 4 && a2 != 6 && a2 != 7 && a2 != 17) {
                switch (a2) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ai.p("Unsupported audio object type: " + a2);
                }
            }
            a(xVar, a2, bQ);
            switch (a2) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int bQ2 = xVar.bQ(2);
                    if (bQ2 == 2 || bQ2 == 3) {
                        throw ai.p("Unsupported epConfig: " + bQ2);
                    }
            }
        }
        int i2 = jr[bQ];
        if (i2 == -1) {
            throw ai.c(null, null);
        }
        return new C0020a(b2, i2, str);
    }

    private static int a(com.applovin.exoplayer2.l.x xVar) {
        int bQ = xVar.bQ(5);
        return bQ == 31 ? xVar.bQ(6) + 32 : bQ;
    }

    private static int b(com.applovin.exoplayer2.l.x xVar) throws ai {
        int bQ = xVar.bQ(4);
        if (bQ == 15) {
            return xVar.bQ(24);
        }
        if (bQ < 13) {
            return jq[bQ];
        }
        throw ai.c(null, null);
    }

    private static void a(com.applovin.exoplayer2.l.x xVar, int i2, int i3) {
        if (xVar.ik()) {
            com.applovin.exoplayer2.l.q.h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (xVar.ik()) {
            xVar.bR(14);
        }
        boolean ik = xVar.ik();
        if (i3 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i2 == 6 || i2 == 20) {
            xVar.bR(3);
        }
        if (ik) {
            if (i2 == 22) {
                xVar.bR(16);
            }
            if (i2 == 17 || i2 == 19 || i2 == 20 || i2 == 23) {
                xVar.bR(3);
            }
            xVar.bR(1);
        }
    }
}
