package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.content.res.ResourcesCompat;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.adexpress.p165c.C2167b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2794k;
import com.bytedance.sdk.openadsdk.component.reward.p238b.C2801c;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2939l;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: RewardFullVideoLayout.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.e */
/* loaded from: classes2.dex */
public class C2842e {

    /* renamed from: b */
    final Activity f10670b;

    /* renamed from: c */
    final AbstractC2944q f10671c;

    /* renamed from: d */
    ImageView f10672d;

    /* renamed from: e */
    RelativeLayout f10673e;

    /* renamed from: f */
    FrameLayout f10674f;

    /* renamed from: g */
    View f10675g;

    /* renamed from: h */
    View f10676h;

    /* renamed from: i */
    PAGLogoView f10677i;

    /* renamed from: j */
    ImageView f10678j;

    /* renamed from: k */
    RelativeLayout f10679k;

    /* renamed from: l */
    C2794k f10680l;

    /* renamed from: o */
    public C2942o f10683o;

    /* renamed from: p */
    PAGProgressBar f10684p;

    /* renamed from: r */
    private final C2784a f10686r;

    /* renamed from: s */
    private final boolean f10687s;

    /* renamed from: t */
    private final String f10688t;

    /* renamed from: u */
    private int f10689u;

    /* renamed from: v */
    private boolean f10690v;

    /* renamed from: w */
    private RFDownloadBarLayout f10691w;

    /* renamed from: a */
    int f10669a = 3;

    /* renamed from: m */
    protected int f10681m = 0;

    /* renamed from: n */
    protected final AtomicBoolean f10682n = new AtomicBoolean(false);

    /* renamed from: q */
    Runnable f10685q = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.e.2
        @Override // java.lang.Runnable
        public void run() {
            try {
                if ((C2842e.this.f10671c == null || !C2842e.this.f10671c.mo16337bd()) && C2842e.this.f10673e != null) {
                    int[] iArr = new int[2];
                    C2842e.this.f10673e.getLocationOnScreen(iArr);
                    C2842e.this.f10686r.f10086R.m14845b(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };

    /* renamed from: a */
    protected boolean mo15355a() {
        return true;
    }

    public C2842e(C2784a c2784a) {
        this.f10686r = c2784a;
        this.f10670b = c2784a.f10090V;
        this.f10671c = c2784a.f10094a;
        this.f10688t = c2784a.f10100g;
        this.f10687s = c2784a.f10099f;
    }

    /* renamed from: b */
    public void m15367b() {
        if (this.f10690v) {
            return;
        }
        this.f10690v = true;
        this.f10689u = this.f10686r.f10103j;
        if (mo15355a()) {
            C2794k c2794k = new C2794k(this.f10686r);
            this.f10680l = c2794k;
            c2794k.m14867a();
        }
        m15360s();
        C2942o c2942o = new C2942o(this.f10670b, this.f10671c, this.f10688t, this.f10674f);
        this.f10683o = c2942o;
        c2942o.m16187a();
    }

    /* renamed from: s */
    private void m15360s() {
        RelativeLayout relativeLayout;
        RFDownloadBarLayout rFDownloadBarLayout = (RFDownloadBarLayout) this.f10670b.findViewById(C3174i.f13200l);
        this.f10691w = rFDownloadBarLayout;
        rFDownloadBarLayout.m15317a(this.f10686r);
        this.f10677i = (PAGLogoView) this.f10670b.findViewById(520093757);
        this.f10678j = (ImageView) this.f10670b.findViewById(C3174i.f13172bh);
        this.f10672d = (ImageView) this.f10670b.findViewById(520093706);
        this.f10673e = (RelativeLayout) this.f10670b.findViewById(520093708);
        this.f10674f = (FrameLayout) this.f10670b.findViewById(C3174i.f13199k);
        this.f10675g = this.f10670b.findViewById(C3174i.f13204p);
        this.f10676h = this.f10670b.findViewById(C3174i.f13154aq);
        this.f10679k = (RelativeLayout) this.f10670b.findViewById(C3174i.f13171bg);
        C2794k c2794k = this.f10680l;
        if (c2794k == null || c2794k.m14870d() == null || (relativeLayout = this.f10679k) == null) {
            return;
        }
        relativeLayout.addView(this.f10680l.m14870d(), new LinearLayout.LayoutParams(-1, -1));
        this.f10680l.m14868b();
    }

    /* renamed from: c */
    public void m15370c() {
        this.f10674f.removeAllViews();
    }

    /* renamed from: a */
    public void m15362a(int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f10677i.getLayoutParams();
        marginLayoutParams.setMargins(16, 0, 0, i2);
        this.f10677i.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f10678j.getLayoutParams();
        marginLayoutParams2.setMargins(0, 0, 7, i2);
        marginLayoutParams2.setMarginStart(0);
        marginLayoutParams2.setMarginEnd(7);
        this.f10678j.setLayoutParams(marginLayoutParams2);
    }

    /* renamed from: a */
    public void m15366a(boolean z) {
        int i2 = 8;
        C3165ad.m18358a((View) this.f10677i, C2947t.m16469k(this.f10671c) ? 8 : 0);
        ImageView imageView = this.f10678j;
        if (this.f10671c.mo16320at() && this.f10671c.mo16379h()) {
            i2 = 0;
        }
        C3165ad.m18358a((View) imageView, i2);
        m15369b(z);
        if (this.f10687s) {
            m15374e();
        }
    }

    /* renamed from: b */
    public void m15368b(int i2) {
        if (this.f10684p == null) {
            this.f10684p = new PAGProgressBar(this.f10686r.f10090V);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.f10684p.setLayoutParams(layoutParams);
            this.f10684p.setIndeterminateDrawable(ResourcesCompat.getDrawable(this.f10686r.f10090V.getResources(), C2535s.m13529d(this.f10686r.f10090V, "tt_video_loading_progress_bar"), null));
            this.f10686r.f10088T.m15376f().addView(this.f10684p);
        }
        this.f10684p.setVisibility(i2);
    }

    /* renamed from: a */
    public void mo15354a(int i2, int i3) {
        FrameLayout frameLayout;
        if (this.f10671c.mo16218B() == 1 && (frameLayout = this.f10674f) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int m18382c = C3165ad.m18382c((Context) this.f10670b);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f10674f.getLayoutParams();
            layoutParams.width = m18382c;
            int i4 = (m18382c * 9) / 16;
            layoutParams.height = i4;
            this.f10674f.setLayoutParams(layoutParams);
            this.f10681m = (C3165ad.m18387d((Context) this.f10670b) - i4) / 2;
            C2528l.m13490e("TTAD.RFullVideoLayout", "NonContentAreaHeight:" + this.f10681m);
        }
    }

    /* renamed from: a */
    public void m15365a(AbstractViewOnClickListenerC2858c abstractViewOnClickListenerC2858c, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        AbstractC2944q abstractC2944q;
        if (this.f10674f != null && (abstractC2944q = this.f10671c) != null && abstractC2944q.mo16220C() != null) {
            if (this.f10671c.mo16220C().f11249f && !C2942o.m16150b(this.f10671c)) {
                m15363a((View.OnClickListener) abstractViewOnClickListenerC2858c);
                m15358a(abstractViewOnClickListenerC2858c);
            } else {
                m15363a(onClickListener);
            }
        }
        AbstractC2944q abstractC2944q2 = this.f10671c;
        if (abstractC2944q2 != null && abstractC2944q2.mo16218B() == 1) {
            if (this.f10671c.mo16220C() != null && (view2 = this.f10675g) != null) {
                C3165ad.m18358a(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f10675g.getLayoutParams();
                layoutParams.height = this.f10681m;
                this.f10675g.setLayoutParams(layoutParams);
                if (this.f10671c.mo16220C().f11245b) {
                    this.f10675g.setOnClickListener(abstractViewOnClickListenerC2858c);
                    this.f10675g.setOnTouchListener(onTouchListener);
                } else {
                    this.f10675g.setOnClickListener(onClickListener);
                }
            }
            if (this.f10671c.mo16220C() != null && (view = this.f10676h) != null) {
                C3165ad.m18358a(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f10676h.getLayoutParams();
                layoutParams2.height = this.f10681m;
                this.f10676h.setLayoutParams(layoutParams2);
                if (this.f10671c.mo16220C().f11247d) {
                    this.f10676h.setOnClickListener(abstractViewOnClickListenerC2858c);
                    this.f10676h.setOnTouchListener(onTouchListener);
                } else {
                    this.f10676h.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.f10677i;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.e.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    C2528l.m13482c("mAdLogo", "mAdLogo,,,,,,,onClick,,,,,");
                    try {
                        TTWebsiteActivity.m13959a(C2842e.this.f10670b, C2842e.this.f10671c, C2842e.this.f10688t);
                    } catch (Throwable th) {
                        C2528l.m13490e("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.f10678j;
        if (imageView != null) {
            imageView.setClickable(true);
            C3105c.m17819a().m17821a((int) C3165ad.m18348a(C2985o.m16723a(), 14.0f, true), this.f10678j, this.f10686r.f10094a);
        }
    }

    /* renamed from: d */
    public void m15372d() {
        C3165ad.m18358a((View) this.f10674f, 8);
        C3165ad.m18358a(this.f10675g, 8);
        C3165ad.m18358a(this.f10676h, 8);
        m15371c(8);
        C3165ad.m18358a((View) this.f10672d, 8);
        C3165ad.m18358a((View) this.f10673e, 8);
        C3165ad.m18358a((View) this.f10677i, 8);
        C3165ad.m18358a((View) this.f10679k, 8);
        C3165ad.m18358a((View) this.f10678j, 8);
    }

    /* renamed from: e */
    void m15374e() {
        int mo16224E = this.f10671c.mo16224E();
        this.f10669a = mo16224E;
        if (mo16224E == -200) {
            this.f10669a = C2985o.m16727d().mo16904n(String.valueOf(this.f10671c.mo16300aZ()));
        }
        if (this.f10669a != -1 || mo15355a() || (this.f10686r.f10093Y instanceof C2801c)) {
            return;
        }
        m15371c(0);
    }

    /* renamed from: b */
    void m15369b(boolean z) {
        RelativeLayout relativeLayout;
        if (this.f10689u != 1 && (relativeLayout = this.f10673e) != null && z) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                int m15356a = m15356a("status_bar_height");
                int m15356a2 = m15356a("navigation_bar_height");
                if (m15356a > 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (m15356a > marginLayoutParams.topMargin) {
                        marginLayoutParams.topMargin = m15356a;
                        this.f10686r.f10086R.m14838a(m15356a);
                    }
                }
                if (m15356a2 > 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (m15356a2 > marginLayoutParams2.rightMargin) {
                        marginLayoutParams2.rightMargin = m15356a2;
                    }
                }
            }
        }
        if (this.f10686r.f10093Y instanceof C2801c) {
            return;
        }
        m15371c(0);
    }

    /* renamed from: a */
    private int m15356a(String str) {
        Resources resources = this.f10670b.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", DtbConstants.NATIVE_OS_NAME));
        }
        return 0;
    }

    /* renamed from: c */
    public void m15371c(int i2) {
        AbstractC2944q abstractC2944q = this.f10671c;
        if (abstractC2944q != null && abstractC2944q.mo16320at() && C2939l.m16095a(this.f10671c)) {
            C3165ad.m18358a((View) this.f10691w, 8);
        } else {
            C3165ad.m18358a((View) this.f10691w, i2);
        }
    }

    /* renamed from: f */
    public FrameLayout m15376f() {
        return this.f10674f;
    }

    /* renamed from: d */
    public void m15373d(int i2) {
        C3165ad.m18358a((View) this.f10677i, i2);
    }

    /* renamed from: g */
    public void m15378g() {
        if (this.f10678j.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f10678j.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.f10678j.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: e */
    public void m15375e(int i2) {
        int i3 = this.f10669a;
        if (i3 == -1 || i2 != i3 || this.f10682n.get()) {
            return;
        }
        m15371c(0);
        this.f10682n.set(true);
        m15379h();
    }

    /* renamed from: h */
    protected void m15379h() {
        RFDownloadBarLayout rFDownloadBarLayout = this.f10691w;
        if (rFDownloadBarLayout == null) {
            return;
        }
        rFDownloadBarLayout.m15316a();
    }

    /* renamed from: f */
    public void m15377f(int i2) {
        RelativeLayout relativeLayout;
        C3165ad.m18358a((View) this.f10672d, i2);
        C3165ad.m18358a((View) this.f10673e, i2);
        if (!C2167b.m11554a(this.f10686r.f10091W) && (relativeLayout = this.f10673e) != null) {
            relativeLayout.post(this.f10685q);
        }
        if (i2 == 0 && !this.f10686r.f10114u.get() && C2947t.m16460b(this.f10686r.f10094a)) {
            C2703c.m14225a(this.f10686r.f10094a, this.f10686r.f10100g, "show_close_button", (JSONObject) null, System.currentTimeMillis() - this.f10686r.f10111r);
        }
    }

    /* renamed from: i */
    public boolean m15380i() {
        ImageView imageView = this.f10672d;
        return imageView != null && this.f10673e != null && imageView.getVisibility() == 0 && this.f10673e.getVisibility() == 0;
    }

    /* renamed from: a */
    public void m15363a(View.OnClickListener onClickListener) {
        C3165ad.m18360a(this.f10674f, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    /* renamed from: a */
    private void m15358a(AbstractViewOnClickListenerC2858c abstractViewOnClickListenerC2858c) {
        C3165ad.m18361a((View) this.f10674f, (View.OnTouchListener) abstractViewOnClickListenerC2858c, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    /* renamed from: j */
    public View m15381j() {
        return this.f10673e;
    }

    /* renamed from: k */
    public View m15382k() {
        return this.f10691w;
    }

    /* renamed from: a */
    public void m15361a(float f2) {
        C3165ad.m18357a(this.f10672d, f2);
        C3165ad.m18357a(this.f10673e, f2);
    }

    /* renamed from: a */
    public void m15364a(Animation animation) {
        RelativeLayout relativeLayout = this.f10679k;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    /* renamed from: l */
    public void m15383l() {
        try {
            C2794k c2794k = this.f10680l;
            if (c2794k != null) {
                c2794k.m14869c();
            }
            RelativeLayout relativeLayout = this.f10679k;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.f10679k;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: m */
    public void m15384m() {
        try {
            Animation loadAnimation = AnimationUtils.loadAnimation(this.f10686r.f10090V, C2535s.m13535j(this.f10686r.f10090V, "tt_fade_out"));
            if (loadAnimation != null) {
                loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.e.3
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        C2842e.this.f10686r.f10088T.m15383l();
                    }
                });
                this.f10686r.f10088T.m15364a(loadAnimation);
            } else {
                this.f10686r.f10088T.m15383l();
            }
        } catch (Throwable unused) {
            this.f10686r.f10088T.m15383l();
        }
    }

    /* renamed from: n */
    public void m15385n() {
        C2942o c2942o = this.f10683o;
        if (c2942o != null) {
            c2942o.m16193e();
        }
        RelativeLayout relativeLayout = this.f10673e;
        if (relativeLayout != null) {
            relativeLayout.removeCallbacks(this.f10685q);
        }
    }

    /* renamed from: o */
    public void m15386o() {
        C2942o c2942o = this.f10683o;
        if (c2942o != null) {
            c2942o.m16194f();
        }
    }

    /* renamed from: p */
    public void m15387p() {
        C2942o c2942o = this.f10683o;
        if (c2942o != null) {
            c2942o.m16195g();
        }
    }

    /* renamed from: q */
    public void m15388q() {
        C2942o c2942o = this.f10683o;
        if (c2942o != null) {
            c2942o.m16196h();
        }
    }

    /* renamed from: r */
    public void m15389r() {
        this.f10686r.f10080L.m14821e().onClick(this.f10691w);
    }
}
