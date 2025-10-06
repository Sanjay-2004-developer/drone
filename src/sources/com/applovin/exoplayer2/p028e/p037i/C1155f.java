package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0910a;
import com.applovin.exoplayer2.p028e.C1118g;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.applovin.exoplayer2.e.i.f */
/* loaded from: classes.dex */
public final class C1155f implements InterfaceC1159j {

    /* renamed from: CH */
    private static final byte[] f3399CH = {73, 68, 51};

    /* renamed from: Ai */
    private int f3400Ai;

    /* renamed from: CI */
    private final boolean f3401CI;

    /* renamed from: CJ */
    private final C1416x f3402CJ;

    /* renamed from: CK */
    private final C1417y f3403CK;

    /* renamed from: CL */
    private InterfaceC1194x f3404CL;

    /* renamed from: CM */
    private int f3405CM;

    /* renamed from: CN */
    private boolean f3406CN;

    /* renamed from: CO */
    private boolean f3407CO;

    /* renamed from: CP */
    private int f3408CP;

    /* renamed from: CQ */
    private int f3409CQ;

    /* renamed from: CS */
    private int f3410CS;

    /* renamed from: CT */
    private InterfaceC1194x f3411CT;

    /* renamed from: CU */
    private long f3412CU;

    /* renamed from: Ct */
    private String f3413Ct;

    /* renamed from: Cu */
    private int f3414Cu;

    /* renamed from: Cw */
    private long f3415Cw;

    /* renamed from: Z */
    private int f3416Z;

    /* renamed from: dq */
    private final String f3417dq;

    /* renamed from: rJ */
    private long f3418rJ;

    /* renamed from: vJ */
    private boolean f3419vJ;

    /* renamed from: wl */
    private InterfaceC1194x f3420wl;

    /* renamed from: cu */
    public static boolean m4344cu(int i2) {
        return (i2 & 65526) == 65520;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1155f(boolean z) {
        this(z, null);
    }

    public C1155f(boolean z, String str) {
        this.f3402CJ = new C1416x(new byte[7]);
        this.f3403CK = new C1417y(Arrays.copyOf(f3399CH, 10));
        m4346jg();
        this.f3408CP = -1;
        this.f3409CQ = -1;
        this.f3415Cw = C7963C.TIME_UNSET;
        this.f3418rJ = C7963C.TIME_UNSET;
        this.f3401CI = z;
        this.f3417dq = str;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3418rJ = C7963C.TIME_UNSET;
        m4345jf();
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3413Ct = dVar.m4310jA();
        InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(dVar.m4312jz(), 1);
        this.f3420wl = mo3931y;
        this.f3411CT = mo3931y;
        if (this.f3401CI) {
            dVar.m4311jy();
            InterfaceC1194x mo3931y2 = interfaceC1176j.mo3931y(dVar.m4312jz(), 5);
            this.f3404CL = mo3931y2;
            mo3931y2.mo4061j(new C1468v.a().m6706g(dVar.m4310jA()).m6711m(MimeTypes.APPLICATION_ID3).m6702bT());
            return;
        }
        this.f3404CL = new C1118g();
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.f3418rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) throws C0891ai {
        m4352jm();
        while (c1417y.m6093pj() > 0) {
            int i2 = this.f3416Z;
            if (i2 == 0) {
                m4337M(c1417y);
            } else if (i2 == 1) {
                m4338N(c1417y);
            } else if (i2 != 2) {
                if (i2 == 3) {
                    if (m4342a(c1417y, this.f3402CJ.f5103tf, this.f3406CN ? 7 : 5)) {
                        m4351jl();
                    }
                } else if (i2 == 4) {
                    m4339O(c1417y);
                } else {
                    throw new IllegalStateException();
                }
            } else if (m4342a(c1417y, this.f3403CK.m6079hO(), 10)) {
                m4350jk();
            }
        }
    }

    /* renamed from: je */
    public long m4354je() {
        return this.f3415Cw;
    }

    /* renamed from: jf */
    private void m4345jf() {
        this.f3407CO = false;
        m4346jg();
    }

    /* renamed from: a */
    private boolean m4342a(C1417y c1417y, byte[] bArr, int i2) {
        int min = Math.min(c1417y.m6093pj(), i2 - this.f3414Cu);
        c1417y.m6110r(bArr, this.f3414Cu, min);
        int i3 = this.f3414Cu + min;
        this.f3414Cu = i3;
        return i3 == i2;
    }

    /* renamed from: jg */
    private void m4346jg() {
        this.f3416Z = 0;
        this.f3414Cu = 0;
        this.f3405CM = 256;
    }

    /* renamed from: jh */
    private void m4347jh() {
        this.f3416Z = 2;
        this.f3414Cu = f3399CH.length;
        this.f3400Ai = 0;
        this.f3403CK.m6077fx(0);
    }

    /* renamed from: a */
    private void m4340a(InterfaceC1194x interfaceC1194x, long j2, int i2, int i3) {
        this.f3416Z = 4;
        this.f3414Cu = i2;
        this.f3411CT = interfaceC1194x;
        this.f3412CU = j2;
        this.f3400Ai = i3;
    }

    /* renamed from: ji */
    private void m4348ji() {
        this.f3416Z = 3;
        this.f3414Cu = 0;
    }

    /* renamed from: jj */
    private void m4349jj() {
        this.f3416Z = 1;
        this.f3414Cu = 0;
    }

    /* renamed from: M */
    private void m4337M(C1417y c1417y) {
        byte[] m6079hO = c1417y.m6079hO();
        int m6080il = c1417y.m6080il();
        int m6094pk = c1417y.m6094pk();
        while (m6080il < m6094pk) {
            int i2 = m6080il + 1;
            int i3 = m6079hO[m6080il] & 255;
            if (this.f3405CM == 512 && m4341a((byte) -1, (byte) i3) && (this.f3407CO || m4353n(c1417y, i2 - 2))) {
                this.f3410CS = (i3 & 8) >> 3;
                this.f3406CN = (i3 & 1) == 0;
                if (!this.f3407CO) {
                    m4349jj();
                } else {
                    m4348ji();
                }
                c1417y.m6077fx(i2);
                return;
            }
            int i4 = this.f3405CM;
            int i5 = i3 | i4;
            if (i5 == 329) {
                this.f3405CM = 768;
            } else if (i5 == 511) {
                this.f3405CM = 512;
            } else if (i5 == 836) {
                this.f3405CM = 1024;
            } else if (i5 == 1075) {
                m4347jh();
                c1417y.m6077fx(i2);
                return;
            } else if (i4 != 256) {
                this.f3405CM = 256;
                i2--;
            }
            m6080il = i2;
        }
        c1417y.m6077fx(m6080il);
    }

    /* renamed from: N */
    private void m4338N(C1417y c1417y) {
        if (c1417y.m6093pj() == 0) {
            return;
        }
        this.f3402CJ.f5103tf[0] = c1417y.m6079hO()[c1417y.m6080il()];
        this.f3402CJ.m6056fx(2);
        int m6054bQ = this.f3402CJ.m6054bQ(4);
        int i2 = this.f3409CQ;
        if (i2 != -1 && m6054bQ != i2) {
            m4345jf();
            return;
        }
        if (!this.f3407CO) {
            this.f3407CO = true;
            this.f3408CP = this.f3410CS;
            this.f3409CQ = m6054bQ;
        }
        m4348ji();
    }

    /* renamed from: n */
    private boolean m4353n(C1417y c1417y, int i2) {
        c1417y.m6077fx(i2 + 1);
        if (!m4343b(c1417y, this.f3402CJ.f5103tf, 1)) {
            return false;
        }
        this.f3402CJ.m6056fx(4);
        int m6054bQ = this.f3402CJ.m6054bQ(1);
        int i3 = this.f3408CP;
        if (i3 != -1 && m6054bQ != i3) {
            return false;
        }
        if (this.f3409CQ != -1) {
            if (!m4343b(c1417y, this.f3402CJ.f5103tf, 1)) {
                return true;
            }
            this.f3402CJ.m6056fx(2);
            if (this.f3402CJ.m6054bQ(4) != this.f3409CQ) {
                return false;
            }
            c1417y.m6077fx(i2 + 2);
        }
        if (!m4343b(c1417y, this.f3402CJ.f5103tf, 4)) {
            return true;
        }
        this.f3402CJ.m6056fx(14);
        int m6054bQ2 = this.f3402CJ.m6054bQ(13);
        if (m6054bQ2 < 7) {
            return false;
        }
        byte[] m6079hO = c1417y.m6079hO();
        int m6094pk = c1417y.m6094pk();
        int i4 = i2 + m6054bQ2;
        if (i4 >= m6094pk) {
            return true;
        }
        byte b2 = m6079hO[i4];
        if (b2 == -1) {
            int i5 = i4 + 1;
            if (i5 == m6094pk) {
                return true;
            }
            return m4341a((byte) -1, m6079hO[i5]) && ((m6079hO[i5] & 8) >> 3) == m6054bQ;
        }
        if (b2 != 73) {
            return false;
        }
        int i6 = i4 + 1;
        if (i6 == m6094pk) {
            return true;
        }
        if (m6079hO[i6] != 68) {
            return false;
        }
        int i7 = i4 + 2;
        return i7 == m6094pk || m6079hO[i7] == 51;
    }

    /* renamed from: a */
    private boolean m4341a(byte b2, byte b3) {
        return m4344cu(((b2 & 255) << 8) | (b3 & 255));
    }

    /* renamed from: b */
    private boolean m4343b(C1417y c1417y, byte[] bArr, int i2) {
        if (c1417y.m6093pj() < i2) {
            return false;
        }
        c1417y.m6110r(bArr, 0, i2);
        return true;
    }

    /* renamed from: jk */
    private void m4350jk() {
        this.f3404CL.mo4060c(this.f3403CK, 10);
        this.f3403CK.m6077fx(6);
        m4340a(this.f3404CL, 0L, 10, this.f3403CK.m6084pC() + 10);
    }

    /* renamed from: jl */
    private void m4351jl() throws C0891ai {
        this.f3402CJ.m6056fx(0);
        if (!this.f3419vJ) {
            int m6054bQ = this.f3402CJ.m6054bQ(2) + 1;
            if (m6054bQ != 2) {
                C1409q.m6001h("AdtsReader", "Detected audio object type: " + m6054bQ + ", but assuming AAC LC.");
                m6054bQ = 2;
            }
            this.f3402CJ.m6055bR(5);
            byte[] m2892b = C0910a.m2892b(m6054bQ, this.f3409CQ, this.f3402CJ.m6054bQ(3));
            C0910a.a m2891b = C0910a.m2891b(m2892b);
            C1468v m6702bT = new C1468v.a().m6706g(this.f3413Ct).m6711m(MimeTypes.AUDIO_AAC).m6709k(m2891b.f1949dw).m6691N(m2891b.f1948dL).m6692O(m2891b.f1950js).m6703c(Collections.singletonList(m2892b)).m6708j(this.f3417dq).m6702bT();
            this.f3415Cw = 1024000000 / m6702bT.f5521dM;
            this.f3420wl.mo4061j(m6702bT);
            this.f3419vJ = true;
        } else {
            this.f3402CJ.m6055bR(10);
        }
        this.f3402CJ.m6055bR(4);
        int m6054bQ2 = (this.f3402CJ.m6054bQ(13) - 2) - 5;
        if (this.f3406CN) {
            m6054bQ2 -= 2;
        }
        m4340a(this.f3420wl, this.f3415Cw, 0, m6054bQ2);
    }

    /* renamed from: O */
    private void m4339O(C1417y c1417y) {
        int min = Math.min(c1417y.m6093pj(), this.f3400Ai - this.f3414Cu);
        this.f3411CT.mo4060c(c1417y, min);
        int i2 = this.f3414Cu + min;
        this.f3414Cu = i2;
        int i3 = this.f3400Ai;
        if (i2 == i3) {
            long j2 = this.f3418rJ;
            if (j2 != C7963C.TIME_UNSET) {
                this.f3411CT.mo4058a(j2, 1, i3, 0, null);
                this.f3418rJ += this.f3412CU;
            }
            m4346jg();
        }
    }

    /* renamed from: jm */
    private void m4352jm() {
        C1383a.checkNotNull(this.f3420wl);
        C1392ai.m5848R(this.f3411CT);
        C1392ai.m5848R(this.f3404CL);
    }
}
