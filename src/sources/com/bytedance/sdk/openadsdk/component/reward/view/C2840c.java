package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2975g;
import com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2980l;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;

/* compiled from: RewardFullExpressVideoLayout.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.c */
/* loaded from: classes2.dex */
public class C2840c {

    /* renamed from: a */
    InterfaceC3194c f10658a;

    /* renamed from: b */
    Handler f10659b;

    /* renamed from: c */
    boolean f10660c = false;

    /* renamed from: d */
    boolean f10661d = false;

    /* renamed from: e */
    boolean f10662e = false;

    /* renamed from: f */
    private final Activity f10663f;

    /* renamed from: g */
    private final AbstractC2944q f10664g;

    /* renamed from: h */
    private final String f10665h;

    /* renamed from: i */
    private FullRewardExpressView f10666i;

    /* renamed from: j */
    private final C2784a f10667j;

    /* renamed from: k */
    private boolean f10668k;

    public C2840c(C2784a c2784a) {
        this.f10667j = c2784a;
        this.f10663f = c2784a.f10090V;
        this.f10664g = c2784a.f10094a;
        this.f10665h = c2784a.f10100g;
    }

    /* renamed from: a */
    public void m15337a(AdSlot adSlot) {
        if (this.f10662e) {
            return;
        }
        this.f10662e = true;
        this.f10666i = new FullRewardExpressView(this.f10667j, adSlot, this.f10665h);
    }

    /* renamed from: a */
    public FullRewardExpressView m15336a() {
        return this.f10666i;
    }

    /* renamed from: b */
    public FrameLayout m15342b() {
        FullRewardExpressView fullRewardExpressView = this.f10666i;
        if (fullRewardExpressView == null) {
            return null;
        }
        FrameLayout videoFrameLayout = fullRewardExpressView.getVideoFrameLayout();
        if (this.f10666i.m16604n()) {
            m15353l();
        }
        return videoFrameLayout;
    }

    /* renamed from: c */
    public boolean m15344c() {
        return this.f10660c;
    }

    /* renamed from: a */
    public void m15341a(boolean z) {
        this.f10660c = z;
    }

    /* renamed from: d */
    public boolean m15345d() {
        return this.f10661d;
    }

    /* renamed from: b */
    public void m15343b(boolean z) {
        this.f10661d = z;
    }

    /* renamed from: a */
    public void m15339a(C2975g c2975g, C2974f c2974f) {
        AbstractC2944q abstractC2944q;
        if (this.f10666i == null || (abstractC2944q = this.f10664g) == null) {
            return;
        }
        this.f10658a = m15335a(abstractC2944q);
        c2975g.m15479a(this.f10666i);
        c2975g.m15485a(this.f10658a);
        this.f10666i.setClickListener(c2975g);
        c2974f.m15479a((View) this.f10666i);
        c2974f.m15485a(this.f10658a);
        this.f10666i.setClickCreativeListener(c2974f);
    }

    /* renamed from: a */
    private InterfaceC3194c m15335a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q.mo16238M() == 4) {
            return C3195d.m18516a(this.f10663f, abstractC2944q, this.f10665h);
        }
        return null;
    }

    /* renamed from: a */
    public void m15340a(InterfaceC2980l interfaceC2980l) {
        FullRewardExpressView fullRewardExpressView = this.f10666i;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressVideoListenerProxy(interfaceC2980l);
    }

    /* renamed from: a */
    public void m15338a(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        FullRewardExpressView fullRewardExpressView = this.f10666i;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressInteractionListener(pAGBannerAdWrapperListener);
    }

    /* renamed from: e */
    public Handler m15346e() {
        if (this.f10659b == null) {
            this.f10659b = new Handler(Looper.getMainLooper());
        }
        return this.f10659b;
    }

    /* renamed from: f */
    public void m15347f() {
        if (this.f10668k) {
            return;
        }
        this.f10668k = true;
        FullRewardExpressView fullRewardExpressView = this.f10666i;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.m16602l();
        }
        Handler handler = this.f10659b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* renamed from: g */
    public void m15348g() {
        FullRewardExpressView fullRewardExpressView = this.f10666i;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.m16601k();
        }
    }

    /* renamed from: h */
    public boolean m15349h() {
        FullRewardExpressView fullRewardExpressView = this.f10666i;
        if (fullRewardExpressView == null) {
            return false;
        }
        return fullRewardExpressView.m16604n();
    }

    /* renamed from: i */
    public int m15350i() {
        FullRewardExpressView fullRewardExpressView = this.f10666i;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getDynamicShowType();
        }
        return 0;
    }

    /* renamed from: j */
    public void m15351j() {
        FullRewardExpressView fullRewardExpressView = this.f10666i;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.m16599i();
    }

    /* renamed from: k */
    public void m15352k() {
        FullRewardExpressView fullRewardExpressView = this.f10666i;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.m16600j();
        this.f10666i.m16601k();
    }

    /* renamed from: l */
    public void m15353l() {
        if (AbstractC2944q.m16212c(this.f10664g) && this.f10664g.mo16216A() == 3 && this.f10664g.mo16218B() == 0) {
            try {
                if (this.f10664g.mo16311ak() == 1) {
                    int m18372b = C3165ad.m18372b(C2985o.m16723a(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.f10666i.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = m18372b;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
