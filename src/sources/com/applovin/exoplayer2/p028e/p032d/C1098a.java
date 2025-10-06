package com.applovin.exoplayer2.p028e.p032d;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.p035g.C1125g;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p046f.C1242b;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.d.a */
/* loaded from: classes.dex */
public final class C1098a implements InterfaceC1133h {

    /* renamed from: Z */
    private int f2841Z;

    /* renamed from: vG */
    private InterfaceC1176j f2843vG;

    /* renamed from: wr */
    private int f2844wr;

    /* renamed from: ws */
    private int f2845ws;

    /* renamed from: wu */
    private C1242b f2847wu;

    /* renamed from: wv */
    private InterfaceC1143i f2848wv;

    /* renamed from: ww */
    private C1100c f2849ww;

    /* renamed from: wx */
    private C1125g f2850wx;

    /* renamed from: uO */
    private final C1417y f2842uO = new C1417y(6);

    /* renamed from: wt */
    private long f2846wt = -1;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        if (m3918s(interfaceC1143i) != 65496) {
            return false;
        }
        int m3918s = m3918s(interfaceC1143i);
        this.f2844wr = m3918s;
        if (m3918s == 65504) {
            m3919t(interfaceC1143i);
            this.f2844wr = m3918s(interfaceC1143i);
        }
        if (this.f2844wr != 65505) {
            return false;
        }
        interfaceC1143i.mo3950bI(2);
        this.f2842uO.m6069U(6);
        interfaceC1143i.mo3951c(this.f2842uO.m6079hO(), 0, 6);
        return this.f2842uO.m6105pv() == 1165519206 && this.f2842uO.m6099pp() == 0;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f2843vG = interfaceC1176j;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        int i2 = this.f2841Z;
        if (i2 == 0) {
            m3920u(interfaceC1143i);
            return 0;
        }
        if (i2 == 1) {
            m3921v(interfaceC1143i);
            return 0;
        }
        if (i2 == 2) {
            m3922w(interfaceC1143i);
            return 0;
        }
        if (i2 == 4) {
            long mo3926ie = interfaceC1143i.mo3926ie();
            long j2 = this.f2846wt;
            if (mo3926ie != j2) {
                c1191u.f3732uc = j2;
                return 1;
            }
            m3923x(interfaceC1143i);
            return 0;
        }
        if (i2 != 5) {
            if (i2 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f2849ww == null || interfaceC1143i != this.f2848wv) {
            this.f2848wv = interfaceC1143i;
            this.f2849ww = new C1100c(interfaceC1143i, this.f2846wt);
        }
        int mo3846b = ((C1125g) C1383a.checkNotNull(this.f2850wx)).mo3846b(this.f2849ww, c1191u);
        if (mo3846b == 1) {
            c1191u.f3732uc += this.f2846wt;
        }
        return mo3846b;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        if (j2 == 0) {
            this.f2841Z = 0;
            this.f2850wx = null;
        } else if (this.f2841Z == 5) {
            ((C1125g) C1383a.checkNotNull(this.f2850wx)).mo3847o(j2, j3);
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
        C1125g c1125g = this.f2850wx;
        if (c1125g != null) {
            c1125g.release();
        }
    }

    /* renamed from: s */
    private int m3918s(InterfaceC1143i interfaceC1143i) throws IOException {
        this.f2842uO.m6069U(2);
        interfaceC1143i.mo3951c(this.f2842uO.m6079hO(), 0, 2);
        return this.f2842uO.m6099pp();
    }

    /* renamed from: t */
    private void m3919t(InterfaceC1143i interfaceC1143i) throws IOException {
        this.f2842uO.m6069U(2);
        interfaceC1143i.mo3951c(this.f2842uO.m6079hO(), 0, 2);
        interfaceC1143i.mo3950bI(this.f2842uO.m6099pp() - 2);
    }

    /* renamed from: u */
    private void m3920u(InterfaceC1143i interfaceC1143i) throws IOException {
        this.f2842uO.m6069U(2);
        interfaceC1143i.mo3944a(this.f2842uO.m6079hO(), 0, 2);
        int m6099pp = this.f2842uO.m6099pp();
        this.f2844wr = m6099pp;
        if (m6099pp == 65498) {
            if (this.f2846wt != -1) {
                this.f2841Z = 4;
                return;
            } else {
                m3917iv();
                return;
            }
        }
        if ((m6099pp < 65488 || m6099pp > 65497) && m6099pp != 65281) {
            this.f2841Z = 1;
        }
    }

    /* renamed from: v */
    private void m3921v(InterfaceC1143i interfaceC1143i) throws IOException {
        this.f2842uO.m6069U(2);
        interfaceC1143i.mo3944a(this.f2842uO.m6079hO(), 0, 2);
        this.f2845ws = this.f2842uO.m6099pp() - 2;
        this.f2841Z = 2;
    }

    /* renamed from: w */
    private void m3922w(InterfaceC1143i interfaceC1143i) throws IOException {
        String m6090pI;
        if (this.f2844wr == 65505) {
            C1417y c1417y = new C1417y(this.f2845ws);
            interfaceC1143i.mo3944a(c1417y.m6079hO(), 0, this.f2845ws);
            if (this.f2847wu == null && "http://ns.adobe.com/xap/1.0/".equals(c1417y.m6090pI()) && (m6090pI = c1417y.m6090pI()) != null) {
                C1242b m3915c = m3915c(m6090pI, interfaceC1143i.mo3927if());
                this.f2847wu = m3915c;
                if (m3915c != null) {
                    this.f2846wt = m3915c.f4027Kg;
                }
            }
        } else {
            interfaceC1143i.mo3949bH(this.f2845ws);
        }
        this.f2841Z = 0;
    }

    /* renamed from: x */
    private void m3923x(InterfaceC1143i interfaceC1143i) throws IOException {
        if (!interfaceC1143i.mo3947b(this.f2842uO.m6079hO(), 0, 1, true)) {
            m3917iv();
            return;
        }
        interfaceC1143i.mo3953ic();
        if (this.f2850wx == null) {
            this.f2850wx = new C1125g();
        }
        C1100c c1100c = new C1100c(interfaceC1143i, this.f2846wt);
        this.f2849ww = c1100c;
        if (this.f2850wx.mo3845a(c1100c)) {
            this.f2850wx.mo3844a(new C1101d(this.f2846wt, (InterfaceC1176j) C1383a.checkNotNull(this.f2843vG)));
            m3916iu();
        } else {
            m3917iv();
        }
    }

    /* renamed from: iu */
    private void m3916iu() {
        m3914a((C1212a.a) C1383a.checkNotNull(this.f2847wu));
        this.f2841Z = 5;
    }

    /* renamed from: iv */
    private void m3917iv() {
        m3914a(new C1212a.a[0]);
        ((InterfaceC1176j) C1383a.checkNotNull(this.f2843vG)).mo3930ig();
        this.f2843vG.mo3929a(new InterfaceC1192v.b(C7963C.TIME_UNSET));
        this.f2841Z = 6;
    }

    /* renamed from: a */
    private void m3914a(C1212a.a... aVarArr) {
        ((InterfaceC1176j) C1383a.checkNotNull(this.f2843vG)).mo3931y(1024, 4).mo4061j(new C1468v.a().m6710l("image/jpeg").m6701b(new C1212a(aVarArr)).m6702bT());
    }

    /* renamed from: c */
    private static C1242b m3915c(String str, long j2) throws IOException {
        C1099b m3932E;
        if (j2 == -1 || (m3932E = C1102e.m3932E(str)) == null) {
            return null;
        }
        return m3932E.m3924ao(j2);
    }
}
