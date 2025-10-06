package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.common.utils.b;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* loaded from: classes4.dex */
class p extends a {
    private boolean B;
    private boolean E;

    protected p(Activity activity) {
        super(activity);
        this.B = false;
        this.E = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        final View findViewById = this.z.findViewById(R.id.inter_btn_cta_layout);
        if (findViewById != null) {
            if (this.f17729f && this.f17728e != null) {
                if (this.f17728e.c("video_play_page.is_cta_show_animation")) {
                    b.e(findViewById);
                }
            } else {
                if (this.f17729f) {
                    return;
                }
                this.f17735l.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.e(findViewById);
                    }
                }, this.f17727d.a("interstitial_image_style.main_page.cta_impression") * 1000);
            }
        }
    }

    static /* synthetic */ void a(p pVar, ViewGroup viewGroup) {
        final MediaView mediaView;
        if (viewGroup == null || (mediaView = (MediaView) viewGroup.findViewById(R.id.inter_media)) == null) {
            return;
        }
        sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.5
            @Override // java.lang.Runnable
            public final void run() {
                MediaView mediaView2 = mediaView;
                if (mediaView2.getImage() != null) {
                    float b2 = mediaView2.b(mediaView2.getHeight(), mediaView2.getWidth());
                    AnimationSet animationSet = new AnimationSet(true);
                    float f2 = b2 * 1.5f;
                    ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f2, 1.0f, f2, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(500L);
                    scaleAnimation.setStartOffset(300L);
                    scaleAnimation.setInterpolator(sg.bigo.ads.common.utils.b.a(3));
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
                    alphaAnimation.setDuration(500L);
                    alphaAnimation.setStartOffset(300L);
                    animationSet.setFillAfter(true);
                    animationSet.addAnimation(scaleAnimation);
                    animationSet.addAnimation(alphaAnimation);
                    animationSet.setAnimationListener(new b.a() { // from class: sg.bigo.ads.ad.interstitial.b.6

                        /* renamed from: b */
                        final /* synthetic */ float f17843b;

                        AnonymousClass6(float b22) {
                            r2 = b22;
                        }

                        @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            MediaView mediaView3 = MediaView.this;
                            float f3 = r2;
                            AnimationSet animationSet2 = new AnimationSet(true);
                            float f4 = f3 * 1.5f;
                            ScaleAnimation scaleAnimation2 = new ScaleAnimation(f4, 1.0f, f4, 1.0f, 1, 0.5f, 1, 0.5f);
                            scaleAnimation2.setDuration(1500L);
                            scaleAnimation2.setInterpolator(sg.bigo.ads.common.utils.b.a(3));
                            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.5f, 1.0f);
                            alphaAnimation2.setDuration(1500L);
                            animationSet2.addAnimation(scaleAnimation2);
                            animationSet2.addAnimation(alphaAnimation2);
                            mediaView3.getImage().startAnimation(animationSet2);
                        }
                    });
                    mediaView2.getImage().startAnimation(animationSet);
                }
            }
        }, 100L);
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final int C() {
        if (!this.f17729f) {
            int a2 = this.f17727d.a("interstitial_image_style.image_format");
            return a2 == 1 ? R.layout.bigo_ad_activity_interstitial_native_top : a2 == 2 ? R.layout.bigo_ad_activity_interstitial_bottom_card : R.layout.bigo_ad_activity_interstitial_native_center;
        }
        switch (this.f17728e != null ? this.f17728e.a("video_play_page.ad_component_layout") : 0) {
            case 2:
                return R.layout.bigo_ad_activity_interstitial_rich_video_2;
            case 3:
                return R.layout.bigo_ad_activity_interstitial_rich_video_3;
            case 4:
                return R.layout.bigo_ad_activity_interstitial_rich_video_4;
            case 5:
                return R.layout.bigo_ad_activity_interstitial_rich_video_5;
            case 6:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_6;
            case 7:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_7;
            case 8:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_8;
            case 9:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_9;
            case 10:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_10;
            case 11:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_11;
            case 12:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_12;
            default:
                return R.layout.bigo_ad_activity_interstitial_rich_video;
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final boolean D() {
        return this.f17729f;
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected final o a() {
        o oVar = new o();
        if (this.f17728e == null) {
            this.f17729f = false;
            oVar.f18137a = this.f17727d.c("interstitial_image_style.main_page.is_global_click");
            oVar.f18138b = this.f17727d.a("interstitial_image_style.main_page.impression_close_seconds");
            oVar.f18139c = this.f17727d.a("interstitial_image_style.main_page.close_click_seconds");
            oVar.f18140d = this.f17727d.c("interstitial_image_style.main_page.is_jump_layer");
            oVar.f18141e = this.f17727d.a("interstitial_image_style.layer.impression_layer_close_seconds");
            oVar.f18146j = 1;
            return oVar;
        }
        this.f17729f = true;
        oVar.f18142f = this.f17728e.c("video_play_page.media_view_clickable_switch");
        this.E = oVar.f18142f;
        oVar.f18144h = this.f17728e.c("video_play_page.ad_component_clickable_switch");
        oVar.f18143g = this.f17728e.c("video_play_page.other_space_clickable_switch");
        oVar.f18145i = this.f17728e.a("video_play_page.click_type");
        oVar.f18147k = this.f17728e.c("layer.other_space_clickable_switch");
        oVar.f18148l = this.f17728e.a("layer.click_type");
        oVar.f18137a = false;
        oVar.f18138b = 0;
        oVar.f18139c = this.f17728e.a("video_play_page.force_staying_time");
        oVar.f18140d = this.f17728e.c("layer.is_show_layer");
        oVar.f18141e = this.f17728e.a("layer.force_staying_time");
        oVar.f18146j = this.f17728e.a("video_play_page.auto_click");
        return oVar;
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected final void a(final AdCountDownButton adCountDownButton) {
        adCountDownButton.setShowCloseButtonInCountdown(false);
        adCountDownButton.setTakeoverTickEvent(false);
        adCountDownButton.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: sg.bigo.ads.ad.interstitial.p.6
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                if (!z) {
                    if (!adCountDownButton.f17712c) {
                        adCountDownButton.a();
                    }
                    if (p.this.f17742s != null) {
                        p.this.f17742s.d();
                    }
                    if (p.this.u != null) {
                        p.this.u.d();
                    }
                    if (p.this.f17741r != null) {
                        p.this.f17741r.c();
                        return;
                    }
                    return;
                }
                if (!adCountDownButton.f17712c) {
                    adCountDownButton.b();
                }
                if (p.this.f17742s != null && p.this.f17742s.e()) {
                    p.this.f17742s.c();
                }
                if (p.this.u != null && p.this.u.e()) {
                    p.this.u.c();
                }
                if (p.this.f17741r != null) {
                    p.this.f17741r.b();
                }
            }
        });
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected final boolean c(boolean z) {
        int i2 = ((a) this).f17724a;
        if (i2 != 0 && i2 != 10) {
            return z;
        }
        p();
        h();
        if (i2 != 10 && this.f17741r != null && this.f17741r.u.a()) {
            return false;
        }
        boolean t = t();
        if (t) {
            sg.bigo.ads.core.d.a.a(((m) this.v).o(), 9, 2);
        }
        return z && !t;
    }

    @Override // sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void d() {
        super.d();
        if (((a) this).f17724a == 10) {
            if (this.f17742s != null && this.f17742s.e()) {
                this.f17742s.c();
            }
            if (this.u == null || !this.u.e()) {
                return;
            }
            this.u.c();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void e() {
        super.e();
        if (this.f17742s != null) {
            this.f17742s.d();
        }
        if (this.u != null) {
            this.u.d();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c
    protected final void g() {
        sg.bigo.ads.api.a.j jVar;
        String str;
        RoundedFrameLayout roundedFrameLayout;
        c.d popPage;
        super.g();
        if (this.z == null) {
            return;
        }
        MediaView mediaView = (MediaView) this.z.findViewById(R.id.inter_media);
        int i2 = 0;
        if (mediaView != null) {
            if (!this.E) {
                mediaView.setMediaAreaClickable(false);
            }
            if (mediaView instanceof MaximumHeightMediaView) {
                ((MaximumHeightMediaView) mediaView).setMaxHeight(sg.bigo.ads.common.utils.e.c(this.C) - sg.bigo.ads.common.utils.e.a(this.C, 292));
                J().a(mediaView);
            } else {
                J().a(this.z);
            }
        }
        if (o()) {
            final ViewGroup viewGroup = (ViewGroup) this.z.findViewById(R.id.inter_media_layout);
            TextView textView = (TextView) this.z.findViewById(R.id.inter_company);
            if (this.f17732i && textView != null && this.y != null && (popPage = this.y.getPopPage()) != null && sg.bigo.ads.common.utils.q.a((CharSequence) popPage.f())) {
                String title = this.y.getTitle();
                if (sg.bigo.ads.common.utils.q.a((CharSequence) title)) {
                    textView.setText(R.string.bigo_ad_title_default);
                } else {
                    textView.setText(title);
                }
                textView.setVisibility(0);
            }
            if (viewGroup != null) {
                J().a(viewGroup);
                if (this.f17731h) {
                    int a2 = this.C.getResources().getDisplayMetrics().widthPixels - sg.bigo.ads.common.utils.e.a(this.C, 80);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.width = a2;
                    layoutParams.height = a2;
                    viewGroup.setLayoutParams(layoutParams);
                }
                viewGroup.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (p.this.f17729f && p.this.f17728e != null && p.this.f17728e.c("video_play_page.img_animation")) {
                            p.a(p.this, viewGroup);
                        }
                    }
                }, 100L);
            }
        }
        final TextView textView2 = (TextView) this.z.findViewById(R.id.inter_advertiser);
        TextView textView3 = (TextView) this.z.findViewById(R.id.inter_ad_label);
        if (textView2 != null && textView3 != null) {
            if (TextUtils.isEmpty(this.f17736m)) {
                textView2.setVisibility(8);
            } else {
                if (C() != R.layout.bigo_ad_activity_interstitial_native_top) {
                    textView2.bringToFront();
                }
                textView2.setText(this.f17736m);
                textView2.setPadding(sg.bigo.ads.common.utils.e.a(this.z.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView2.getContext(), 1), sg.bigo.ads.common.utils.e.a(textView2.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView2.getContext(), 1));
                textView3.setText(R.string.ad);
            }
        }
        final View findViewById = this.z.findViewById(R.id.inter_ad_info);
        if (findViewById != null) {
            if (this.f17728e != null) {
                int a3 = this.f17729f ? this.f17728e.a("video_play_page.below_area_dp") : 0;
                a(this.z, a3, this.f17729f && this.f17728e.a("video_play_page.below_area_clickable") == 1, this.f17729f ? this.f17728e.a("video_play_page.up_area_dp") : 0, this.f17729f && this.f17728e.a("video_play_page.up_area_clickable") == 1, 8, this.f17728e.a("video_play_page.click_type"));
                i2 = a3;
            }
            if (i2 > 0) {
                Context context = findViewById.getContext();
                ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.leftMargin = sg.bigo.ads.common.utils.e.a(context, 10);
                    marginLayoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 10);
                    marginLayoutParams.bottomMargin = sg.bigo.ads.common.utils.e.a(context, i2);
                }
                View findViewById2 = this.z.findViewById(R.id.inter_ad_info_background);
                if (findViewById2 != null) {
                    if (findViewById2 instanceof RoundedFrameLayout) {
                        roundedFrameLayout = (RoundedFrameLayout) findViewById2;
                        roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 16));
                    }
                } else if (findViewById instanceof RoundedFrameLayout) {
                    roundedFrameLayout = (RoundedFrameLayout) findViewById;
                    roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 16));
                }
            }
            if (o()) {
                N();
                return;
            }
            if (this.f17729f) {
                jVar = this.f17728e;
                str = "video_play_page.ad_component_show_time";
            } else {
                jVar = this.f17727d;
                str = "interstitial_video_style.video_play_page.impression_ad_seconds";
            }
            this.f17742s = new sg.bigo.ads.common.utils.n(jVar.a(str) * 1000) { // from class: sg.bigo.ads.ad.interstitial.p.2
                @Override // sg.bigo.ads.common.utils.n
                public final void a() {
                    findViewById.setVisibility(0);
                    b.a(findViewById, new b.a() { // from class: sg.bigo.ads.ad.interstitial.p.2.1
                        @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            if (p.this.A == null || findViewById.getTop() <= 0 || p.this.A.getBottom() <= findViewById.getTop()) {
                                return;
                            }
                            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) p.this.A.getLayoutParams();
                            layoutParams3.addRule(8, 0);
                            layoutParams3.addRule(2, R.id.inter_ad_info);
                            p.this.A.setLayoutParams(layoutParams3);
                        }
                    });
                    p.this.a(textView2);
                    p.this.N();
                }

                @Override // sg.bigo.ads.common.utils.n
                public final void a(long j2) {
                }
            };
            this.f17742s.c();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected final void r() {
        if (this.x.getVisibility() != 0) {
            this.x.setVisibility(0);
            b.b(this.x);
        }
        if (((a) this).f17724a == 0) {
            this.x.a(this.f17734k.f18139c, new AdCountDownButton.b() { // from class: sg.bigo.ads.ad.interstitial.p.7
                @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.b
                public final void a() {
                    if (p.this.f17741r != null) {
                        p.this.f17741r.u.a(null);
                    }
                    if (p.this.f17734k.f18146j == 3) {
                        p.this.f17730g = true;
                        sg.bigo.ads.common.k.a.a(0, 4, "Interstitial Static", "auto click when force staying finish");
                        ((m) p.this.v).f18111o.w();
                    }
                }
            });
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected final void z() {
        if (this.f17734k.f18146j == 2) {
            this.u = new sg.bigo.ads.common.utils.n() { // from class: sg.bigo.ads.ad.interstitial.p.4
                @Override // sg.bigo.ads.common.utils.n
                public final void a() {
                    p.this.f17730g = true;
                    sg.bigo.ads.common.k.a.a(0, 4, "Interstitial Static", "auto click after 5s");
                    ((m) p.this.v).f18111o.w();
                }

                @Override // sg.bigo.ads.common.utils.n
                public final void a(long j2) {
                }
            };
            this.u.c();
        }
    }
}
