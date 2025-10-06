package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.model.C2943p;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.google.android.material.badge.BadgeDrawable;

/* loaded from: classes2.dex */
public class LandingPageLoadingLayout extends PAGFrameLayout {

    /* renamed from: a */
    View f9804a;

    /* renamed from: b */
    private AbstractC2757e f9805b;

    /* renamed from: c */
    private int f9806c;

    /* renamed from: d */
    private long f9807d;

    /* renamed from: e */
    private Runnable f9808e;

    /* renamed from: f */
    private Runnable f9809f;

    public LandingPageLoadingLayout(Context context) {
        super(context);
        this.f9807d = 10L;
        m14465c();
    }

    /* renamed from: c */
    private void m14465c() {
        setBackgroundColor(-1);
        this.f9804a = new PAGLogoView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C3165ad.m18372b(getContext(), 14.0f));
        this.f9804a.setVisibility(8);
        this.f9804a.setId(520093739);
        layoutParams.gravity = BadgeDrawable.BOTTOM_START;
        layoutParams.leftMargin = C3165ad.m18372b(getContext(), 16.0f);
        layoutParams.bottomMargin = C3165ad.m18372b(getContext(), 16.0f);
        addView(this.f9804a, layoutParams);
        setVisibility(8);
    }

    /* renamed from: a */
    public void m14468a(AbstractC2944q abstractC2944q, String str) {
        m14469a(abstractC2944q, str, false);
    }

    /* renamed from: a */
    public void m14469a(final AbstractC2944q abstractC2944q, final String str, boolean z) {
        String str2;
        String[] strArr;
        C2941n c2941n;
        C2943p c2943p;
        int i2;
        C2941n c2941n2 = null;
        if (abstractC2944q != null) {
            C2943p mo16380i = abstractC2944q.mo16380i();
            if (mo16380i != null) {
                this.f9807d = mo16380i.m16197a();
            }
            String mo16280aF = abstractC2944q.mo16280aF();
            String[] mo16281aG = abstractC2944q.mo16281aG();
            i2 = abstractC2944q.mo16279aE();
            if (abstractC2944q.mo16239N() != null && !TextUtils.isEmpty(abstractC2944q.mo16239N().m16133a())) {
                c2941n2 = abstractC2944q.mo16239N();
            }
            c2941n = c2941n2;
            c2943p = mo16380i;
            str2 = mo16280aF;
            strArr = mo16281aG;
        } else {
            str2 = null;
            strArr = null;
            c2941n = null;
            c2943p = null;
            i2 = 0;
        }
        if (i2 == 1) {
            this.f9805b = new C2756d(getContext(), str2, strArr, c2941n, c2943p);
        } else {
            this.f9805b = new C2755c(getContext(), str2, strArr, c2941n, c2943p);
        }
        View m14525e = this.f9805b.m14525e();
        if (m14525e.getParent() instanceof ViewGroup) {
            ((ViewGroup) m14525e.getParent()).removeView(m14525e);
        }
        addView(m14525e);
        View view = this.f9804a;
        if (view != null) {
            if (z) {
                view.setVisibility(0);
            }
            this.f9804a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.m13959a(LandingPageLoadingLayout.this.getContext(), abstractC2944q, str);
                }
            });
        }
    }

    /* renamed from: a */
    public void m14466a() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout.2
            @Override // java.lang.Runnable
            public void run() {
                if (LandingPageLoadingLayout.this.f9805b != null) {
                    LandingPageLoadingLayout.this.setVisibility(0);
                    LandingPageLoadingLayout.this.f9805b.mo14510b();
                }
            }
        });
        if (this.f9808e == null) {
            this.f9808e = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    LandingPageLoadingLayout.this.m14470b();
                }
            };
        }
        postDelayed(this.f9808e, this.f9807d * 1000);
    }

    /* renamed from: a */
    public void m14467a(int i2) {
        if (i2 == 100 || i2 - this.f9806c >= 7) {
            this.f9806c = i2;
            if (C1912a.m10373b()) {
                m14464b(this.f9806c);
                return;
            }
            if (this.f9809f == null) {
                this.f9809f = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout.4
                    @Override // java.lang.Runnable
                    public void run() {
                        LandingPageLoadingLayout landingPageLoadingLayout = LandingPageLoadingLayout.this;
                        landingPageLoadingLayout.m14464b(landingPageLoadingLayout.f9806c);
                    }
                };
            }
            post(this.f9809f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14464b(int i2) {
        AbstractC2757e abstractC2757e = this.f9805b;
        if (abstractC2757e != null) {
            abstractC2757e.mo14509a(i2);
        }
        if (i2 == 100) {
            m14470b();
        }
    }

    /* renamed from: b */
    public void m14470b() {
        this.f9806c = 0;
        AbstractC2757e abstractC2757e = this.f9805b;
        if (abstractC2757e != null) {
            removeView(abstractC2757e.f9861e);
            this.f9805b.mo14512d();
        }
        setVisibility(8);
        this.f9805b = null;
        Runnable runnable = this.f9808e;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f9809f;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.f9809f = null;
        this.f9808e = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f9808e;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f9808e = null;
        }
    }
}
