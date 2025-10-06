package sg.bigo.ads.p447ad.splash;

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
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.SplashAd;
import sg.bigo.ads.api.SplashAdInteractionListener;
import sg.bigo.ads.api.SplashAdRequest;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.utils.AbstractC9129n;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.controller.p484c.C9167a;
import sg.bigo.ads.core.adview.InterfaceC9241g;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.AbstractC8940b;
import sg.bigo.ads.p447ad.interstitial.AdCountDownButton;
import sg.bigo.ads.p447ad.interstitial.C8974l;
import sg.bigo.ads.p447ad.interstitial.C8976n;
import sg.bigo.ads.p447ad.p448a.C8932a;
import sg.bigo.ads.p447ad.p448a.C8936c;
import sg.bigo.ads.p447ad.p448a.C8937d;

/* renamed from: sg.bigo.ads.ad.splash.b */
/* loaded from: classes4.dex */
public final class C8982b extends AbstractC8940b<SplashAd> implements SplashAd {

    /* renamed from: l */
    final a f25972l;

    /* renamed from: m */
    private final C8936c f25973m;

    /* renamed from: n */
    private ViewGroup f25974n;

    /* renamed from: o */
    private boolean f25975o;

    /* renamed from: p */
    private AbstractC9129n f25976p;

    /* renamed from: q */
    private long f25977q;

    /* renamed from: r */
    private String f25978r;

    /* renamed from: s */
    private VideoController f25979s;

    /* renamed from: t */
    private final InterfaceC9000j f25980t;

    /* renamed from: u */
    private final InterfaceC9000j f25981u;

    /* renamed from: v */
    private Runnable f25982v;

    /* renamed from: w */
    private boolean f25983w;

    /* renamed from: x */
    private AbstractC9129n f25984x;

    /* renamed from: y */
    private Runnable f25985y;

    /* renamed from: sg.bigo.ads.ad.splash.b$a */
    class a implements SplashAdInteractionListener {

        /* renamed from: a */
        private boolean f26010a;

        /* renamed from: b */
        SplashAdInteractionListener f26011b;

        /* renamed from: c */
        SplashAdInteractionListener f26012c;

        private a() {
        }

        /* synthetic */ a(C8982b c8982b, byte b2) {
            this();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdClicked() {
            SplashAdInteractionListener splashAdInteractionListener = this.f26011b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdClicked();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f26012c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdClicked();
            }
            C8982b.this.m29958r();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdClosed() {
            SplashAdInteractionListener splashAdInteractionListener = this.f26011b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdClosed();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f26012c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdClosed();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdError(AdError adError) {
            SplashAdInteractionListener splashAdInteractionListener = this.f26011b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdError(adError);
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f26012c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdError(adError);
            }
        }

        @Override // sg.bigo.ads.api.SplashAdInteractionListener
        public void onAdFinished() {
            if (this.f26010a) {
                return;
            }
            SplashAdInteractionListener splashAdInteractionListener = this.f26011b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdFinished();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f26012c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdFinished();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdImpression() {
            SplashAdInteractionListener splashAdInteractionListener = this.f26011b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdImpression();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f26012c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdImpression();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public void onAdOpened() {
            SplashAdInteractionListener splashAdInteractionListener = this.f26011b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdOpened();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f26012c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdOpened();
            }
        }

        @Override // sg.bigo.ads.api.SplashAdInteractionListener
        public void onAdSkipped() {
            SplashAdInteractionListener splashAdInteractionListener = this.f26011b;
            if (splashAdInteractionListener != null) {
                splashAdInteractionListener.onAdSkipped();
            }
            SplashAdInteractionListener splashAdInteractionListener2 = this.f26012c;
            if (splashAdInteractionListener2 != null) {
                splashAdInteractionListener2.onAdSkipped();
            }
            this.f26010a = true;
        }
    }

    public C8982b(C9011g c9011g) {
        super(c9011g);
        this.f25975o = false;
        this.f25983w = false;
        C8936c m29476a = C8932a.m29476a(c9011g);
        if (m29476a == null) {
            throw new IllegalArgumentException("Illegal adx type.");
        }
        this.f25973m = m29476a;
        mo29488a(m29476a);
        this.f25980t = c9011g.f26070a.mo30102b().mo30020p();
        this.f25981u = c9011g.f26070a.mo30104c();
        this.f25978r = c9011g.f26070a.mo30108f();
        a aVar = new a() { // from class: sg.bigo.ads.ad.splash.b.1
            @Override // sg.bigo.ads.p447ad.splash.C8982b.a, sg.bigo.ads.api.AdInteractionListener
            public final void onAdImpression() {
                super.onAdImpression();
                C8982b.m29946a(C8982b.this);
            }
        };
        this.f25972l = aVar;
        m29476a.setAdInteractionListener(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m29945a(final android.view.View r8, android.view.View r9, int r10, boolean r11, int r12, boolean r13, int r14) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof android.widget.FrameLayout
            if (r0 != 0) goto L11
            boolean r0 = r9 instanceof android.widget.RelativeLayout
            if (r0 != 0) goto L11
            java.lang.String r8 = "Failed to update up or below area click due to unsupported view."
            r9 = 0
            java.lang.String r10 = "SplashAd"
            sg.bigo.ads.common.p470k.C9080a.m30532a(r9, r10, r8)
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
            int r4 = sg.bigo.ads.C8922R.id.bigo_id_interstitial_below_area_click
            r3.setId(r4)
            r4 = 25
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.setTag(r4)
            boolean r4 = r9 instanceof android.widget.FrameLayout
            if (r4 == 0) goto L45
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            int r5 = sg.bigo.ads.common.utils.C9120e.m30723a(r0, r10)
            r6 = 80
            r4.<init>(r2, r5, r6)
        L41:
            r9.addView(r3, r4)
            goto L58
        L45:
            boolean r4 = r9 instanceof android.widget.RelativeLayout
            if (r4 == 0) goto L58
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            int r5 = sg.bigo.ads.common.utils.C9120e.m30723a(r0, r10)
            r4.<init>(r2, r5)
            r5 = 12
            r4.addRule(r5)
            goto L41
        L58:
            if (r11 == 0) goto L5d
            sg.bigo.ads.ad.a.c r11 = r7.f25973m
            goto L62
        L5d:
            sg.bigo.ads.ad.splash.b$4 r11 = new sg.bigo.ads.ad.splash.b$4
            r11.<init>()
        L62:
            sg.bigo.ads.p447ad.p448a.C8932a.m29477a(r8, r3, r1, r11, r14)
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
            int r12 = sg.bigo.ads.common.utils.C9120e.m30723a(r0, r12)
            r10.<init>(r2, r12)
            r9.addView(r11, r10)
            goto L96
        L86:
            boolean r12 = r9 instanceof android.widget.RelativeLayout
            if (r12 == 0) goto L96
            android.widget.RelativeLayout$LayoutParams r12 = new android.widget.RelativeLayout$LayoutParams
            int r10 = sg.bigo.ads.common.utils.C9120e.m30723a(r0, r10)
            r12.<init>(r2, r10)
            r9.addView(r11, r12)
        L96:
            if (r13 == 0) goto L9e
            sg.bigo.ads.ad.a.c r9 = r7.f25973m
            sg.bigo.ads.p447ad.p448a.C8932a.m29477a(r8, r11, r1, r9, r14)
            return
        L9e:
            sg.bigo.ads.ad.splash.b$5 r9 = new sg.bigo.ads.ad.splash.b$5
            r9.<init>()
            sg.bigo.ads.p447ad.p448a.C8932a.m29477a(r8, r11, r1, r9, r14)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.splash.C8982b.m29945a(android.view.View, android.view.View, int, boolean, int, boolean, int):void");
    }

    /* renamed from: a */
    static /* synthetic */ void m29946a(C8982b c8982b) {
        int mo30028a;
        int max;
        c8982b.f25977q = SystemClock.elapsedRealtime();
        ViewGroup viewGroup = c8982b.f25974n;
        final AdCountDownButton adCountDownButton = viewGroup != null ? (AdCountDownButton) viewGroup.findViewById(C8922R.id.splash_btn_skip) : null;
        if (adCountDownButton == null) {
            c8982b.f25975o = true;
            c8982b.f25972l.onAdFinished();
        } else {
            adCountDownButton.setVisibility(0);
            c8982b.f25976p = new AbstractC9129n(Math.max(0, c8982b.f25980t.mo30028a("splash_duration")) * 1000) { // from class: sg.bigo.ads.ad.splash.b.11
                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29706a() {
                    if (adCountDownButton.f25429c) {
                        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.11.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (C8982b.this.f25985y != null) {
                                    C8982b.this.f25985y.run();
                                    C8982b.m29951f(C8982b.this);
                                }
                            }
                        });
                        adCountDownButton.m29704c();
                    }
                    C8982b.m29952g(C8982b.this);
                    C8982b.this.f25972l.onAdFinished();
                }

                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29707a(long j2) {
                    adCountDownButton.m29702a(j2);
                }
            };
            int max2 = Math.max(0, c8982b.f25980t.mo30028a("splash_close"));
            adCountDownButton.setWithUnit(true);
            adCountDownButton.setTakeoverTickEvent(true);
            adCountDownButton.setShowCloseButtonInCountdown(true);
            adCountDownButton.setOnCloseListener(new AdCountDownButton.InterfaceC8953a() { // from class: sg.bigo.ads.ad.splash.b.12
                @Override // sg.bigo.ads.p447ad.interstitial.AdCountDownButton.InterfaceC8953a
                /* renamed from: a */
                public final void mo29708a() {
                    C8982b.this.m29960a(true);
                }
            });
            adCountDownButton.m29701a(max2, new AdCountDownButton.InterfaceC8954b() { // from class: sg.bigo.ads.ad.splash.b.13
                @Override // sg.bigo.ads.p447ad.interstitial.AdCountDownButton.InterfaceC8954b
                /* renamed from: a */
                public final void mo29709a() {
                    C8982b.m29952g(C8982b.this);
                    C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.13.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (C8982b.this.f25985y != null) {
                                C8982b.this.f25985y.run();
                                C8982b.m29951f(C8982b.this);
                            }
                        }
                    });
                }
            });
            c8982b.f25976p.m30757c();
            final ViewTreeObserver viewTreeObserver = adCountDownButton.getViewTreeObserver();
            final ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: sg.bigo.ads.ad.splash.b.2
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z) {
                    if (C8982b.this.f25315i) {
                        return;
                    }
                    boolean isAttachedToWindow = adCountDownButton.isAttachedToWindow();
                    if (!z || !isAttachedToWindow) {
                        if (!adCountDownButton.f25429c) {
                            adCountDownButton.m29700a();
                        }
                        C8982b.this.f25976p.m30758d();
                        if (C8982b.this.f25984x != null) {
                            C8982b.this.f25984x.m30758d();
                        }
                        if (C8982b.this.f25979s == null || !C8982b.this.f25979s.isPlaying()) {
                            return;
                        }
                        C8982b.this.f25979s.pause();
                        return;
                    }
                    if (!adCountDownButton.f25429c) {
                        adCountDownButton.m29703b();
                    }
                    if (C8982b.this.f25976p.m30759e()) {
                        C8982b.this.f25976p.m30757c();
                    }
                    if (C8982b.this.f25984x != null && C8982b.this.f25984x.m30759e()) {
                        C8982b.this.f25984x.m30757c();
                    }
                    if (C8982b.this.f25979s == null || !C8982b.this.f25979s.isPaused()) {
                        return;
                    }
                    C8982b.this.f25979s.play();
                }
            };
            viewTreeObserver.addOnWindowFocusChangeListener(onWindowFocusChangeListener);
            c8982b.f25982v = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        viewTreeObserver.removeOnWindowFocusChangeListener(onWindowFocusChangeListener);
                    } catch (Throwable unused) {
                    }
                }
            };
        }
        InterfaceC9000j interfaceC9000j = c8982b.f25981u;
        if (interfaceC9000j != null && (mo30028a = interfaceC9000j.mo30028a("video_play_page.auto_click")) >= 2 && mo30028a <= 7) {
            final int i2 = mo30028a <= 5 ? mo30028a : (mo30028a != 7 || (max = Math.max(0, c8982b.f25980t.mo30028a("splash_duration"))) <= 0 || c8982b.f25976p == null) ? -1 : max - 1;
            if (i2 >= 0) {
                AbstractC9129n abstractC9129n = new AbstractC9129n(i2 * 1000) { // from class: sg.bigo.ads.ad.splash.b.8
                    @Override // sg.bigo.ads.common.utils.AbstractC9129n
                    /* renamed from: a */
                    public final void mo29706a() {
                        C8982b.m29948c(C8982b.this);
                        C9080a.m30531a(0, 4, "Interstitial Video", "auto click after " + i2 + ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
                        C8982b.this.f25973m.m29517w();
                    }

                    @Override // sg.bigo.ads.common.utils.AbstractC9129n
                    /* renamed from: a */
                    public final void mo29707a(long j2) {
                    }
                };
                c8982b.f25984x = abstractC9129n;
                abstractC9129n.m30757c();
            } else if (mo30028a == 6) {
                c8982b.f25985y = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.9
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8982b.m29948c(C8982b.this);
                        C9080a.m30531a(0, 4, "Interstitial Video", "auto click after skipable");
                        C8982b.this.f25973m.m29517w();
                    }
                };
            }
        }
        final String mo30015k = c8982b.f25308b.f26071b.mo30015k();
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.ad.splash.b.10
            @Override // java.lang.Runnable
            public final void run() {
                C9167a.m30895a(mo30015k);
                C9108a.m30642f(mo30015k);
                String str = mo30015k;
                C9108a.m30624a(str, C9108a.m30637e(str) + 1);
                C9108a.m30625a(mo30015k, System.currentTimeMillis());
            }
        });
    }

    /* renamed from: c */
    static /* synthetic */ boolean m29948c(C8982b c8982b) {
        c8982b.f25983w = true;
        return true;
    }

    /* renamed from: f */
    static /* synthetic */ Runnable m29951f(C8982b c8982b) {
        c8982b.f25985y = null;
        return null;
    }

    /* renamed from: g */
    static /* synthetic */ boolean m29952g(C8982b c8982b) {
        c8982b.f25975o = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m29958r() {
        AbstractC9129n abstractC9129n = this.f25984x;
        if (abstractC9129n != null) {
            abstractC9129n.m30756b();
            this.f25984x = null;
        }
        if (this.f25985y != null) {
            this.f25985y = null;
        }
    }

    /* renamed from: a */
    final void m29959a(ViewGroup viewGroup) {
        int i2;
        String str;
        C9252a.m31129a(this.f25308b.f26070a);
        if (isExpired()) {
            str = "The ad is expired.";
        } else {
            if (!this.f25315i) {
                this.f25974n = viewGroup;
                int m29941a = C8981a.m29941a(this.f25980t);
                viewGroup.removeAllViews();
                C9116a.m30692a(viewGroup.getContext(), m29941a, viewGroup, viewGroup != null);
                viewGroup.setTag(11);
                MediaView mediaView = (MediaView) viewGroup.findViewById(C8922R.id.splash_media);
                AdOptionsView adOptionsView = (AdOptionsView) viewGroup.findViewById(C8922R.id.splash_options);
                AbstractC9003b abstractC9003b = this.f25308b.f26072c;
                if (abstractC9003b instanceof SplashAdRequest) {
                    SplashAdRequest splashAdRequest = (SplashAdRequest) abstractC9003b;
                    TextView textView = (TextView) viewGroup.findViewById(C8922R.id.splash_title);
                    if (textView != null) {
                        if (TextUtils.isEmpty(splashAdRequest.f26021i)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setText(splashAdRequest.f26021i);
                        }
                        textView.setTransitionName(SplashAd.APP_NAME_TRANSITION_NAME);
                    }
                    ImageView imageView = (ImageView) viewGroup.findViewById(C8922R.id.splash_icon);
                    if (imageView != null) {
                        if (splashAdRequest.f26020h == 0) {
                            imageView.setVisibility(8);
                        } else {
                            imageView.setImageResource(splashAdRequest.f26020h);
                        }
                        imageView.setTransitionName(SplashAd.APP_LOGO_TRANSITION_NAME);
                    }
                }
                ArrayList arrayList = new ArrayList();
                TextView textView2 = (TextView) viewGroup.findViewById(C8922R.id.splash_advertiser);
                TextView textView3 = (TextView) viewGroup.findViewById(C8922R.id.splash_adtage);
                if (C9132q.m30789a((CharSequence) this.f25978r)) {
                    textView2.setVisibility(8);
                } else {
                    textView3.setText(C8922R.string.f25152ad);
                    textView2.setText(this.f25978r);
                    textView2.setPadding(C9120e.m30723a(textView2.getContext(), 4), C9120e.m30723a(textView2.getContext(), 1), C9120e.m30723a(textView2.getContext(), 4), C9120e.m30723a(textView2.getContext(), 1));
                }
                Button button = (Button) viewGroup.findViewById(C8922R.id.splash_btn_cta);
                if (button != null) {
                    button.setTag(7);
                    if (!TextUtils.isEmpty(this.f25973m.getCallToAction())) {
                        button.setText(this.f25973m.getCallToAction());
                    }
                    arrayList.add(button);
                    if (C8981a.m29944b(this.f25980t)) {
                        button.getLayoutParams().width = C9120e.m30723a(button.getContext(), 333);
                    }
                    Drawable background = button.getBackground();
                    InterfaceC9000j interfaceC9000j = this.f25981u;
                    if (interfaceC9000j != null && (background instanceof GradientDrawable)) {
                        ((GradientDrawable) background).setColor(C8974l.m29886a(this.f25973m, interfaceC9000j.mo30028a("video_play_page.cta_color")));
                    }
                }
                new C8976n(this.f25973m).m29903a(viewGroup);
                this.f25973m.registerViewForInteraction(viewGroup, mediaView, (ImageView) null, adOptionsView, arrayList);
                if (mediaView != null) {
                    this.f25979s = mediaView.getVideoController();
                    if (C8981a.m29944b(this.f25980t)) {
                        mediaView.getLayoutParams().width = -2;
                        mediaView.getLayoutParams().height = -1;
                    }
                    if (this.f25973m.getCreativeType() == NativeAd.CreativeType.VIDEO) {
                        mediaView.m29975b().mo29977a(false);
                    }
                }
                if (this.f25981u != null) {
                    InterfaceC9241g interfaceC9241g = new InterfaceC9241g() { // from class: sg.bigo.ads.ad.splash.b.7
                        @Override // sg.bigo.ads.core.adview.InterfaceC9241g
                        /* renamed from: a */
                        public final void mo29507a(int i3, int i4, int i5, int i6) {
                        }
                    };
                    View findViewById = viewGroup.findViewById(C8922R.id.layout_contain_view);
                    int mo30028a = this.f25981u.mo30028a("video_play_page.click_type");
                    if (mediaView != null) {
                        if (this.f25981u.mo30030c("video_play_page.media_view_clickable_switch")) {
                            C8932a.m29477a(viewGroup, mediaView, 8, this.f25973m, mo30028a);
                        } else {
                            C8932a.m29477a(viewGroup, mediaView, 8, interfaceC9241g, mo30028a);
                        }
                        if (findViewById != null) {
                            findViewById.setTag(9);
                        }
                        if (this.f25981u.mo30030c("video_play_page.other_space_clickable_switch")) {
                            mediaView.setOtherClickAreaClick(true);
                            C8932a.m29477a(viewGroup, viewGroup, 8, this.f25973m, mo30028a);
                            if (findViewById != null) {
                                C8932a.m29477a(viewGroup, findViewById, 8, this.f25973m, mo30028a);
                            }
                        } else {
                            mediaView.setOtherClickAreaClick(false);
                            C8932a.m29477a(viewGroup, viewGroup, 8, interfaceC9241g, mo30028a);
                            if (findViewById != null) {
                                C8932a.m29477a(viewGroup, findViewById, 8, interfaceC9241g, mo30028a);
                            }
                        }
                    }
                    if (button != null) {
                        C8932a.m29477a(viewGroup, button, 8, this.f25973m, mo30028a);
                    }
                    View findViewById2 = viewGroup.findViewById(C8922R.id.splash_icon);
                    if (findViewById2 != null) {
                        C8932a.m29477a(viewGroup, findViewById2, 8, interfaceC9241g, mo30028a);
                    }
                    View findViewById3 = viewGroup.findViewById(C8922R.id.splash_title);
                    if (findViewById3 != null) {
                        C8932a.m29477a(viewGroup, findViewById3, 8, interfaceC9241g, mo30028a);
                    }
                    View findViewById4 = viewGroup.findViewById(C8922R.id.layout_ad_tag);
                    if (findViewById4 != null) {
                        C8932a.m29477a(viewGroup, findViewById4, 8, interfaceC9241g, mo30028a);
                    }
                    View findViewById5 = viewGroup.findViewById(C8922R.id.layout_ad_component);
                    if (findViewById5 != null) {
                        findViewById5.setTag(18);
                        if (this.f25981u.mo30030c("video_play_page.ad_component_clickable_switch")) {
                            interfaceC9241g = this.f25973m;
                        }
                        C8932a.m29477a(viewGroup, findViewById5, 8, interfaceC9241g, mo30028a);
                    }
                    if (findViewById != null) {
                        i2 = 2;
                        m29945a(viewGroup, findViewById, this.f25981u.mo30028a("video_play_page.below_area_dp"), this.f25981u.mo30028a("video_play_page.below_area_clickable") == 1, this.f25981u.mo30028a("video_play_page.up_area_dp"), this.f25981u.mo30028a("video_play_page.up_area_clickable") == 1, mo30028a);
                    } else {
                        i2 = 2;
                    }
                } else {
                    i2 = 2;
                    int mo30028a2 = this.f25980t.mo30028a("splash_clickable_area");
                    if (mo30028a2 == 1) {
                        C8932a.m29477a(viewGroup, viewGroup, 1, this.f25973m, 0);
                    } else if (mo30028a2 == 2 && mediaView != null) {
                        mediaView.setOnTouchListener(null);
                    }
                }
                int mo30028a3 = this.f25980t.mo30028a("splash_cta_type");
                InterfaceC9000j interfaceC9000j2 = this.f25981u;
                if (interfaceC9000j2 != null) {
                    int mo30028a4 = interfaceC9000j2.mo30028a("video_play_page.is_cta_show_animation");
                    if (mo30028a4 <= 0 || mo30028a4 > 6) {
                        mo30028a4 = 1;
                    }
                    mo30028a3 = mo30028a4 - 1;
                }
                if (mo30028a3 == 5 && button != null) {
                    button.setTextSize(i2, 15.0f);
                    button.setBackground(null);
                    View findViewById6 = viewGroup.findViewById(C8922R.id.splash_footer_bg);
                    if (findViewById6 != null) {
                        findViewById6.setVisibility(0);
                        findViewById6.setTag(14);
                        if (this.f25981u != null) {
                            C8932a.m29477a(viewGroup, findViewById6, 8, this.f25973m, 0);
                        } else {
                            C8932a.m29477a(viewGroup, findViewById6, 1, this.f25973m, 0);
                        }
                    }
                }
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(C8922R.id.splash_btn_cta_container);
                if (viewGroup2 != null) {
                    C8981a.m29943a(viewGroup2, mo30028a3);
                    return;
                }
                return;
            }
            str = "The ad is destroyed.";
        }
        m29550a(2000, str);
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: a */
    public final void mo29510a(final AbstractC8940b.a<SplashAd> aVar) {
        super.mo29510a(aVar);
        InterfaceC9000j interfaceC9000j = this.f25981u;
        if (interfaceC9000j != null && interfaceC9000j.mo30028a("video_play_page.cta_color") == 3) {
            this.f25973m.mo29489r();
        }
        this.f25973m.mo29510a(new AbstractC8940b.a<NativeAd>() { // from class: sg.bigo.ads.ad.splash.b.6
            @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo29497a(NativeAd nativeAd) {
                if (C8982b.this.f25312f || C8982b.this.f25313g) {
                    return;
                }
                aVar.mo29497a(C8982b.this);
            }

            @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
            /* renamed from: a */
            public final /* synthetic */ void mo29498a(NativeAd nativeAd, int i2, int i3, String str) {
                if (C8982b.this.f25312f || C8982b.this.f25313g) {
                    return;
                }
                if (i2 == 1006) {
                    C9167a.m30895a(C8982b.this.f25308b.f26071b.mo30015k());
                }
                aVar.mo29498a(C8982b.this, i2, i3, str);
            }

            @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
            /* renamed from: a */
            public final /* synthetic */ void mo29499a(NativeAd nativeAd, int i2, int i3, String str, boolean z) {
                NativeAd nativeAd2 = nativeAd;
                if (C8982b.this.f25312f || C8982b.this.f25313g || !(nativeAd2 instanceof C8937d)) {
                    return;
                }
                C8937d c8937d = (C8937d) nativeAd2;
                if (((Boolean) c8937d.m29529y().first).booleanValue() || c8937d.m29528x()) {
                    aVar.mo29497a(C8982b.this);
                } else if (z) {
                    aVar.mo29498a(C8982b.this, i2, i3, str);
                }
            }
        });
    }

    /* renamed from: a */
    final void m29960a(boolean z) {
        AbstractC9129n abstractC9129n = this.f25976p;
        if (abstractC9129n != null) {
            abstractC9129n.m30756b();
        }
        m29958r();
        a aVar = this.f25972l;
        if (aVar != null) {
            aVar.onAdSkipped();
        }
        if (this.f25308b != null) {
            C9252a.m31136a(this.f25308b.f26070a, z ? 5 : 8, this.f25977q > 0 ? SystemClock.elapsedRealtime() - this.f25977q : 0L, 0);
        }
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: b */
    public final <ValueType> ValueType mo29555b(String str, ValueType valuetype) {
        return (ValueType) this.f25973m.mo29555b(str, valuetype);
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public final void destroy() {
        super.destroy();
        this.f25973m.destroy();
        AbstractC9129n abstractC9129n = this.f25976p;
        if (abstractC9129n != null) {
            abstractC9129n.m30756b();
        }
        Runnable runnable = this.f25982v;
        if (runnable != null) {
            C9060c.m30445b(runnable);
            this.f25982v = null;
        }
        m29958r();
    }

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    public final String getCreativeId() {
        C8936c c8936c = this.f25973m;
        return c8936c != null ? c8936c.getCreativeId() : "";
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final SplashAd.Style getStyle() {
        InterfaceC9000j interfaceC9000j = this.f25980t;
        return interfaceC9000j.mo30028a("splash_orientation") == 1 ? SplashAd.Style.HORIZONTAL : interfaceC9000j.mo30028a("splash_style") == 1 ? SplashAd.Style.VERTICAL_HALFSCREEN : SplashAd.Style.VERTICAL_FULLSCREEN;
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final boolean isSkippable() {
        return this.f25975o || isExpired() || this.f25315i;
    }

    /* renamed from: q */
    final void m29961q() {
        a aVar = this.f25972l;
        if (aVar != null) {
            aVar.onAdClosed();
        }
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void setAdInteractionListener(SplashAdInteractionListener splashAdInteractionListener) {
        super.setAdInteractionListener((AdInteractionListener) splashAdInteractionListener);
        this.f25972l.f26011b = splashAdInteractionListener;
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void show() {
        this.f25973m.m29506a(1);
        C9252a.m31168d(mo29513o());
        Context context = C9025a.f26104a;
        if (context != null) {
            AdSplashActivity.m29939a(context, this);
        }
    }

    @Override // sg.bigo.ads.api.SplashAd
    public final void showInAdContainer(ViewGroup viewGroup) {
        this.f25973m.m29506a(2);
        m29959a(viewGroup);
    }
}
