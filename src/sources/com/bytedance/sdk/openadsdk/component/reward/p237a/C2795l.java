package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a;
import com.bykv.p106vk.openvk.component.video.api.p122b.InterfaceC1923a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.reward.C2808c;
import com.bytedance.sdk.openadsdk.component.reward.C2810e;
import com.bytedance.sdk.openadsdk.component.reward.C2817l;
import com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.video.p252a.C3010b;
import com.bytedance.sdk.openadsdk.core.video.p254c.C3014a;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p225d.p226a.C2711a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2726o;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: RewardFullVideoPlayerManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.l */
/* loaded from: classes2.dex */
public class C2795l {

    /* renamed from: c */
    boolean f10230c;

    /* renamed from: d */
    final boolean f10231d;

    /* renamed from: f */
    InterfaceC1930c f10233f;

    /* renamed from: g */
    private final Activity f10234g;

    /* renamed from: h */
    private final AbstractC2944q f10235h;

    /* renamed from: i */
    private FrameLayout f10236i;

    /* renamed from: j */
    private final String f10237j;

    /* renamed from: k */
    private long f10238k;

    /* renamed from: l */
    private long f10239l;

    /* renamed from: m */
    private boolean f10240m;

    /* renamed from: n */
    private final C2784a f10241n;

    /* renamed from: o */
    private boolean f10242o;

    /* renamed from: p */
    private C2729g f10243p;

    /* renamed from: a */
    protected boolean f10228a = false;

    /* renamed from: b */
    boolean f10229b = false;

    /* renamed from: e */
    protected boolean f10232e = false;

    /* renamed from: a */
    public C2729g m14878a() {
        return this.f10243p;
    }

    public C2795l(C2784a c2784a) {
        this.f10241n = c2784a;
        this.f10234g = c2784a.f10090V;
        this.f10235h = c2784a.f10094a;
        this.f10231d = c2784a.f10099f;
        this.f10237j = c2784a.f10100g;
    }

    /* renamed from: a */
    public void m14881a(FrameLayout frameLayout, C2729g c2729g) {
        if (this.f10240m) {
            return;
        }
        this.f10240m = true;
        this.f10236i = frameLayout;
        this.f10243p = c2729g;
        if (AbstractC2944q.m16212c(this.f10235h)) {
            this.f10233f = new C3014a(this.f10234g, this.f10236i, this.f10235h, c2729g);
            m14898e(this.f10242o);
        } else {
            this.f10233f = new C2808c(this.f10235h, c2729g);
        }
    }

    /* renamed from: b */
    public boolean m14893b() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        return (interfaceC1930c == null || interfaceC1930c.mo10661l() == null || !this.f10233f.mo10661l().mo10483f()) ? false : true;
    }

    /* renamed from: c */
    public InterfaceC1923a m14894c() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c == null) {
            return null;
        }
        if (interfaceC1930c instanceof C2808c) {
            return ((C2808c) interfaceC1930c).m15138r();
        }
        return interfaceC1930c.mo10662m();
    }

    /* renamed from: d */
    public boolean m14897d() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        return (interfaceC1930c == null || interfaceC1930c.mo10661l() == null || !this.f10233f.mo10661l().mo10484g()) ? false : true;
    }

    /* renamed from: e */
    public boolean m14899e() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        return interfaceC1930c != null && interfaceC1930c.mo10665p();
    }

    /* renamed from: a */
    public void m14880a(long j2) {
        this.f10239l = j2;
    }

    /* renamed from: f */
    public boolean m14900f() {
        return this.f10228a;
    }

    /* renamed from: g */
    public long m14901g() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            return interfaceC1930c.mo10653e();
        }
        return this.f10238k;
    }

    /* renamed from: h */
    public long m14902h() {
        return this.f10239l;
    }

    /* renamed from: i */
    public long m14903i() {
        return this.f10238k;
    }

    /* renamed from: b */
    public void m14890b(long j2) {
        this.f10238k = j2;
    }

    /* renamed from: a */
    public void m14887a(boolean z) {
        this.f10228a = z;
    }

    /* renamed from: j */
    public void m14904j() {
        try {
            if (m14893b()) {
                this.f10233f.mo10635a();
            }
        } catch (Throwable th) {
            C2528l.m13485d("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage());
        }
    }

    /* renamed from: a */
    public void m14879a(int i2, int i3) {
        if (this.f10233f != null) {
            C2726o.a aVar = new C2726o.a();
            aVar.m14358b(m14905k());
            aVar.m14361c(m14913s());
            aVar.m14353a(m14901g());
            aVar.m14352a(i2);
            aVar.m14357b(i3);
            C2711a.m14302d(this.f10233f.mo10662m(), aVar);
        }
    }

    /* renamed from: k */
    public long m14905k() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            return interfaceC1930c.mo10655f();
        }
        return 0L;
    }

    /* renamed from: E */
    private void m14871E() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c == null || interfaceC1930c.mo10661l() == null) {
            return;
        }
        this.f10238k = this.f10233f.mo10653e();
        if (this.f10233f.mo10661l().mo10480c() || !this.f10233f.mo10661l().mo10479b()) {
            this.f10233f.mo10635a();
            this.f10233f.mo10648c();
            this.f10228a = true;
        }
    }

    /* renamed from: l */
    public void m14906l() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c == null) {
            return;
        }
        interfaceC1930c.mo10648c();
        this.f10233f = null;
    }

    /* renamed from: m */
    public void m14907m() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10651d();
        }
    }

    /* renamed from: n */
    public void m14908n() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10644b();
        }
    }

    /* renamed from: o */
    public void m14909o() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10635a();
        }
    }

    /* renamed from: a */
    public void m14886a(Map<String, Object> map) {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10640a(map);
        }
    }

    /* renamed from: a */
    public void m14882a(InterfaceC1930c.a aVar) {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10637a(aVar);
        }
    }

    /* renamed from: b */
    public void m14892b(boolean z) {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            interfaceC1930c.mo10647b(z);
        }
    }

    /* renamed from: p */
    public long m14910p() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            return interfaceC1930c.mo10657h();
        }
        return 0L;
    }

    /* renamed from: q */
    public int m14911q() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            return interfaceC1930c.mo10659j();
        }
        return 0;
    }

    /* renamed from: r */
    public int m14912r() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            return interfaceC1930c.mo10656g();
        }
        return 0;
    }

    /* renamed from: s */
    public long m14913s() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            return interfaceC1930c.mo10657h() + this.f10233f.mo10655f();
        }
        return 0L;
    }

    /* renamed from: a */
    public void m14885a(String str) {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            C2703c.m14220a(this.f10235h, this.f10237j, str, m14901g(), m14911q(), C3164ac.m18278a(this.f10235h, interfaceC1930c.mo10655f(), this.f10233f.mo10661l()), this.f10243p);
            C2528l.m13477b("TTAD.RFVideoPlayerMag", "event tag:" + this.f10237j + ", TotalPlayDuration=" + m14913s() + ",mBasevideoController.getPct()=" + m14911q());
        }
        m14877D();
    }

    /* renamed from: t */
    public long m14914t() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            return interfaceC1930c.mo10657h();
        }
        return 0L;
    }

    /* renamed from: u */
    public boolean m14915u() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c != null) {
            if (interfaceC1930c.mo10661l() != null) {
                InterfaceC1919a mo10661l = this.f10233f.mo10661l();
                if (mo10661l.mo10484g() || mo10661l.mo10485h()) {
                    InterfaceC1930c interfaceC1930c2 = this.f10233f;
                    if (interfaceC1930c2 instanceof C3014a) {
                        ((C3014a) interfaceC1930c2).m17167G();
                    }
                    return true;
                }
            } else if (m14900f()) {
                m14887a(false);
                InterfaceC1930c interfaceC1930c3 = this.f10233f;
                if (interfaceC1930c3 instanceof C3014a) {
                    ((C3014a) interfaceC1930c3).m17167G();
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    public boolean m14916v() {
        return this.f10233f != null;
    }

    /* renamed from: w */
    public boolean m14917w() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        return interfaceC1930c != null && interfaceC1930c.mo10661l() == null;
    }

    /* renamed from: a */
    public boolean m14889a(long j2, boolean z, Map<String, Object> map, AbstractC2800b abstractC2800b) {
        boolean z2 = false;
        if (!m14916v()) {
            return false;
        }
        if (C2942o.m16152c(this.f10241n.f10094a)) {
            return true;
        }
        if (!z || !m14917w()) {
            m14883a(abstractC2800b);
        }
        try {
            z2 = m14873a(j2, this.f10241n.f10097d);
        } catch (Exception e2) {
            Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e2);
        }
        if (z2 && !z) {
            this.f10241n.f10080L.m14814a(map);
        }
        return z2;
    }

    /* renamed from: a */
    public void m14883a(AbstractC2800b abstractC2800b) {
        if (this.f10241n.f10114u.get() || !this.f10241n.f10098e || C2947t.m16469k(this.f10241n.f10094a)) {
            return;
        }
        if ((!AbstractC2944q.m16212c(this.f10241n.f10094a) && C2985o.m16727d().mo16899l(String.valueOf(this.f10241n.f10108o)) == 1 && this.f10241n.f10078J.m15345d()) || C2942o.m16152c(this.f10241n.f10094a) || !abstractC2800b.mo15072f()) {
            return;
        }
        this.f10241n.f10092X.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
        Message obtain = Message.obtain();
        obtain.what = IjkMediaCodecInfo.RANK_SECURE;
        this.f10241n.f10092X.sendMessageDelayed(obtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* renamed from: a */
    private boolean m14873a(long j2, boolean z) {
        C2528l.m13477b("TTAD.RFVideoPlayerMag", "playVideo start");
        if (this.f10233f == null || this.f10235h.mo16236K() == null) {
            C2528l.m13477b("TTAD.RFVideoPlayerMag", "playVideo controller is Empty");
            return false;
        }
        String mo10119a = CacheDirFactory.getICacheDir(this.f10235h.mo16285aK()).mo10119a();
        File file = new File(mo10119a, this.f10235h.mo16236K().m10568n());
        if (file.exists() && file.length() > 0) {
            this.f10229b = true;
        }
        C3010b m16205a = AbstractC2944q.m16205a(mo10119a, this.f10235h);
        m16205a.m10586b(this.f10235h.mo16250Y());
        m16205a.m10579a(this.f10236i.getWidth());
        m16205a.m10585b(this.f10236i.getHeight());
        m16205a.m10589c(this.f10235h.mo16303ac());
        m16205a.m10580a(j2);
        m16205a.m10583a(z);
        if (this.f10241n.f10090V.mo13769p() && !this.f10241n.f10078J.m15349h() && AbstractC2944q.m16212c(this.f10235h)) {
            m16205a.f6172d = 1;
        }
        return this.f10233f.mo10643a(m16205a);
    }

    /* renamed from: c */
    public void m14895c(boolean z) {
        this.f10230c = z;
    }

    /* renamed from: x */
    public boolean m14918x() {
        return this.f10230c;
    }

    /* renamed from: d */
    public void m14896d(final boolean z) {
        m14906l();
        C2926l.m15960b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.l.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2795l.this.f10230c) {
                    return;
                }
                if (z) {
                    C2817l.m15219a(C2985o.m16723a()).m15231a(C2795l.this.f10235h.mo16222D());
                } else {
                    C2810e.m15171a(C2985o.m16723a()).m15183a(C2795l.this.f10235h.mo16222D());
                }
            }
        });
    }

    /* renamed from: y */
    public void m14919y() {
        try {
            if (m14893b()) {
                this.f10232e = true;
                m14909o();
            }
        } catch (Exception e2) {
            C2528l.m13490e("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e2.getMessage());
        }
    }

    /* renamed from: a */
    public void m14884a(InterfaceC3015b interfaceC3015b) {
        try {
            this.f10232e = false;
            if (m14900f()) {
                m14871E();
                m14891b(interfaceC3015b);
            } else if (m14897d()) {
                m14908n();
            }
        } catch (Throwable th) {
            C2528l.m13490e("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    /* renamed from: a */
    public void m14888a(boolean z, InterfaceC3015b interfaceC3015b, boolean z2) {
        if (!z2 || z || this.f10232e) {
            return;
        }
        if (m14897d()) {
            m14908n();
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
        } else {
            m14871E();
            m14891b(interfaceC3015b);
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
        }
    }

    /* renamed from: z */
    public boolean m14920z() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c == null || interfaceC1930c.mo10661l() == null) {
            return false;
        }
        return this.f10233f.mo10661l().mo10476a();
    }

    /* renamed from: b */
    protected void m14891b(InterfaceC3015b interfaceC3015b) {
        if (!m14915u() || interfaceC3015b == null) {
            return;
        }
        interfaceC3015b.mo13783a(m14903i(), true);
    }

    /* renamed from: A */
    public double m14874A() {
        if (C2942o.m16152c(this.f10235h) && this.f10235h.mo16380i() != null) {
            return this.f10235h.mo16380i().m16200b();
        }
        C1926b mo16236K = this.f10235h.mo16236K();
        if (mo16236K != null) {
            return mo16236K.m10554f() * mo16236K.m10577w();
        }
        return 0.0d;
    }

    /* renamed from: B */
    public void m14875B() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c instanceof C3014a) {
            ((C3014a) interfaceC1930c).m17166F();
        }
    }

    /* renamed from: C */
    public View m14876C() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c instanceof C3014a) {
            return (View) ((C3014a) interfaceC1930c).m17168H();
        }
        return null;
    }

    /* renamed from: D */
    public void m14877D() {
        InterfaceC1930c interfaceC1930c = this.f10233f;
        if (interfaceC1930c instanceof C3014a) {
            ((C3014a) interfaceC1930c).m17169I();
        }
    }

    /* renamed from: e */
    public void m14898e(boolean z) {
        this.f10242o = z;
        if (this.f10233f instanceof C3014a) {
            if (z) {
                ((C3014a) this.f10233f).m17017b(this.f10235h.mo16236K().m10577w());
            } else {
                this.f10235h.mo16236K().m10564j(1);
                ((C3014a) this.f10233f).m17017b(1);
            }
        }
    }
}
