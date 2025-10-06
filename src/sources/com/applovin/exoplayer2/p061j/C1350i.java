package com.applovin.exoplayer2.p061j;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.base.MoreObjects;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.common.p025a.AbstractC0996w;
import com.applovin.exoplayer2.common.p026b.C1002c;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Locale;

/* renamed from: com.applovin.exoplayer2.j.i */
/* loaded from: classes.dex */
public class C1350i implements InterfaceC1211g {

    /* renamed from: Vd */
    public static final C1350i f4876Vd;

    /* renamed from: Ve */
    @Deprecated
    public static final C1350i f4877Ve;

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1350i> f4878br;

    /* renamed from: VA */
    public final boolean f4879VA;

    /* renamed from: VB */
    public final AbstractC0996w<Integer> f4880VB;

    /* renamed from: Vf */
    public final int f4881Vf;

    /* renamed from: Vg */
    public final int f4882Vg;

    /* renamed from: Vh */
    public final int f4883Vh;

    /* renamed from: Vi */
    public final int f4884Vi;

    /* renamed from: Vj */
    public final int f4885Vj;

    /* renamed from: Vk */
    public final int f4886Vk;

    /* renamed from: Vl */
    public final int f4887Vl;

    /* renamed from: Vm */
    public final int f4888Vm;

    /* renamed from: Vn */
    public final int f4889Vn;

    /* renamed from: Vo */
    public final int f4890Vo;

    /* renamed from: Vp */
    public final boolean f4891Vp;

    /* renamed from: Vq */
    public final AbstractC0992s<String> f4892Vq;

    /* renamed from: Vr */
    public final AbstractC0992s<String> f4893Vr;

    /* renamed from: Vs */
    public final int f4894Vs;

    /* renamed from: Vt */
    public final int f4895Vt;

    /* renamed from: Vu */
    public final int f4896Vu;

    /* renamed from: Vv */
    public final AbstractC0992s<String> f4897Vv;

    /* renamed from: Vw */
    public final AbstractC0992s<String> f4898Vw;

    /* renamed from: Vx */
    public final int f4899Vx;

    /* renamed from: Vy */
    public final boolean f4900Vy;

    /* renamed from: Vz */
    public final boolean f4901Vz;

    /* renamed from: com.applovin.exoplayer2.j.i$a */
    public static class a {

        /* renamed from: VA */
        private boolean f4902VA;

        /* renamed from: VB */
        private AbstractC0996w<Integer> f4903VB;

        /* renamed from: Vf */
        private int f4904Vf;

        /* renamed from: Vg */
        private int f4905Vg;

        /* renamed from: Vh */
        private int f4906Vh;

        /* renamed from: Vi */
        private int f4907Vi;

        /* renamed from: Vj */
        private int f4908Vj;

        /* renamed from: Vk */
        private int f4909Vk;

        /* renamed from: Vl */
        private int f4910Vl;

        /* renamed from: Vm */
        private int f4911Vm;

        /* renamed from: Vn */
        private int f4912Vn;

        /* renamed from: Vo */
        private int f4913Vo;

        /* renamed from: Vp */
        private boolean f4914Vp;

        /* renamed from: Vq */
        private AbstractC0992s<String> f4915Vq;

        /* renamed from: Vr */
        private AbstractC0992s<String> f4916Vr;

        /* renamed from: Vs */
        private int f4917Vs;

        /* renamed from: Vt */
        private int f4918Vt;

        /* renamed from: Vu */
        private int f4919Vu;

        /* renamed from: Vv */
        private AbstractC0992s<String> f4920Vv;

        /* renamed from: Vw */
        private AbstractC0992s<String> f4921Vw;

        /* renamed from: Vx */
        private int f4922Vx;

        /* renamed from: Vy */
        private boolean f4923Vy;

        /* renamed from: Vz */
        private boolean f4924Vz;

        @Deprecated
        public a() {
            this.f4904Vf = Integer.MAX_VALUE;
            this.f4905Vg = Integer.MAX_VALUE;
            this.f4906Vh = Integer.MAX_VALUE;
            this.f4907Vi = Integer.MAX_VALUE;
            this.f4912Vn = Integer.MAX_VALUE;
            this.f4913Vo = Integer.MAX_VALUE;
            this.f4914Vp = true;
            this.f4915Vq = AbstractC0992s.m3514ga();
            this.f4916Vr = AbstractC0992s.m3514ga();
            this.f4917Vs = 0;
            this.f4918Vt = Integer.MAX_VALUE;
            this.f4919Vu = Integer.MAX_VALUE;
            this.f4920Vv = AbstractC0992s.m3514ga();
            this.f4921Vw = AbstractC0992s.m3514ga();
            this.f4922Vx = 0;
            this.f4923Vy = false;
            this.f4924Vz = false;
            this.f4902VA = false;
            this.f4903VB = AbstractC0996w.m3564gy();
        }

        public a(Context context) {
            this();
            mo5612g(context);
            mo5607b(context, true);
        }

        protected a(Bundle bundle) {
            this.f4904Vf = bundle.getInt(C1350i.m5630t(6), C1350i.f4876Vd.f4881Vf);
            this.f4905Vg = bundle.getInt(C1350i.m5630t(7), C1350i.f4876Vd.f4882Vg);
            this.f4906Vh = bundle.getInt(C1350i.m5630t(8), C1350i.f4876Vd.f4883Vh);
            this.f4907Vi = bundle.getInt(C1350i.m5630t(9), C1350i.f4876Vd.f4884Vi);
            this.f4908Vj = bundle.getInt(C1350i.m5630t(10), C1350i.f4876Vd.f4885Vj);
            this.f4909Vk = bundle.getInt(C1350i.m5630t(11), C1350i.f4876Vd.f4886Vk);
            this.f4910Vl = bundle.getInt(C1350i.m5630t(12), C1350i.f4876Vd.f4887Vl);
            this.f4911Vm = bundle.getInt(C1350i.m5630t(13), C1350i.f4876Vd.f4888Vm);
            this.f4912Vn = bundle.getInt(C1350i.m5630t(14), C1350i.f4876Vd.f4889Vn);
            this.f4913Vo = bundle.getInt(C1350i.m5630t(15), C1350i.f4876Vd.f4890Vo);
            this.f4914Vp = bundle.getBoolean(C1350i.m5630t(16), C1350i.f4876Vd.f4891Vp);
            this.f4915Vq = AbstractC0992s.m3509b((String[]) MoreObjects.firstNonNull(bundle.getStringArray(C1350i.m5630t(17)), new String[0]));
            this.f4916Vr = m5633b((String[]) MoreObjects.firstNonNull(bundle.getStringArray(C1350i.m5630t(1)), new String[0]));
            this.f4917Vs = bundle.getInt(C1350i.m5630t(2), C1350i.f4876Vd.f4894Vs);
            this.f4918Vt = bundle.getInt(C1350i.m5630t(18), C1350i.f4876Vd.f4895Vt);
            this.f4919Vu = bundle.getInt(C1350i.m5630t(19), C1350i.f4876Vd.f4896Vu);
            this.f4920Vv = AbstractC0992s.m3509b((String[]) MoreObjects.firstNonNull(bundle.getStringArray(C1350i.m5630t(20)), new String[0]));
            this.f4921Vw = m5633b((String[]) MoreObjects.firstNonNull(bundle.getStringArray(C1350i.m5630t(3)), new String[0]));
            this.f4922Vx = bundle.getInt(C1350i.m5630t(4), C1350i.f4876Vd.f4899Vx);
            this.f4923Vy = bundle.getBoolean(C1350i.m5630t(5), C1350i.f4876Vd.f4900Vy);
            this.f4924Vz = bundle.getBoolean(C1350i.m5630t(21), C1350i.f4876Vd.f4901Vz);
            this.f4902VA = bundle.getBoolean(C1350i.m5630t(22), C1350i.f4876Vd.f4879VA);
            this.f4903VB = AbstractC0996w.m3562e(C1002c.m3594d((int[]) MoreObjects.firstNonNull(bundle.getIntArray(C1350i.m5630t(23)), new int[0])));
        }

        /* renamed from: b */
        public a mo5607b(Context context, boolean z) {
            Point m5917o = C1392ai.m5917o(context);
            return mo5609d(m5917o.x, m5917o.y, z);
        }

        /* renamed from: d */
        public a mo5609d(int i2, int i3, boolean z) {
            this.f4912Vn = i2;
            this.f4913Vo = i3;
            this.f4914Vp = z;
            return this;
        }

        /* renamed from: g */
        public a mo5612g(Context context) {
            if (C1392ai.acV >= 19) {
                m5640h(context);
            }
            return this;
        }

        /* renamed from: nm */
        public C1350i mo5614nm() {
            return new C1350i(this);
        }

        /* renamed from: h */
        private void m5640h(Context context) {
            CaptioningManager captioningManager;
            if ((C1392ai.acV >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f4922Vx = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f4921Vw = AbstractC0992s.m3517u(C1392ai.m5861a(locale));
                }
            }
        }

        /* renamed from: b */
        private static AbstractC0992s<String> m5633b(String[] strArr) {
            AbstractC0992s.a m3515gc = AbstractC0992s.m3515gc();
            for (String str : (String[]) C1383a.checkNotNull(strArr)) {
                m3515gc.mo3504t(C1392ai.m5886bj((String) C1383a.checkNotNull(str)));
            }
            return m3515gc.m3522gd();
        }
    }

    static {
        C1350i mo5614nm = new a().mo5614nm();
        f4876Vd = mo5614nm;
        f4877Ve = mo5614nm;
        f4878br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.j.i$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.InterfaceC1211g.a
            public final InterfaceC1211g fromBundle(Bundle bundle) {
                C1350i m5628D;
                m5628D = C1350i.m5628D(bundle);
                return m5628D;
            }
        };
    }

    protected C1350i(a aVar) {
        this.f4881Vf = aVar.f4904Vf;
        this.f4882Vg = aVar.f4905Vg;
        this.f4883Vh = aVar.f4906Vh;
        this.f4884Vi = aVar.f4907Vi;
        this.f4885Vj = aVar.f4908Vj;
        this.f4886Vk = aVar.f4909Vk;
        this.f4887Vl = aVar.f4910Vl;
        this.f4888Vm = aVar.f4911Vm;
        this.f4889Vn = aVar.f4912Vn;
        this.f4890Vo = aVar.f4913Vo;
        this.f4891Vp = aVar.f4914Vp;
        this.f4892Vq = aVar.f4915Vq;
        this.f4893Vr = aVar.f4916Vr;
        this.f4894Vs = aVar.f4917Vs;
        this.f4895Vt = aVar.f4918Vt;
        this.f4896Vu = aVar.f4919Vu;
        this.f4897Vv = aVar.f4920Vv;
        this.f4898Vw = aVar.f4921Vw;
        this.f4899Vx = aVar.f4922Vx;
        this.f4900Vy = aVar.f4923Vy;
        this.f4901Vz = aVar.f4924Vz;
        this.f4879VA = aVar.f4902VA;
        this.f4880VB = aVar.f4903VB;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1350i c1350i = (C1350i) obj;
        return this.f4881Vf == c1350i.f4881Vf && this.f4882Vg == c1350i.f4882Vg && this.f4883Vh == c1350i.f4883Vh && this.f4884Vi == c1350i.f4884Vi && this.f4885Vj == c1350i.f4885Vj && this.f4886Vk == c1350i.f4886Vk && this.f4887Vl == c1350i.f4887Vl && this.f4888Vm == c1350i.f4888Vm && this.f4891Vp == c1350i.f4891Vp && this.f4889Vn == c1350i.f4889Vn && this.f4890Vo == c1350i.f4890Vo && this.f4892Vq.equals(c1350i.f4892Vq) && this.f4893Vr.equals(c1350i.f4893Vr) && this.f4894Vs == c1350i.f4894Vs && this.f4895Vt == c1350i.f4895Vt && this.f4896Vu == c1350i.f4896Vu && this.f4897Vv.equals(c1350i.f4897Vv) && this.f4898Vw.equals(c1350i.f4898Vw) && this.f4899Vx == c1350i.f4899Vx && this.f4900Vy == c1350i.f4900Vy && this.f4901Vz == c1350i.f4901Vz && this.f4879VA == c1350i.f4879VA && this.f4880VB.equals(c1350i.f4880VB);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((this.f4881Vf + 31) * 31) + this.f4882Vg) * 31) + this.f4883Vh) * 31) + this.f4884Vi) * 31) + this.f4885Vj) * 31) + this.f4886Vk) * 31) + this.f4887Vl) * 31) + this.f4888Vm) * 31) + (this.f4891Vp ? 1 : 0)) * 31) + this.f4889Vn) * 31) + this.f4890Vo) * 31) + this.f4892Vq.hashCode()) * 31) + this.f4893Vr.hashCode()) * 31) + this.f4894Vs) * 31) + this.f4895Vt) * 31) + this.f4896Vu) * 31) + this.f4897Vv.hashCode()) * 31) + this.f4898Vw.hashCode()) * 31) + this.f4899Vx) * 31) + (this.f4900Vy ? 1 : 0)) * 31) + (this.f4901Vz ? 1 : 0)) * 31) + (this.f4879VA ? 1 : 0)) * 31) + this.f4880VB.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public static /* synthetic */ C1350i m5628D(Bundle bundle) {
        return new a(bundle).mo5614nm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public static String m5630t(int i2) {
        return Integer.toString(i2, 36);
    }
}
