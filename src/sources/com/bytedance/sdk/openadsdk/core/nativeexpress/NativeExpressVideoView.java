package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.adexpress.InterfaceC2165c;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2678c;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.multipro.p275b.C3137a;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class NativeExpressVideoView extends NativeExpressView implements InterfaceC1930c.c, InterfaceC1930c.d, InterfaceC2980l {

    /* renamed from: A */
    private long f11608A;

    /* renamed from: B */
    private InterfaceC2678c f11609B;

    /* renamed from: a */
    int f11610a;

    /* renamed from: b */
    boolean f11611b;

    /* renamed from: c */
    boolean f11612c;

    /* renamed from: d */
    int f11613d;

    /* renamed from: e */
    boolean f11614e;

    /* renamed from: f */
    boolean f11615f;

    /* renamed from: x */
    private ExpressVideoView f11616x;

    /* renamed from: y */
    private C3137a f11617y;

    /* renamed from: z */
    private long f11618z;

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: b */
    public void mo14752b() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: e */
    public void mo14756e() {
    }

    public NativeExpressVideoView(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot, String str) {
        super(context, abstractC2944q, adSlot, str, false);
        this.f11610a = 1;
        this.f11611b = false;
        this.f11612c = true;
        this.f11614e = true;
        this.f11615f = true;
        m16580h();
    }

    /* renamed from: h */
    protected void m16580h() {
        this.f11659k = new FrameLayout(this.f11655g);
        int mo16300aZ = this.f11658j != null ? this.f11658j.mo16300aZ() : 0;
        this.f11613d = mo16300aZ;
        m16579c(mo16300aZ);
        m16578q();
        addView(this.f11659k, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
    }

    /* renamed from: q */
    private void m16578q() {
        try {
            this.f11617y = new C3137a();
            ExpressVideoView expressVideoView = new ExpressVideoView(this.f11655g, this.f11658j, this.f11656h, this.f11667t);
            this.f11616x = expressVideoView;
            expressVideoView.setShouldCheckNetChange(false);
            this.f11616x.setControllerStatusCallBack(new NativeVideoTsView.InterfaceC3026b() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.1
                @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.InterfaceC3026b
                /* renamed from: a */
                public void mo14079a(boolean z, long j2, long j3, long j4, boolean z2) {
                    NativeExpressVideoView.this.f11617y.f12961a = z;
                    NativeExpressVideoView.this.f11617y.f12965e = j2;
                    NativeExpressVideoView.this.f11617y.f12966f = j3;
                    NativeExpressVideoView.this.f11617y.f12967g = j4;
                    NativeExpressVideoView.this.f11617y.f12964d = z2;
                }
            });
            this.f11616x.setVideoAdLoadListener(this);
            this.f11616x.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.f11656h)) {
                this.f11616x.setIsAutoPlay(this.f11611b ? this.f11657i.isAutoPlay() : this.f11612c);
            } else if ("open_ad".equals(this.f11656h)) {
                this.f11616x.setIsAutoPlay(true);
            } else {
                this.f11616x.setIsAutoPlay(this.f11612c);
            }
            if ("open_ad".equals(this.f11656h)) {
                this.f11616x.setIsQuiet(true);
            } else {
                this.f11664q = C2985o.m16727d().mo16881c(String.valueOf(this.f11613d));
                this.f11616x.setIsQuiet(this.f11664q);
            }
            this.f11616x.m16569d();
        } catch (Exception unused) {
            this.f11616x = null;
        }
    }

    /* renamed from: c */
    void m16579c(int i2) {
        int mo16875b = C2985o.m16727d().mo16875b(i2);
        if (3 == mo16875b) {
            this.f11611b = false;
            this.f11612c = false;
        } else if (4 == mo16875b) {
            this.f11611b = true;
        } else {
            int m13509c = C2531o.m13509c(C2985o.m16723a());
            if (1 == mo16875b) {
                this.f11611b = false;
                this.f11612c = C3164ac.m18302d(m13509c);
            } else if (2 == mo16875b) {
                if (C3164ac.m18306e(m13509c) || C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c)) {
                    this.f11611b = false;
                    this.f11612c = true;
                }
            } else if (5 == mo16875b && (C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c))) {
                this.f11611b = false;
                this.f11612c = true;
            }
        }
        if (!this.f11612c) {
            this.f11610a = 3;
        }
        C2528l.m13482c("NativeVideoAdView", "mIsAutoPlay=" + this.f11612c + ",status=" + mo16875b);
    }

    public C3137a getVideoModel() {
        return this.f11617y;
    }

    private void setShowAdInteractionView(boolean z) {
        ExpressVideoView expressVideoView = this.f11616x;
        if (expressVideoView != null) {
            expressVideoView.setShowAdInteractionView(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.p164b.InterfaceC2163o
    /* renamed from: a */
    public void mo11545a(InterfaceC2152d<? extends View> interfaceC2152d, C2162n c2162n) {
        this.f11670w = interfaceC2152d;
        if ((this.f11670w instanceof C2984p) && ((C2984p) this.f11670w).m16722q() != null) {
            ((C2984p) this.f11670w).m16722q().m17560a((InterfaceC2980l) this);
        }
        if (c2162n != null && c2162n.m11529c()) {
            m16576b(c2162n);
        }
        super.mo11545a(interfaceC2152d, c2162n);
    }

    /* renamed from: b */
    private void m16576b(final C2162n c2162n) {
        if (c2162n == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.2
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressVideoView.this.m16577c(c2162n);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m16577c(C2162n c2162n) {
        double m11535f = c2162n.m11535f();
        double m11537g = c2162n.m11537g();
        double m11538h = c2162n.m11538h();
        double m11539i = c2162n.m11539i();
        C2528l.m13477b("TTAD.NativeExpressVideoView", "videoWH=" + m11538h + "x" + m11539i);
        if (m11538h == 0.0d || m11539i == 0.0d) {
            return;
        }
        int m18372b = C3165ad.m18372b(this.f11655g, (float) m11535f);
        int m18372b2 = C3165ad.m18372b(this.f11655g, (float) m11537g);
        int m18372b3 = C3165ad.m18372b(this.f11655g, (float) m11538h);
        int m18372b4 = C3165ad.m18372b(this.f11655g, (float) m11539i);
        float min = Math.min(Math.min(C3165ad.m18372b(this.f11655g, c2162n.m11541k()), C3165ad.m18372b(this.f11655g, c2162n.m11542l())), Math.min(C3165ad.m18372b(this.f11655g, c2162n.m11543m()), C3165ad.m18372b(this.f11655g, c2162n.m11544n())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f11659k.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(m18372b3, m18372b4);
        }
        layoutParams.width = m18372b3;
        layoutParams.height = m18372b4;
        layoutParams.topMargin = m18372b2;
        layoutParams.leftMargin = m18372b;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.f11659k.setLayoutParams(layoutParams);
        this.f11659k.removeAllViews();
        if (this.f11616x != null) {
            if (c2162n.m11515a() != null) {
                if (this.f11615f) {
                    c2162n.m11515a().setTag(C2178a.f7106f, 1);
                    ((FrameLayout) c2162n.m11515a()).removeAllViews();
                    ((FrameLayout) c2162n.m11515a()).addView(this.f11616x, new FrameLayout.LayoutParams(-1, -1));
                    this.f11615f = false;
                }
            } else {
                this.f11659k.addView(this.f11616x);
            }
            C3165ad.m18376b(this.f11659k, min);
            this.f11616x.m17219a(0L, true, false);
            m16579c(this.f11613d);
            if (!C2531o.m13510d(this.f11655g) && !this.f11612c && this.f11614e) {
                this.f11616x.m16570e();
            }
            if (TextUtils.equals("embeded_ad", this.f11656h)) {
                return;
            }
            setShowAdInteractionView(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: a */
    public void mo14751a(boolean z) {
        C2528l.m13477b("TTAD.NativeExpressVideoView", "onMuteVideo,mute:" + z);
        ExpressVideoView expressVideoView = this.f11616x;
        if (expressVideoView != null) {
            expressVideoView.setIsQuiet(z);
            setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: a */
    public void mo14749a() {
        C2528l.m13477b("TTAD.NativeExpressVideoView", "onSkipVideo");
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: a */
    public void mo14750a(int i2) {
        C2528l.m13477b("TTAD.NativeExpressVideoView", "onChangeVideoState,stateType:" + i2);
        ExpressVideoView expressVideoView = this.f11616x;
        if (expressVideoView == null) {
            C2528l.m13490e("TTAD.NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
            return;
        }
        if (i2 == 1) {
            expressVideoView.m17219a(0L, true, false);
            return;
        }
        if (i2 == 2 || i2 == 3) {
            expressVideoView.setCanInterruptVideoPlay(true);
            this.f11616x.performClick();
        } else if (i2 == 4) {
            expressVideoView.getNativeVideoController().mo10651d();
        } else {
            if (i2 != 5) {
                return;
            }
            expressVideoView.m17219a(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.p164b.InterfaceC2156h
    /* renamed from: a */
    public void mo11426a(View view, int i2, InterfaceC2165c interfaceC2165c) {
        if (i2 == -1 || interfaceC2165c == null) {
            return;
        }
        if (i2 == 11) {
            try {
                ExpressVideoView expressVideoView = this.f11616x;
                if (expressVideoView != null) {
                    expressVideoView.setCanInterruptVideoPlay(true);
                    this.f11616x.performClick();
                    if (this.f11660l) {
                        this.f11616x.findViewById(C3174i.f13121aJ).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.mo11426a(view, i2, interfaceC2165c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: c */
    public long mo14754c() {
        return this.f11618z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l
    /* renamed from: d */
    public int mo14755d() {
        ExpressVideoView expressVideoView;
        if (this.f11610a == 3 && (expressVideoView = this.f11616x) != null) {
            expressVideoView.m16569d();
        }
        ExpressVideoView expressVideoView2 = this.f11616x;
        if (expressVideoView2 == null || !expressVideoView2.getNativeVideoController().mo10665p()) {
            return this.f11610a;
        }
        return 1;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: a_ */
    public void mo10673a_() {
        this.f11614e = false;
        C2528l.m13477b("TTAD.NativeExpressVideoView", "onVideoAdStartPlay");
        this.f11610a = 2;
        InterfaceC2678c interfaceC2678c = this.f11609B;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14068b(null);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: d_ */
    public void mo10674d_() {
        this.f11614e = false;
        C2528l.m13477b("TTAD.NativeExpressVideoView", "onVideoAdPaused");
        this.f11660l = true;
        this.f11610a = 3;
        InterfaceC2678c interfaceC2678c = this.f11609B;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14069c(null);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: e_ */
    public void mo10675e_() {
        this.f11614e = false;
        C2528l.m13477b("TTAD.NativeExpressVideoView", "onVideoAdContinuePlay");
        this.f11660l = false;
        this.f11610a = 2;
        InterfaceC2678c interfaceC2678c = this.f11609B;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14070d(null);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: a */
    public void mo10672a(long j2, long j3) {
        this.f11614e = false;
        int i2 = this.f11610a;
        if (i2 != 5 && i2 != 3 && j2 > this.f11618z) {
            this.f11610a = 2;
        }
        this.f11618z = j2;
        this.f11608A = j3;
        if (this.f11669v != null && this.f11669v.m11417d() != null) {
            this.f11669v.m11417d().setTimeUpdate(((int) (j3 - j2)) / 1000);
        }
        InterfaceC2678c interfaceC2678c = this.f11609B;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14066a(j2, j3);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: f_ */
    public void mo10676f_() {
        this.f11614e = false;
        C2528l.m13477b("TTAD.NativeExpressVideoView", "onVideoComplete");
        this.f11610a = 5;
        if (this.f11669v != null && this.f11669v.m11417d() != null) {
            this.f11669v.m11417d().mo12047f();
        }
        InterfaceC2678c interfaceC2678c = this.f11609B;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14071e(null);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.d
    /* renamed from: g_ */
    public void mo10678g_() {
        C2528l.m13477b("TTAD.NativeExpressVideoView", "onVideoLoad");
        InterfaceC2678c interfaceC2678c = this.f11609B;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14067a(null);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.d
    /* renamed from: a */
    public void mo10677a(int i2, int i3) {
        C2528l.m13477b("TTAD.NativeExpressVideoView", "onVideoError,errorCode:" + i2 + ",extraCode:" + i3);
        this.f11618z = this.f11608A;
        this.f11610a = 4;
        InterfaceC2678c interfaceC2678c = this.f11609B;
        if (interfaceC2678c != null) {
            interfaceC2678c.mo14065a(i2, i3);
        }
    }

    protected ExpressVideoView getExpressVideoView() {
        return this.f11616x;
    }

    public InterfaceC1930c getVideoController() {
        ExpressVideoView expressVideoView = this.f11616x;
        if (expressVideoView != null) {
            return expressVideoView.getNativeVideoController();
        }
        return null;
    }

    public void setVideoAdListener(InterfaceC2678c interfaceC2678c) {
        this.f11609B = interfaceC2678c;
    }

    public InterfaceC2678c getVideoAdListener() {
        return this.f11609B;
    }
}
