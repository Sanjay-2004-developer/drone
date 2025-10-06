package sg.bigo.ads.p447ad.interstitial;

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
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.AbstractC9129n;
import sg.bigo.ads.common.utils.C9117b;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.interstitial.AdCountDownButton;

/* renamed from: sg.bigo.ads.ad.interstitial.p */
/* loaded from: classes4.dex */
class C8978p extends AbstractC8955a {

    /* renamed from: B */
    private boolean f25901B;

    /* renamed from: E */
    private boolean f25902E;

    protected C8978p(Activity activity) {
        super(activity);
        this.f25901B = false;
        this.f25902E = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m29906N() {
        final View findViewById = this.f25862z.findViewById(C8922R.id.inter_btn_cta_layout);
        if (findViewById != null) {
            if (this.f25452f && this.f25451e != null) {
                if (this.f25451e.mo30030c("video_play_page.is_cta_show_animation")) {
                    C8964b.m29797e(findViewById);
                }
            } else {
                if (this.f25452f) {
                    return;
                }
                this.f25458l.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8964b.m29797e(findViewById);
                    }
                }, this.f25450d.mo30028a("interstitial_image_style.main_page.cta_impression") * 1000);
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m29908a(C8978p c8978p, ViewGroup viewGroup) {
        final MediaView mediaView;
        if (viewGroup == null || (mediaView = (MediaView) viewGroup.findViewById(C8922R.id.inter_media)) == null) {
            return;
        }
        C9060c.m30440a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.5
            @Override // java.lang.Runnable
            public final void run() {
                MediaView mediaView2 = mediaView;
                if (mediaView2.getImage() != null) {
                    float m29974b = mediaView2.m29974b(mediaView2.getHeight(), mediaView2.getWidth());
                    AnimationSet animationSet = new AnimationSet(true);
                    float f2 = m29974b * 1.5f;
                    ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f2, 1.0f, f2, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(500L);
                    scaleAnimation.setStartOffset(300L);
                    scaleAnimation.setInterpolator(C9117b.m30705a(3));
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
                    alphaAnimation.setDuration(500L);
                    alphaAnimation.setStartOffset(300L);
                    animationSet.setFillAfter(true);
                    animationSet.addAnimation(scaleAnimation);
                    animationSet.addAnimation(alphaAnimation);
                    animationSet.setAnimationListener(new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.b.6

                        /* renamed from: b */
                        final /* synthetic */ float f25570b;

                        AnonymousClass6(float m29974b2) {
                            r2 = m29974b2;
                        }

                        @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            MediaView mediaView3 = MediaView.this;
                            float f3 = r2;
                            AnimationSet animationSet2 = new AnimationSet(true);
                            float f4 = f3 * 1.5f;
                            ScaleAnimation scaleAnimation2 = new ScaleAnimation(f4, 1.0f, f4, 1.0f, 1, 0.5f, 1, 0.5f);
                            scaleAnimation2.setDuration(1500L);
                            scaleAnimation2.setInterpolator(C9117b.m30705a(3));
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

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: C */
    protected final int mo29801C() {
        if (!this.f25452f) {
            int mo30028a = this.f25450d.mo30028a("interstitial_image_style.image_format");
            return mo30028a == 1 ? C8922R.layout.bigo_ad_activity_interstitial_native_top : mo30028a == 2 ? C8922R.layout.bigo_ad_activity_interstitial_bottom_card : C8922R.layout.bigo_ad_activity_interstitial_native_center;
        }
        switch (this.f25451e != null ? this.f25451e.mo30028a("video_play_page.ad_component_layout") : 0) {
            case 2:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_2;
            case 3:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_3;
            case 4:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_4;
            case 5:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_5;
            case 6:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_download_6;
            case 7:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_download_7;
            case 8:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_download_8;
            case 9:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_download_9;
            case 10:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_download_10;
            case 11:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_download_11;
            case 12:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video_download_12;
            default:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video;
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: D */
    protected final boolean mo29802D() {
        return this.f25452f;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: a */
    protected final C8977o mo29590a() {
        C8977o c8977o = new C8977o();
        if (this.f25451e == null) {
            this.f25452f = false;
            c8977o.f25889a = this.f25450d.mo30030c("interstitial_image_style.main_page.is_global_click");
            c8977o.f25890b = this.f25450d.mo30028a("interstitial_image_style.main_page.impression_close_seconds");
            c8977o.f25891c = this.f25450d.mo30028a("interstitial_image_style.main_page.close_click_seconds");
            c8977o.f25892d = this.f25450d.mo30030c("interstitial_image_style.main_page.is_jump_layer");
            c8977o.f25893e = this.f25450d.mo30028a("interstitial_image_style.layer.impression_layer_close_seconds");
            c8977o.f25898j = 1;
            return c8977o;
        }
        this.f25452f = true;
        c8977o.f25894f = this.f25451e.mo30030c("video_play_page.media_view_clickable_switch");
        this.f25902E = c8977o.f25894f;
        c8977o.f25896h = this.f25451e.mo30030c("video_play_page.ad_component_clickable_switch");
        c8977o.f25895g = this.f25451e.mo30030c("video_play_page.other_space_clickable_switch");
        c8977o.f25897i = this.f25451e.mo30028a("video_play_page.click_type");
        c8977o.f25899k = this.f25451e.mo30030c("layer.other_space_clickable_switch");
        c8977o.f25900l = this.f25451e.mo30028a("layer.click_type");
        c8977o.f25889a = false;
        c8977o.f25890b = 0;
        c8977o.f25891c = this.f25451e.mo30028a("video_play_page.force_staying_time");
        c8977o.f25892d = this.f25451e.mo30030c("layer.is_show_layer");
        c8977o.f25893e = this.f25451e.mo30028a("layer.force_staying_time");
        c8977o.f25898j = this.f25451e.mo30028a("video_play_page.auto_click");
        return c8977o;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: a */
    protected final void mo29591a(final AdCountDownButton adCountDownButton) {
        adCountDownButton.setShowCloseButtonInCountdown(false);
        adCountDownButton.setTakeoverTickEvent(false);
        adCountDownButton.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: sg.bigo.ads.ad.interstitial.p.6
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                if (!z) {
                    if (!adCountDownButton.f25429c) {
                        adCountDownButton.m29700a();
                    }
                    if (C8978p.this.f25465s != null) {
                        C8978p.this.f25465s.m30758d();
                    }
                    if (C8978p.this.f25467u != null) {
                        C8978p.this.f25467u.m30758d();
                    }
                    if (C8978p.this.f25464r != null) {
                        C8978p.this.f25464r.m29861c();
                        return;
                    }
                    return;
                }
                if (!adCountDownButton.f25429c) {
                    adCountDownButton.m29703b();
                }
                if (C8978p.this.f25465s != null && C8978p.this.f25465s.m30759e()) {
                    C8978p.this.f25465s.m30757c();
                }
                if (C8978p.this.f25467u != null && C8978p.this.f25467u.m30759e()) {
                    C8978p.this.f25467u.m30757c();
                }
                if (C8978p.this.f25464r != null) {
                    C8978p.this.f25464r.m29860b();
                }
            }
        });
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: c */
    protected final boolean mo29592c(boolean z) {
        int i2 = ((AbstractC8955a) this).f25447a;
        if (i2 != 0 && i2 != 10) {
            return z;
        }
        m29737p();
        m29730h();
        if (i2 != 10 && this.f25464r != null && this.f25464r.f25741u.m29875a()) {
            return false;
        }
        boolean t = m29741t();
        if (t) {
            C9252a.m31130a(((C8975m) this.f25579v).mo29513o(), 9, 2);
        }
        return z && !t;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a, sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: d */
    public final void mo29727d() {
        super.mo29727d();
        if (((AbstractC8955a) this).f25447a == 10) {
            if (this.f25465s != null && this.f25465s.m30759e()) {
                this.f25465s.m30757c();
            }
            if (this.f25467u == null || !this.f25467u.m30759e()) {
                return;
            }
            this.f25467u.m30757c();
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a, sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: e */
    public final void mo29728e() {
        super.mo29728e();
        if (this.f25465s != null) {
            this.f25465s.m30758d();
        }
        if (this.f25467u != null) {
            this.f25467u.m30758d();
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a, sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: g */
    protected final void mo29593g() {
        InterfaceC9000j interfaceC9000j;
        String str;
        RoundedFrameLayout roundedFrameLayout;
        InterfaceC9007c.d popPage;
        super.mo29593g();
        if (this.f25862z == null) {
            return;
        }
        MediaView mediaView = (MediaView) this.f25862z.findViewById(C8922R.id.inter_media);
        int i2 = 0;
        if (mediaView != null) {
            if (!this.f25902E) {
                mediaView.setMediaAreaClickable(false);
            }
            if (mediaView instanceof MaximumHeightMediaView) {
                ((MaximumHeightMediaView) mediaView).setMaxHeight(C9120e.m30725c(this.f26047C) - C9120e.m30723a(this.f26047C, 292));
                m29883J().m29903a(mediaView);
            } else {
                m29883J().m29903a(this.f25862z);
            }
        }
        if (mo29736o()) {
            final ViewGroup viewGroup = (ViewGroup) this.f25862z.findViewById(C8922R.id.inter_media_layout);
            TextView textView = (TextView) this.f25862z.findViewById(C8922R.id.inter_company);
            if (this.f25455i && textView != null && this.f25861y != null && (popPage = this.f25861y.getPopPage()) != null && C9132q.m30789a((CharSequence) popPage.mo30150f())) {
                String title = this.f25861y.getTitle();
                if (C9132q.m30789a((CharSequence) title)) {
                    textView.setText(C8922R.string.bigo_ad_title_default);
                } else {
                    textView.setText(title);
                }
                textView.setVisibility(0);
            }
            if (viewGroup != null) {
                m29883J().m29903a(viewGroup);
                if (this.f25454h) {
                    int m30723a = this.f26047C.getResources().getDisplayMetrics().widthPixels - C9120e.m30723a(this.f26047C, 80);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.width = m30723a;
                    layoutParams.height = m30723a;
                    viewGroup.setLayoutParams(layoutParams);
                }
                viewGroup.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.p.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C8978p.this.f25452f && C8978p.this.f25451e != null && C8978p.this.f25451e.mo30030c("video_play_page.img_animation")) {
                            C8978p.m29908a(C8978p.this, viewGroup);
                        }
                    }
                }, 100L);
            }
        }
        final TextView textView2 = (TextView) this.f25862z.findViewById(C8922R.id.inter_advertiser);
        TextView textView3 = (TextView) this.f25862z.findViewById(C8922R.id.inter_ad_label);
        if (textView2 != null && textView3 != null) {
            if (TextUtils.isEmpty(this.f25459m)) {
                textView2.setVisibility(8);
            } else {
                if (mo29801C() != C8922R.layout.bigo_ad_activity_interstitial_native_top) {
                    textView2.bringToFront();
                }
                textView2.setText(this.f25459m);
                textView2.setPadding(C9120e.m30723a(this.f25862z.getContext(), 4), C9120e.m30723a(textView2.getContext(), 1), C9120e.m30723a(textView2.getContext(), 4), C9120e.m30723a(textView2.getContext(), 1));
                textView3.setText(C8922R.string.f25152ad);
            }
        }
        final View findViewById = this.f25862z.findViewById(C8922R.id.inter_ad_info);
        if (findViewById != null) {
            if (this.f25451e != null) {
                int mo30028a = this.f25452f ? this.f25451e.mo30028a("video_play_page.below_area_dp") : 0;
                m29721a(this.f25862z, mo30028a, this.f25452f && this.f25451e.mo30028a("video_play_page.below_area_clickable") == 1, this.f25452f ? this.f25451e.mo30028a("video_play_page.up_area_dp") : 0, this.f25452f && this.f25451e.mo30028a("video_play_page.up_area_clickable") == 1, 8, this.f25451e.mo30028a("video_play_page.click_type"));
                i2 = mo30028a;
            }
            if (i2 > 0) {
                Context context = findViewById.getContext();
                ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.leftMargin = C9120e.m30723a(context, 10);
                    marginLayoutParams.rightMargin = C9120e.m30723a(context, 10);
                    marginLayoutParams.bottomMargin = C9120e.m30723a(context, i2);
                }
                View findViewById2 = this.f25862z.findViewById(C8922R.id.inter_ad_info_background);
                if (findViewById2 != null) {
                    if (findViewById2 instanceof RoundedFrameLayout) {
                        roundedFrameLayout = (RoundedFrameLayout) findViewById2;
                        roundedFrameLayout.setCornerRadius(C9120e.m30723a(context, 16));
                    }
                } else if (findViewById instanceof RoundedFrameLayout) {
                    roundedFrameLayout = (RoundedFrameLayout) findViewById;
                    roundedFrameLayout.setCornerRadius(C9120e.m30723a(context, 16));
                }
            }
            if (mo29736o()) {
                m29906N();
                return;
            }
            if (this.f25452f) {
                interfaceC9000j = this.f25451e;
                str = "video_play_page.ad_component_show_time";
            } else {
                interfaceC9000j = this.f25450d;
                str = "interstitial_video_style.video_play_page.impression_ad_seconds";
            }
            this.f25465s = new AbstractC9129n(interfaceC9000j.mo30028a(str) * 1000) { // from class: sg.bigo.ads.ad.interstitial.p.2
                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29706a() {
                    findViewById.setVisibility(0);
                    C8964b.m29791a(findViewById, new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.p.2.1
                        @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            if (C8978p.this.f25859A == null || findViewById.getTop() <= 0 || C8978p.this.f25859A.getBottom() <= findViewById.getTop()) {
                                return;
                            }
                            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) C8978p.this.f25859A.getLayoutParams();
                            layoutParams3.addRule(8, 0);
                            layoutParams3.addRule(2, C8922R.id.inter_ad_info);
                            C8978p.this.f25859A.setLayoutParams(layoutParams3);
                        }
                    });
                    C8978p.this.m29722a(textView2);
                    C8978p.this.m29906N();
                }

                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29707a(long j2) {
                }
            };
            this.f25465s.m30757c();
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: r */
    protected final void mo29739r() {
        if (this.f25581x.getVisibility() != 0) {
            this.f25581x.setVisibility(0);
            C8964b.m29792b(this.f25581x);
        }
        if (((AbstractC8955a) this).f25447a == 0) {
            this.f25581x.m29701a(this.f25457k.f25891c, new AdCountDownButton.InterfaceC8954b() { // from class: sg.bigo.ads.ad.interstitial.p.7
                @Override // sg.bigo.ads.p447ad.interstitial.AdCountDownButton.InterfaceC8954b
                /* renamed from: a */
                public final void mo29709a() {
                    if (C8978p.this.f25464r != null) {
                        C8978p.this.f25464r.f25741u.m29876a(null);
                    }
                    if (C8978p.this.f25457k.f25898j == 3) {
                        C8978p.this.f25453g = true;
                        C9080a.m30531a(0, 4, "Interstitial Static", "auto click when force staying finish");
                        ((C8975m) C8978p.this.f25579v).f25863o.m29517w();
                    }
                }
            });
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: z */
    protected final void mo29746z() {
        if (this.f25457k.f25898j == 2) {
            this.f25467u = new AbstractC9129n() { // from class: sg.bigo.ads.ad.interstitial.p.4
                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29706a() {
                    C8978p.this.f25453g = true;
                    C9080a.m30531a(0, 4, "Interstitial Static", "auto click after 5s");
                    ((C8975m) C8978p.this.f25579v).f25863o.m29517w();
                }

                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29707a(long j2) {
                }
            };
            this.f25467u.m30757c();
        }
    }
}
