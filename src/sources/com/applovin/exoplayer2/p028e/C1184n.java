package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.p028e.C1186p;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p043c.C1220a;
import com.applovin.exoplayer2.p040g.p045e.C1233g;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.e.n */
/* loaded from: classes.dex */
public final class C1184n {

    /* renamed from: com.applovin.exoplayer2.e.n$a */
    public static final class a {

        /* renamed from: uz */
        public C1186p f3706uz;

        public a(C1186p c1186p) {
            this.f3706uz = c1186p;
        }
    }

    /* renamed from: a */
    public static C1212a m4483a(InterfaceC1143i interfaceC1143i, boolean z) throws IOException {
        C1212a m4510a = new C1189s().m4510a(interfaceC1143i, z ? null : C1233g.f3992JP);
        if (m4510a == null || m4510a.m4755kD() == 0) {
            return null;
        }
        return m4510a;
    }

    /* renamed from: b */
    public static boolean m4488b(InterfaceC1143i interfaceC1143i) throws IOException {
        C1417y c1417y = new C1417y(4);
        interfaceC1143i.mo3951c(c1417y.m6079hO(), 0, 4);
        return c1417y.m6105pv() == 1716281667;
    }

    /* renamed from: b */
    public static C1212a m4487b(InterfaceC1143i interfaceC1143i, boolean z) throws IOException {
        interfaceC1143i.mo3953ic();
        long mo3925id = interfaceC1143i.mo3925id();
        C1212a m4483a = m4483a(interfaceC1143i, z);
        interfaceC1143i.mo3949bH((int) (interfaceC1143i.mo3925id() - mo3925id));
        return m4483a;
    }

    /* renamed from: c */
    public static void m4490c(InterfaceC1143i interfaceC1143i) throws IOException {
        C1417y c1417y = new C1417y(4);
        interfaceC1143i.mo3944a(c1417y.m6079hO(), 0, 4);
        if (c1417y.m6105pv() != 1716281667) {
            throw C0891ai.m2645c("Failed to read FLAC stream marker.", null);
        }
    }

    /* renamed from: a */
    public static boolean m4484a(InterfaceC1143i interfaceC1143i, a aVar) throws IOException {
        interfaceC1143i.mo3953ic();
        C1416x c1416x = new C1416x(new byte[4]);
        interfaceC1143i.mo3951c(c1416x.f5103tf, 0, 4);
        boolean m6059ik = c1416x.m6059ik();
        int m6054bQ = c1416x.m6054bQ(7);
        int m6054bQ2 = c1416x.m6054bQ(24) + 4;
        if (m6054bQ == 0) {
            aVar.f3706uz = m4493e(interfaceC1143i);
        } else {
            C1186p c1186p = aVar.f3706uz;
            if (c1186p == null) {
                throw new IllegalArgumentException();
            }
            if (m6054bQ == 3) {
                aVar.f3706uz = c1186p.m4498a(m4485b(interfaceC1143i, m6054bQ2));
            } else if (m6054bQ == 4) {
                aVar.f3706uz = c1186p.m4503g(m4489c(interfaceC1143i, m6054bQ2));
            } else if (m6054bQ == 6) {
                aVar.f3706uz = c1186p.m4504h(Collections.singletonList(m4492d(interfaceC1143i, m6054bQ2)));
            } else {
                interfaceC1143i.mo3949bH(m6054bQ2);
            }
        }
        return m6059ik;
    }

    /* renamed from: b */
    public static C1186p.a m4486b(C1417y c1417y) {
        c1417y.m6078fz(1);
        int m6103pt = c1417y.m6103pt();
        long m6080il = c1417y.m6080il() + m6103pt;
        int i2 = m6103pt / 18;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            long m6109pz = c1417y.m6109pz();
            if (m6109pz == -1) {
                jArr = Arrays.copyOf(jArr, i3);
                jArr2 = Arrays.copyOf(jArr2, i3);
                break;
            }
            jArr[i3] = m6109pz;
            jArr2[i3] = c1417y.m6109pz();
            c1417y.m6078fz(2);
            i3++;
        }
        c1417y.m6078fz((int) (m6080il - c1417y.m6080il()));
        return new C1186p.a(jArr, jArr2);
    }

    /* renamed from: d */
    public static int m4491d(InterfaceC1143i interfaceC1143i) throws IOException {
        interfaceC1143i.mo3953ic();
        C1417y c1417y = new C1417y(2);
        interfaceC1143i.mo3951c(c1417y.m6079hO(), 0, 2);
        int m6099pp = c1417y.m6099pp();
        if ((m6099pp >> 2) != 16382) {
            interfaceC1143i.mo3953ic();
            throw C0891ai.m2645c("First frame does not start with sync code.", null);
        }
        interfaceC1143i.mo3953ic();
        return m6099pp;
    }

    /* renamed from: e */
    private static C1186p m4493e(InterfaceC1143i interfaceC1143i) throws IOException {
        byte[] bArr = new byte[38];
        interfaceC1143i.mo3944a(bArr, 0, 38);
        return new C1186p(bArr, 4);
    }

    /* renamed from: b */
    private static C1186p.a m4485b(InterfaceC1143i interfaceC1143i, int i2) throws IOException {
        C1417y c1417y = new C1417y(i2);
        interfaceC1143i.mo3944a(c1417y.m6079hO(), 0, i2);
        return m4486b(c1417y);
    }

    /* renamed from: c */
    private static List<String> m4489c(InterfaceC1143i interfaceC1143i, int i2) throws IOException {
        C1417y c1417y = new C1417y(i2);
        interfaceC1143i.mo3944a(c1417y.m6079hO(), 0, i2);
        c1417y.m6078fz(4);
        return Arrays.asList(C1196z.m4516a(c1417y, false, false).f3755vf);
    }

    /* renamed from: d */
    private static C1220a m4492d(InterfaceC1143i interfaceC1143i, int i2) throws IOException {
        C1417y c1417y = new C1417y(i2);
        interfaceC1143i.mo3944a(c1417y.m6079hO(), 0, i2);
        c1417y.m6078fz(4);
        int m6107px = c1417y.m6107px();
        String m6071b = c1417y.m6071b(c1417y.m6107px(), Charsets.US_ASCII);
        String m6075fB = c1417y.m6075fB(c1417y.m6107px());
        int m6107px2 = c1417y.m6107px();
        int m6107px3 = c1417y.m6107px();
        int m6107px4 = c1417y.m6107px();
        int m6107px5 = c1417y.m6107px();
        int m6107px6 = c1417y.m6107px();
        byte[] bArr = new byte[m6107px6];
        c1417y.m6110r(bArr, 0, m6107px6);
        return new C1220a(m6107px, m6071b, m6075fB, m6107px2, m6107px3, m6107px4, m6107px5, bArr);
    }
}
