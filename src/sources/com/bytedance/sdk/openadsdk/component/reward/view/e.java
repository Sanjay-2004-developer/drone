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
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.k;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: RewardFullVideoLayout.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    final Activity f5738b;

    /* renamed from: c, reason: collision with root package name */
    final q f5739c;

    /* renamed from: d, reason: collision with root package name */
    ImageView f5740d;

    /* renamed from: e, reason: collision with root package name */
    RelativeLayout f5741e;

    /* renamed from: f, reason: collision with root package name */
    FrameLayout f5742f;

    /* renamed from: g, reason: collision with root package name */
    View f5743g;

    /* renamed from: h, reason: collision with root package name */
    View f5744h;

    /* renamed from: i, reason: collision with root package name */
    PAGLogoView f5745i;

    /* renamed from: j, reason: collision with root package name */
    ImageView f5746j;

    /* renamed from: k, reason: collision with root package name */
    RelativeLayout f5747k;

    /* renamed from: l, reason: collision with root package name */
    k f5748l;

    /* renamed from: o, reason: collision with root package name */
    public o f5751o;

    /* renamed from: p, reason: collision with root package name */
    PAGProgressBar f5752p;

    /* renamed from: r, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.reward.a.a f5754r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f5755s;
    private final String t;
    private int u;
    private boolean v;
    private RFDownloadBarLayout w;

    /* renamed from: a, reason: collision with root package name */
    int f5737a = 3;

    /* renamed from: m, reason: collision with root package name */
    protected int f5749m = 0;

    /* renamed from: n, reason: collision with root package name */
    protected final AtomicBoolean f5750n = new AtomicBoolean(false);

    /* renamed from: q, reason: collision with root package name */
    Runnable f5753q = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.e.2
        @Override // java.lang.Runnable
        public void run() {
            try {
                if ((e.this.f5739c == null || !e.this.f5739c.bd()) && e.this.f5741e != null) {
                    int[] iArr = new int[2];
                    e.this.f5741e.getLocationOnScreen(iArr);
                    e.this.f5754r.R.b(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };

    protected boolean a() {
        return true;
    }

    public e(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        this.f5754r = aVar;
        this.f5738b = aVar.V;
        this.f5739c = aVar.f5216a;
        this.t = aVar.f5222g;
        this.f5755s = aVar.f5221f;
    }

    public void b() {
        if (this.v) {
            return;
        }
        this.v = true;
        this.u = this.f5754r.f5225j;
        if (a()) {
            k kVar = new k(this.f5754r);
            this.f5748l = kVar;
            kVar.a();
        }
        s();
        o oVar = new o(this.f5738b, this.f5739c, this.t, this.f5742f);
        this.f5751o = oVar;
        oVar.a();
    }

    private void s() {
        RelativeLayout relativeLayout;
        RFDownloadBarLayout rFDownloadBarLayout = (RFDownloadBarLayout) this.f5738b.findViewById(i.f7728l);
        this.w = rFDownloadBarLayout;
        rFDownloadBarLayout.a(this.f5754r);
        this.f5745i = (PAGLogoView) this.f5738b.findViewById(520093757);
        this.f5746j = (ImageView) this.f5738b.findViewById(i.bh);
        this.f5740d = (ImageView) this.f5738b.findViewById(520093706);
        this.f5741e = (RelativeLayout) this.f5738b.findViewById(520093708);
        this.f5742f = (FrameLayout) this.f5738b.findViewById(i.f7727k);
        this.f5743g = this.f5738b.findViewById(i.f7732p);
        this.f5744h = this.f5738b.findViewById(i.aq);
        this.f5747k = (RelativeLayout) this.f5738b.findViewById(i.bg);
        k kVar = this.f5748l;
        if (kVar == null || kVar.d() == null || (relativeLayout = this.f5747k) == null) {
            return;
        }
        relativeLayout.addView(this.f5748l.d(), new LinearLayout.LayoutParams(-1, -1));
        this.f5748l.b();
    }

    public void c() {
        this.f5742f.removeAllViews();
    }

    public void a(int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5745i.getLayoutParams();
        marginLayoutParams.setMargins(16, 0, 0, i2);
        this.f5745i.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f5746j.getLayoutParams();
        marginLayoutParams2.setMargins(0, 0, 7, i2);
        marginLayoutParams2.setMarginStart(0);
        marginLayoutParams2.setMarginEnd(7);
        this.f5746j.setLayoutParams(marginLayoutParams2);
    }

    public void a(boolean z) {
        int i2 = 8;
        ad.a((View) this.f5745i, t.k(this.f5739c) ? 8 : 0);
        ImageView imageView = this.f5746j;
        if (this.f5739c.at() && this.f5739c.h()) {
            i2 = 0;
        }
        ad.a((View) imageView, i2);
        b(z);
        if (this.f5755s) {
            e();
        }
    }

    public void b(int i2) {
        if (this.f5752p == null) {
            this.f5752p = new PAGProgressBar(this.f5754r.V);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.f5752p.setLayoutParams(layoutParams);
            this.f5752p.setIndeterminateDrawable(ResourcesCompat.getDrawable(this.f5754r.V.getResources(), s.d(this.f5754r.V, "tt_video_loading_progress_bar"), null));
            this.f5754r.T.f().addView(this.f5752p);
        }
        this.f5752p.setVisibility(i2);
    }

    public void a(int i2, int i3) {
        FrameLayout frameLayout;
        if (this.f5739c.B() == 1 && (frameLayout = this.f5742f) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int c2 = ad.c((Context) this.f5738b);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f5742f.getLayoutParams();
            layoutParams.width = c2;
            int i4 = (c2 * 9) / 16;
            layoutParams.height = i4;
            this.f5742f.setLayoutParams(layoutParams);
            this.f5749m = (ad.d((Context) this.f5738b) - i4) / 2;
            l.e("TTAD.RFullVideoLayout", "NonContentAreaHeight:" + this.f5749m);
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.c cVar, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        q qVar;
        if (this.f5742f != null && (qVar = this.f5739c) != null && qVar.C() != null) {
            if (this.f5739c.C().f6290f && !o.b(this.f5739c)) {
                a((View.OnClickListener) cVar);
                a(cVar);
            } else {
                a(onClickListener);
            }
        }
        q qVar2 = this.f5739c;
        if (qVar2 != null && qVar2.B() == 1) {
            if (this.f5739c.C() != null && (view2 = this.f5743g) != null) {
                ad.a(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f5743g.getLayoutParams();
                layoutParams.height = this.f5749m;
                this.f5743g.setLayoutParams(layoutParams);
                if (this.f5739c.C().f6286b) {
                    this.f5743g.setOnClickListener(cVar);
                    this.f5743g.setOnTouchListener(onTouchListener);
                } else {
                    this.f5743g.setOnClickListener(onClickListener);
                }
            }
            if (this.f5739c.C() != null && (view = this.f5744h) != null) {
                ad.a(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f5744h.getLayoutParams();
                layoutParams2.height = this.f5749m;
                this.f5744h.setLayoutParams(layoutParams2);
                if (this.f5739c.C().f6288d) {
                    this.f5744h.setOnClickListener(cVar);
                    this.f5744h.setOnTouchListener(onTouchListener);
                } else {
                    this.f5744h.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.f5745i;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.e.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    l.c("mAdLogo", "mAdLogo,,,,,,,onClick,,,,,");
                    try {
                        TTWebsiteActivity.a(e.this.f5738b, e.this.f5739c, e.this.t);
                    } catch (Throwable th) {
                        l.e("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.f5746j;
        if (imageView != null) {
            imageView.setClickable(true);
            com.bytedance.sdk.openadsdk.k.c.a().a((int) ad.a(com.bytedance.sdk.openadsdk.core.o.a(), 14.0f, true), this.f5746j, this.f5754r.f5216a);
        }
    }

    public void d() {
        ad.a((View) this.f5742f, 8);
        ad.a(this.f5743g, 8);
        ad.a(this.f5744h, 8);
        c(8);
        ad.a((View) this.f5740d, 8);
        ad.a((View) this.f5741e, 8);
        ad.a((View) this.f5745i, 8);
        ad.a((View) this.f5747k, 8);
        ad.a((View) this.f5746j, 8);
    }

    void e() {
        int E = this.f5739c.E();
        this.f5737a = E;
        if (E == -200) {
            this.f5737a = com.bytedance.sdk.openadsdk.core.o.d().n(String.valueOf(this.f5739c.aZ()));
        }
        if (this.f5737a != -1 || a() || (this.f5754r.Y instanceof com.bytedance.sdk.openadsdk.component.reward.b.c)) {
            return;
        }
        c(0);
    }

    void b(boolean z) {
        RelativeLayout relativeLayout;
        if (this.u != 1 && (relativeLayout = this.f5741e) != null && z) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                int a2 = a("status_bar_height");
                int a3 = a("navigation_bar_height");
                if (a2 > 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (a2 > marginLayoutParams.topMargin) {
                        marginLayoutParams.topMargin = a2;
                        this.f5754r.R.a(a2);
                    }
                }
                if (a3 > 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (a3 > marginLayoutParams2.rightMargin) {
                        marginLayoutParams2.rightMargin = a3;
                    }
                }
            }
        }
        if (this.f5754r.Y instanceof com.bytedance.sdk.openadsdk.component.reward.b.c) {
            return;
        }
        c(0);
    }

    private int a(String str) {
        Resources resources = this.f5738b.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", DtbConstants.NATIVE_OS_NAME));
        }
        return 0;
    }

    public void c(int i2) {
        q qVar = this.f5739c;
        if (qVar != null && qVar.at() && com.bytedance.sdk.openadsdk.core.model.l.a(this.f5739c)) {
            ad.a((View) this.w, 8);
        } else {
            ad.a((View) this.w, i2);
        }
    }

    public FrameLayout f() {
        return this.f5742f;
    }

    public void d(int i2) {
        ad.a((View) this.f5745i, i2);
    }

    public void g() {
        if (this.f5746j.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5746j.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.f5746j.setLayoutParams(marginLayoutParams);
        }
    }

    public void e(int i2) {
        int i3 = this.f5737a;
        if (i3 == -1 || i2 != i3 || this.f5750n.get()) {
            return;
        }
        c(0);
        this.f5750n.set(true);
        h();
    }

    protected void h() {
        RFDownloadBarLayout rFDownloadBarLayout = this.w;
        if (rFDownloadBarLayout == null) {
            return;
        }
        rFDownloadBarLayout.a();
    }

    public void f(int i2) {
        RelativeLayout relativeLayout;
        ad.a((View) this.f5740d, i2);
        ad.a((View) this.f5741e, i2);
        if (!com.bytedance.sdk.component.adexpress.c.b.a(this.f5754r.W) && (relativeLayout = this.f5741e) != null) {
            relativeLayout.post(this.f5753q);
        }
        if (i2 == 0 && !this.f5754r.u.get() && t.b(this.f5754r.f5216a)) {
            com.bytedance.sdk.openadsdk.b.c.a(this.f5754r.f5216a, this.f5754r.f5222g, "show_close_button", (JSONObject) null, System.currentTimeMillis() - this.f5754r.f5233r);
        }
    }

    public boolean i() {
        ImageView imageView = this.f5740d;
        return imageView != null && this.f5741e != null && imageView.getVisibility() == 0 && this.f5741e.getVisibility() == 0;
    }

    public void a(View.OnClickListener onClickListener) {
        ad.a(this.f5742f, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    private void a(com.bytedance.sdk.openadsdk.core.b.c cVar) {
        ad.a((View) this.f5742f, (View.OnTouchListener) cVar, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public View j() {
        return this.f5741e;
    }

    public View k() {
        return this.w;
    }

    public void a(float f2) {
        ad.a(this.f5740d, f2);
        ad.a(this.f5741e, f2);
    }

    public void a(Animation animation) {
        RelativeLayout relativeLayout = this.f5747k;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    public void l() {
        try {
            k kVar = this.f5748l;
            if (kVar != null) {
                kVar.c();
            }
            RelativeLayout relativeLayout = this.f5747k;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.f5747k;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    public void m() {
        try {
            Animation loadAnimation = AnimationUtils.loadAnimation(this.f5754r.V, s.j(this.f5754r.V, "tt_fade_out"));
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
                        e.this.f5754r.T.l();
                    }
                });
                this.f5754r.T.a(loadAnimation);
            } else {
                this.f5754r.T.l();
            }
        } catch (Throwable unused) {
            this.f5754r.T.l();
        }
    }

    public void n() {
        o oVar = this.f5751o;
        if (oVar != null) {
            oVar.e();
        }
        RelativeLayout relativeLayout = this.f5741e;
        if (relativeLayout != null) {
            relativeLayout.removeCallbacks(this.f5753q);
        }
    }

    public void o() {
        o oVar = this.f5751o;
        if (oVar != null) {
            oVar.f();
        }
    }

    public void p() {
        o oVar = this.f5751o;
        if (oVar != null) {
            oVar.g();
        }
    }

    public void q() {
        o oVar = this.f5751o;
        if (oVar != null) {
            oVar.h();
        }
    }

    public void r() {
        this.f5754r.L.e().onClick(this.w);
    }
}
