package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.p028e.AbstractC1086a;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.e.i.aa */
/* loaded from: classes.dex */
final class C1145aa extends AbstractC1086a {
    public C1145aa(C1390ag c1390ag, long j2, long j3, int i2, int i3) {
        super(new AbstractC1086a.b(), new a(i2, c1390ag, i3), j2, 0L, j2 + 1, 0L, j3, 188L, 940);
    }

    /* renamed from: com.applovin.exoplayer2.e.i.aa$a */
    private static final class a implements AbstractC1086a.f {

        /* renamed from: CB */
        private final C1417y f3303CB = new C1417y();

        /* renamed from: Fo */
        private final C1390ag f3304Fo;

        /* renamed from: Fp */
        private final int f3305Fp;

        /* renamed from: Fq */
        private final int f3306Fq;

        public a(int i2, C1390ag c1390ag, int i3) {
            this.f3305Fp = i2;
            this.f3304Fo = c1390ag;
            this.f3306Fq = i3;
        }

        @Override // com.applovin.exoplayer2.p028e.AbstractC1086a.f
        /* renamed from: b */
        public AbstractC1086a.e mo3871b(InterfaceC1143i interfaceC1143i, long j2) throws IOException {
            long mo3926ie = interfaceC1143i.mo3926ie();
            int min = (int) Math.min(this.f3306Fq, interfaceC1143i.mo3927if() - mo3926ie);
            this.f3303CB.m6069U(min);
            interfaceC1143i.mo3951c(this.f3303CB.m6079hO(), 0, min);
            return m4270b(this.f3303CB, j2, mo3926ie);
        }

        /* renamed from: b */
        private AbstractC1086a.e m4270b(C1417y c1417y, long j2, long j3) {
            int m4316i;
            int m4316i2;
            int m6094pk = c1417y.m6094pk();
            long j4 = -1;
            long j5 = -1;
            long j6 = -9223372036854775807L;
            while (c1417y.m6093pj() >= 188 && (m4316i2 = (m4316i = C1149ae.m4316i(c1417y.m6079hO(), c1417y.m6080il(), m6094pk)) + Opcodes.NEWARRAY) <= m6094pk) {
                long m4315f = C1149ae.m4315f(c1417y, m4316i, this.f3305Fp);
                if (m4315f != C7963C.TIME_UNSET) {
                    long m5833br = this.f3304Fo.m5833br(m4315f);
                    if (m5833br > j2) {
                        if (j6 == C7963C.TIME_UNSET) {
                            return AbstractC1086a.e.m3869m(m5833br, j3);
                        }
                        return AbstractC1086a.e.m3866aj(j3 + j5);
                    }
                    if (100000 + m5833br > j2) {
                        return AbstractC1086a.e.m3866aj(j3 + m4316i);
                    }
                    j5 = m4316i;
                    j6 = m5833br;
                }
                c1417y.m6077fx(m4316i2);
                j4 = m4316i2;
            }
            if (j6 != C7963C.TIME_UNSET) {
                return AbstractC1086a.e.m3870n(j6, j3 + j4);
            }
            return AbstractC1086a.e.f2775tO;
        }

        @Override // com.applovin.exoplayer2.p028e.AbstractC1086a.f
        /* renamed from: ib */
        public void mo3872ib() {
            this.f3303CB.m6068I(C1392ai.ada);
        }
    }
}
