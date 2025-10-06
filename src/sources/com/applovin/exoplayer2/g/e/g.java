package com.applovin.exoplayer2.g.e;

import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public final class g extends com.applovin.exoplayer2.g.g {
    public static final a JP = new a() { // from class: com.applovin.exoplayer2.g.e.g$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.g.e.g.a
        public final boolean evaluate(int i2, int i3, int i4, int i5, int i6) {
            boolean c2;
            c2 = g.c(i2, i3, i4, i5, i6);
            return c2;
        }
    };
    private final a JQ;

    public interface a {
        boolean evaluate(int i2, int i3, int i4, int i5, int i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(int i2, int i3, int i4, int i5, int i6) {
        return false;
    }

    private static String ds(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? "ISO-8859-1" : C.UTF8_NAME : "UTF-16BE" : C.UTF16_NAME;
    }

    private static int dt(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    public g() {
        this(null);
    }

    public g(a aVar) {
        this.JQ = aVar;
    }

    @Override // com.applovin.exoplayer2.g.g
    protected com.applovin.exoplayer2.g.a a(com.applovin.exoplayer2.g.d dVar, ByteBuffer byteBuffer) {
        return f(byteBuffer.array(), byteBuffer.limit());
    }

    public com.applovin.exoplayer2.g.a f(byte[] bArr, int i2) {
        ArrayList arrayList = new ArrayList();
        y yVar = new y(bArr, i2);
        b X = X(yVar);
        if (X == null) {
            return null;
        }
        int il = yVar.il();
        int i3 = X.JR == 2 ? 6 : 10;
        int i4 = X.JT;
        if (X.JS) {
            i4 = z(yVar, X.JT);
        }
        yVar.fA(il + i4);
        boolean z = false;
        if (!a(yVar, X.JR, i3, false)) {
            if (X.JR != 4 || !a(yVar, 4, i3, true)) {
                q.h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + X.JR);
                return null;
            }
            z = true;
        }
        while (yVar.pj() >= i3) {
            h a2 = a(X.JR, yVar, z, i3, this.JQ);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new com.applovin.exoplayer2.g.a(arrayList);
    }

    private static b X(y yVar) {
        if (yVar.pj() < 10) {
            q.h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int pt = yVar.pt();
        boolean z = false;
        if (pt != 4801587) {
            q.h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(pt)));
            return null;
        }
        int po = yVar.po();
        yVar.fz(1);
        int po2 = yVar.po();
        int pC = yVar.pC();
        if (po == 2) {
            if ((po2 & 64) != 0) {
                q.h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (po == 3) {
            if ((po2 & 64) != 0) {
                int px = yVar.px();
                yVar.fz(px);
                pC -= px + 4;
            }
        } else {
            if (po != 4) {
                q.h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + po);
                return null;
            }
            if ((po2 & 64) != 0) {
                int pC2 = yVar.pC();
                yVar.fz(pC2 - 4);
                pC -= pC2;
            }
            if ((po2 & 16) != 0) {
                pC -= 10;
            }
        }
        if (po < 4 && (po2 & 128) != 0) {
            z = true;
        }
        return new b(po, z, pC);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        if ((r10 & 1) != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0086, code lost:
    
        if ((r10 & 128) != 0) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(com.applovin.exoplayer2.l.y r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.il()
        L8:
            int r3 = r18.pj()     // Catch: java.lang.Throwable -> Laf
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lab
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L22
            int r7 = r18.px()     // Catch: java.lang.Throwable -> Laf
            long r8 = r18.pv()     // Catch: java.lang.Throwable -> Laf
            int r10 = r18.pp()     // Catch: java.lang.Throwable -> Laf
            goto L2c
        L22:
            int r7 = r18.pt()     // Catch: java.lang.Throwable -> Laf
            int r8 = r18.pt()     // Catch: java.lang.Throwable -> Laf
            long r8 = (long) r8
            r10 = 0
        L2c:
            r11 = 0
            if (r7 != 0) goto L3a
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3a
            if (r10 != 0) goto L3a
            r1.fx(r2)
            return r4
        L3a:
            r7 = 4
            if (r0 != r7) goto L6b
            if (r21 != 0) goto L6b
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 == 0) goto L4b
            r1.fx(r2)
            return r6
        L4b:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6b:
            if (r0 != r7) goto L7b
            r3 = r10 & 64
            if (r3 == 0) goto L73
            r3 = 1
            goto L74
        L73:
            r3 = 0
        L74:
            r7 = r10 & 1
            if (r7 == 0) goto L79
            goto L8b
        L79:
            r4 = 0
            goto L8b
        L7b:
            if (r0 != r3) goto L89
            r3 = r10 & 32
            if (r3 == 0) goto L83
            r3 = 1
            goto L84
        L83:
            r3 = 0
        L84:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L79
            goto L8b
        L89:
            r3 = 0
            goto L79
        L8b:
            if (r4 == 0) goto L8f
            int r3 = r3 + 4
        L8f:
            long r3 = (long) r3
            int r7 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r7 >= 0) goto L98
            r1.fx(r2)
            return r6
        L98:
            int r3 = r18.pj()     // Catch: java.lang.Throwable -> Laf
            long r3 = (long) r3
            int r7 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r7 >= 0) goto La5
            r1.fx(r2)
            return r6
        La5:
            int r3 = (int) r8
            r1.fz(r3)     // Catch: java.lang.Throwable -> Laf
            goto L8
        Lab:
            r1.fx(r2)
            return r4
        Laf:
            r0 = move-exception
            r1.fx(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.g.e.g.a(com.applovin.exoplayer2.l.y, int, int, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0196, code lost:
    
        if (r14 == 67) goto L133;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.applovin.exoplayer2.g.e.h a(int r20, com.applovin.exoplayer2.l.y r21, boolean r22, int r23, com.applovin.exoplayer2.g.e.g.a r24) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.g.e.g.a(int, com.applovin.exoplayer2.l.y, boolean, int, com.applovin.exoplayer2.g.e.g$a):com.applovin.exoplayer2.g.e.h");
    }

    private static l t(y yVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int po = yVar.po();
        String ds = ds(po);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        yVar.r(bArr, 0, i3);
        int j2 = j(bArr, 0, po);
        String str = new String(bArr, 0, j2, ds);
        int dt = j2 + dt(po);
        return new l("TXXX", str, a(bArr, dt, j(bArr, dt, po), ds));
    }

    private static l b(y yVar, int i2, String str) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int po = yVar.po();
        String ds = ds(po);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        yVar.r(bArr, 0, i3);
        return new l(str, null, new String(bArr, 0, j(bArr, 0, po), ds));
    }

    private static m u(y yVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int po = yVar.po();
        String ds = ds(po);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        yVar.r(bArr, 0, i3);
        int j2 = j(bArr, 0, po);
        String str = new String(bArr, 0, j2, ds);
        int dt = j2 + dt(po);
        return new m("WXXX", str, a(bArr, dt, g(bArr, dt), "ISO-8859-1"));
    }

    private static m c(y yVar, int i2, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        yVar.r(bArr, 0, i2);
        return new m(str, null, new String(bArr, 0, g(bArr, 0), "ISO-8859-1"));
    }

    private static k v(y yVar, int i2) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        yVar.r(bArr, 0, i2);
        int g2 = g(bArr, 0);
        return new k(new String(bArr, 0, g2, "ISO-8859-1"), k(bArr, g2 + 1, i2));
    }

    private static f w(y yVar, int i2) throws UnsupportedEncodingException {
        int po = yVar.po();
        String ds = ds(po);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        yVar.r(bArr, 0, i3);
        int g2 = g(bArr, 0);
        String str = new String(bArr, 0, g2, "ISO-8859-1");
        int i4 = g2 + 1;
        int j2 = j(bArr, i4, po);
        String a2 = a(bArr, i4, j2, ds);
        int dt = j2 + dt(po);
        int j3 = j(bArr, dt, po);
        return new f(str, a2, a(bArr, dt, j3, ds), k(bArr, j3 + dt(po), i3));
    }

    private static com.applovin.exoplayer2.g.e.a g(y yVar, int i2, int i3) throws UnsupportedEncodingException {
        int g2;
        String str;
        int po = yVar.po();
        String ds = ds(po);
        int i4 = i2 - 1;
        byte[] bArr = new byte[i4];
        yVar.r(bArr, 0, i4);
        if (i3 == 2) {
            str = "image/" + Ascii.toLowerCase(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            g2 = 2;
        } else {
            g2 = g(bArr, 0);
            String lowerCase = Ascii.toLowerCase(new String(bArr, 0, g2, "ISO-8859-1"));
            if (lowerCase.indexOf(47) == -1) {
                str = "image/" + lowerCase;
            } else {
                str = lowerCase;
            }
        }
        int i5 = bArr[g2 + 1] & 255;
        int i6 = g2 + 2;
        int j2 = j(bArr, i6, po);
        return new com.applovin.exoplayer2.g.e.a(str, new String(bArr, i6, j2 - i6, ds), i5, k(bArr, j2 + dt(po), i4));
    }

    private static e x(y yVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 4) {
            return null;
        }
        int po = yVar.po();
        String ds = ds(po);
        byte[] bArr = new byte[3];
        yVar.r(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        yVar.r(bArr2, 0, i3);
        int j2 = j(bArr2, 0, po);
        String str2 = new String(bArr2, 0, j2, ds);
        int dt = j2 + dt(po);
        return new e(str, str2, a(bArr2, dt, j(bArr2, dt, po), ds));
    }

    private static c a(y yVar, int i2, int i3, boolean z, int i4, a aVar) throws UnsupportedEncodingException {
        int il = yVar.il();
        int g2 = g(yVar.hO(), il);
        String str = new String(yVar.hO(), il, g2 - il, "ISO-8859-1");
        yVar.fx(g2 + 1);
        int px = yVar.px();
        int px2 = yVar.px();
        long pv = yVar.pv();
        long j2 = pv == 4294967295L ? -1L : pv;
        long pv2 = yVar.pv();
        long j3 = pv2 == 4294967295L ? -1L : pv2;
        ArrayList arrayList = new ArrayList();
        int i5 = il + i2;
        while (yVar.il() < i5) {
            h a2 = a(i3, yVar, z, i4, aVar);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new c(str, px, px2, j2, j3, (h[]) arrayList.toArray(new h[0]));
    }

    private static d b(y yVar, int i2, int i3, boolean z, int i4, a aVar) throws UnsupportedEncodingException {
        int il = yVar.il();
        int g2 = g(yVar.hO(), il);
        String str = new String(yVar.hO(), il, g2 - il, "ISO-8859-1");
        yVar.fx(g2 + 1);
        int po = yVar.po();
        boolean z2 = (po & 2) != 0;
        boolean z3 = (po & 1) != 0;
        int po2 = yVar.po();
        String[] strArr = new String[po2];
        for (int i5 = 0; i5 < po2; i5++) {
            int il2 = yVar.il();
            int g3 = g(yVar.hO(), il2);
            strArr[i5] = new String(yVar.hO(), il2, g3 - il2, "ISO-8859-1");
            yVar.fx(g3 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i6 = il + i2;
        while (yVar.il() < i6) {
            h a2 = a(i3, yVar, z, i4, aVar);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new d(str, z2, z3, strArr, (h[]) arrayList.toArray(new h[0]));
    }

    private static j y(y yVar, int i2) {
        int pp = yVar.pp();
        int pt = yVar.pt();
        int pt2 = yVar.pt();
        int po = yVar.po();
        int po2 = yVar.po();
        x xVar = new x();
        xVar.ar(yVar);
        int i3 = ((i2 - 10) * 8) / (po + po2);
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int bQ = xVar.bQ(po);
            int bQ2 = xVar.bQ(po2);
            iArr[i4] = bQ;
            iArr2[i4] = bQ2;
        }
        return new j(pp, pt, pt2, iArr, iArr2);
    }

    private static com.applovin.exoplayer2.g.e.b d(y yVar, int i2, String str) {
        byte[] bArr = new byte[i2];
        yVar.r(bArr, 0, i2);
        return new com.applovin.exoplayer2.g.e.b(str, bArr);
    }

    private static int z(y yVar, int i2) {
        byte[] hO = yVar.hO();
        int il = yVar.il();
        int i3 = il;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= il + i2) {
                return i2;
            }
            if ((hO[i3] & 255) == 255 && hO[i4] == 0) {
                System.arraycopy(hO, i3 + 2, hO, i4, (i2 - (i3 - il)) - 2);
                i2--;
            }
            i3 = i4;
        }
    }

    private static String b(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    private static int j(byte[] bArr, int i2, int i3) {
        int g2 = g(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return g2;
        }
        while (g2 < bArr.length - 1) {
            if ((g2 - i2) % 2 == 0 && bArr[g2 + 1] == 0) {
                return g2;
            }
            g2 = g(bArr, g2 + 1);
        }
        return bArr.length;
    }

    private static int g(byte[] bArr, int i2) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return bArr.length;
    }

    private static byte[] k(byte[] bArr, int i2, int i3) {
        if (i3 <= i2) {
            return ai.ada;
        }
        return Arrays.copyOfRange(bArr, i2, i3);
    }

    private static String a(byte[] bArr, int i2, int i3, String str) throws UnsupportedEncodingException {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, str);
    }

    private static final class b {
        private final int JR;
        private final boolean JS;
        private final int JT;

        public b(int i2, boolean z, int i3) {
            this.JR = i2;
            this.JS = z;
            this.JT = i3;
        }
    }
}
