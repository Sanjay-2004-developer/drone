package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.b */
/* loaded from: classes.dex */
public final class C1088b {
    /* renamed from: a */
    public static void m3874a(long j2, C1417y c1417y, InterfaceC1194x[] interfaceC1194xArr) {
        while (true) {
            if (c1417y.m6093pj() <= 1) {
                return;
            }
            int m3873a = m3873a(c1417y);
            int m3873a2 = m3873a(c1417y);
            int m6080il = c1417y.m6080il() + m3873a2;
            if (m3873a2 == -1 || m3873a2 > c1417y.m6093pj()) {
                C1409q.m6001h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                m6080il = c1417y.m6094pk();
            } else if (m3873a == 4 && m3873a2 >= 8) {
                int m6098po = c1417y.m6098po();
                int m6099pp = c1417y.m6099pp();
                int m6107px = m6099pp == 49 ? c1417y.m6107px() : 0;
                int m6098po2 = c1417y.m6098po();
                if (m6099pp == 47) {
                    c1417y.m6078fz(1);
                }
                boolean z = m6098po == 181 && (m6099pp == 49 || m6099pp == 47) && m6098po2 == 3;
                if (m6099pp == 49) {
                    z &= m6107px == 1195456820;
                }
                if (z) {
                    m3875b(j2, c1417y, interfaceC1194xArr);
                }
            }
            c1417y.m6077fx(m6080il);
        }
    }

    /* renamed from: b */
    public static void m3875b(long j2, C1417y c1417y, InterfaceC1194x[] interfaceC1194xArr) {
        int m6098po = c1417y.m6098po();
        if ((m6098po & 64) != 0) {
            c1417y.m6078fz(1);
            int i2 = (m6098po & 31) * 3;
            int m6080il = c1417y.m6080il();
            for (InterfaceC1194x interfaceC1194x : interfaceC1194xArr) {
                c1417y.m6077fx(m6080il);
                interfaceC1194x.mo4060c(c1417y, i2);
                if (j2 != C7963C.TIME_UNSET) {
                    interfaceC1194x.mo4058a(j2, 1, i2, 0, null);
                }
            }
        }
    }

    /* renamed from: a */
    private static int m3873a(C1417y c1417y) {
        int i2 = 0;
        while (c1417y.m6093pj() != 0) {
            int m6098po = c1417y.m6098po();
            i2 += m6098po;
            if (m6098po != 255) {
                return i2;
            }
        }
        return -1;
    }
}
