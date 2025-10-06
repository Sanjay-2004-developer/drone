package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.p028e.AbstractC1086a;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.i.u */
/* loaded from: classes.dex */
final class C1170u extends AbstractC1086a {
    public C1170u(C1390ag c1390ag, long j2, long j3) {
        super(new AbstractC1086a.b(), new a(c1390ag), j2, 0L, j2 + 1, 0L, j3, 188L, 1000);
    }

    /* renamed from: com.applovin.exoplayer2.e.i.u$a */
    private static final class a implements AbstractC1086a.f {

        /* renamed from: CB */
        private final C1417y f3623CB;

        /* renamed from: EU */
        private final C1390ag f3624EU;

        private a(C1390ag c1390ag) {
            this.f3624EU = c1390ag;
            this.f3623CB = new C1417y();
        }

        @Override // com.applovin.exoplayer2.p028e.AbstractC1086a.f
        /* renamed from: b */
        public AbstractC1086a.e mo3871b(InterfaceC1143i interfaceC1143i, long j2) throws IOException {
            long mo3926ie = interfaceC1143i.mo3926ie();
            int min = (int) Math.min(20000L, interfaceC1143i.mo3927if() - mo3926ie);
            this.f3623CB.m6069U(min);
            interfaceC1143i.mo3951c(this.f3623CB.m6079hO(), 0, min);
            return m4430a(this.f3623CB, j2, mo3926ie);
        }

        @Override // com.applovin.exoplayer2.p028e.AbstractC1086a.f
        /* renamed from: ib */
        public void mo3872ib() {
            this.f3623CB.m6068I(C1392ai.ada);
        }

        /* renamed from: a */
        private AbstractC1086a.e m4430a(C1417y c1417y, long j2, long j3) {
            int i2 = -1;
            long j4 = -9223372036854775807L;
            int i3 = -1;
            while (c1417y.m6093pj() >= 4) {
                if (C1170u.m4427d(c1417y.m6079hO(), c1417y.m6080il()) != 442) {
                    c1417y.m6078fz(1);
                } else {
                    c1417y.m6078fz(4);
                    long m4433T = C1171v.m4433T(c1417y);
                    if (m4433T != C7963C.TIME_UNSET) {
                        long m5833br = this.f3624EU.m5833br(m4433T);
                        if (m5833br > j2) {
                            if (j4 == C7963C.TIME_UNSET) {
                                return AbstractC1086a.e.m3869m(m5833br, j3);
                            }
                            return AbstractC1086a.e.m3866aj(j3 + i3);
                        }
                        if (100000 + m5833br > j2) {
                            return AbstractC1086a.e.m3866aj(j3 + c1417y.m6080il());
                        }
                        i3 = c1417y.m6080il();
                        j4 = m5833br;
                    }
                    m4429S(c1417y);
                    i2 = c1417y.m6080il();
                }
            }
            if (j4 != C7963C.TIME_UNSET) {
                return AbstractC1086a.e.m3870n(j4, j3 + i2);
            }
            return AbstractC1086a.e.f2775tO;
        }

        /* renamed from: S */
        private static void m4429S(C1417y c1417y) {
            int m4427d;
            int m6094pk = c1417y.m6094pk();
            if (c1417y.m6093pj() < 10) {
                c1417y.m6077fx(m6094pk);
                return;
            }
            c1417y.m6078fz(9);
            int m6098po = c1417y.m6098po() & 7;
            if (c1417y.m6093pj() < m6098po) {
                c1417y.m6077fx(m6094pk);
                return;
            }
            c1417y.m6078fz(m6098po);
            if (c1417y.m6093pj() >= 4) {
                if (C1170u.m4427d(c1417y.m6079hO(), c1417y.m6080il()) == 443) {
                    c1417y.m6078fz(4);
                    int m6099pp = c1417y.m6099pp();
                    if (c1417y.m6093pj() < m6099pp) {
                        c1417y.m6077fx(m6094pk);
                        return;
                    }
                    c1417y.m6078fz(m6099pp);
                }
                while (c1417y.m6093pj() >= 4 && (m4427d = C1170u.m4427d(c1417y.m6079hO(), c1417y.m6080il())) != 442 && m4427d != 441 && (m4427d >>> 8) == 1) {
                    c1417y.m6078fz(4);
                    if (c1417y.m6093pj() < 2) {
                        c1417y.m6077fx(m6094pk);
                        return;
                    }
                    c1417y.m6077fx(Math.min(c1417y.m6094pk(), c1417y.m6080il() + c1417y.m6099pp()));
                }
                return;
            }
            c1417y.m6077fx(m6094pk);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static int m4427d(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }
}
