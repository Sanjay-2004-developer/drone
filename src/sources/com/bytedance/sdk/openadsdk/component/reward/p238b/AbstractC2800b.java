package com.bytedance.sdk.openadsdk.component.reward.p238b;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.common.C2758f;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.C2939l;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.EnumC2899a;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b;
import com.bytedance.sdk.openadsdk.core.widget.DialogC3036a;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.p221b.C2699b;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3086e;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.google.android.material.badge.BadgeDrawable;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: RewardFullAdType.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.b.b */
/* loaded from: classes2.dex */
public abstract class AbstractC2800b extends C2799a {

    /* renamed from: k */
    protected String f10353k;

    /* renamed from: l */
    protected AbstractC2860e f10354l;

    /* renamed from: m */
    public DialogC3036a f10355m;

    /* renamed from: n */
    public LinearLayout f10356n;

    /* renamed from: o */
    private InterfaceC3086e f10357o;

    /* compiled from: RewardFullAdType.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.b.b$a */
    public interface a {
        /* renamed from: a */
        void mo15093a(boolean z);
    }

    /* renamed from: B */
    protected boolean mo15063B() {
        return true;
    }

    /* renamed from: a */
    public abstract void mo15066a(FrameLayout frameLayout);

    /* renamed from: d */
    public a mo15070d() {
        return null;
    }

    /* renamed from: e */
    public abstract boolean mo15071e();

    /* renamed from: f */
    public abstract boolean mo15072f();

    /* renamed from: g */
    public abstract void mo15073g();

    /* renamed from: n */
    public void mo15080n() {
    }

    /* renamed from: s */
    public void mo15085s() {
    }

    public AbstractC2800b(C2784a c2784a) {
        super(c2784a);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.C2799a
    /* renamed from: a */
    public void mo15052a(InterfaceC3015b interfaceC3015b, HandlerC2540x handlerC2540x) {
        super.mo15052a(interfaceC3015b, handlerC2540x);
        if (this.f10343a.f10090V.mo13769p()) {
            this.f10343a.f10085Q.m14990a(false);
        }
        if (C2947t.m16469k(this.f10343a.f10094a)) {
            this.f10343a.f10077I.m14792f();
        }
    }

    /* renamed from: a */
    public void mo15067a(RewardFullBaseLayout rewardFullBaseLayout) {
        int mo16218B = this.f10344b.mo16218B();
        if (mo16218B == 1 && !C2947t.m16469k(this.f10344b)) {
            m15059c(rewardFullBaseLayout);
            return;
        }
        if (mo16218B == 3) {
            m15060d(rewardFullBaseLayout);
        } else if (mo16218B == 5) {
            m15061e(rewardFullBaseLayout);
        } else {
            m15058b(rewardFullBaseLayout);
        }
    }

    /* renamed from: h */
    public RFEndCardBackUpLayout mo15074h() {
        return new RFEndCardBackUpLayout(this.f10343a.f10090V);
    }

    /* renamed from: i */
    public View m15075i() {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(this.f10343a.f10090V);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(this.f10343a.f10090V);
        pAGRelativeLayout.setId(520093708);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C3165ad.m18372b(this.f10343a.f10090V, 28.0f), C3165ad.m18372b(this.f10343a.f10090V, 28.0f));
        layoutParams.gravity = BadgeDrawable.TOP_END;
        layoutParams.topMargin = C3165ad.m18372b(this.f10343a.f10090V, 20.0f);
        layoutParams.rightMargin = C3165ad.m18372b(this.f10343a.f10090V, 24.0f);
        pAGRelativeLayout.setLayoutParams(layoutParams);
        pAGRelativeLayout.setBackgroundResource(C2535s.m13529d(this.f10343a.f10090V, "tt_mute_btn_bg"));
        pAGRelativeLayout.setGravity(17);
        pAGRelativeLayout.setVisibility(8);
        pAGRelativeLayout.setContentDescription(C2535s.m13523a(this.f10343a.f10090V, "tt_ad_close_text"));
        PAGImageView pAGImageView = new PAGImageView(this.f10343a.f10090V);
        pAGImageView.setId(520093706);
        pAGImageView.setLayoutParams(new RelativeLayout.LayoutParams(C3165ad.m18372b(this.f10343a.f10090V, 12.0f), C3165ad.m18372b(this.f10343a.f10090V, 12.0f)));
        pAGImageView.setImageResource(C2535s.m13529d(this.f10343a.f10090V, "tt_video_close_drawable"));
        pAGImageView.setContentDescription(C2535s.m13523a(this.f10343a.f10090V, "tt_ad_close_text"));
        pAGRelativeLayout.addView(pAGImageView);
        PAGLogoView pAGLogoView = new PAGLogoView(this.f10343a.f10090V);
        pAGLogoView.setId(520093757);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, C3165ad.m18372b(this.f10343a.f10090V, 14.0f));
        layoutParams2.gravity = BadgeDrawable.BOTTOM_START;
        layoutParams2.leftMargin = C3165ad.m18372b(this.f10343a.f10090V, 16.0f);
        layoutParams2.bottomMargin = C3165ad.m18372b(this.f10343a.f10090V, 100.0f);
        pAGLogoView.setLayoutParams(layoutParams2);
        PAGImageView pAGImageView2 = new PAGImageView(this.f10343a.f10090V);
        pAGImageView2.setId(C3174i.f13172bh);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(C3165ad.m18372b(this.f10343a.f10090V, 32.0f), C3165ad.m18372b(this.f10343a.f10090V, 14.0f));
        layoutParams3.gravity = BadgeDrawable.BOTTOM_END;
        layoutParams3.rightMargin = C3165ad.m18372b(this.f10343a.f10090V, 7.0f);
        layoutParams3.bottomMargin = C3165ad.m18372b(this.f10343a.f10090V, 100.0f);
        pAGImageView2.setLayoutParams(layoutParams3);
        pAGImageView2.setPadding(C3165ad.m18372b(this.f10343a.f10090V, 9.0f), 0, C3165ad.m18372b(this.f10343a.f10090V, 9.0f), 0);
        pAGImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        PlayableLoadingView playableLoadingView = new PlayableLoadingView(this.f10343a.f10090V);
        playableLoadingView.setId(C3174i.f13173bi);
        playableLoadingView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        playableLoadingView.setClickable(true);
        playableLoadingView.setFocusable(true);
        TopProxyLayout topProxyLayout = new TopProxyLayout(this.f10343a.f10090V);
        topProxyLayout.setId(C3174i.f13174bj);
        topProxyLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        pAGFrameLayout.addView(pAGRelativeLayout);
        pAGFrameLayout.addView(pAGLogoView);
        pAGFrameLayout.addView(pAGImageView2);
        pAGFrameLayout.addView(playableLoadingView);
        pAGFrameLayout.addView(topProxyLayout);
        return pAGFrameLayout;
    }

    /* renamed from: j */
    public View m15076j() {
        PAGRelativeLayout pAGRelativeLayout;
        if (this.f10344b.mo16218B() != 5) {
            pAGRelativeLayout = new PAGRelativeLayout(this.f10343a.f10090V);
            pAGRelativeLayout.setId(C3174i.f13171bg);
        } else {
            pAGRelativeLayout = null;
        }
        C2528l.m13477b("TTAD.RFAdType", "getLoadingFrameView" + pAGRelativeLayout);
        return pAGRelativeLayout;
    }

    /* renamed from: k */
    protected int mo15077k() {
        float f2 = 100.0f;
        if (this.f10344b.mo16218B() == 1 && !C2947t.m16469k(this.f10344b)) {
            f2 = 20.0f;
        }
        return C3165ad.m18372b(this.f10343a.f10091W, C2939l.m16095a(this.f10344b) ? 20.0f : f2);
    }

    /* renamed from: l */
    public void m15078l() {
        this.f10343a.f10079K.m14832a(this.f10343a.f10099f);
        this.f10343a.f10088T.m15367b();
        this.f10343a.f10088T.m15362a(mo15077k());
        this.f10343a.f10087S.m14739a();
        if (!this.f10343a.f10094a.mo16320at()) {
            if (this.f10343a.f10112s) {
                m15079m();
            }
            this.f10343a.f10085Q.m14980a();
        }
        this.f10343a.f10077I.m14768a();
        this.f10343a.f10086R.m14837a();
        if (C2947t.m16460b(this.f10343a.f10094a)) {
            this.f10343a.f10085Q.m15004h().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.f10343a.f10085Q.m15005i().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.f10343a.f10086R.m14848c(true);
            if (C2947t.m16469k(this.f10343a.f10094a)) {
                this.f10343a.f10088T.m15372d();
                C3165ad.m18358a((View) this.f10343a.f10085Q.m15004h(), 4);
                C3165ad.m18358a((View) this.f10343a.f10085Q.m15005i(), 0);
            }
        }
        if (C2942o.m16152c(this.f10343a.f10094a) || C2942o.m16150b(this.f10343a.f10094a)) {
            return;
        }
        this.f10343a.f10088T.mo15354a(C3165ad.m18372b(this.f10343a.f10091W, this.f10343a.f10105l), C3165ad.m18372b(this.f10343a.f10091W, this.f10343a.f10106m));
        this.f10343a.f10076H.m14731a();
        if (C2947t.m16469k(this.f10343a.f10094a)) {
            this.f10343a.f10085Q.m14990a(true);
            this.f10343a.f10085Q.m15001e();
            m15069a(false, false, false, C2699b.a.f9503c);
        } else if (this.f10343a.f10090V.mo13770q()) {
            this.f10343a.f10088T.m15368b(0);
        }
    }

    /* renamed from: m */
    public void m15079m() {
        LinearLayout linearLayout = (LinearLayout) this.f10343a.f10090V.findViewById(C3174i.f13201m);
        this.f10356n = linearLayout;
        C3165ad.m18358a((View) linearLayout, 8);
        this.f10343a.f10084P = new C2758f(this.f10343a.f10090V, this.f10343a.f10094a, "landingpage_endcard");
        this.f10343a.f10084P.m14531c().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC2800b.this.f10343a.f10088T.m15381j().performClick();
            }
        });
        this.f10356n.addView(this.f10343a.f10084P.m14533e(), new LinearLayout.LayoutParams(-1, -1));
        this.f10343a.f10085Q.m14985a(this.f10343a.f10084P);
    }

    /* renamed from: a */
    public void m15069a(boolean z, boolean z2, boolean z3, int i2) {
        this.f10343a.f10087S.m14741a(z, z2, z3, this, i2);
    }

    /* renamed from: o */
    public void m15081o() {
        DialogC3036a dialogC3036a = this.f10355m;
        if (dialogC3036a == null || !dialogC3036a.isShowing()) {
            return;
        }
        this.f10355m.dismiss();
    }

    /* renamed from: p */
    public void m15082p() {
        if (this.f10343a.f10112s) {
            return;
        }
        this.f10343a.f10086R.m14853f();
        this.f10343a.f10088T.m15377f(0);
    }

    /* renamed from: q */
    public void m15083q() {
        this.f10352j.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
    }

    /* renamed from: r */
    public void mo15084r() {
        if (this.f10343a.f10114u.get() && !this.f10343a.f10112s && this.f10343a.f10074F.getAndSet(false)) {
            if (this.f10343a.f10113t >= 0 || this.f10343a.f10113t == -1) {
                Message obtain = Message.obtain();
                obtain.what = 700;
                obtain.arg1 = this.f10343a.f10113t;
                this.f10343a.f10092X.sendMessage(obtain);
            }
        }
    }

    /* renamed from: t */
    public void mo15086t() {
        if (this.f10343a == null) {
            return;
        }
        if (this.f10343a.f10088T != null) {
            this.f10343a.f10088T.m15388q();
        }
        this.f10343a.f10098e = false;
        C2528l.m13477b("TTAD.RFAdType", "onPause mIsActivityShow=" + this.f10343a.f10098e + " mIsMute=" + this.f10343a.f10097d);
        if (!this.f10343a.f10115v.get()) {
            this.f10343a.f10075G.m14904j();
        }
        m15083q();
        this.f10343a.f10085Q.m15014r();
        this.f10343a.f10077I.m14801m();
        if (this.f10343a.f10114u.get()) {
            this.f10343a.f10074F.set(true);
        }
    }

    /* renamed from: u */
    public void mo15087u() {
        if (this.f10343a == null) {
            return;
        }
        if (this.f10343a.f10088T != null) {
            this.f10343a.f10088T.m15387p();
        }
        C2528l.m13477b("TTAD.RFAdType", "onStop mIsMute=" + this.f10343a.f10097d + " mLast=" + this.f10343a.f10083O.m17745a() + " mVolume=" + DeviceUtils.m18211f());
        this.f10343a.f10085Q.m15013q();
        if (this.f10343a.f10097d) {
            this.f10343a.f10090V.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractC2800b.this.f10343a.f10083O.m17745a() > 0) {
                        AbstractC2800b.this.f10343a.f10083O.m17747a(false);
                    }
                }
            });
        }
    }

    /* renamed from: v */
    public void m15088v() {
        if (this.f10343a.f10078J != null) {
            this.f10343a.f10078J.m15347f();
        }
        if (this.f10343a.f10088T != null) {
            this.f10343a.f10088T.m15385n();
        }
        this.f10343a.f10075G.m14896d(this.f10343a.f10099f);
        if (!mo15071e() && !this.f10343a.f10114u.get()) {
            this.f10343a.f10085Q.m15020x();
        }
        this.f10343a.f10085Q.m15010n();
        this.f10343a.f10077I.m14789e();
        this.f10343a.f10088T.m15383l();
        this.f10343a.f10087S.m14744c();
        this.f10343a.f10079K.m14834b();
    }

    /* renamed from: w */
    public void m15089w() {
        int mo16909q;
        if (C2985o.m16727d().mo16914s(String.valueOf(this.f10343a.f10108o)) == 1) {
            if (this.f10343a.f10099f) {
                if (C2947t.m16469k(this.f10343a.f10094a)) {
                    mo16909q = C2985o.m16727d().mo16861a(String.valueOf(this.f10343a.f10108o), true);
                } else {
                    mo16909q = C2985o.m16727d().mo16895j(String.valueOf(this.f10343a.f10108o));
                }
            } else if (C2947t.m16469k(this.f10343a.f10094a)) {
                mo16909q = C2985o.m16727d().mo16861a(String.valueOf(this.f10343a.f10108o), false);
            } else {
                mo16909q = C2985o.m16727d().mo16909q(String.valueOf(this.f10343a.f10108o));
            }
            if (this.f10343a.f10088T != null && this.f10343a.f10088T.m15380i()) {
                if (this.f10343a.f10088T != null) {
                    this.f10343a.f10088T.m15381j().performClick();
                }
            } else if ((!this.f10343a.f10114u.get() || C2947t.m16469k(this.f10343a.f10094a)) && mo16909q != -1) {
                if (((this.f10343a.f10075G == null || this.f10343a.f10075G.m14902h() < mo16909q * 1000) && (this.f10343a.f10077I == null || this.f10343a.f10077I.m14798j() - this.f10343a.f10077I.m14799k() < mo16909q)) || this.f10343a.f10086R == null) {
                    return;
                }
                this.f10343a.f10086R.m14849d();
            }
        }
    }

    /* renamed from: x */
    public void m15090x() {
        this.f10343a.f10086R.m14847c();
        this.f10343a.f10086R.m14852e(true);
    }

    /* renamed from: y */
    public void m15091y() {
        this.f10354l = this.f10343a.f10080L.m14818c();
    }

    /* renamed from: z */
    public void mo15092z() {
        if (!mo15072f() && ((this instanceof C2805g) || (this instanceof C2806h))) {
            this.f10343a.f10080L.m14816b();
        } else {
            if (this.f10351i.mo13783a(this.f10347e.m14903i(), false)) {
                return;
            }
            this.f10352j.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
            m15064a(C2699b.a.f9501a);
            this.f10347e.m14879a(!this.f10347e.m14920z() ? 1 : 0, 4);
        }
    }

    /* renamed from: a */
    public void m15064a(int i2) {
        this.f10347e.m14907m();
        m15069a(false, true, false, i2);
        if (this.f10343a.f10099f) {
            this.f10351i.mo13790c(10000);
        }
    }

    /* renamed from: a */
    public void m15068a(InterfaceC3086e interfaceC3086e) {
        this.f10357o = interfaceC3086e;
        m15056c();
        if (!this.f10343a.f10094a.mo16320at() && mo15063B()) {
            m15062A();
        }
        if (mo15063B()) {
            this.f10343a.f10087S.m14743b();
        }
        if (C2942o.m16152c(this.f10343a.f10094a)) {
            this.f10352j.sendEmptyMessageDelayed(500, 100L);
        }
        this.f10343a.f10088T.m15366a(this.f10343a.f10104k == 100.0f);
        m15091y();
        mo15073g();
    }

    /* renamed from: A */
    protected final void m15062A() {
        if (this.f10343a.f10090V.isFinishing()) {
            return;
        }
        this.f10343a.f10085Q.m15009m();
        String str = this.f10343a.f10099f ? "reward_endcard" : "fullscreen_endcard";
        this.f10343a.f10085Q.m14988a(Boolean.valueOf(this.f10343a.f10090V.mo13768o()), this.f10357o, str);
        this.f10343a.f10085Q.m14989a(str, this.f10343a.f10090V);
        this.f10343a.f10077I.m14774a(this.f10357o, this.f10343a.f10097d);
        this.f10343a.f10085Q.m15001e();
    }

    /* renamed from: a */
    public void m15065a(Message message) {
        C2528l.m13477b("TTAD.RFAdType", "handleMsg: " + message.what);
        int i2 = message.what;
        if (i2 == 1) {
            m15090x();
            return;
        }
        if (i2 == 300) {
            m15064a(C2699b.a.f9502b);
            this.f10343a.f10075G.m14879a(!this.f10343a.f10075G.m14920z() ? 1 : 0, 1 ^ (this.f10343a.f10075G.m14920z() ? 1 : 0));
            if (this.f10343a.f10094a.mo16321au() == null || this.f10343a.f10094a.mo16321au().m15680a() == null) {
                return;
            }
            this.f10343a.f10094a.mo16321au().m15680a().m15804a(EnumC2899a.GENERAL_LINEAR_AD_ERROR);
            return;
        }
        if (i2 == 400) {
            this.f10343a.f10075G.m14907m();
            m15069a(false, true, false, 3);
            return;
        }
        if (i2 == 500) {
            if (!C2947t.m16460b(this.f10343a.f10094a)) {
                this.f10343a.f10086R.m14848c(false);
            }
            SSWebView m15004h = this.f10343a.f10085Q.m15004h();
            if (m15004h != null && m15004h.getWebView() != null) {
                m15004h.m13599i();
                m15004h.getWebView().resumeTimers();
            }
            if (this.f10343a.f10085Q.m15004h() != null) {
                this.f10343a.f10085Q.m14981a(1.0f);
                this.f10343a.f10088T.m15361a(1.0f);
            }
            if (!this.f10343a.f10090V.mo13768o() && this.f10343a.f10075G.m14893b() && this.f10343a.f10071C.get()) {
                this.f10343a.f10075G.m14907m();
                return;
            }
            return;
        }
        if (i2 == 600) {
            m15082p();
            return;
        }
        if (i2 != 700) {
            return;
        }
        int i3 = message.arg1;
        if (this.f10343a.f10074F.get()) {
            return;
        }
        if (i3 > 0) {
            this.f10343a.f10086R.m14844b();
            this.f10343a.f10086R.m14841a((i3 / 1000) + ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
            this.f10343a.f10086R.m14852e(false);
            Message obtain = Message.obtain();
            obtain.what = 700;
            obtain.arg1 = i3 - 1000;
            C2784a c2784a = this.f10343a;
            c2784a.f10113t -= 1000;
            this.f10352j.sendMessageDelayed(obtain, 1000L);
            return;
        }
        this.f10352j.removeMessages(700);
        if (C2947t.m16461c(this.f10344b) && this.f10343a.f10085Q.m15012p()) {
            m15090x();
        } else {
            m15082p();
        }
    }

    /* renamed from: b */
    static void m15058b(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(C3174i.f13198j);
        frameLayout.addView(pAGFrameLayout, new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout.addView(m15057a(context));
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setId(C3174i.f13200l);
        rFDownloadBarLayout.setPadding(C3165ad.m18372b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setBackgroundColor(C2535s.m13533h(context, "tt_download_bar_background_new"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C3165ad.m18372b(context, 90.0f));
        layoutParams.gravity = 80;
        frameLayout.addView(rFDownloadBarLayout, layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(C3174i.f13201m);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView(pAGLinearLayout, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setId(C3174i.f13202n);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        frameLayout.addView(sSWebView, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setId(C3174i.f13203o);
        sSWebView2.setVisibility(8);
        frameLayout.addView(sSWebView2, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: a */
    protected static FrameLayout m15057a(Context context) {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(C3174i.f13199k);
        pAGFrameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGFrameLayout.setLayoutParams(layoutParams);
        return pAGFrameLayout;
    }

    /* renamed from: c */
    private void m15059c(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        frameLayout.addView(pAGRelativeLayout, new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(C3174i.f13199k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C3165ad.m18372b(context, 211.0f));
        layoutParams.addRule(13);
        pAGRelativeLayout.addView(pAGFrameLayout, layoutParams);
        View view = new View(context);
        view.setVisibility(8);
        view.setId(C3174i.f13204p);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(2, C3174i.f13199k);
        pAGRelativeLayout.addView(view, layoutParams2);
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setId(C3174i.f13200l);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 280.0f), C3165ad.m18372b(context, 70.0f));
        layoutParams3.addRule(2, C3174i.f13199k);
        layoutParams3.addRule(14);
        layoutParams3.bottomMargin = C3165ad.m18372b(context, 33.0f);
        pAGRelativeLayout.addView(rFDownloadBarLayout, layoutParams3);
        View view2 = new View(context);
        view2.setId(C3174i.f13154aq);
        view2.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(3, C3174i.f13199k);
        pAGRelativeLayout.addView(view2, layoutParams4);
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setLines(1);
        pAGTextView.setGravity(17);
        pAGTextView.setText(C2535s.m13526b(context, "tt_video_download_apk"));
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 15.0f);
        pAGTextView.setBackgroundResource(C2535s.m13529d(context, "tt_reward_video_download_btn_bg"));
        pAGTextView.setId(520093705);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(C3165ad.m18372b(context, 260.0f), C3165ad.m18372b(context, 36.0f));
        layoutParams5.addRule(3, C3174i.f13199k);
        layoutParams5.addRule(14);
        layoutParams5.topMargin = C3165ad.m18372b(context, 70.0f);
        pAGRelativeLayout.addView(pAGTextView, layoutParams5);
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(C3174i.f13202n);
        pAGRelativeLayout.addView(sSWebView, new RelativeLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(C3174i.f13203o);
        pAGRelativeLayout.addView(sSWebView2, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* renamed from: d */
    private void m15060d(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        frameLayout.addView(m15057a(context));
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setBackgroundResource(C2535s.m13529d(context, "tt_reward_full_new_bar_bg"));
        rFDownloadBarLayout.setPadding(C3165ad.m18372b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setId(C3174i.f13200l);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C3165ad.m18372b(context, 76.0f));
        layoutParams.gravity = 80;
        layoutParams.leftMargin = C3165ad.m18372b(context, 10.0f);
        layoutParams.rightMargin = C3165ad.m18372b(context, 10.0f);
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        layoutParams.bottomMargin = C3165ad.m18372b(context, 14.0f);
        frameLayout.addView(rFDownloadBarLayout, layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(C3174i.f13201m);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView(pAGLinearLayout, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(C3174i.f13202n);
        frameLayout.addView(sSWebView, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(C3174i.f13203o);
        frameLayout.addView(sSWebView2, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: e */
    private void m15061e(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        frameLayout.addView(m15057a(context));
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setBackgroundResource(C2535s.m13529d(context, "tt_reward_full_new_bar_bg"));
        rFDownloadBarLayout.setPadding(C3165ad.m18372b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setId(C3174i.f13200l);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C3165ad.m18372b(context, 76.0f));
        layoutParams.gravity = 80;
        layoutParams.leftMargin = C3165ad.m18372b(context, 10.0f);
        layoutParams.rightMargin = C3165ad.m18372b(context, 10.0f);
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        layoutParams.bottomMargin = C3165ad.m18372b(context, 14.0f);
        frameLayout.addView(rFDownloadBarLayout, layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(C3174i.f13201m);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView(pAGLinearLayout, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(C3174i.f13202n);
        frameLayout.addView(sSWebView, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(C3174i.f13203o);
        frameLayout.addView(sSWebView2, new FrameLayout.LayoutParams(-1, -1));
    }
}
