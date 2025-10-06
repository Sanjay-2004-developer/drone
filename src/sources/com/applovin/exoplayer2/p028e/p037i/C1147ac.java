package com.applovin.exoplayer2.p028e.p037i;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.core.view.InputDeviceCompat;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.e.i.ac */
/* loaded from: classes.dex */
public final class C1147ac implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f3316vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.i.ac$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4296ih;
            m4296ih = C1147ac.m4296ih();
            return m4296ih;
        }
    };

    /* renamed from: BG */
    private InterfaceC1176j f3317BG;

    /* renamed from: FA */
    private final SparseBooleanArray f3318FA;

    /* renamed from: FB */
    private final SparseBooleanArray f3319FB;

    /* renamed from: FC */
    private final C1146ab f3320FC;

    /* renamed from: FD */
    private C1145aa f3321FD;

    /* renamed from: FE */
    private int f3322FE;

    /* renamed from: FG */
    private boolean f3323FG;

    /* renamed from: FH */
    private boolean f3324FH;

    /* renamed from: FI */
    private InterfaceC1148ad f3325FI;

    /* renamed from: FJ */
    private int f3326FJ;

    /* renamed from: Fp */
    private int f3327Fp;

    /* renamed from: Fq */
    private final int f3328Fq;

    /* renamed from: Fv */
    private final List<C1390ag> f3329Fv;

    /* renamed from: Fw */
    private final C1417y f3330Fw;

    /* renamed from: Fx */
    private final SparseIntArray f3331Fx;

    /* renamed from: Fy */
    private final InterfaceC1148ad.c f3332Fy;

    /* renamed from: Fz */
    private final SparseArray<InterfaceC1148ad> f3333Fz;

    /* renamed from: rm */
    private final int f3334rm;

    /* renamed from: vB */
    private boolean f3335vB;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* renamed from: b */
    static /* synthetic */ int m4286b(C1147ac c1147ac) {
        int i2 = c1147ac.f3322FE;
        c1147ac.f3322FE = i2 + 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4296ih() {
        return new InterfaceC1133h[]{new C1147ac()};
    }

    public C1147ac() {
        this(0);
    }

    public C1147ac(int i2) {
        this(1, i2, 112800);
    }

    public C1147ac(int i2, int i3, int i4) {
        this(i2, new C1390ag(0L), new C1156g(i3), i4);
    }

    public C1147ac(int i2, C1390ag c1390ag, InterfaceC1148ad.c cVar, int i3) {
        this.f3332Fy = (InterfaceC1148ad.c) C1383a.checkNotNull(cVar);
        this.f3328Fq = i3;
        this.f3334rm = i2;
        if (i2 == 1 || i2 == 2) {
            this.f3329Fv = Collections.singletonList(c1390ag);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f3329Fv = arrayList;
            arrayList.add(c1390ag);
        }
        this.f3330Fw = new C1417y(new byte[9400], 0);
        this.f3318FA = new SparseBooleanArray();
        this.f3319FB = new SparseBooleanArray();
        this.f3333Fz = new SparseArray<>();
        this.f3331Fx = new SparseIntArray();
        this.f3320FC = new C1146ab(i3);
        this.f3317BG = InterfaceC1176j.f3661uw;
        this.f3327Fp = -1;
        m4299jx();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        boolean z;
        byte[] m6079hO = this.f3330Fw.m6079hO();
        interfaceC1143i.mo3951c(m6079hO, 0, 940);
        for (int i2 = 0; i2 < 188; i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 5) {
                    z = true;
                    break;
                }
                if (m6079hO[(i3 * Opcodes.NEWARRAY) + i2] != 71) {
                    z = false;
                    break;
                }
                i3++;
            }
            if (z) {
                interfaceC1143i.mo3949bH(i2);
                return true;
            }
        }
        return false;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3317BG = interfaceC1176j;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        C1145aa c1145aa;
        C1383a.checkState(this.f3334rm != 2);
        int size = this.f3329Fv.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1390ag c1390ag = this.f3329Fv.get(i2);
            boolean z = c1390ag.m5837pU() == C7963C.TIME_UNSET;
            if (!z) {
                long m5835pS = c1390ag.m5835pS();
                z = (m5835pS == C7963C.TIME_UNSET || m5835pS == 0 || m5835pS == j3) ? false : true;
            }
            if (z) {
                c1390ag.m5832aI(j3);
            }
        }
        if (j3 != 0 && (c1145aa = this.f3321FD) != null) {
            c1145aa.m3817ag(j3);
        }
        this.f3330Fw.m6069U(0);
        this.f3331Fx.clear();
        for (int i3 = 0; i3 < this.f3333Fz.size(); i3++) {
            this.f3333Fz.valueAt(i3).mo4305jb();
        }
        this.f3326FJ = 0;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        long mo3927if = interfaceC1143i.mo3927if();
        if (this.f3323FG) {
            if (((mo3927if == -1 || this.f3334rm == 2) ? false : true) && !this.f3320FC.m4278jt()) {
                return this.f3320FC.m4276a(interfaceC1143i, c1191u, this.f3327Fp);
            }
            m4285aH(mo3927if);
            if (this.f3324FH) {
                this.f3324FH = false;
                mo3847o(0L, 0L);
                if (interfaceC1143i.mo3926ie() != 0) {
                    c1191u.f3732uc = 0L;
                    return 1;
                }
            }
            C1145aa c1145aa = this.f3321FD;
            if (c1145aa != null && c1145aa.m3821hT()) {
                return this.f3321FD.m3814a(interfaceC1143i, c1191u);
            }
        }
        if (!m4280Z(interfaceC1143i)) {
            return -1;
        }
        int m4298jw = m4298jw();
        int m6094pk = this.f3330Fw.m6094pk();
        if (m4298jw > m6094pk) {
            return 0;
        }
        int m6107px = this.f3330Fw.m6107px();
        if ((8388608 & m6107px) != 0) {
            this.f3330Fw.m6077fx(m4298jw);
            return 0;
        }
        int i2 = ((4194304 & m6107px) != 0 ? 1 : 0) | 0;
        int i3 = (2096896 & m6107px) >> 8;
        boolean z = (m6107px & 32) != 0;
        InterfaceC1148ad interfaceC1148ad = (m6107px & 16) != 0 ? this.f3333Fz.get(i3) : null;
        if (interfaceC1148ad == null) {
            this.f3330Fw.m6077fx(m4298jw);
            return 0;
        }
        if (this.f3334rm != 2) {
            int i4 = m6107px & 15;
            int i5 = this.f3331Fx.get(i3, i4 - 1);
            this.f3331Fx.put(i3, i4);
            if (i5 == i4) {
                this.f3330Fw.m6077fx(m4298jw);
                return 0;
            }
            if (i4 != ((i5 + 1) & 15)) {
                interfaceC1148ad.mo4305jb();
            }
        }
        if (z) {
            int m6098po = this.f3330Fw.m6098po();
            i2 |= (this.f3330Fw.m6098po() & 64) != 0 ? 2 : 0;
            this.f3330Fw.m6078fz(m6098po - 1);
        }
        boolean z2 = this.f3323FG;
        if (m4289cD(i3)) {
            this.f3330Fw.m6074fA(m4298jw);
            interfaceC1148ad.mo4306p(this.f3330Fw, i2);
            this.f3330Fw.m6074fA(m6094pk);
        }
        if (this.f3334rm != 2 && !z2 && this.f3323FG && mo3927if != -1) {
            this.f3324FH = true;
        }
        this.f3330Fw.m6077fx(m4298jw);
        return 0;
    }

    /* renamed from: aH */
    private void m4285aH(long j2) {
        if (this.f3335vB) {
            return;
        }
        this.f3335vB = true;
        if (this.f3320FC.m4277dd() != C7963C.TIME_UNSET) {
            C1145aa c1145aa = new C1145aa(this.f3320FC.m4279jv(), this.f3320FC.m4277dd(), j2, this.f3327Fp, this.f3328Fq);
            this.f3321FD = c1145aa;
            this.f3317BG.mo3929a(c1145aa.m3820hS());
            return;
        }
        this.f3317BG.mo3929a(new InterfaceC1192v.b(this.f3320FC.m4277dd()));
    }

    /* renamed from: Z */
    private boolean m4280Z(InterfaceC1143i interfaceC1143i) throws IOException {
        byte[] m6079hO = this.f3330Fw.m6079hO();
        if (9400 - this.f3330Fw.m6080il() < 188) {
            int m6093pj = this.f3330Fw.m6093pj();
            if (m6093pj > 0) {
                System.arraycopy(m6079hO, this.f3330Fw.m6080il(), m6079hO, 0, m6093pj);
            }
            this.f3330Fw.m6081l(m6079hO, m6093pj);
        }
        while (this.f3330Fw.m6093pj() < 188) {
            int m6094pk = this.f3330Fw.m6094pk();
            int read = interfaceC1143i.read(m6079hO, m6094pk, 9400 - m6094pk);
            if (read == -1) {
                return false;
            }
            this.f3330Fw.m6074fA(m6094pk + read);
        }
        return true;
    }

    /* renamed from: jw */
    private int m4298jw() throws C0891ai {
        int m6080il = this.f3330Fw.m6080il();
        int m6094pk = this.f3330Fw.m6094pk();
        int m4316i = C1149ae.m4316i(this.f3330Fw.m6079hO(), m6080il, m6094pk);
        this.f3330Fw.m6077fx(m4316i);
        int i2 = m4316i + Opcodes.NEWARRAY;
        if (i2 > m6094pk) {
            int i3 = this.f3326FJ + (m4316i - m6080il);
            this.f3326FJ = i3;
            if (this.f3334rm == 2 && i3 > 376) {
                throw C0891ai.m2645c("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f3326FJ = 0;
        }
        return i2;
    }

    /* renamed from: cD */
    private boolean m4289cD(int i2) {
        return this.f3334rm == 2 || this.f3323FG || !this.f3319FB.get(i2, false);
    }

    /* renamed from: jx */
    private void m4299jx() {
        this.f3318FA.clear();
        this.f3333Fz.clear();
        SparseArray<InterfaceC1148ad> mo4308jn = this.f3332Fy.mo4308jn();
        int size = mo4308jn.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f3333Fz.put(mo4308jn.keyAt(i2), mo4308jn.valueAt(i2));
        }
        this.f3333Fz.put(0, new C1174y(new a()));
        this.f3325FI = null;
    }

    /* renamed from: com.applovin.exoplayer2.e.i.ac$a */
    private class a implements InterfaceC1173x {

        /* renamed from: FK */
        private final C1416x f3336FK = new C1416x(new byte[4]);

        @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1173x
        /* renamed from: a */
        public void mo4302a(C1390ag c1390ag, InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        }

        public a() {
        }

        @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1173x
        /* renamed from: K */
        public void mo4301K(C1417y c1417y) {
            if (c1417y.m6098po() == 0 && (c1417y.m6098po() & 128) != 0) {
                c1417y.m6078fz(6);
                int m6093pj = c1417y.m6093pj() / 4;
                for (int i2 = 0; i2 < m6093pj; i2++) {
                    c1417y.m6073f(this.f3336FK, 4);
                    int m6054bQ = this.f3336FK.m6054bQ(16);
                    this.f3336FK.m6055bR(3);
                    if (m6054bQ == 0) {
                        this.f3336FK.m6055bR(13);
                    } else {
                        int m6054bQ2 = this.f3336FK.m6054bQ(13);
                        if (C1147ac.this.f3333Fz.get(m6054bQ2) == null) {
                            C1147ac.this.f3333Fz.put(m6054bQ2, new C1174y(C1147ac.this.new b(m6054bQ2)));
                            C1147ac.m4286b(C1147ac.this);
                        }
                    }
                }
                if (C1147ac.this.f3334rm != 2) {
                    C1147ac.this.f3333Fz.remove(0);
                }
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.i.ac$b */
    private class b implements InterfaceC1173x {

        /* renamed from: FM */
        private final C1416x f3339FM = new C1416x(new byte[5]);

        /* renamed from: FN */
        private final SparseArray<InterfaceC1148ad> f3340FN = new SparseArray<>();

        /* renamed from: FO */
        private final SparseIntArray f3341FO = new SparseIntArray();

        /* renamed from: FP */
        private final int f3342FP;

        @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1173x
        /* renamed from: a */
        public void mo4302a(C1390ag c1390ag, InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        }

        public b(int i2) {
            this.f3342FP = i2;
        }

        @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1173x
        /* renamed from: K */
        public void mo4301K(C1417y c1417y) {
            C1390ag c1390ag;
            if (c1417y.m6098po() != 2) {
                return;
            }
            if (C1147ac.this.f3334rm == 1 || C1147ac.this.f3334rm == 2 || C1147ac.this.f3322FE == 1) {
                c1390ag = (C1390ag) C1147ac.this.f3329Fv.get(0);
            } else {
                c1390ag = new C1390ag(((C1390ag) C1147ac.this.f3329Fv.get(0)).m5835pS());
                C1147ac.this.f3329Fv.add(c1390ag);
            }
            if ((c1417y.m6098po() & 128) == 0) {
                return;
            }
            c1417y.m6078fz(1);
            int m6099pp = c1417y.m6099pp();
            int i2 = 3;
            c1417y.m6078fz(3);
            c1417y.m6073f(this.f3339FM, 2);
            this.f3339FM.m6055bR(3);
            int i3 = 13;
            C1147ac.this.f3327Fp = this.f3339FM.m6054bQ(13);
            c1417y.m6073f(this.f3339FM, 2);
            int i4 = 4;
            this.f3339FM.m6055bR(4);
            c1417y.m6078fz(this.f3339FM.m6054bQ(12));
            if (C1147ac.this.f3334rm == 2 && C1147ac.this.f3325FI == null) {
                InterfaceC1148ad.b bVar = new InterfaceC1148ad.b(21, null, null, C1392ai.ada);
                C1147ac c1147ac = C1147ac.this;
                c1147ac.f3325FI = c1147ac.f3332Fy.mo4307a(21, bVar);
                if (C1147ac.this.f3325FI != null) {
                    C1147ac.this.f3325FI.mo4304a(c1390ag, C1147ac.this.f3317BG, new InterfaceC1148ad.d(m6099pp, 21, 8192));
                }
            }
            this.f3340FN.clear();
            this.f3341FO.clear();
            int m6093pj = c1417y.m6093pj();
            while (m6093pj > 0) {
                c1417y.m6073f(this.f3339FM, 5);
                int m6054bQ = this.f3339FM.m6054bQ(8);
                this.f3339FM.m6055bR(i2);
                int m6054bQ2 = this.f3339FM.m6054bQ(i3);
                this.f3339FM.m6055bR(i4);
                int m6054bQ3 = this.f3339FM.m6054bQ(12);
                InterfaceC1148ad.b m4303s = m4303s(c1417y, m6054bQ3);
                if (m6054bQ == 6 || m6054bQ == 5) {
                    m6054bQ = m4303s.f3349ir;
                }
                m6093pj -= m6054bQ3 + 5;
                int i5 = C1147ac.this.f3334rm == 2 ? m6054bQ : m6054bQ2;
                if (!C1147ac.this.f3318FA.get(i5)) {
                    InterfaceC1148ad mo4307a = (C1147ac.this.f3334rm == 2 && m6054bQ == 21) ? C1147ac.this.f3325FI : C1147ac.this.f3332Fy.mo4307a(m6054bQ, m4303s);
                    if (C1147ac.this.f3334rm != 2 || m6054bQ2 < this.f3341FO.get(i5, 8192)) {
                        this.f3341FO.put(i5, m6054bQ2);
                        this.f3340FN.put(i5, mo4307a);
                    }
                }
                i2 = 3;
                i4 = 4;
                i3 = 13;
            }
            int size = this.f3341FO.size();
            for (int i6 = 0; i6 < size; i6++) {
                int keyAt = this.f3341FO.keyAt(i6);
                int valueAt = this.f3341FO.valueAt(i6);
                C1147ac.this.f3318FA.put(keyAt, true);
                C1147ac.this.f3319FB.put(valueAt, true);
                InterfaceC1148ad valueAt2 = this.f3340FN.valueAt(i6);
                if (valueAt2 != null) {
                    if (valueAt2 != C1147ac.this.f3325FI) {
                        valueAt2.mo4304a(c1390ag, C1147ac.this.f3317BG, new InterfaceC1148ad.d(m6099pp, keyAt, 8192));
                    }
                    C1147ac.this.f3333Fz.put(valueAt, valueAt2);
                }
            }
            if (C1147ac.this.f3334rm == 2) {
                if (C1147ac.this.f3323FG) {
                    return;
                }
                C1147ac.this.f3317BG.mo3930ig();
                C1147ac.this.f3322FE = 0;
                C1147ac.this.f3323FG = true;
                return;
            }
            C1147ac.this.f3333Fz.remove(this.f3342FP);
            C1147ac c1147ac2 = C1147ac.this;
            c1147ac2.f3322FE = c1147ac2.f3334rm == 1 ? 0 : C1147ac.this.f3322FE - 1;
            if (C1147ac.this.f3322FE == 0) {
                C1147ac.this.f3317BG.mo3930ig();
                C1147ac.this.f3323FG = true;
            }
        }

        /* renamed from: s */
        private InterfaceC1148ad.b m4303s(C1417y c1417y, int i2) {
            int m6080il = c1417y.m6080il();
            int i3 = i2 + m6080il;
            int i4 = -1;
            String str = null;
            ArrayList arrayList = null;
            while (c1417y.m6080il() < i3) {
                int m6098po = c1417y.m6098po();
                int m6080il2 = c1417y.m6080il() + c1417y.m6098po();
                if (m6080il2 > i3) {
                    break;
                }
                if (m6098po == 5) {
                    long m6105pv = c1417y.m6105pv();
                    if (m6105pv != 1094921523) {
                        if (m6105pv != 1161904947) {
                            if (m6105pv != 1094921524) {
                                if (m6105pv == 1212503619) {
                                    i4 = 36;
                                }
                            }
                            i4 = Opcodes.IRETURN;
                        }
                        i4 = 135;
                    }
                    i4 = 129;
                } else {
                    if (m6098po != 106) {
                        if (m6098po != 122) {
                            if (m6098po == 127) {
                                if (c1417y.m6098po() != 21) {
                                }
                                i4 = Opcodes.IRETURN;
                            } else if (m6098po == 123) {
                                i4 = 138;
                            } else if (m6098po == 10) {
                                str = c1417y.m6075fB(3).trim();
                            } else if (m6098po == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (c1417y.m6080il() < m6080il2) {
                                    String trim = c1417y.m6075fB(3).trim();
                                    int m6098po2 = c1417y.m6098po();
                                    byte[] bArr = new byte[4];
                                    c1417y.m6110r(bArr, 0, 4);
                                    arrayList2.add(new InterfaceC1148ad.a(trim, m6098po2, bArr));
                                }
                                arrayList = arrayList2;
                                i4 = 89;
                            } else if (m6098po == 111) {
                                i4 = InputDeviceCompat.SOURCE_KEYBOARD;
                            }
                        }
                        i4 = 135;
                    }
                    i4 = 129;
                }
                c1417y.m6078fz(m6080il2 - c1417y.m6080il());
            }
            c1417y.m6077fx(i3);
            return new InterfaceC1148ad.b(i4, str, arrayList, Arrays.copyOfRange(c1417y.m6079hO(), m6080il, i3));
        }
    }
}
