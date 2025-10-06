package com.bytedance.sdk.openadsdk.component.reward.b;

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
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.b.b;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.google.android.material.badge.BadgeDrawable;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: RewardFullAdType.java */
/* loaded from: classes2.dex */
public abstract class b extends com.bytedance.sdk.openadsdk.component.reward.b.a {

    /* renamed from: k, reason: collision with root package name */
    protected String f5430k;

    /* renamed from: l, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.core.b.e f5431l;

    /* renamed from: m, reason: collision with root package name */
    public com.bytedance.sdk.openadsdk.core.widget.a f5432m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f5433n;

    /* renamed from: o, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.i.e f5434o;

    /* compiled from: RewardFullAdType.java */
    public interface a {
        void a(boolean z);
    }

    protected boolean B() {
        return true;
    }

    public abstract void a(FrameLayout frameLayout);

    public a d() {
        return null;
    }

    public abstract boolean e();

    public abstract boolean f();

    public abstract void g();

    public void n() {
    }

    public void s() {
    }

    public b(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        super(aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.a
    public void a(com.bytedance.sdk.openadsdk.core.video.c.b bVar, x xVar) {
        super.a(bVar, xVar);
        if (this.f5420a.V.p()) {
            this.f5420a.Q.a(false);
        }
        if (t.k(this.f5420a.f5216a)) {
            this.f5420a.I.f();
        }
    }

    public void a(RewardFullBaseLayout rewardFullBaseLayout) {
        int B = this.f5421b.B();
        if (B == 1 && !t.k(this.f5421b)) {
            c(rewardFullBaseLayout);
            return;
        }
        if (B == 3) {
            d(rewardFullBaseLayout);
        } else if (B == 5) {
            e(rewardFullBaseLayout);
        } else {
            b(rewardFullBaseLayout);
        }
    }

    public RFEndCardBackUpLayout h() {
        return new RFEndCardBackUpLayout(this.f5420a.V);
    }

    public View i() {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(this.f5420a.V);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(this.f5420a.V);
        pAGRelativeLayout.setId(520093708);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ad.b(this.f5420a.V, 28.0f), ad.b(this.f5420a.V, 28.0f));
        layoutParams.gravity = BadgeDrawable.TOP_END;
        layoutParams.topMargin = ad.b(this.f5420a.V, 20.0f);
        layoutParams.rightMargin = ad.b(this.f5420a.V, 24.0f);
        pAGRelativeLayout.setLayoutParams(layoutParams);
        pAGRelativeLayout.setBackgroundResource(s.d(this.f5420a.V, "tt_mute_btn_bg"));
        pAGRelativeLayout.setGravity(17);
        pAGRelativeLayout.setVisibility(8);
        pAGRelativeLayout.setContentDescription(s.a(this.f5420a.V, "tt_ad_close_text"));
        PAGImageView pAGImageView = new PAGImageView(this.f5420a.V);
        pAGImageView.setId(520093706);
        pAGImageView.setLayoutParams(new RelativeLayout.LayoutParams(ad.b(this.f5420a.V, 12.0f), ad.b(this.f5420a.V, 12.0f)));
        pAGImageView.setImageResource(s.d(this.f5420a.V, "tt_video_close_drawable"));
        pAGImageView.setContentDescription(s.a(this.f5420a.V, "tt_ad_close_text"));
        pAGRelativeLayout.addView(pAGImageView);
        PAGLogoView pAGLogoView = new PAGLogoView(this.f5420a.V);
        pAGLogoView.setId(520093757);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, ad.b(this.f5420a.V, 14.0f));
        layoutParams2.gravity = BadgeDrawable.BOTTOM_START;
        layoutParams2.leftMargin = ad.b(this.f5420a.V, 16.0f);
        layoutParams2.bottomMargin = ad.b(this.f5420a.V, 100.0f);
        pAGLogoView.setLayoutParams(layoutParams2);
        PAGImageView pAGImageView2 = new PAGImageView(this.f5420a.V);
        pAGImageView2.setId(com.bytedance.sdk.openadsdk.utils.i.bh);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(ad.b(this.f5420a.V, 32.0f), ad.b(this.f5420a.V, 14.0f));
        layoutParams3.gravity = BadgeDrawable.BOTTOM_END;
        layoutParams3.rightMargin = ad.b(this.f5420a.V, 7.0f);
        layoutParams3.bottomMargin = ad.b(this.f5420a.V, 100.0f);
        pAGImageView2.setLayoutParams(layoutParams3);
        pAGImageView2.setPadding(ad.b(this.f5420a.V, 9.0f), 0, ad.b(this.f5420a.V, 9.0f), 0);
        pAGImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        PlayableLoadingView playableLoadingView = new PlayableLoadingView(this.f5420a.V);
        playableLoadingView.setId(com.bytedance.sdk.openadsdk.utils.i.bi);
        playableLoadingView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        playableLoadingView.setClickable(true);
        playableLoadingView.setFocusable(true);
        TopProxyLayout topProxyLayout = new TopProxyLayout(this.f5420a.V);
        topProxyLayout.setId(com.bytedance.sdk.openadsdk.utils.i.bj);
        topProxyLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        pAGFrameLayout.addView(pAGRelativeLayout);
        pAGFrameLayout.addView(pAGLogoView);
        pAGFrameLayout.addView(pAGImageView2);
        pAGFrameLayout.addView(playableLoadingView);
        pAGFrameLayout.addView(topProxyLayout);
        return pAGFrameLayout;
    }

    public View j() {
        PAGRelativeLayout pAGRelativeLayout;
        if (this.f5421b.B() != 5) {
            pAGRelativeLayout = new PAGRelativeLayout(this.f5420a.V);
            pAGRelativeLayout.setId(com.bytedance.sdk.openadsdk.utils.i.bg);
        } else {
            pAGRelativeLayout = null;
        }
        l.b("TTAD.RFAdType", "getLoadingFrameView" + pAGRelativeLayout);
        return pAGRelativeLayout;
    }

    protected int k() {
        float f2 = 100.0f;
        if (this.f5421b.B() == 1 && !t.k(this.f5421b)) {
            f2 = 20.0f;
        }
        return ad.b(this.f5420a.W, com.bytedance.sdk.openadsdk.core.model.l.a(this.f5421b) ? 20.0f : f2);
    }

    public void l() {
        this.f5420a.K.a(this.f5420a.f5221f);
        this.f5420a.T.b();
        this.f5420a.T.a(k());
        this.f5420a.S.a();
        if (!this.f5420a.f5216a.at()) {
            if (this.f5420a.f5234s) {
                m();
            }
            this.f5420a.Q.a();
        }
        this.f5420a.I.a();
        this.f5420a.R.a();
        if (t.b(this.f5420a.f5216a)) {
            this.f5420a.Q.h().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.f5420a.Q.i().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.f5420a.R.c(true);
            if (t.k(this.f5420a.f5216a)) {
                this.f5420a.T.d();
                ad.a((View) this.f5420a.Q.h(), 4);
                ad.a((View) this.f5420a.Q.i(), 0);
            }
        }
        if (o.c(this.f5420a.f5216a) || o.b(this.f5420a.f5216a)) {
            return;
        }
        this.f5420a.T.a(ad.b(this.f5420a.W, this.f5420a.f5227l), ad.b(this.f5420a.W, this.f5420a.f5228m));
        this.f5420a.H.a();
        if (t.k(this.f5420a.f5216a)) {
            this.f5420a.Q.a(true);
            this.f5420a.Q.e();
            a(false, false, false, b.a.f4678c);
        } else if (this.f5420a.V.q()) {
            this.f5420a.T.b(0);
        }
    }

    public void m() {
        LinearLayout linearLayout = (LinearLayout) this.f5420a.V.findViewById(com.bytedance.sdk.openadsdk.utils.i.f7729m);
        this.f5433n = linearLayout;
        ad.a((View) linearLayout, 8);
        this.f5420a.P = new com.bytedance.sdk.openadsdk.common.f(this.f5420a.V, this.f5420a.f5216a, "landingpage_endcard");
        this.f5420a.P.c().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.f5420a.T.j().performClick();
            }
        });
        this.f5433n.addView(this.f5420a.P.e(), new LinearLayout.LayoutParams(-1, -1));
        this.f5420a.Q.a(this.f5420a.P);
    }

    public void a(boolean z, boolean z2, boolean z3, int i2) {
        this.f5420a.S.a(z, z2, z3, this, i2);
    }

    public void o() {
        com.bytedance.sdk.openadsdk.core.widget.a aVar = this.f5432m;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        this.f5432m.dismiss();
    }

    public void p() {
        if (this.f5420a.f5234s) {
            return;
        }
        this.f5420a.R.f();
        this.f5420a.T.f(0);
    }

    public void q() {
        this.f5429j.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
    }

    public void r() {
        if (this.f5420a.u.get() && !this.f5420a.f5234s && this.f5420a.F.getAndSet(false)) {
            if (this.f5420a.t >= 0 || this.f5420a.t == -1) {
                Message obtain = Message.obtain();
                obtain.what = 700;
                obtain.arg1 = this.f5420a.t;
                this.f5420a.X.sendMessage(obtain);
            }
        }
    }

    public void t() {
        if (this.f5420a == null) {
            return;
        }
        if (this.f5420a.T != null) {
            this.f5420a.T.q();
        }
        this.f5420a.f5220e = false;
        l.b("TTAD.RFAdType", "onPause mIsActivityShow=" + this.f5420a.f5220e + " mIsMute=" + this.f5420a.f5219d);
        if (!this.f5420a.v.get()) {
            this.f5420a.G.j();
        }
        q();
        this.f5420a.Q.r();
        this.f5420a.I.m();
        if (this.f5420a.u.get()) {
            this.f5420a.F.set(true);
        }
    }

    public void u() {
        if (this.f5420a == null) {
            return;
        }
        if (this.f5420a.T != null) {
            this.f5420a.T.p();
        }
        l.b("TTAD.RFAdType", "onStop mIsMute=" + this.f5420a.f5219d + " mLast=" + this.f5420a.O.a() + " mVolume=" + DeviceUtils.f());
        this.f5420a.Q.q();
        if (this.f5420a.f5219d) {
            this.f5420a.V.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.f5420a.O.a() > 0) {
                        b.this.f5420a.O.a(false);
                    }
                }
            });
        }
    }

    public void v() {
        if (this.f5420a.J != null) {
            this.f5420a.J.f();
        }
        if (this.f5420a.T != null) {
            this.f5420a.T.n();
        }
        this.f5420a.G.d(this.f5420a.f5221f);
        if (!e() && !this.f5420a.u.get()) {
            this.f5420a.Q.x();
        }
        this.f5420a.Q.n();
        this.f5420a.I.e();
        this.f5420a.T.l();
        this.f5420a.S.c();
        this.f5420a.K.b();
    }

    public void w() {
        int q2;
        if (com.bytedance.sdk.openadsdk.core.o.d().s(String.valueOf(this.f5420a.f5230o)) == 1) {
            if (this.f5420a.f5221f) {
                if (t.k(this.f5420a.f5216a)) {
                    q2 = com.bytedance.sdk.openadsdk.core.o.d().a(String.valueOf(this.f5420a.f5230o), true);
                } else {
                    q2 = com.bytedance.sdk.openadsdk.core.o.d().j(String.valueOf(this.f5420a.f5230o));
                }
            } else if (t.k(this.f5420a.f5216a)) {
                q2 = com.bytedance.sdk.openadsdk.core.o.d().a(String.valueOf(this.f5420a.f5230o), false);
            } else {
                q2 = com.bytedance.sdk.openadsdk.core.o.d().q(String.valueOf(this.f5420a.f5230o));
            }
            if (this.f5420a.T != null && this.f5420a.T.i()) {
                if (this.f5420a.T != null) {
                    this.f5420a.T.j().performClick();
                }
            } else if ((!this.f5420a.u.get() || t.k(this.f5420a.f5216a)) && q2 != -1) {
                if (((this.f5420a.G == null || this.f5420a.G.h() < q2 * 1000) && (this.f5420a.I == null || this.f5420a.I.j() - this.f5420a.I.k() < q2)) || this.f5420a.R == null) {
                    return;
                }
                this.f5420a.R.d();
            }
        }
    }

    public void x() {
        this.f5420a.R.c();
        this.f5420a.R.e(true);
    }

    public void y() {
        this.f5431l = this.f5420a.L.c();
    }

    public void z() {
        if (!f() && ((this instanceof g) || (this instanceof h))) {
            this.f5420a.L.b();
        } else {
            if (this.f5428i.a(this.f5424e.i(), false)) {
                return;
            }
            this.f5429j.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
            a(b.a.f4676a);
            this.f5424e.a(!this.f5424e.z() ? 1 : 0, 4);
        }
    }

    public void a(int i2) {
        this.f5424e.m();
        a(false, true, false, i2);
        if (this.f5420a.f5221f) {
            this.f5428i.c(10000);
        }
    }

    public void a(com.bytedance.sdk.openadsdk.i.e eVar) {
        this.f5434o = eVar;
        c();
        if (!this.f5420a.f5216a.at() && B()) {
            A();
        }
        if (B()) {
            this.f5420a.S.b();
        }
        if (o.c(this.f5420a.f5216a)) {
            this.f5429j.sendEmptyMessageDelayed(500, 100L);
        }
        this.f5420a.T.a(this.f5420a.f5226k == 100.0f);
        y();
        g();
    }

    protected final void A() {
        if (this.f5420a.V.isFinishing()) {
            return;
        }
        this.f5420a.Q.m();
        String str = this.f5420a.f5221f ? "reward_endcard" : "fullscreen_endcard";
        this.f5420a.Q.a(Boolean.valueOf(this.f5420a.V.o()), this.f5434o, str);
        this.f5420a.Q.a(str, this.f5420a.V);
        this.f5420a.I.a(this.f5434o, this.f5420a.f5219d);
        this.f5420a.Q.e();
    }

    public void a(Message message) {
        l.b("TTAD.RFAdType", "handleMsg: " + message.what);
        int i2 = message.what;
        if (i2 == 1) {
            x();
            return;
        }
        if (i2 == 300) {
            a(b.a.f4677b);
            this.f5420a.G.a(!this.f5420a.G.z() ? 1 : 0, 1 ^ (this.f5420a.G.z() ? 1 : 0));
            if (this.f5420a.f5216a.au() == null || this.f5420a.f5216a.au().a() == null) {
                return;
            }
            this.f5420a.f5216a.au().a().a(com.bytedance.sdk.openadsdk.core.g.a.a.GENERAL_LINEAR_AD_ERROR);
            return;
        }
        if (i2 == 400) {
            this.f5420a.G.m();
            a(false, true, false, 3);
            return;
        }
        if (i2 == 500) {
            if (!t.b(this.f5420a.f5216a)) {
                this.f5420a.R.c(false);
            }
            SSWebView h2 = this.f5420a.Q.h();
            if (h2 != null && h2.getWebView() != null) {
                h2.i();
                h2.getWebView().resumeTimers();
            }
            if (this.f5420a.Q.h() != null) {
                this.f5420a.Q.a(1.0f);
                this.f5420a.T.a(1.0f);
            }
            if (!this.f5420a.V.o() && this.f5420a.G.b() && this.f5420a.C.get()) {
                this.f5420a.G.m();
                return;
            }
            return;
        }
        if (i2 == 600) {
            p();
            return;
        }
        if (i2 != 700) {
            return;
        }
        int i3 = message.arg1;
        if (this.f5420a.F.get()) {
            return;
        }
        if (i3 > 0) {
            this.f5420a.R.b();
            this.f5420a.R.a((i3 / 1000) + ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
            this.f5420a.R.e(false);
            Message obtain = Message.obtain();
            obtain.what = 700;
            obtain.arg1 = i3 - 1000;
            com.bytedance.sdk.openadsdk.component.reward.a.a aVar = this.f5420a;
            aVar.t -= 1000;
            this.f5429j.sendMessageDelayed(obtain, 1000L);
            return;
        }
        this.f5429j.removeMessages(700);
        if (t.c(this.f5421b) && this.f5420a.Q.p()) {
            x();
        } else {
            p();
        }
    }

    static void b(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7726j);
        frameLayout.addView(pAGFrameLayout, new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout.addView(a(context));
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7728l);
        rFDownloadBarLayout.setPadding(ad.b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setBackgroundColor(s.h(context, "tt_download_bar_background_new"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ad.b(context, 90.0f));
        layoutParams.gravity = 80;
        frameLayout.addView(rFDownloadBarLayout, layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7729m);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView(pAGLinearLayout, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.f7730n);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        frameLayout.addView(sSWebView, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setId(com.bytedance.sdk.openadsdk.utils.i.f7731o);
        sSWebView2.setVisibility(8);
        frameLayout.addView(sSWebView2, new FrameLayout.LayoutParams(-1, -1));
    }

    protected static FrameLayout a(Context context) {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7727k);
        pAGFrameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGFrameLayout.setLayoutParams(layoutParams);
        return pAGFrameLayout;
    }

    private void c(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        frameLayout.addView(pAGRelativeLayout, new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7727k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, ad.b(context, 211.0f));
        layoutParams.addRule(13);
        pAGRelativeLayout.addView(pAGFrameLayout, layoutParams);
        View view = new View(context);
        view.setVisibility(8);
        view.setId(com.bytedance.sdk.openadsdk.utils.i.f7732p);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(2, com.bytedance.sdk.openadsdk.utils.i.f7727k);
        pAGRelativeLayout.addView(view, layoutParams2);
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7728l);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(ad.b(context, 280.0f), ad.b(context, 70.0f));
        layoutParams3.addRule(2, com.bytedance.sdk.openadsdk.utils.i.f7727k);
        layoutParams3.addRule(14);
        layoutParams3.bottomMargin = ad.b(context, 33.0f);
        pAGRelativeLayout.addView(rFDownloadBarLayout, layoutParams3);
        View view2 = new View(context);
        view2.setId(com.bytedance.sdk.openadsdk.utils.i.aq);
        view2.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(3, com.bytedance.sdk.openadsdk.utils.i.f7727k);
        pAGRelativeLayout.addView(view2, layoutParams4);
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setLines(1);
        pAGTextView.setGravity(17);
        pAGTextView.setText(s.b(context, "tt_video_download_apk"));
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 15.0f);
        pAGTextView.setBackgroundResource(s.d(context, "tt_reward_video_download_btn_bg"));
        pAGTextView.setId(520093705);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(ad.b(context, 260.0f), ad.b(context, 36.0f));
        layoutParams5.addRule(3, com.bytedance.sdk.openadsdk.utils.i.f7727k);
        layoutParams5.addRule(14);
        layoutParams5.topMargin = ad.b(context, 70.0f);
        pAGRelativeLayout.addView(pAGTextView, layoutParams5);
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.f7730n);
        pAGRelativeLayout.addView(sSWebView, new RelativeLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(com.bytedance.sdk.openadsdk.utils.i.f7731o);
        pAGRelativeLayout.addView(sSWebView2, new RelativeLayout.LayoutParams(-1, -1));
    }

    private void d(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        frameLayout.addView(a(context));
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setBackgroundResource(s.d(context, "tt_reward_full_new_bar_bg"));
        rFDownloadBarLayout.setPadding(ad.b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7728l);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ad.b(context, 76.0f));
        layoutParams.gravity = 80;
        layoutParams.leftMargin = ad.b(context, 10.0f);
        layoutParams.rightMargin = ad.b(context, 10.0f);
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        layoutParams.bottomMargin = ad.b(context, 14.0f);
        frameLayout.addView(rFDownloadBarLayout, layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7729m);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView(pAGLinearLayout, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.f7730n);
        frameLayout.addView(sSWebView, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(com.bytedance.sdk.openadsdk.utils.i.f7731o);
        frameLayout.addView(sSWebView2, new FrameLayout.LayoutParams(-1, -1));
    }

    private void e(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        frameLayout.addView(a(context));
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setBackgroundResource(s.d(context, "tt_reward_full_new_bar_bg"));
        rFDownloadBarLayout.setPadding(ad.b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7728l);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ad.b(context, 76.0f));
        layoutParams.gravity = 80;
        layoutParams.leftMargin = ad.b(context, 10.0f);
        layoutParams.rightMargin = ad.b(context, 10.0f);
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        layoutParams.bottomMargin = ad.b(context, 14.0f);
        frameLayout.addView(rFDownloadBarLayout, layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f7729m);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView(pAGLinearLayout, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.f7730n);
        frameLayout.addView(sSWebView, new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(com.bytedance.sdk.openadsdk.utils.i.f7731o);
        frameLayout.addView(sSWebView2, new FrameLayout.LayoutParams(-1, -1));
    }
}
