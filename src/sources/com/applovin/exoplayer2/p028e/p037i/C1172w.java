package com.applovin.exoplayer2.p028e.p037i;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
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
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.i.w */
/* loaded from: classes.dex */
public final class C1172w implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f3633vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.i.w$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4445ih;
            m4445ih = C1172w.m4445ih();
            return m4445ih;
        }
    };

    /* renamed from: BG */
    private InterfaceC1176j f3634BG;

    /* renamed from: Fa */
    private final SparseArray<a> f3635Fa;

    /* renamed from: Fb */
    private final C1417y f3636Fb;

    /* renamed from: Fc */
    private final C1171v f3637Fc;

    /* renamed from: Fd */
    private boolean f3638Fd;

    /* renamed from: Fe */
    private boolean f3639Fe;

    /* renamed from: Ff */
    private boolean f3640Ff;

    /* renamed from: Fg */
    private long f3641Fg;

    /* renamed from: Fh */
    private C1170u f3642Fh;

    /* renamed from: vB */
    private boolean f3643vB;

    /* renamed from: zS */
    private final C1390ag f3644zS;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4445ih() {
        return new InterfaceC1133h[]{new C1172w()};
    }

    public C1172w() {
        this(new C1390ag(0L));
    }

    public C1172w(C1390ag c1390ag) {
        this.f3644zS = c1390ag;
        this.f3636Fb = new C1417y(4096);
        this.f3635Fa = new SparseArray<>();
        this.f3637Fc = new C1171v();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        byte[] bArr = new byte[14];
        interfaceC1143i.mo3951c(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC1143i.mo3950bI(bArr[13] & 7);
        interfaceC1143i.mo3951c(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3634BG = interfaceC1176j;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        boolean z = this.f3644zS.m5837pU() == C7963C.TIME_UNSET;
        if (!z) {
            long m5835pS = this.f3644zS.m5835pS();
            z = (m5835pS == C7963C.TIME_UNSET || m5835pS == 0 || m5835pS == j3) ? false : true;
        }
        if (z) {
            this.f3644zS.m5832aI(j3);
        }
        C1170u c1170u = this.f3642Fh;
        if (c1170u != null) {
            c1170u.m3817ag(j3);
        }
        for (int i2 = 0; i2 < this.f3635Fa.size(); i2++) {
            this.f3635Fa.valueAt(i2).m4449jb();
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        InterfaceC1159j interfaceC1159j;
        C1383a.m5792N(this.f3634BG);
        long mo3927if = interfaceC1143i.mo3927if();
        if ((mo3927if != -1) && !this.f3637Fc.m4442jt()) {
            return this.f3637Fc.m4441j(interfaceC1143i, c1191u);
        }
        m4444aH(mo3927if);
        C1170u c1170u = this.f3642Fh;
        if (c1170u != null && c1170u.m3821hT()) {
            return this.f3642Fh.m3814a(interfaceC1143i, c1191u);
        }
        interfaceC1143i.mo3953ic();
        long mo3925id = mo3927if != -1 ? mo3927if - interfaceC1143i.mo3925id() : -1L;
        if ((mo3925id != -1 && mo3925id < 4) || !interfaceC1143i.mo3947b(this.f3636Fb.m6079hO(), 0, 4, true)) {
            return -1;
        }
        this.f3636Fb.m6077fx(0);
        int m6107px = this.f3636Fb.m6107px();
        if (m6107px == 441) {
            return -1;
        }
        if (m6107px == 442) {
            interfaceC1143i.mo3951c(this.f3636Fb.m6079hO(), 0, 10);
            this.f3636Fb.m6077fx(9);
            interfaceC1143i.mo3949bH((this.f3636Fb.m6098po() & 7) + 14);
            return 0;
        }
        if (m6107px == 443) {
            interfaceC1143i.mo3951c(this.f3636Fb.m6079hO(), 0, 2);
            this.f3636Fb.m6077fx(0);
            interfaceC1143i.mo3949bH(this.f3636Fb.m6099pp() + 6);
            return 0;
        }
        if (((m6107px & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            interfaceC1143i.mo3949bH(1);
            return 0;
        }
        int i2 = m6107px & 255;
        a aVar = this.f3635Fa.get(i2);
        if (!this.f3638Fd) {
            if (aVar == null) {
                if (i2 == 189) {
                    interfaceC1159j = new C1151b();
                    this.f3639Fe = true;
                    this.f3641Fg = interfaceC1143i.mo3926ie();
                } else if ((i2 & 224) == 192) {
                    interfaceC1159j = new C1166q();
                    this.f3639Fe = true;
                    this.f3641Fg = interfaceC1143i.mo3926ie();
                } else if ((i2 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    interfaceC1159j = new C1160k();
                    this.f3640Ff = true;
                    this.f3641Fg = interfaceC1143i.mo3926ie();
                } else {
                    interfaceC1159j = null;
                }
                if (interfaceC1159j != null) {
                    interfaceC1159j.mo4323a(this.f3634BG, new InterfaceC1148ad.d(i2, 256));
                    aVar = new a(interfaceC1159j, this.f3644zS);
                    this.f3635Fa.put(i2, aVar);
                }
            }
            if (interfaceC1143i.mo3926ie() > ((this.f3639Fe && this.f3640Ff) ? this.f3641Fg + 8192 : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f3638Fd = true;
                this.f3634BG.mo3930ig();
            }
        }
        interfaceC1143i.mo3951c(this.f3636Fb.m6079hO(), 0, 2);
        this.f3636Fb.m6077fx(0);
        int m6099pp = this.f3636Fb.m6099pp() + 6;
        if (aVar == null) {
            interfaceC1143i.mo3949bH(m6099pp);
        } else {
            this.f3636Fb.m6069U(m6099pp);
            interfaceC1143i.mo3944a(this.f3636Fb.m6079hO(), 0, m6099pp);
            this.f3636Fb.m6077fx(6);
            aVar.m4448K(this.f3636Fb);
            C1417y c1417y = this.f3636Fb;
            c1417y.m6074fA(c1417y.m6095pl());
        }
        return 0;
    }

    /* renamed from: aH */
    private void m4444aH(long j2) {
        if (this.f3643vB) {
            return;
        }
        this.f3643vB = true;
        if (this.f3637Fc.m4440dd() != C7963C.TIME_UNSET) {
            C1170u c1170u = new C1170u(this.f3637Fc.m4443ju(), this.f3637Fc.m4440dd(), j2);
            this.f3642Fh = c1170u;
            this.f3634BG.mo3929a(c1170u.m3820hS());
            return;
        }
        this.f3634BG.mo3929a(new InterfaceC1192v.b(this.f3637Fc.m4440dd()));
    }

    /* renamed from: com.applovin.exoplayer2.e.i.w$a */
    private static final class a {

        /* renamed from: EN */
        private final C1416x f3645EN = new C1416x(new byte[64]);

        /* renamed from: EO */
        private boolean f3646EO;

        /* renamed from: EP */
        private boolean f3647EP;

        /* renamed from: EQ */
        private boolean f3648EQ;

        /* renamed from: ER */
        private int f3649ER;

        /* renamed from: Fi */
        private final InterfaceC1159j f3650Fi;

        /* renamed from: rJ */
        private long f3651rJ;

        /* renamed from: zS */
        private final C1390ag f3652zS;

        public a(InterfaceC1159j interfaceC1159j, C1390ag c1390ag) {
            this.f3650Fi = interfaceC1159j;
            this.f3652zS = c1390ag;
        }

        /* renamed from: jb */
        public void m4449jb() {
            this.f3648EQ = false;
            this.f3650Fi.mo4325jb();
        }

        /* renamed from: K */
        public void m4448K(C1417y c1417y) throws C0891ai {
            c1417y.m6110r(this.f3645EN.f5103tf, 0, 3);
            this.f3645EN.m6056fx(0);
            m4446jd();
            c1417y.m6110r(this.f3645EN.f5103tf, 0, this.f3649ER);
            this.f3645EN.m6056fx(0);
            m4447js();
            this.f3650Fi.mo4324e(this.f3651rJ, 4);
            this.f3650Fi.mo4322K(c1417y);
            this.f3650Fi.mo4326jc();
        }

        /* renamed from: jd */
        private void m4446jd() {
            this.f3645EN.m6055bR(8);
            this.f3646EO = this.f3645EN.m6059ik();
            this.f3647EP = this.f3645EN.m6059ik();
            this.f3645EN.m6055bR(6);
            this.f3649ER = this.f3645EN.m6054bQ(8);
        }

        /* renamed from: js */
        private void m4447js() {
            this.f3651rJ = 0L;
            if (this.f3646EO) {
                this.f3645EN.m6055bR(4);
                this.f3645EN.m6055bR(1);
                this.f3645EN.m6055bR(1);
                long m6054bQ = (this.f3645EN.m6054bQ(3) << 30) | (this.f3645EN.m6054bQ(15) << 15) | this.f3645EN.m6054bQ(15);
                this.f3645EN.m6055bR(1);
                if (!this.f3648EQ && this.f3647EP) {
                    this.f3645EN.m6055bR(4);
                    this.f3645EN.m6055bR(1);
                    this.f3645EN.m6055bR(1);
                    this.f3645EN.m6055bR(1);
                    this.f3652zS.m5833br((this.f3645EN.m6054bQ(3) << 30) | (this.f3645EN.m6054bQ(15) << 15) | this.f3645EN.m6054bQ(15));
                    this.f3648EQ = true;
                }
                this.f3651rJ = this.f3652zS.m5833br(m6054bQ);
            }
        }
    }
}
