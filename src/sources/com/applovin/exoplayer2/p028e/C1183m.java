package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.m */
/* loaded from: classes.dex */
public final class C1183m {

    /* renamed from: com.applovin.exoplayer2.e.m$a */
    public static final class a {

        /* renamed from: uy */
        public long f3705uy;
    }

    /* renamed from: a */
    public static boolean m4478a(C1417y c1417y, C1186p c1186p, int i2, a aVar) {
        int m6080il = c1417y.m6080il();
        long m6105pv = c1417y.m6105pv();
        long j2 = m6105pv >>> 16;
        if (j2 != i2) {
            return false;
        }
        return m4475a((int) (15 & (m6105pv >> 4)), c1186p) && m4480b((int) ((m6105pv >> 1) & 7), c1186p) && !(((m6105pv & 1) > 1L ? 1 : ((m6105pv & 1) == 1L ? 0 : -1)) == 0) && m4479a(c1417y, c1186p, ((j2 & 1) > 1L ? 1 : ((j2 & 1) == 1L ? 0 : -1)) == 0, aVar) && m4477a(c1417y, c1186p, (int) ((m6105pv >> 12) & 15)) && m4482b(c1417y, c1186p, (int) ((m6105pv >> 8) & 15)) && m4481b(c1417y, m6080il);
    }

    /* renamed from: a */
    public static boolean m4476a(InterfaceC1143i interfaceC1143i, C1186p c1186p, int i2, a aVar) throws IOException {
        long mo3925id = interfaceC1143i.mo3925id();
        byte[] bArr = new byte[2];
        interfaceC1143i.mo3951c(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i2) {
            interfaceC1143i.mo3953ic();
            interfaceC1143i.mo3950bI((int) (mo3925id - interfaceC1143i.mo3926ie()));
            return false;
        }
        C1417y c1417y = new C1417y(16);
        System.arraycopy(bArr, 0, c1417y.m6079hO(), 0, 2);
        c1417y.m6074fA(C1181k.m4467a(interfaceC1143i, c1417y.m6079hO(), 2, 14));
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3950bI((int) (mo3925id - interfaceC1143i.mo3926ie()));
        return m4478a(c1417y, c1186p, i2, aVar);
    }

    /* renamed from: a */
    public static long m4474a(InterfaceC1143i interfaceC1143i, C1186p c1186p) throws IOException {
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3950bI(1);
        byte[] bArr = new byte[1];
        interfaceC1143i.mo3951c(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        interfaceC1143i.mo3950bI(2);
        int i2 = z ? 7 : 6;
        C1417y c1417y = new C1417y(i2);
        c1417y.m6074fA(C1181k.m4467a(interfaceC1143i, c1417y.m6079hO(), 0, i2));
        interfaceC1143i.mo3953ic();
        a aVar = new a();
        if (!m4479a(c1417y, c1186p, z, aVar)) {
            throw C0891ai.m2645c(null, null);
        }
        return aVar.f3705uy;
    }

    /* renamed from: a */
    public static int m4473a(C1417y c1417y, int i2) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return c1417y.m6098po() + 1;
            case 7:
                return c1417y.m6099pp() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    /* renamed from: a */
    private static boolean m4475a(int i2, C1186p c1186p) {
        return i2 <= 7 ? i2 == c1186p.f3711mI - 1 : i2 <= 10 && c1186p.f3711mI == 2;
    }

    /* renamed from: b */
    private static boolean m4480b(int i2, C1186p c1186p) {
        return i2 == 0 || i2 == c1186p.f3718uH;
    }

    /* renamed from: a */
    private static boolean m4479a(C1417y c1417y, C1186p c1186p, boolean z, a aVar) {
        try {
            long m6092pK = c1417y.m6092pK();
            if (!z) {
                m6092pK *= c1186p.f3713uC;
            }
            aVar.f3705uy = m6092pK;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m4477a(C1417y c1417y, C1186p c1186p, int i2) {
        int m4473a = m4473a(c1417y, i2);
        return m4473a != -1 && m4473a <= c1186p.f3713uC;
    }

    /* renamed from: b */
    private static boolean m4482b(C1417y c1417y, C1186p c1186p, int i2) {
        int i3 = c1186p.f3709dM;
        if (i2 == 0) {
            return true;
        }
        if (i2 <= 11) {
            return i2 == c1186p.f3716uF;
        }
        if (i2 == 12) {
            return c1417y.m6098po() * 1000 == i3;
        }
        if (i2 > 14) {
            return false;
        }
        int m6099pp = c1417y.m6099pp();
        if (i2 == 14) {
            m6099pp *= 10;
        }
        return m6099pp == i3;
    }

    /* renamed from: b */
    private static boolean m4481b(C1417y c1417y, int i2) {
        return c1417y.m6098po() == C1392ai.m5893c(c1417y.m6079hO(), i2, c1417y.m6080il() - 1, 0);
    }
}
