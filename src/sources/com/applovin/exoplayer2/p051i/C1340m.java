package com.applovin.exoplayer2.p051i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.AbstractC1085e;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.C1469w;
import com.applovin.exoplayer2.InterfaceC0901as;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1413u;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.m */
/* loaded from: classes.dex */
public final class C1340m extends AbstractC1085e implements Handler.Callback {

    /* renamed from: IF */
    private boolean f4743IF;

    /* renamed from: IG */
    private boolean f4744IG;

    /* renamed from: Jd */
    private final Handler f4745Jd;

    /* renamed from: OA */
    private InterfaceC1315g f4746OA;

    /* renamed from: OB */
    private C1337j f4747OB;

    /* renamed from: OC */
    private AbstractC1338k f4748OC;

    /* renamed from: OD */
    private AbstractC1338k f4749OD;

    /* renamed from: OE */
    private int f4750OE;

    /* renamed from: OF */
    private long f4751OF;

    /* renamed from: Ov */
    private final InterfaceC1339l f4752Ov;

    /* renamed from: Ow */
    private final InterfaceC1327i f4753Ow;

    /* renamed from: Ox */
    private boolean f4754Ox;

    /* renamed from: Oy */
    private int f4755Oy;

    /* renamed from: Oz */
    private C1468v f4756Oz;

    /* renamed from: W */
    private final C1469w f4757W;

    @Override // com.applovin.exoplayer2.InterfaceC0900ar, com.applovin.exoplayer2.InterfaceC0901as
    public String getName() {
        return "TextRenderer";
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    public boolean isReady() {
        return true;
    }

    public C1340m(InterfaceC1339l interfaceC1339l, Looper looper) {
        this(interfaceC1339l, looper, InterfaceC1327i.f4685Ot);
    }

    public C1340m(InterfaceC1339l interfaceC1339l, Looper looper, InterfaceC1327i interfaceC1327i) {
        super(3);
        this.f4752Ov = (InterfaceC1339l) C1383a.checkNotNull(interfaceC1339l);
        this.f4745Jd = looper == null ? null : C1392ai.m5881b(looper, this);
        this.f4753Ow = interfaceC1327i;
        this.f4757W = new C1469w();
        this.f4751OF = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0901as
    /* renamed from: b */
    public int mo2775b(C1468v c1468v) {
        if (this.f4753Ow.mo5421d(c1468v)) {
            return InterfaceC0901as.CC.m2777ae(c1468v.f5526dR == 0 ? 4 : 2);
        }
        if (C1413u.m6015aY(c1468v.f5539dz)) {
            return InterfaceC0901as.CC.m2777ae(1);
        }
        return InterfaceC0901as.CC.m2777ae(0);
    }

    /* renamed from: bg */
    public void m5520bg(long j2) {
        C1383a.checkState(mo2760U());
        this.f4751OF = j2;
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3806a(C1468v[] c1468vArr, long j2, long j3) {
        this.f4756Oz = c1468vArr[0];
        if (this.f4746OA != null) {
            this.f4755Oy = 1;
        } else {
            m5516mc();
        }
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3118a(long j2, boolean z) {
        m5519mf();
        this.f4743IF = false;
        this.f4744IG = false;
        this.f4751OF = C7963C.TIME_UNSET;
        if (this.f4755Oy != 0) {
            m5517md();
        } else {
            m5514ma();
            ((InterfaceC1315g) C1383a.checkNotNull(this.f4746OA)).mo3270dI();
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: g */
    public void mo2770g(long j2, long j3) {
        boolean z;
        if (mo2760U()) {
            long j4 = this.f4751OF;
            if (j4 != C7963C.TIME_UNSET && j2 >= j4) {
                m5514ma();
                this.f4744IG = true;
            }
        }
        if (this.f4744IG) {
            return;
        }
        if (this.f4749OD == null) {
            ((InterfaceC1315g) C1383a.checkNotNull(this.f4746OA)).mo5186bd(j2);
            try {
                this.f4749OD = ((InterfaceC1315g) C1383a.checkNotNull(this.f4746OA)).mo3272hd();
            } catch (C1324h e2) {
                m5511a(e2);
                return;
            }
        }
        if (mo2755P() != 2) {
            return;
        }
        if (this.f4748OC != null) {
            long m5518me = m5518me();
            z = false;
            while (m5518me <= j2) {
                this.f4750OE++;
                m5518me = m5518me();
                z = true;
            }
        } else {
            z = false;
        }
        AbstractC1338k abstractC1338k = this.f4749OD;
        if (abstractC1338k != null) {
            if (abstractC1338k.m3261gY()) {
                if (!z && m5518me() == Long.MAX_VALUE) {
                    if (this.f4755Oy == 2) {
                        m5517md();
                    } else {
                        m5514ma();
                        this.f4744IG = true;
                    }
                }
            } else if (abstractC1338k.f2315rJ <= j2) {
                AbstractC1338k abstractC1338k2 = this.f4748OC;
                if (abstractC1338k2 != null) {
                    abstractC1338k2.release();
                }
                this.f4750OE = abstractC1338k.mo5266be(j2);
                this.f4748OC = abstractC1338k;
                this.f4749OD = null;
                z = true;
            }
        }
        if (z) {
            C1383a.checkNotNull(this.f4748OC);
            m5512k(this.f4748OC.mo5267bf(j2));
        }
        if (this.f4755Oy == 2) {
            return;
        }
        while (!this.f4743IF) {
            try {
                C1337j c1337j = this.f4747OB;
                if (c1337j == null) {
                    c1337j = ((InterfaceC1315g) C1383a.checkNotNull(this.f4746OA)).mo3271hc();
                    if (c1337j == null) {
                        return;
                    } else {
                        this.f4747OB = c1337j;
                    }
                }
                if (this.f4755Oy == 1) {
                    c1337j.m3256bs(4);
                    ((InterfaceC1315g) C1383a.checkNotNull(this.f4746OA)).mo3269D(c1337j);
                    this.f4747OB = null;
                    this.f4755Oy = 2;
                    return;
                }
                int a2 = m3803a(this.f4757W, c1337j, 0);
                if (a2 == -4) {
                    if (c1337j.m3261gY()) {
                        this.f4743IF = true;
                        this.f4754Ox = false;
                    } else {
                        C1468v c1468v = this.f4757W.f5570dU;
                        if (c1468v == null) {
                            return;
                        }
                        c1337j.f4740dD = c1468v.f5512dD;
                        c1337j.m3281hh();
                        this.f4754Ox &= !c1337j.m3262gZ();
                    }
                    if (!this.f4754Ox) {
                        ((InterfaceC1315g) C1383a.checkNotNull(this.f4746OA)).mo3269D(c1337j);
                        this.f4747OB = null;
                    }
                } else if (a2 == -3) {
                    return;
                }
            } catch (C1324h e3) {
                m5511a(e3);
                return;
            }
        }
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ac */
    protected void mo3126ac() {
        this.f4756Oz = null;
        this.f4751OF = C7963C.TIME_UNSET;
        m5519mf();
        m5515mb();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: cR */
    public boolean mo2768cR() {
        return this.f4744IG;
    }

    /* renamed from: ma */
    private void m5514ma() {
        this.f4747OB = null;
        this.f4750OE = -1;
        AbstractC1338k abstractC1338k = this.f4748OC;
        if (abstractC1338k != null) {
            abstractC1338k.release();
            this.f4748OC = null;
        }
        AbstractC1338k abstractC1338k2 = this.f4749OD;
        if (abstractC1338k2 != null) {
            abstractC1338k2.release();
            this.f4749OD = null;
        }
    }

    /* renamed from: mb */
    private void m5515mb() {
        m5514ma();
        ((InterfaceC1315g) C1383a.checkNotNull(this.f4746OA)).release();
        this.f4746OA = null;
        this.f4755Oy = 0;
    }

    /* renamed from: mc */
    private void m5516mc() {
        this.f4754Ox = true;
        this.f4746OA = this.f4753Ow.mo5422x((C1468v) C1383a.checkNotNull(this.f4756Oz));
    }

    /* renamed from: md */
    private void m5517md() {
        m5515mb();
        m5516mc();
    }

    /* renamed from: me */
    private long m5518me() {
        if (this.f4750OE == -1) {
            return Long.MAX_VALUE;
        }
        C1383a.checkNotNull(this.f4748OC);
        if (this.f4750OE >= this.f4748OC.mo5269lX()) {
            return Long.MAX_VALUE;
        }
        return this.f4748OC.mo5268ej(this.f4750OE);
    }

    /* renamed from: k */
    private void m5512k(List<C1289a> list) {
        Handler handler = this.f4745Jd;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m5513l(list);
        }
    }

    /* renamed from: mf */
    private void m5519mf() {
        m5512k(Collections.emptyList());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m5513l((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: l */
    private void m5513l(List<C1289a> list) {
        this.f4752Ov.mo2864e(list);
    }

    /* renamed from: a */
    private void m5511a(C1324h c1324h) {
        C1409q.m5997c("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f4756Oz, c1324h);
        m5519mf();
        m5517md();
    }
}
