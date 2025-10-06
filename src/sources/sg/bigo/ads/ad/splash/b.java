package sg.bigo.ads.ad.splash;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.ArrayList;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.a.c;
import sg.bigo.ads.ad.a.d;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.l;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.SplashAd;
import sg.bigo.ads.api.SplashAdInteractionListener;
import sg.bigo.ads.api.SplashAdRequest;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.a.j;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.common.utils.e;
import sg.bigo.ads.common.utils.n;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class b extends sg.bigo.ads.ad.b<SplashAd> implements SplashAd {

    /* renamed from: l, reason: collision with root package name */
    final a f18207l;

    /* renamed from: m, reason: collision with root package name */
    private final c f18208m;

    /* renamed from: n, reason: collision with root package name */
    private ViewGroup f18209n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18210o;

    /* renamed from: p, reason: collision with root package name */
    private n f18211p;

    /* renamed from: q, reason: collision with root package name */
    private long f18212q;

    /* renamed from: r, reason: collision with root package name */
    private String f18213r;

    /* renamed from: s, reason: collision with root package name */
    private VideoController f18214s;
    private final j t;
    private final j u;
    private Runnable v;
    private boolean w;
    private n x;
    private Runnable y;

    class a implements SplashAdInteractionListener {

        /* renamed from: a, reason: collision with root package name */
        private boolean f18239a;

        /* renamed from: b, reason: collision with root package name */
        SplashAdInteractionListener f18240b;

        /* renamed from: c, reason: collision with root package name */
        SplashAdInteractionListener f18241c;

        private a() {
        }

        /* synthetic */ a(b bVar, byte b2) {
            this();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdClicked() {
            SplashAdInteractionListener splashAdInteractionListener = this.f18240b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdClicked();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f18241c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdClicked();
            }
            b.this.r();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdClosed() {
            SplashAdInteractionListener splashAdInteractionListener = this.f18240b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdClosed();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f18241c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdClosed();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdError(AdError adError) {
            SplashAdInteractionListener splashAdInteractionListener = this.f18240b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdError(adError);
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f18241c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdError(adError);
            }
        }

        @Override // sg.bigo.ads.api.SplashAdInteractionListener
        public void onAdFinished() {
            if (this.f18239a) {
                return;
            }
            SplashAdInteractionListener splashAdInteractionListener = this.f18240b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdFinished();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f18241c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdFinished();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdImpression() {
            SplashAdInteractionListener splashAdInteractionListener = this.f18240b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdImpression();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f18241c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdImpression();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdOpened() {
            SplashAdInteractionListener splashAdInteractionListener = this.f18240b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdOpened();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f18241c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdOpened();
            }
        }

        @Override // sg.bigo.ads.api.SplashAdInteractionListener
        public void onAdSkipped() {
            SplashAdInteractionListener splashAdInteractionListener = this.f18240b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdSkipped();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f18241c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdSkipped();
            }
            this.f18239a = true;
        }
    }

    public b(g gVar) {
        super(gVar);
        this.f18210o = false;
        this.w = false;
        c a2 = sg.bigo.ads.ad.a.a.a(gVar);
        if (a2 == null) {
            throw new IllegalArgumentException("Illegal adx type.");
        }
        this.f18208m = a2;
        a(a2);
        this.t = gVar.f18298a.b().p();
        this.u = gVar.f18298a.c();
        this.f18213r = gVar.f18298a.f();
        a aVar = new a() { // from class: sg.bigo.ads.ad.splash.b.1
            @Override // sg.bigo.ads.ad.splash.b.a, sg.bigo.ads.api.AdInteractionListener
            public final void onAdImpression() {
                super.onAdImpression();
                b.a(b.this);
            }
        };
        this.f18207l = aVar;
        a2.setAdInteractionListener(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(final android.view.View r8, android.view.View r9, int r10, boolean r11, int r12, boolean r13, int r14) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof android.widget.FrameLayout
            if (r0 != 0) goto L11
            boolean r0 = r9 instanceof android.widget.RelativeLayout
            if (r0 != 0) goto L11
            java.lang.String r8 = "Failed to update up or below area click due to unsupported view."
            r9 = 0
            java.lang.String r10 = "SplashAd"
            sg.bigo.ads.common.k.a.a(r9, r10, r8)
            return
        L11:
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            android.content.Context r0 = r8.getContext()
            if (r0 != 0) goto L1a
            return
        L1a:
            r1 = 8
            r2 = -1
            if (r10 <= 0) goto L65
            android.view.View r3 = new android.view.View
            r3.<init>(r0)
            int r4 = sg.bigo.ads.R.id.bigo_id_interstitial_below_area_click
            r3.setId(r4)
            r4 = 25
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.setTag(r4)
            boolean r4 = r9 instanceof android.widget.FrameLayout
            if (r4 == 0) goto L45
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            int r5 = sg.bigo.ads.common.utils.e.a(r0, r10)
            r6 = 80
            r4.<init>(r2, r5, r6)
        L41:
            r9.addView(r3, r4)
            goto L58
        L45:
            boolean r4 = r9 instanceof android.widget.RelativeLayout
            if (r4 == 0) goto L58
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            int r5 = sg.bigo.ads.common.utils.e.a(r0, r10)
            r4.<init>(r2, r5)
            r5 = 12
            r4.addRule(r5)
            goto L41
        L58:
            if (r11 == 0) goto L5d
            sg.bigo.ads.ad.a.c r11 = r7.f18208m
            goto L62
        L5d:
            sg.bigo.ads.ad.splash.b$4 r11 = new sg.bigo.ads.ad.splash.b$4
            r11.<init>()
        L62:
            sg.bigo.ads.ad.a.a.a(r8, r3, r1, r11, r14)
        L65:
            if (r12 <= 0) goto La6
            android.view.View r11 = new android.view.View
            r11.<init>(r0)
            r3 = 24
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r11.setTag(r3)
            boolean r3 = r9 instanceof android.widget.FrameLayout
            if (r3 == 0) goto L86
            android.widget.FrameLayout$LayoutParams r10 = new android.widget.FrameLayout$LayoutParams
            int r12 = sg.bigo.ads.common.utils.e.a(r0, r12)
            r10.<init>(r2, r12)
            r9.addView(r11, r10)
            goto L96
        L86:
            boolean r12 = r9 instanceof android.widget.RelativeLayout
            if (r12 == 0) goto L96
            android.widget.RelativeLayout$LayoutParams r12 = new android.widget.RelativeLayout$LayoutParams
            int r10 = sg.bigo.ads.common.utils.e.a(r0, r10)
            r12.<init>(r2, r10)
            r9.addView(r11, r12)
        L96:
            if (r13 == 0) goto L9e
            sg.bigo.ads.ad.a.c r9 = r7.f18208m
            sg.bigo.ads.ad.a.a.a(r8, r11, r1, r9, r14)
            return
        L9e:
            sg.bigo.ads.ad.splash.b$5 r9 = new sg.bigo.ads.ad.splash.b$5
            r9.<init>()
            sg.bigo.ads.ad.a.a.a(r8, r11, r1, r9, r14)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.splash.b.a(android.view.View, android.view.View, int, boolean, int, boolean, int):void");
    }

    static /* synthetic */ void a(b bVar) {
        int a2;
        int max;
        bVar.f18212q = SystemClock.elapsedRealtime();
        ViewGroup viewGroup = bVar.f18209n;
        final AdCountDownButton adCountDownButton = viewGroup != null ? (AdCountDownButton) viewGroup.findViewById(R.id.splash_btn_skip) : null;
        if (adCountDownButton == null) {
            bVar.f18210o = true;
            bVar.f18207l.onAdFinished();
        } else {
            adCountDownButton.setVisibility(0);
            bVar.f18211p = new n(Math.max(0, bVar.t.a("splash_duration")) * 1000) { // from class: sg.bigo.ads.ad.splash.b.11
                @Override // sg.bigo.ads.common.utils.n
                public final void a() {
                    if (adCountDownButton.f17712c) {
                        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.11.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (b.this.y != null) {
                                    b.this.y.run();
                                    b.f(b.this);
                                }
                            }
                        });
                        adCountDownButton.c();
                    }
                    b.g(b.this);
                    b.this.f18207l.onAdFinished();
                }

                @Override // sg.bigo.ads.common.utils.n
                public final void a(long j2) {
                    adCountDownButton.a(j2);
                }
            };
            int max2 = Math.max(0, bVar.t.a("splash_close"));
            adCountDownButton.setWithUnit(true);
            adCountDownButton.setTakeoverTickEvent(true);
            adCountDownButton.setShowCloseButtonInCountdown(true);
            adCountDownButton.setOnCloseListener(new AdCountDownButton.a() { // from class: sg.bigo.ads.ad.splash.b.12
                @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
                public final void a() {
                    b.this.a(true);
                }
            });
            adCountDownButton.a(max2, new AdCountDownButton.b() { // from class: sg.bigo.ads.ad.splash.b.13
                @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.b
                public final void a() {
                    b.g(b.this);
                    sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.13.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (b.this.y != null) {
                                b.this.y.run();
                                b.f(b.this);
                            }
                        }
                    });
                }
            });
            bVar.f18211p.c();
            final ViewTreeObserver viewTreeObserver = adCountDownButton.getViewTreeObserver();
            final ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: sg.bigo.ads.ad.splash.b.2
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z) {
                    if (b.this.f17609i) {
                        return;
                    }
                    boolean isAttachedToWindow = adCountDownButton.isAttachedToWindow();
                    if (!z || !isAttachedToWindow) {
                        if (!adCountDownButton.f17712c) {
                            adCountDownButton.a();
                        }
                        b.this.f18211p.d();
                        if (b.this.x != null) {
                            b.this.x.d();
                        }
                        if (b.this.f18214s == null || !b.this.f18214s.isPlaying()) {
                            return;
                        }
                        b.this.f18214s.pause();
                        return;
                    }
                    if (!adCountDownButton.f17712c) {
                        adCountDownButton.b();
                    }
                    if (b.this.f18211p.e()) {
                        b.this.f18211p.c();
                    }
                    if (b.this.x != null && b.this.x.e()) {
                        b.this.x.c();
                    }
                    if (b.this.f18214s == null || !b.this.f18214s.isPaused()) {
                        return;
                    }
                    b.this.f18214s.play();
                }
            };
            viewTreeObserver.addOnWindowFocusChangeListener(onWindowFocusChangeListener);
            bVar.v = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        viewTreeObserver.removeOnWindowFocusChangeListener(onWindowFocusChangeListener);
                    } catch (Throwable unused) {
                    }
                }
            };
        }
        j jVar = bVar.u;
        if (jVar != null && (a2 = jVar.a("video_play_page.auto_click")) >= 2 && a2 <= 7) {
            final int i2 = a2 <= 5 ? a2 : (a2 != 7 || (max = Math.max(0, bVar.t.a("splash_duration"))) <= 0 || bVar.f18211p == null) ? -1 : max - 1;
            if (i2 >= 0) {
                n nVar = new n(i2 * 1000) { // from class: sg.bigo.ads.ad.splash.b.8
                    @Override // sg.bigo.ads.common.utils.n
                    public final void a() {
                        b.c(b.this);
                        sg.bigo.ads.common.k.a.a(0, 4, "Interstitial Video", "auto click after " + i2 + ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
                        b.this.f18208m.w();
                    }

                    @Override // sg.bigo.ads.common.utils.n
                    public final void a(long j2) {
                    }
                };
                bVar.x = nVar;
                nVar.c();
            } else if (a2 == 6) {
                bVar.y = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.9
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c(b.this);
                        sg.bigo.ads.common.k.a.a(0, 4, "Interstitial Video", "auto click after skipable");
                        b.this.f18208m.w();
                    }
                };
            }
        }
        final String k2 = bVar.f17602b.f18299b.k();
        sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.ad.splash.b.10
            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.controller.c.a.a(k2);
                sg.bigo.ads.common.o.a.f(k2);
                String str = k2;
                sg.bigo.ads.common.o.a.a(str, sg.bigo.ads.common.o.a.e(str) + 1);
                sg.bigo.ads.common.o.a.a(k2, System.currentTimeMillis());
            }
        });
    }

    static /* synthetic */ boolean c(b bVar) {
        bVar.w = true;
        return true;
    }

    static /* synthetic */ Runnable f(b bVar) {
        bVar.y = null;
        return null;
    }

    static /* synthetic */ boolean g(b bVar) {
        bVar.f18210o = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        n nVar = this.x;
        if (nVar != null) {
            nVar.b();
            this.x = null;
        }
        if (this.y != null) {
            this.y = null;
        }
    }

    final void a(ViewGroup viewGroup) {
        int i2;
        String str;
        sg.bigo.ads.core.d.a.a(this.f17602b.f18298a);
        if (isExpired()) {
            str = "The ad is expired.";
        } else {
            if (!this.f17609i) {
                this.f18209n = viewGroup;
                int a2 = sg.bigo.ads.ad.splash.a.a(this.t);
                viewGroup.removeAllViews();
                sg.bigo.ads.common.utils.a.a(viewGroup.getContext(), a2, viewGroup, viewGroup != null);
                viewGroup.setTag(11);
                MediaView mediaView = (MediaView) viewGroup.findViewById(R.id.splash_media);
                AdOptionsView adOptionsView = (AdOptionsView) viewGroup.findViewById(R.id.splash_options);
                sg.bigo.ads.api.b bVar = this.f17602b.f18300c;
                if (bVar instanceof SplashAdRequest) {
                    SplashAdRequest splashAdRequest = (SplashAdRequest) bVar;
                    TextView textView = (TextView) viewGroup.findViewById(R.id.splash_title);
                    if (textView != null) {
                        if (TextUtils.isEmpty(splashAdRequest.f18250i)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setText(splashAdRequest.f18250i);
                        }
                        textView.setTransitionName(SplashAd.APP_NAME_TRANSITION_NAME);
                    }
                    ImageView imageView = (ImageView) viewGroup.findViewById(R.id.splash_icon);
                    if (imageView != null) {
                        if (splashAdRequest.f18249h == 0) {
                            imageView.setVisibility(8);
                        } else {
                            imageView.setImageResource(splashAdRequest.f18249h);
                        }
                        imageView.setTransitionName(SplashAd.APP_LOGO_TRANSITION_NAME);
                    }
                }
                ArrayList arrayList = new ArrayList();
                TextView textView2 = (TextView) viewGroup.findViewById(R.id.splash_advertiser);
                TextView textView3 = (TextView) viewGroup.findViewById(R.id.splash_adtage);
                if (q.a((CharSequence) this.f18213r)) {
                    textView2.setVisibility(8);
                } else {
                    textView3.setText(R.string.ad);
                    textView2.setText(this.f18213r);
                    textView2.setPadding(e.a(textView2.getContext(), 4), e.a(textView2.getContext(), 1), e.a(textView2.getContext(), 4), e.a(textView2.getContext(), 1));
                }
                Button button = (Button) viewGroup.findViewById(R.id.splash_btn_cta);
                if (button != null) {
                    button.setTag(7);
                    if (!TextUtils.isEmpty(this.f18208m.getCallToAction())) {
                        button.setText(this.f18208m.getCallToAction());
                    }
                    arrayList.add(button);
                    if (sg.bigo.ads.ad.splash.a.b(this.t)) {
                        button.getLayoutParams().width = e.a(button.getContext(), 333);
                    }
                    Drawable background = button.getBackground();
                    j jVar = this.u;
                    if (jVar != null && (background instanceof GradientDrawable)) {
                        ((GradientDrawable) background).setColor(l.a(this.f18208m, jVar.a("video_play_page.cta_color")));
                    }
                }
                new sg.bigo.ads.ad.interstitial.n(this.f18208m).a(viewGroup);
                this.f18208m.registerViewForInteraction(viewGroup, mediaView, (ImageView) null, adOptionsView, arrayList);
                if (mediaView != null) {
                    this.f18214s = mediaView.getVideoController();
                    if (sg.bigo.ads.ad.splash.a.b(this.t)) {
                        mediaView.getLayoutParams().width = -2;
                        mediaView.getLayoutParams().height = -1;
                    }
                    if (this.f18208m.getCreativeType() == NativeAd.CreativeType.VIDEO) {
                        mediaView.b().a(false);
                    }
                }
                if (this.u != null) {
                    sg.bigo.ads.core.adview.g gVar = new sg.bigo.ads.core.adview.g() { // from class: sg.bigo.ads.ad.splash.b.7
                        @Override // sg.bigo.ads.core.adview.g
                        public final void a(int i3, int i4, int i5, int i6) {
                        }
                    };
                    View findViewById = viewGroup.findViewById(R.id.layout_contain_view);
                    int a3 = this.u.a("video_play_page.click_type");
                    if (mediaView != null) {
                        if (this.u.c("video_play_page.media_view_clickable_switch")) {
                            sg.bigo.ads.ad.a.a.a(viewGroup, mediaView, 8, this.f18208m, a3);
                        } else {
                            sg.bigo.ads.ad.a.a.a(viewGroup, mediaView, 8, gVar, a3);
                        }
                        if (findViewById != null) {
                            findViewById.setTag(9);
                        }
                        if (this.u.c("video_play_page.other_space_clickable_switch")) {
                            mediaView.setOtherClickAreaClick(true);
                            sg.bigo.ads.ad.a.a.a(viewGroup, viewGroup, 8, this.f18208m, a3);
                            if (findViewById != null) {
                                sg.bigo.ads.ad.a.a.a(viewGroup, findViewById, 8, this.f18208m, a3);
                            }
                        } else {
                            mediaView.setOtherClickAreaClick(false);
                            sg.bigo.ads.ad.a.a.a(viewGroup, viewGroup, 8, gVar, a3);
                            if (findViewById != null) {
                                sg.bigo.ads.ad.a.a.a(viewGroup, findViewById, 8, gVar, a3);
                            }
                        }
                    }
                    if (button != null) {
                        sg.bigo.ads.ad.a.a.a(viewGroup, button, 8, this.f18208m, a3);
                    }
                    View findViewById2 = viewGroup.findViewById(R.id.splash_icon);
                    if (findViewById2 != null) {
                        sg.bigo.ads.ad.a.a.a(viewGroup, findViewById2, 8, gVar, a3);
                    }
                    View findViewById3 = viewGroup.findViewById(R.id.splash_title);
                    if (findViewById3 != null) {
                        sg.bigo.ads.ad.a.a.a(viewGroup, findViewById3, 8, gVar, a3);
                    }
                    View findViewById4 = viewGroup.findViewById(R.id.layout_ad_tag);
                    if (findViewById4 != null) {
                        sg.bigo.ads.ad.a.a.a(viewGroup, findViewById4, 8, gVar, a3);
                    }
                    View findViewById5 = viewGroup.findViewById(R.id.layout_ad_component);
                    if (findViewById5 != null) {
                        findViewById5.setTag(18);
                        if (this.u.c("video_play_page.ad_component_clickable_switch")) {
                            gVar = this.f18208m;
                        }
                        sg.bigo.ads.ad.a.a.a(viewGroup, findViewById5, 8, gVar, a3);
                    }
                    if (findViewById != null) {
                        i2 = 2;
                        a(viewGroup, findViewById, this.u.a("video_play_page.below_area_dp"), this.u.a("video_play_page.below_area_clickable") == 1, this.u.a("video_play_page.up_area_dp"), this.u.a("video_play_page.up_area_clickable") == 1, a3);
                    } else {
                        i2 = 2;
                    }
                } else {
                    i2 = 2;
                    int a4 = this.t.a("splash_clickable_area");
                    if (a4 == 1) {
                        sg.bigo.ads.ad.a.a.a(viewGroup, viewGroup, 1, this.f18208m, 0);
                    } else if (a4 == 2 && mediaView != null) {
                        mediaView.setOnTouchListener(null);
                    }
                }
                int a5 = this.t.a("splash_cta_type");
                j jVar2 = this.u;
                if (jVar2 != null) {
                    int a6 = jVar2.a("video_play_page.is_cta_show_animation");
                    if (a6 <= 0 || a6 > 6) {
                        a6 = 1;
                    }
                    a5 = a6 - 1;
                }
                if (a5 == 5 && button != null) {
                    button.setTextSize(i2, 15.0f);
                    button.setBackground(null);
                    View findViewById6 = viewGroup.findViewById(R.id.splash_footer_bg);
                    if (findViewById6 != null) {
                        findViewById6.setVisibility(0);
                        findViewById6.setTag(14);
                        if (this.u != null) {
                            sg.bigo.ads.ad.a.a.a(viewGroup, findViewById6, 8, this.f18208m, 0);
                        } else {
                            sg.bigo.ads.ad.a.a.a(viewGroup, findViewById6, 1, this.f18208m, 0);
                        }
                    }
                }
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.splash_btn_cta_container);
                if (viewGroup2 != null) {
                    sg.bigo.ads.ad.splash.a.a(viewGroup2, a5);
                    return;
                }
                return;
            }
            str = "The ad is destroyed.";
        }
        a(2000, str);
    }

    @Override // sg.bigo.ads.ad.b
    public final void a(final b.a<SplashAd> aVar) {
        super.a(aVar);
        j jVar = this.u;
        if (jVar != null && jVar.a("video_play_page.cta_color") == 3) {
            this.f18208m.r();
        }
        this.f18208m.a(new b.a<NativeAd>() { // from class: sg.bigo.ads.ad.splash.b.6
            @Override // sg.bigo.ads.ad.b.a
            public final /* bridge */ /* synthetic */ void a(NativeAd nativeAd) {
                if (b.this.f17606f || b.this.f17607g) {
                    return;
                }
                aVar.a(b.this);
            }

            @Override // sg.bigo.ads.ad.b.a
            public final /* synthetic */ void a(NativeAd nativeAd, int i2, int i3, String str) {
                if (b.this.f17606f || b.this.f17607g) {
                    return;
                }
                if (i2 == 1006) {
                    sg.bigo.ads.controller.c.a.a(b.this.f17602b.f18299b.k());
                }
                aVar.a(b.this, i2, i3, str);
            }

            @Override // sg.bigo.ads.ad.b.a
            public final /* synthetic */ void a(NativeAd nativeAd, int i2, int i3, String str, boolean z) {
                NativeAd nativeAd2 = nativeAd;
                if (b.this.f17606f || b.this.f17607g || !(nativeAd2 instanceof d)) {
                    return;
                }
                d dVar = (d) nativeAd2;
                if (((Boolean) dVar.y().first).booleanValue() || dVar.x()) {
                    aVar.a(b.this);
                } else if (z) {
                    aVar.a(b.this, i2, i3, str);
                }
            }
        });
    }

    final void a(boolean z) {
        n nVar = this.f18211p;
        if (nVar != null) {
            nVar.b();
        }
        r();
        a aVar = this.f18207l;
        if (aVar != null) {
            aVar.onAdSkipped();
        }
        if (this.f17602b != null) {
            sg.bigo.ads.core.d.a.a(this.f17602b.f18298a, z ? 5 : 8, this.f18212q > 0 ? SystemClock.elapsedRealtime() - this.f18212q : 0L, 0);
        }
    }

    @Override // sg.bigo.ads.ad.b
    public final <ValueType> ValueType b(String str, ValueType valuetype) {
        return (ValueType) this.f18208m.b(str, valuetype);
    }

    @Override // sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public final void destroy() {
        super.destroy();
        this.f18208m.destroy();
        n nVar = this.f18211p;
        if (nVar != null) {
            nVar.b();
        }
        Runnable runnable = this.v;
        if (runnable != null) {
            sg.bigo.ads.common.f.c.b(runnable);
            this.v = null;
        }
        r();
    }

    @Override // sg.bigo.ads.api.Ad
    public final String getCreativeId() {
        c cVar = this.f18208m;
        return cVar != null ? cVar.getCreativeId() : "";
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final SplashAd.Style getStyle() {
        j jVar = this.t;
        return jVar.a("splash_orientation") == 1 ? SplashAd.Style.HORIZONTAL : jVar.a("splash_style") == 1 ? SplashAd.Style.VERTICAL_HALFSCREEN : SplashAd.Style.VERTICAL_FULLSCREEN;
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final boolean isSkippable() {
        return this.f18210o || isExpired() || this.f17609i;
    }

    final void q() {
        a aVar = this.f18207l;
        if (aVar != null) {
            aVar.onAdClosed();
        }
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void setAdInteractionListener(SplashAdInteractionListener splashAdInteractionListener) {
        super.setAdInteractionListener((AdInteractionListener) splashAdInteractionListener);
        this.f18207l.f18240b = splashAdInteractionListener;
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void show() {
        this.f18208m.a(1);
        sg.bigo.ads.core.d.a.d(o());
        Context context = sg.bigo.ads.common.b.a.f18332a;
        if (context != null) {
            AdSplashActivity.a(context, this);
        }
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void showInAdContainer(ViewGroup viewGroup) {
        this.f18208m.a(2);
        a(viewGroup);
    }
}
