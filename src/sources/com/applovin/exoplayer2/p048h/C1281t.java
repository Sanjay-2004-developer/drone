package com.applovin.exoplayer2.p048h;

import android.net.Uri;
import android.os.Handler;
import androidx.work.WorkRequest;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C0904av;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.C1469w;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p027d.InterfaceC1071h;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p044d.C1224b;
import com.applovin.exoplayer2.p048h.C1270i;
import com.applovin.exoplayer2.p048h.C1284w;
import com.applovin.exoplayer2.p048h.InterfaceC1275n;
import com.applovin.exoplayer2.p048h.InterfaceC1278q;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p062k.C1367l;
import com.applovin.exoplayer2.p062k.C1378w;
import com.applovin.exoplayer2.p062k.C1381z;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p062k.InterfaceC1364i;
import com.applovin.exoplayer2.p062k.InterfaceC1377v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1399g;
import com.applovin.exoplayer2.p063l.C1413u;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.h.t */
/* loaded from: classes.dex */
final class C1281t implements InterfaceC1176j, InterfaceC1275n, C1284w.c, C1378w.a<a>, C1378w.e {

    /* renamed from: LP */
    private static final Map<String, String> f4215LP = m5045lm();

    /* renamed from: LQ */
    private static final C1468v f4216LQ = new C1468v.a().m6706g("icy").m6711m("application/x-icy").m6702bT();

    /* renamed from: KS */
    private InterfaceC1275n.a f4217KS;

    /* renamed from: LR */
    private final InterfaceC1364i f4218LR;

    /* renamed from: LS */
    private final InterfaceC1071h f4219LS;

    /* renamed from: LT */
    private final b f4220LT;

    /* renamed from: LU */
    private final long f4221LU;

    /* renamed from: LW */
    private final InterfaceC1280s f4223LW;

    /* renamed from: Lu */
    private final InterfaceC1357b f4227Lu;

    /* renamed from: Ma */
    private C1224b f4228Ma;

    /* renamed from: Md */
    private boolean f4231Md;

    /* renamed from: Me */
    private boolean f4232Me;

    /* renamed from: Mf */
    private e f4233Mf;

    /* renamed from: Mg */
    private boolean f4234Mg;

    /* renamed from: Mh */
    private boolean f4235Mh;

    /* renamed from: Mi */
    private int f4236Mi;

    /* renamed from: Mj */
    private long f4237Mj;

    /* renamed from: Ml */
    private boolean f4239Ml;

    /* renamed from: Mm */
    private int f4240Mm;

    /* renamed from: Mn */
    private boolean f4241Mn;

    /* renamed from: cw */
    private boolean f4242cw;

    /* renamed from: ef */
    private final Uri f4243ef;

    /* renamed from: eo */
    private final String f4244eo;

    /* renamed from: fX */
    private final InterfaceC1278q.a f4246fX;

    /* renamed from: fY */
    private final InterfaceC1070g.a f4247fY;

    /* renamed from: fv */
    private boolean f4248fv;

    /* renamed from: iO */
    private boolean f4250iO;

    /* renamed from: sm */
    private final InterfaceC1377v f4252sm;

    /* renamed from: vI */
    private InterfaceC1192v f4253vI;

    /* renamed from: LV */
    private final C1378w f4222LV = new C1378w("ProgressiveMediaPeriod");

    /* renamed from: LX */
    private final C1399g f4224LX = new C1399g();

    /* renamed from: LY */
    private final Runnable f4225LY = new Runnable() { // from class: com.applovin.exoplayer2.h.t$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            C1281t.this.m5039lg();
        }
    };

    /* renamed from: LZ */
    private final Runnable f4226LZ = new Runnable() { // from class: com.applovin.exoplayer2.h.t$$ExternalSyntheticLambda2
        @Override // java.lang.Runnable
        public final void run() {
            C1281t.this.m5046ln();
        }
    };

    /* renamed from: jS */
    private final Handler f4251jS = C1392ai.m5918pX();

    /* renamed from: Mc */
    private d[] f4230Mc = new d[0];

    /* renamed from: Mb */
    private C1284w[] f4229Mb = new C1284w[0];

    /* renamed from: Mk */
    private long f4238Mk = C7963C.TIME_UNSET;

    /* renamed from: wC */
    private long f4254wC = -1;

    /* renamed from: fH */
    private long f4245fH = C7963C.TIME_UNSET;

    /* renamed from: gn */
    private int f4249gn = 1;

    /* renamed from: com.applovin.exoplayer2.h.t$b */
    interface b {
        /* renamed from: a */
        void mo5070a(long j2, boolean z, boolean z2);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: t */
    public void mo4957t(long j2) {
    }

    public C1281t(Uri uri, InterfaceC1364i interfaceC1364i, InterfaceC1280s interfaceC1280s, InterfaceC1071h interfaceC1071h, InterfaceC1070g.a aVar, InterfaceC1377v interfaceC1377v, InterfaceC1278q.a aVar2, b bVar, InterfaceC1357b interfaceC1357b, String str, int i2) {
        this.f4243ef = uri;
        this.f4218LR = interfaceC1364i;
        this.f4219LS = interfaceC1071h;
        this.f4247fY = aVar;
        this.f4252sm = interfaceC1377v;
        this.f4246fX = aVar2;
        this.f4220LT = bVar;
        this.f4227Lu = interfaceC1357b;
        this.f4244eo = str;
        this.f4221LU = i2;
        this.f4223LW = interfaceC1280s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ln */
    public /* synthetic */ void m5046ln() {
        if (this.f4242cw) {
            return;
        }
        ((InterfaceC1275n.a) C1383a.checkNotNull(this.f4217KS)).mo4945a((InterfaceC1275n.a) this);
    }

    public void release() {
        if (this.f4248fv) {
            for (C1284w c1284w : this.f4229Mb) {
                c1284w.m5129lx();
            }
        }
        this.f4222LV.m5764a(this);
        this.f4251jS.removeCallbacksAndMessages(null);
        this.f4217KS = null;
        this.f4242cw = true;
    }

    @Override // com.applovin.exoplayer2.p062k.C1378w.e
    /* renamed from: ld */
    public void mo5057ld() {
        for (C1284w c1284w : this.f4229Mb) {
            c1284w.release();
        }
        this.f4223LW.release();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: a */
    public void mo4943a(InterfaceC1275n.a aVar, long j2) {
        this.f4217KS = aVar;
        this.f4224LX.m5950oN();
        m5040lh();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: kM */
    public void mo4953kM() throws IOException {
        m5056kR();
        if (this.f4241Mn && !this.f4248fv) {
            throw C0891ai.m2645c("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: cj */
    public C1259ad mo4951cj() {
        m5044ll();
        return this.f4233Mf.f4273Mw;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: a */
    public long mo4942a(InterfaceC1345d[] interfaceC1345dArr, boolean[] zArr, InterfaceC1285x[] interfaceC1285xArr, boolean[] zArr2, long j2) {
        InterfaceC1345d interfaceC1345d;
        m5044ll();
        C1259ad c1259ad = this.f4233Mf.f4273Mw;
        boolean[] zArr3 = this.f4233Mf.f4275My;
        int i2 = this.f4236Mi;
        int i3 = 0;
        for (int i4 = 0; i4 < interfaceC1345dArr.length; i4++) {
            InterfaceC1285x interfaceC1285x = interfaceC1285xArr[i4];
            if (interfaceC1285x != null && (interfaceC1345dArr[i4] == null || !zArr[i4])) {
                int i5 = ((c) interfaceC1285x).track;
                C1383a.checkState(zArr3[i5]);
                this.f4236Mi--;
                zArr3[i5] = false;
                interfaceC1285xArr[i4] = null;
            }
        }
        boolean z = !this.f4234Mg ? j2 == 0 : i2 != 0;
        for (int i6 = 0; i6 < interfaceC1345dArr.length; i6++) {
            if (interfaceC1285xArr[i6] == null && (interfaceC1345d = interfaceC1345dArr[i6]) != null) {
                C1383a.checkState(interfaceC1345d.mo5536kD() == 1);
                C1383a.checkState(interfaceC1345d.mo5535eP(0) == 0);
                int m4932a = c1259ad.m4932a(interfaceC1345d.mo5537nf());
                C1383a.checkState(!zArr3[m4932a]);
                this.f4236Mi++;
                zArr3[m4932a] = true;
                interfaceC1285xArr[i6] = new c(m4932a);
                zArr2[i6] = true;
                if (!z) {
                    C1284w c1284w = this.f4229Mb[m4932a];
                    z = (c1284w.m5121e(j2, true) || c1284w.m5130ly() == 0) ? false : true;
                }
            }
        }
        if (this.f4236Mi == 0) {
            this.f4239Ml = false;
            this.f4235Mh = false;
            if (this.f4222LV.m5766kO()) {
                C1284w[] c1284wArr = this.f4229Mb;
                int length = c1284wArr.length;
                while (i3 < length) {
                    c1284wArr[i3].m5126lC();
                    i3++;
                }
                this.f4222LV.m5768oB();
            } else {
                C1284w[] c1284wArr2 = this.f4229Mb;
                int length2 = c1284wArr2.length;
                while (i3 < length2) {
                    c1284wArr2[i3].m5114Y();
                    i3++;
                }
            }
        } else if (z) {
            j2 = mo4946aQ(j2);
            while (i3 < interfaceC1285xArr.length) {
                if (interfaceC1285xArr[i3] != null) {
                    zArr2[i3] = true;
                }
                i3++;
            }
        }
        this.f4234Mg = true;
        return j2;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: d */
    public void mo4952d(long j2, boolean z) {
        m5044ll();
        if (m5043lk()) {
            return;
        }
        boolean[] zArr = this.f4233Mf.f4275My;
        int length = this.f4229Mb.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f4229Mb[i2].m5117b(j2, z, zArr[i2]);
        }
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: aR */
    public boolean mo4947aR(long j2) {
        if (this.f4241Mn || this.f4222LV.m5769oz() || this.f4239Ml) {
            return false;
        }
        if (this.f4248fv && this.f4236Mi == 0) {
            return false;
        }
        boolean m5950oN = this.f4224LX.m5950oN();
        if (this.f4222LV.m5766kO()) {
            return m5950oN;
        }
        m5040lh();
        return true;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: kO */
    public boolean mo4955kO() {
        return this.f4222LV.m5766kO() && this.f4224LX.m5949hB();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: ch */
    public long mo4950ch() {
        if (this.f4236Mi == 0) {
            return Long.MIN_VALUE;
        }
        return mo4949cg();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: kN */
    public long mo4954kN() {
        if (!this.f4235Mh) {
            return C7963C.TIME_UNSET;
        }
        if (!this.f4241Mn && m5041li() <= this.f4240Mm) {
            return C7963C.TIME_UNSET;
        }
        this.f4235Mh = false;
        return this.f4237Mj;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: cg */
    public long mo4949cg() {
        long j2;
        m5044ll();
        boolean[] zArr = this.f4233Mf.f4274Mx;
        if (this.f4241Mn) {
            return Long.MIN_VALUE;
        }
        if (m5043lk()) {
            return this.f4238Mk;
        }
        if (this.f4232Me) {
            int length = this.f4229Mb.length;
            j2 = Long.MAX_VALUE;
            for (int i2 = 0; i2 < length; i2++) {
                if (zArr[i2] && !this.f4229Mb[i2].m5125lB()) {
                    j2 = Math.min(j2, this.f4229Mb[i2].m5127lj());
                }
            }
        } else {
            j2 = Long.MAX_VALUE;
        }
        if (j2 == Long.MAX_VALUE) {
            j2 = m5042lj();
        }
        return j2 == Long.MIN_VALUE ? this.f4237Mj : j2;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: aQ */
    public long mo4946aQ(long j2) {
        m5044ll();
        boolean[] zArr = this.f4233Mf.f4274Mx;
        if (!this.f4253vI.mo3829hU()) {
            j2 = 0;
        }
        int i2 = 0;
        this.f4235Mh = false;
        this.f4237Mj = j2;
        if (m5043lk()) {
            this.f4238Mk = j2;
            return j2;
        }
        if (this.f4249gn != 7 && m5028a(zArr, j2)) {
            return j2;
        }
        this.f4239Ml = false;
        this.f4238Mk = j2;
        this.f4241Mn = false;
        if (this.f4222LV.m5766kO()) {
            C1284w[] c1284wArr = this.f4229Mb;
            int length = c1284wArr.length;
            while (i2 < length) {
                c1284wArr[i2].m5126lC();
                i2++;
            }
            this.f4222LV.m5768oB();
        } else {
            this.f4222LV.m5767oA();
            C1284w[] c1284wArr2 = this.f4229Mb;
            int length2 = c1284wArr2.length;
            while (i2 < length2) {
                c1284wArr2[i2].m5114Y();
                i2++;
            }
        }
        return j2;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: a */
    public long mo4941a(long j2, C0904av c0904av) {
        m5044ll();
        if (!this.f4253vI.mo3829hU()) {
            return 0L;
        }
        InterfaceC1192v.a mo3827ai = this.f4253vI.mo3827ai(j2);
        return c0904av.m2781a(j2, mo3827ai.f3733uQ.f3738rJ, mo3827ai.f3734uR.f3738rJ);
    }

    /* renamed from: dJ */
    boolean m5053dJ(int i2) {
        return !m5038le() && this.f4229Mb[i2].m5113Q(this.f4241Mn);
    }

    /* renamed from: dK */
    void m5054dK(int i2) throws IOException {
        this.f4229Mb[i2].m5123kR();
        m5056kR();
    }

    /* renamed from: kR */
    void m5056kR() throws IOException {
        this.f4222LV.m5765dK(this.f4252sm.mo5747fl(this.f4249gn));
    }

    /* renamed from: a */
    int m5049a(int i2, C1469w c1469w, C0945g c0945g, int i3) {
        if (m5038le()) {
            return -3;
        }
        m5034dL(i2);
        int m5115a = this.f4229Mb[i2].m5115a(c1469w, c0945g, i3, this.f4241Mn);
        if (m5115a == -3) {
            m5035dM(i2);
        }
        return m5115a;
    }

    /* renamed from: j */
    int m5055j(int i2, long j2) {
        if (m5038le()) {
            return 0;
        }
        m5034dL(i2);
        C1284w c1284w = this.f4229Mb[i2];
        int m5122f = c1284w.m5122f(j2, this.f4241Mn);
        c1284w.m5119dP(m5122f);
        if (m5122f == 0) {
            m5035dM(i2);
        }
        return m5122f;
    }

    /* renamed from: dL */
    private void m5034dL(int i2) {
        m5044ll();
        boolean[] zArr = this.f4233Mf.f4276Mz;
        if (zArr[i2]) {
            return;
        }
        C1468v m4928dZ = this.f4233Mf.f4273Mw.m4933eb(i2).m4928dZ(0);
        this.f4246fX.m5010a(C1413u.m6017ba(m4928dZ.f5539dz), m4928dZ, 0, (Object) null, this.f4237Mj);
        zArr[i2] = true;
    }

    /* renamed from: dM */
    private void m5035dM(int i2) {
        m5044ll();
        boolean[] zArr = this.f4233Mf.f4274Mx;
        if (this.f4239Ml && zArr[i2]) {
            if (this.f4229Mb[i2].m5113Q(false)) {
                return;
            }
            this.f4238Mk = 0L;
            this.f4239Ml = false;
            this.f4235Mh = true;
            this.f4237Mj = 0L;
            this.f4240Mm = 0;
            for (C1284w c1284w : this.f4229Mb) {
                c1284w.m5114Y();
            }
            ((InterfaceC1275n.a) C1383a.checkNotNull(this.f4217KS)).mo4945a((InterfaceC1275n.a) this);
        }
    }

    /* renamed from: le */
    private boolean m5038le() {
        return this.f4235Mh || m5043lk();
    }

    @Override // com.applovin.exoplayer2.p062k.C1378w.a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo5051a(a aVar, long j2, long j3) {
        InterfaceC1192v interfaceC1192v;
        if (this.f4245fH == C7963C.TIME_UNSET && (interfaceC1192v = this.f4253vI) != null) {
            boolean mo3829hU = interfaceC1192v.mo3829hU();
            long m5042lj = m5042lj();
            long j4 = m5042lj == Long.MIN_VALUE ? 0L : m5042lj + WorkRequest.MIN_BACKOFF_MILLIS;
            this.f4245fH = j4;
            this.f4220LT.mo5070a(j4, mo3829hU, this.f4250iO);
        }
        C1381z c1381z = aVar.f4258Mo;
        C1271j c1271j = new C1271j(aVar.f4257Lq, aVar.f4267tw, c1381z.m5786oI(), c1381z.m5787oJ(), j2, j3, c1381z.m5785oH());
        this.f4252sm.mo5746bm(aVar.f4257Lq);
        this.f4246fX.m5018b(c1271j, 1, -1, null, 0, null, aVar.f4266tL, this.f4245fH);
        m5026a(aVar);
        this.f4241Mn = true;
        ((InterfaceC1275n.a) C1383a.checkNotNull(this.f4217KS)).mo4945a((InterfaceC1275n.a) this);
    }

    @Override // com.applovin.exoplayer2.p062k.C1378w.a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo5052a(a aVar, long j2, long j3, boolean z) {
        C1381z c1381z = aVar.f4258Mo;
        C1271j c1271j = new C1271j(aVar.f4257Lq, aVar.f4267tw, c1381z.m5786oI(), c1381z.m5787oJ(), j2, j3, c1381z.m5785oH());
        this.f4252sm.mo5746bm(aVar.f4257Lq);
        this.f4246fX.m5021c(c1271j, 1, -1, null, 0, null, aVar.f4266tL, this.f4245fH);
        if (z) {
            return;
        }
        m5026a(aVar);
        for (C1284w c1284w : this.f4229Mb) {
            c1284w.m5114Y();
        }
        if (this.f4236Mi > 0) {
            ((InterfaceC1275n.a) C1383a.checkNotNull(this.f4217KS)).mo4945a((InterfaceC1275n.a) this);
        }
    }

    @Override // com.applovin.exoplayer2.p062k.C1378w.a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C1378w.b mo5050a(a aVar, long j2, long j3, IOException iOException, int i2) {
        boolean z;
        a aVar2;
        C1378w.b bVar;
        m5026a(aVar);
        C1381z c1381z = aVar.f4258Mo;
        C1271j c1271j = new C1271j(aVar.f4257Lq, aVar.f4267tw, c1381z.m5786oI(), c1381z.m5787oJ(), j2, j3, c1381z.m5785oH());
        long mo5745a = this.f4252sm.mo5745a(new InterfaceC1377v.a(c1271j, new C1274m(1, -1, null, 0, null, C1253h.m4879f(aVar.f4266tL), C1253h.m4879f(this.f4245fH)), iOException, i2));
        if (mo5745a == C7963C.TIME_UNSET) {
            bVar = C1378w.aaY;
        } else {
            int m5041li = m5041li();
            if (m5041li > this.f4240Mm) {
                aVar2 = aVar;
                z = true;
            } else {
                z = false;
                aVar2 = aVar;
            }
            if (m5027a(aVar2, m5041li)) {
                bVar = C1378w.m5762c(z, mo5745a);
            } else {
                bVar = C1378w.aaX;
            }
        }
        boolean z2 = !bVar.m5772oC();
        this.f4246fX.m5013a(c1271j, 1, -1, null, 0, null, aVar.f4266tL, this.f4245fH, iOException, z2);
        if (z2) {
            this.f4252sm.mo5746bm(aVar.f4257Lq);
        }
        return bVar;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1176j
    /* renamed from: y */
    public InterfaceC1194x mo3931y(int i2, int i3) {
        return m5023a(new d(i2, false));
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1176j
    /* renamed from: ig */
    public void mo3930ig() {
        this.f4231Md = true;
        this.f4251jS.post(this.f4225LY);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1176j
    /* renamed from: a */
    public void mo3929a(final InterfaceC1192v interfaceC1192v) {
        this.f4251jS.post(new Runnable() { // from class: com.applovin.exoplayer2.h.t$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1281t.this.m5032c(interfaceC1192v);
            }
        });
    }

    /* renamed from: lf */
    InterfaceC1194x m5058lf() {
        return m5023a(new d(0, true));
    }

    @Override // com.applovin.exoplayer2.p048h.C1284w.c
    /* renamed from: t */
    public void mo5059t(C1468v c1468v) {
        this.f4251jS.post(this.f4225LY);
    }

    /* renamed from: a */
    private InterfaceC1194x m5023a(d dVar) {
        int length = this.f4229Mb.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (dVar.equals(this.f4230Mc[i2])) {
                return this.f4229Mb[i2];
            }
        }
        C1284w m5096a = C1284w.m5096a(this.f4227Lu, this.f4251jS.getLooper(), this.f4219LS, this.f4247fY);
        m5096a.m5116a(this);
        int i3 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.f4230Mc, i3);
        dVarArr[length] = dVar;
        this.f4230Mc = (d[]) C1392ai.m5909g(dVarArr);
        C1284w[] c1284wArr = (C1284w[]) Arrays.copyOf(this.f4229Mb, i3);
        c1284wArr[length] = m5096a;
        this.f4229Mb = (C1284w[]) C1392ai.m5909g(c1284wArr);
        return m5096a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m5032c(InterfaceC1192v interfaceC1192v) {
        this.f4253vI = this.f4228Ma == null ? interfaceC1192v : new InterfaceC1192v.b(C7963C.TIME_UNSET);
        this.f4245fH = interfaceC1192v.mo3828dd();
        boolean z = this.f4254wC == -1 && interfaceC1192v.mo3828dd() == C7963C.TIME_UNSET;
        this.f4250iO = z;
        this.f4249gn = z ? 7 : 1;
        this.f4220LT.mo5070a(this.f4245fH, interfaceC1192v.mo3829hU(), this.f4250iO);
        if (this.f4248fv) {
            return;
        }
        m5039lg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lg */
    public void m5039lg() {
        C1212a m4752b;
        if (this.f4242cw || this.f4248fv || !this.f4231Md || this.f4253vI == null) {
            return;
        }
        for (C1284w c1284w : this.f4229Mb) {
            if (c1284w.m5131lz() == null) {
                return;
            }
        }
        this.f4224LX.m5951oO();
        int length = this.f4229Mb.length;
        C1258ac[] c1258acArr = new C1258ac[length];
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 < length; i2++) {
            C1468v c1468v = (C1468v) C1383a.checkNotNull(this.f4229Mb[i2].m5131lz());
            String str = c1468v.f5539dz;
            boolean m6013aW = C1413u.m6013aW(str);
            boolean z = m6013aW || C1413u.m6014aX(str);
            zArr[i2] = z;
            this.f4232Me = z | this.f4232Me;
            C1224b c1224b = this.f4228Ma;
            if (c1224b != null) {
                if (m6013aW || this.f4230Mc[i2].f4271Mv) {
                    C1212a c1212a = c1468v.f5537dx;
                    if (c1212a == null) {
                        m4752b = new C1212a(c1224b);
                    } else {
                        m4752b = c1212a.m4752b(c1224b);
                    }
                    c1468v = c1468v.m6649bR().m6701b(m4752b).m6702bT();
                }
                if (m6013aW && c1468v.f5533dt == -1 && c1468v.f5534du == -1 && c1224b.f3966dv != -1) {
                    c1468v = c1468v.m6649bR().m6684G(c1224b.f3966dv).m6702bT();
                }
            }
            c1258acArr[i2] = new C1258ac(c1468v.m6647B(this.f4219LS.mo3720g(c1468v)));
        }
        this.f4233Mf = new e(new C1259ad(c1258acArr), zArr);
        this.f4248fv = true;
        ((InterfaceC1275n.a) C1383a.checkNotNull(this.f4217KS)).mo4944a((InterfaceC1275n) this);
    }

    /* renamed from: a */
    private void m5026a(a aVar) {
        if (this.f4254wC == -1) {
            this.f4254wC = aVar.f4269wC;
        }
    }

    /* renamed from: lh */
    private void m5040lh() {
        a aVar = new a(this.f4243ef, this.f4218LR, this.f4223LW, this, this.f4224LX);
        if (this.f4248fv) {
            C1383a.checkState(m5043lk());
            long j2 = this.f4245fH;
            if (j2 != C7963C.TIME_UNSET && this.f4238Mk > j2) {
                this.f4241Mn = true;
                this.f4238Mk = C7963C.TIME_UNSET;
                return;
            }
            aVar.m5067w(((InterfaceC1192v) C1383a.checkNotNull(this.f4253vI)).mo3827ai(this.f4238Mk).f3733uQ.f3739uc, this.f4238Mk);
            for (C1284w c1284w : this.f4229Mb) {
                c1284w.m5118ba(this.f4238Mk);
            }
            this.f4238Mk = C7963C.TIME_UNSET;
        }
        this.f4240Mm = m5041li();
        this.f4246fX.m5012a(new C1271j(aVar.f4257Lq, aVar.f4267tw, this.f4222LV.m5763a(aVar, this, this.f4252sm.mo5747fl(this.f4249gn))), 1, -1, null, 0, null, aVar.f4266tL, this.f4245fH);
    }

    /* renamed from: a */
    private boolean m5027a(a aVar, int i2) {
        InterfaceC1192v interfaceC1192v;
        if (this.f4254wC != -1 || ((interfaceC1192v = this.f4253vI) != null && interfaceC1192v.mo3828dd() != C7963C.TIME_UNSET)) {
            this.f4240Mm = i2;
            return true;
        }
        if (this.f4248fv && !m5038le()) {
            this.f4239Ml = true;
            return false;
        }
        this.f4235Mh = this.f4248fv;
        this.f4237Mj = 0L;
        this.f4240Mm = 0;
        for (C1284w c1284w : this.f4229Mb) {
            c1284w.m5114Y();
        }
        aVar.m5067w(0L, 0L);
        return true;
    }

    /* renamed from: a */
    private boolean m5028a(boolean[] zArr, long j2) {
        int length = this.f4229Mb.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (!this.f4229Mb[i2].m5121e(j2, false) && (zArr[i2] || !this.f4232Me)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: li */
    private int m5041li() {
        int i2 = 0;
        for (C1284w c1284w : this.f4229Mb) {
            i2 += c1284w.m5128lw();
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lj */
    public long m5042lj() {
        long j2 = Long.MIN_VALUE;
        for (C1284w c1284w : this.f4229Mb) {
            j2 = Math.max(j2, c1284w.m5127lj());
        }
        return j2;
    }

    /* renamed from: lk */
    private boolean m5043lk() {
        return this.f4238Mk != C7963C.TIME_UNSET;
    }

    /* renamed from: ll */
    private void m5044ll() {
        C1383a.checkState(this.f4248fv);
        C1383a.checkNotNull(this.f4233Mf);
        C1383a.checkNotNull(this.f4253vI);
    }

    /* renamed from: com.applovin.exoplayer2.h.t$c */
    private final class c implements InterfaceC1285x {
        private final int track;

        public c(int i2) {
            this.track = i2;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1285x
        public boolean isReady() {
            return C1281t.this.m5053dJ(this.track);
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1285x
        /* renamed from: kR */
        public void mo4962kR() throws IOException {
            C1281t.this.m5054dK(this.track);
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1285x
        /* renamed from: b */
        public int mo4960b(C1469w c1469w, C0945g c0945g, int i2) {
            return C1281t.this.m5049a(this.track, c1469w, c0945g, i2);
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1285x
        /* renamed from: aS */
        public int mo4959aS(long j2) {
            return C1281t.this.m5055j(this.track, j2);
        }
    }

    /* renamed from: com.applovin.exoplayer2.h.t$a */
    final class a implements C1270i.a, C1378w.d {

        /* renamed from: LW */
        private final InterfaceC1280s f4255LW;

        /* renamed from: LX */
        private final C1399g f4256LX;

        /* renamed from: Mo */
        private final C1381z f4258Mo;

        /* renamed from: Mq */
        private volatile boolean f4260Mq;

        /* renamed from: Ms */
        private InterfaceC1194x f4262Ms;

        /* renamed from: Mt */
        private boolean f4263Mt;

        /* renamed from: ef */
        private final Uri f4265ef;

        /* renamed from: tL */
        private long f4266tL;

        /* renamed from: vG */
        private final InterfaceC1176j f4268vG;

        /* renamed from: Mp */
        private final C1191u f4259Mp = new C1191u();

        /* renamed from: Mr */
        private boolean f4261Mr = true;

        /* renamed from: wC */
        private long f4269wC = -1;

        /* renamed from: Lq */
        private final long f4257Lq = C1271j.m4978kV();

        /* renamed from: tw */
        private C1367l f4267tw = m5060aX(0);

        public a(Uri uri, InterfaceC1364i interfaceC1364i, InterfaceC1280s interfaceC1280s, InterfaceC1176j interfaceC1176j, C1399g c1399g) {
            this.f4265ef = uri;
            this.f4258Mo = new C1381z(interfaceC1364i);
            this.f4255LW = interfaceC1280s;
            this.f4268vG = interfaceC1176j;
            this.f4256LX = c1399g;
        }

        @Override // com.applovin.exoplayer2.p062k.C1378w.d
        /* renamed from: lq */
        public void mo5068lq() {
            this.f4260Mq = true;
        }

        @Override // com.applovin.exoplayer2.p062k.C1378w.d
        /* renamed from: lr */
        public void mo5069lr() throws IOException {
            int i2 = 0;
            while (i2 == 0 && !this.f4260Mq) {
                try {
                    long j2 = this.f4259Mp.f3732uc;
                    C1367l m5060aX = m5060aX(j2);
                    this.f4267tw = m5060aX;
                    long mo4974a = this.f4258Mo.mo4974a(m5060aX);
                    this.f4269wC = mo4974a;
                    if (mo4974a != -1) {
                        this.f4269wC = mo4974a + j2;
                    }
                    C1281t.this.f4228Ma = C1224b.m4778c(this.f4258Mo.mo4976kT());
                    InterfaceC1362g interfaceC1362g = this.f4258Mo;
                    if (C1281t.this.f4228Ma != null && C1281t.this.f4228Ma.f3964JD != -1) {
                        interfaceC1362g = new C1270i(this.f4258Mo, C1281t.this.f4228Ma.f3964JD, this);
                        InterfaceC1194x m5058lf = C1281t.this.m5058lf();
                        this.f4262Ms = m5058lf;
                        m5058lf.mo4061j(C1281t.f4216LQ);
                    }
                    long j3 = j2;
                    this.f4255LW.mo4935a(interfaceC1362g, this.f4265ef, this.f4258Mo.mo4976kT(), j2, this.f4269wC, this.f4268vG);
                    if (C1281t.this.f4228Ma != null) {
                        this.f4255LW.mo4936kK();
                    }
                    if (this.f4261Mr) {
                        this.f4255LW.mo4938o(j3, this.f4266tL);
                        this.f4261Mr = false;
                    }
                    while (true) {
                        long j4 = j3;
                        while (i2 == 0 && !this.f4260Mq) {
                            try {
                                this.f4256LX.m5952oP();
                                i2 = this.f4255LW.mo4934a(this.f4259Mp);
                                j3 = this.f4255LW.mo4937kL();
                                if (j3 > C1281t.this.f4221LU + j4) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f4256LX.m5951oO();
                        C1281t.this.f4251jS.post(C1281t.this.f4226LZ);
                    }
                    if (i2 == 1) {
                        i2 = 0;
                    } else if (this.f4255LW.mo4937kL() != -1) {
                        this.f4259Mp.f3732uc = this.f4255LW.mo4937kL();
                    }
                    C1392ai.m5884b(this.f4258Mo);
                } catch (Throwable th) {
                    if (i2 != 1 && this.f4255LW.mo4937kL() != -1) {
                        this.f4259Mp.f3732uc = this.f4255LW.mo4937kL();
                    }
                    C1392ai.m5884b(this.f4258Mo);
                    throw th;
                }
            }
        }

        @Override // com.applovin.exoplayer2.p048h.C1270i.a
        /* renamed from: ab */
        public void mo4977ab(C1417y c1417y) {
            long max = !this.f4263Mt ? this.f4266tL : Math.max(C1281t.this.m5042lj(), this.f4266tL);
            int m6093pj = c1417y.m6093pj();
            InterfaceC1194x interfaceC1194x = (InterfaceC1194x) C1383a.checkNotNull(this.f4262Ms);
            interfaceC1194x.mo4060c(c1417y, m6093pj);
            interfaceC1194x.mo4058a(max, 1, m6093pj, 0, null);
            this.f4263Mt = true;
        }

        /* renamed from: aX */
        private C1367l m5060aX(long j2) {
            return new C1367l.a().m5707e(this.f4265ef).m5705bl(j2).m5704aL(C1281t.this.f4244eo).m5709fi(6).m5706d(C1281t.f4215LP).m5710oj();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: w */
        public void m5067w(long j2, long j3) {
            this.f4259Mp.f3732uc = j2;
            this.f4266tL = j3;
            this.f4261Mr = true;
            this.f4263Mt = false;
        }
    }

    /* renamed from: com.applovin.exoplayer2.h.t$e */
    private static final class e {

        /* renamed from: Mw */
        public final C1259ad f4273Mw;

        /* renamed from: Mx */
        public final boolean[] f4274Mx;

        /* renamed from: My */
        public final boolean[] f4275My;

        /* renamed from: Mz */
        public final boolean[] f4276Mz;

        public e(C1259ad c1259ad, boolean[] zArr) {
            this.f4273Mw = c1259ad;
            this.f4274Mx = zArr;
            this.f4275My = new boolean[c1259ad.f4129fR];
            this.f4276Mz = new boolean[c1259ad.f4129fR];
        }
    }

    /* renamed from: com.applovin.exoplayer2.h.t$d */
    private static final class d {

        /* renamed from: Mv */
        public final boolean f4271Mv;

        /* renamed from: zD */
        public final int f4272zD;

        public d(int i2, boolean z) {
            this.f4272zD = i2;
            this.f4271Mv = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f4272zD == dVar.f4272zD && this.f4271Mv == dVar.f4271Mv;
        }

        public int hashCode() {
            return (this.f4272zD * 31) + (this.f4271Mv ? 1 : 0);
        }
    }

    /* renamed from: lm */
    private static Map<String, String> m5045lm() {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(hashMap);
    }
}
