package com.applovin.exoplayer2.p040g.p045e;

import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.p040g.AbstractC1245g;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.C1222d;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.applovin.exoplayer2.g.e.g */
/* loaded from: classes.dex */
public final class C1233g extends AbstractC1245g {

    /* renamed from: JP */
    public static final a f3992JP = new a() { // from class: com.applovin.exoplayer2.g.e.g$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p040g.p045e.C1233g.a
        public final boolean evaluate(int i2, int i3, int i4, int i5, int i6) {
            boolean m4804c;
            m4804c = C1233g.m4804c(i2, i3, i4, i5, i6);
            return m4804c;
        }
    };

    /* renamed from: JQ */
    private final a f3993JQ;

    /* renamed from: com.applovin.exoplayer2.g.e.g$a */
    public interface a {
        boolean evaluate(int i2, int i3, int i4, int i5, int i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ boolean m4804c(int i2, int i3, int i4, int i5, int i6) {
        return false;
    }

    /* renamed from: ds */
    private static String m4806ds(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? "ISO-8859-1" : C7963C.UTF8_NAME : "UTF-16BE" : C7963C.UTF16_NAME;
    }

    /* renamed from: dt */
    private static int m4807dt(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    public C1233g() {
        this(null);
    }

    public C1233g(a aVar) {
        this.f3993JQ = aVar;
    }

    @Override // com.applovin.exoplayer2.p040g.AbstractC1245g
    /* renamed from: a */
    protected C1212a mo4764a(C1222d c1222d, ByteBuffer byteBuffer) {
        return m4819f(byteBuffer.array(), byteBuffer.limit());
    }

    /* renamed from: f */
    public C1212a m4819f(byte[] bArr, int i2) {
        ArrayList arrayList = new ArrayList();
        C1417y c1417y = new C1417y(bArr, i2);
        b m4795X = m4795X(c1417y);
        if (m4795X == null) {
            return null;
        }
        int m6080il = c1417y.m6080il();
        int i3 = m4795X.f3994JR == 2 ? 6 : 10;
        int i4 = m4795X.f3996JT;
        if (m4795X.f3995JS) {
            i4 = m4818z(c1417y, m4795X.f3996JT);
        }
        c1417y.m6074fA(m6080il + i4);
        boolean z = false;
        if (!m4799a(c1417y, m4795X.f3994JR, i3, false)) {
            if (m4795X.f3994JR != 4 || !m4799a(c1417y, 4, i3, true)) {
                C1409q.m6001h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + m4795X.f3994JR);
                return null;
            }
            z = true;
        }
        while (c1417y.m6093pj() >= i3) {
            AbstractC1234h m4797a = m4797a(m4795X.f3994JR, c1417y, z, i3, this.f3993JQ);
            if (m4797a != null) {
                arrayList.add(m4797a);
            }
        }
        return new C1212a(arrayList);
    }

    /* renamed from: X */
    private static b m4795X(C1417y c1417y) {
        if (c1417y.m6093pj() < 10) {
            C1409q.m6001h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int m6103pt = c1417y.m6103pt();
        boolean z = false;
        if (m6103pt != 4801587) {
            C1409q.m6001h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(m6103pt)));
            return null;
        }
        int m6098po = c1417y.m6098po();
        c1417y.m6078fz(1);
        int m6098po2 = c1417y.m6098po();
        int m6084pC = c1417y.m6084pC();
        if (m6098po == 2) {
            if ((m6098po2 & 64) != 0) {
                C1409q.m6001h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (m6098po == 3) {
            if ((m6098po2 & 64) != 0) {
                int m6107px = c1417y.m6107px();
                c1417y.m6078fz(m6107px);
                m6084pC -= m6107px + 4;
            }
        } else {
            if (m6098po != 4) {
                C1409q.m6001h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + m6098po);
                return null;
            }
            if ((m6098po2 & 64) != 0) {
                int m6084pC2 = c1417y.m6084pC();
                c1417y.m6078fz(m6084pC2 - 4);
                m6084pC -= m6084pC2;
            }
            if ((m6098po2 & 16) != 0) {
                m6084pC -= 10;
            }
        }
        if (m6098po < 4 && (m6098po2 & 128) != 0) {
            z = true;
        }
        return new b(m6098po, z, m6084pC);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        if ((r10 & 1) != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0086, code lost:
    
        if ((r10 & 128) != 0) goto L43;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m4799a(com.applovin.exoplayer2.p063l.C1417y r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.m6080il()
        L8:
            int r3 = r18.m6093pj()     // Catch: java.lang.Throwable -> Laf
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lab
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L22
            int r7 = r18.m6107px()     // Catch: java.lang.Throwable -> Laf
            long r8 = r18.m6105pv()     // Catch: java.lang.Throwable -> Laf
            int r10 = r18.m6099pp()     // Catch: java.lang.Throwable -> Laf
            goto L2c
        L22:
            int r7 = r18.m6103pt()     // Catch: java.lang.Throwable -> Laf
            int r8 = r18.m6103pt()     // Catch: java.lang.Throwable -> Laf
            long r8 = (long) r8
            r10 = 0
        L2c:
            r11 = 0
            if (r7 != 0) goto L3a
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3a
            if (r10 != 0) goto L3a
            r1.m6077fx(r2)
            return r4
        L3a:
            r7 = 4
            if (r0 != r7) goto L6b
            if (r21 != 0) goto L6b
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 == 0) goto L4b
            r1.m6077fx(r2)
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
            r1.m6077fx(r2)
            return r6
        L98:
            int r3 = r18.m6093pj()     // Catch: java.lang.Throwable -> Laf
            long r3 = (long) r3
            int r7 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r7 >= 0) goto La5
            r1.m6077fx(r2)
            return r6
        La5:
            int r3 = (int) r8
            r1.m6078fz(r3)     // Catch: java.lang.Throwable -> Laf
            goto L8
        Lab:
            r1.m6077fx(r2)
            return r4
        Laf:
            r0 = move-exception
            r1.m6077fx(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p040g.p045e.C1233g.m4799a(com.applovin.exoplayer2.l.y, int, int, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0196, code lost:
    
        if (r14 == 67) goto L133;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.applovin.exoplayer2.p040g.p045e.AbstractC1234h m4797a(int r20, com.applovin.exoplayer2.p063l.C1417y r21, boolean r22, int r23, com.applovin.exoplayer2.p040g.p045e.C1233g.a r24) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p040g.p045e.C1233g.m4797a(int, com.applovin.exoplayer2.l.y, boolean, int, com.applovin.exoplayer2.g.e.g$a):com.applovin.exoplayer2.g.e.h");
    }

    /* renamed from: t */
    private static C1238l m4812t(C1417y c1417y, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int m6098po = c1417y.m6098po();
        String m4806ds = m4806ds(m6098po);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        c1417y.m6110r(bArr, 0, i3);
        int m4810j = m4810j(bArr, 0, m6098po);
        String str = new String(bArr, 0, m4810j, m4806ds);
        int m4807dt = m4810j + m4807dt(m6098po);
        return new C1238l("TXXX", str, m4798a(bArr, m4807dt, m4810j(bArr, m4807dt, m6098po), m4806ds));
    }

    /* renamed from: b */
    private static C1238l m4801b(C1417y c1417y, int i2, String str) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int m6098po = c1417y.m6098po();
        String m4806ds = m4806ds(m6098po);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        c1417y.m6110r(bArr, 0, i3);
        return new C1238l(str, null, new String(bArr, 0, m4810j(bArr, 0, m6098po), m4806ds));
    }

    /* renamed from: u */
    private static C1239m m4813u(C1417y c1417y, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int m6098po = c1417y.m6098po();
        String m4806ds = m4806ds(m6098po);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        c1417y.m6110r(bArr, 0, i3);
        int m4810j = m4810j(bArr, 0, m6098po);
        String str = new String(bArr, 0, m4810j, m4806ds);
        int m4807dt = m4810j + m4807dt(m6098po);
        return new C1239m("WXXX", str, m4798a(bArr, m4807dt, m4808g(bArr, m4807dt), "ISO-8859-1"));
    }

    /* renamed from: c */
    private static C1239m m4803c(C1417y c1417y, int i2, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        c1417y.m6110r(bArr, 0, i2);
        return new C1239m(str, null, new String(bArr, 0, m4808g(bArr, 0), "ISO-8859-1"));
    }

    /* renamed from: v */
    private static C1237k m4814v(C1417y c1417y, int i2) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        c1417y.m6110r(bArr, 0, i2);
        int m4808g = m4808g(bArr, 0);
        return new C1237k(new String(bArr, 0, m4808g, "ISO-8859-1"), m4811k(bArr, m4808g + 1, i2));
    }

    /* renamed from: w */
    private static C1232f m4815w(C1417y c1417y, int i2) throws UnsupportedEncodingException {
        int m6098po = c1417y.m6098po();
        String m4806ds = m4806ds(m6098po);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        c1417y.m6110r(bArr, 0, i3);
        int m4808g = m4808g(bArr, 0);
        String str = new String(bArr, 0, m4808g, "ISO-8859-1");
        int i4 = m4808g + 1;
        int m4810j = m4810j(bArr, i4, m6098po);
        String m4798a = m4798a(bArr, i4, m4810j, m4806ds);
        int m4807dt = m4810j + m4807dt(m6098po);
        int m4810j2 = m4810j(bArr, m4807dt, m6098po);
        return new C1232f(str, m4798a, m4798a(bArr, m4807dt, m4810j2, m4806ds), m4811k(bArr, m4810j2 + m4807dt(m6098po), i3));
    }

    /* renamed from: g */
    private static C1227a m4809g(C1417y c1417y, int i2, int i3) throws UnsupportedEncodingException {
        int m4808g;
        String str;
        int m6098po = c1417y.m6098po();
        String m4806ds = m4806ds(m6098po);
        int i4 = i2 - 1;
        byte[] bArr = new byte[i4];
        c1417y.m6110r(bArr, 0, i4);
        if (i3 == 2) {
            str = "image/" + Ascii.toLowerCase(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            m4808g = 2;
        } else {
            m4808g = m4808g(bArr, 0);
            String lowerCase = Ascii.toLowerCase(new String(bArr, 0, m4808g, "ISO-8859-1"));
            if (lowerCase.indexOf(47) == -1) {
                str = "image/" + lowerCase;
            } else {
                str = lowerCase;
            }
        }
        int i5 = bArr[m4808g + 1] & 255;
        int i6 = m4808g + 2;
        int m4810j = m4810j(bArr, i6, m6098po);
        return new C1227a(str, new String(bArr, i6, m4810j - i6, m4806ds), i5, m4811k(bArr, m4810j + m4807dt(m6098po), i4));
    }

    /* renamed from: x */
    private static C1231e m4816x(C1417y c1417y, int i2) throws UnsupportedEncodingException {
        if (i2 < 4) {
            return null;
        }
        int m6098po = c1417y.m6098po();
        String m4806ds = m4806ds(m6098po);
        byte[] bArr = new byte[3];
        c1417y.m6110r(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        c1417y.m6110r(bArr2, 0, i3);
        int m4810j = m4810j(bArr2, 0, m6098po);
        String str2 = new String(bArr2, 0, m4810j, m4806ds);
        int m4807dt = m4810j + m4807dt(m6098po);
        return new C1231e(str, str2, m4798a(bArr2, m4807dt, m4810j(bArr2, m4807dt, m6098po), m4806ds));
    }

    /* renamed from: a */
    private static C1229c m4796a(C1417y c1417y, int i2, int i3, boolean z, int i4, a aVar) throws UnsupportedEncodingException {
        int m6080il = c1417y.m6080il();
        int m4808g = m4808g(c1417y.m6079hO(), m6080il);
        String str = new String(c1417y.m6079hO(), m6080il, m4808g - m6080il, "ISO-8859-1");
        c1417y.m6077fx(m4808g + 1);
        int m6107px = c1417y.m6107px();
        int m6107px2 = c1417y.m6107px();
        long m6105pv = c1417y.m6105pv();
        long j2 = m6105pv == 4294967295L ? -1L : m6105pv;
        long m6105pv2 = c1417y.m6105pv();
        long j3 = m6105pv2 == 4294967295L ? -1L : m6105pv2;
        ArrayList arrayList = new ArrayList();
        int i5 = m6080il + i2;
        while (c1417y.m6080il() < i5) {
            AbstractC1234h m4797a = m4797a(i3, c1417y, z, i4, aVar);
            if (m4797a != null) {
                arrayList.add(m4797a);
            }
        }
        return new C1229c(str, m6107px, m6107px2, j2, j3, (AbstractC1234h[]) arrayList.toArray(new AbstractC1234h[0]));
    }

    /* renamed from: b */
    private static C1230d m4800b(C1417y c1417y, int i2, int i3, boolean z, int i4, a aVar) throws UnsupportedEncodingException {
        int m6080il = c1417y.m6080il();
        int m4808g = m4808g(c1417y.m6079hO(), m6080il);
        String str = new String(c1417y.m6079hO(), m6080il, m4808g - m6080il, "ISO-8859-1");
        c1417y.m6077fx(m4808g + 1);
        int m6098po = c1417y.m6098po();
        boolean z2 = (m6098po & 2) != 0;
        boolean z3 = (m6098po & 1) != 0;
        int m6098po2 = c1417y.m6098po();
        String[] strArr = new String[m6098po2];
        for (int i5 = 0; i5 < m6098po2; i5++) {
            int m6080il2 = c1417y.m6080il();
            int m4808g2 = m4808g(c1417y.m6079hO(), m6080il2);
            strArr[i5] = new String(c1417y.m6079hO(), m6080il2, m4808g2 - m6080il2, "ISO-8859-1");
            c1417y.m6077fx(m4808g2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i6 = m6080il + i2;
        while (c1417y.m6080il() < i6) {
            AbstractC1234h m4797a = m4797a(i3, c1417y, z, i4, aVar);
            if (m4797a != null) {
                arrayList.add(m4797a);
            }
        }
        return new C1230d(str, z2, z3, strArr, (AbstractC1234h[]) arrayList.toArray(new AbstractC1234h[0]));
    }

    /* renamed from: y */
    private static C1236j m4817y(C1417y c1417y, int i2) {
        int m6099pp = c1417y.m6099pp();
        int m6103pt = c1417y.m6103pt();
        int m6103pt2 = c1417y.m6103pt();
        int m6098po = c1417y.m6098po();
        int m6098po2 = c1417y.m6098po();
        C1416x c1416x = new C1416x();
        c1416x.m6053ar(c1417y);
        int i3 = ((i2 - 10) * 8) / (m6098po + m6098po2);
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int m6054bQ = c1416x.m6054bQ(m6098po);
            int m6054bQ2 = c1416x.m6054bQ(m6098po2);
            iArr[i4] = m6054bQ;
            iArr2[i4] = m6054bQ2;
        }
        return new C1236j(m6099pp, m6103pt, m6103pt2, iArr, iArr2);
    }

    /* renamed from: d */
    private static C1228b m4805d(C1417y c1417y, int i2, String str) {
        byte[] bArr = new byte[i2];
        c1417y.m6110r(bArr, 0, i2);
        return new C1228b(str, bArr);
    }

    /* renamed from: z */
    private static int m4818z(C1417y c1417y, int i2) {
        byte[] m6079hO = c1417y.m6079hO();
        int m6080il = c1417y.m6080il();
        int i3 = m6080il;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= m6080il + i2) {
                return i2;
            }
            if ((m6079hO[i3] & 255) == 255 && m6079hO[i4] == 0) {
                System.arraycopy(m6079hO, i3 + 2, m6079hO, i4, (i2 - (i3 - m6080il)) - 2);
                i2--;
            }
            i3 = i4;
        }
    }

    /* renamed from: b */
    private static String m4802b(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    /* renamed from: j */
    private static int m4810j(byte[] bArr, int i2, int i3) {
        int m4808g = m4808g(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return m4808g;
        }
        while (m4808g < bArr.length - 1) {
            if ((m4808g - i2) % 2 == 0 && bArr[m4808g + 1] == 0) {
                return m4808g;
            }
            m4808g = m4808g(bArr, m4808g + 1);
        }
        return bArr.length;
    }

    /* renamed from: g */
    private static int m4808g(byte[] bArr, int i2) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return bArr.length;
    }

    /* renamed from: k */
    private static byte[] m4811k(byte[] bArr, int i2, int i3) {
        if (i3 <= i2) {
            return C1392ai.ada;
        }
        return Arrays.copyOfRange(bArr, i2, i3);
    }

    /* renamed from: a */
    private static String m4798a(byte[] bArr, int i2, int i3, String str) throws UnsupportedEncodingException {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, str);
    }

    /* renamed from: com.applovin.exoplayer2.g.e.g$b */
    private static final class b {

        /* renamed from: JR */
        private final int f3994JR;

        /* renamed from: JS */
        private final boolean f3995JS;

        /* renamed from: JT */
        private final int f3996JT;

        public b(int i2, boolean z, int i3) {
            this.f3994JR = i2;
            this.f3995JS = z;
            this.f3996JT = i3;
        }
    }
}
