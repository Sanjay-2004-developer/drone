package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.a.b;
import sg.bigo.ads.ad.interstitial.a.b.c;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.common.utils.b;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* loaded from: classes4.dex */
public class q extends sg.bigo.ads.ad.interstitial.a {
    private boolean B;
    private boolean E;
    private int F;
    private boolean G;
    private boolean H;
    private Runnable I;
    private Runnable J;
    private int K;
    private volatile boolean L;
    private final Runnable M;
    private final b N;

    class a implements sg.bigo.ads.ad.banner.f {

        /* renamed from: b, reason: collision with root package name */
        private int f18187b;

        /* renamed from: c, reason: collision with root package name */
        private int f18188c = 9;

        public a(int i2) {
            this.f18187b = i2;
        }

        @Override // sg.bigo.ads.ad.banner.f
        public final void a() {
            if (((sg.bigo.ads.ad.interstitial.a) q.this).f17724a == 5 || ((sg.bigo.ads.ad.interstitial.a) q.this).f17724a == 1 || ((sg.bigo.ads.ad.interstitial.a) q.this).f17724a == 7 || ((sg.bigo.ads.ad.interstitial.a) q.this).f17724a == 8) {
                q.this.b(true);
            }
        }

        @Override // sg.bigo.ads.ad.banner.f
        public final void a(Point point, sg.bigo.ads.api.core.e eVar) {
            ((m) q.this.v).f18111o.a(point, this.f18187b, this.f18188c, eVar);
        }

        @Override // sg.bigo.ads.ad.banner.f
        public final void a(String str) {
        }

        @Override // sg.bigo.ads.ad.banner.f
        public final void b() {
        }
    }

    final class b {

        /* renamed from: b, reason: collision with root package name */
        private final List<View> f18190b;

        private b() {
            this.f18190b = new ArrayList();
        }

        /* synthetic */ b(q qVar, byte b2) {
            this();
        }

        final void a() {
            if (q.this.z != null) {
                Iterator<View> it = this.f18190b.iterator();
                while (it.hasNext()) {
                    q.this.z.removeView(it.next());
                }
            }
        }

        final void a(View view) {
            this.f18190b.add(view);
        }
    }

    protected q(Activity activity) {
        super(activity);
        this.B = false;
        this.E = true;
        this.F = 1;
        this.G = false;
        this.H = false;
        this.K = 9;
        this.M = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.3
            @Override // java.lang.Runnable
            public final void run() {
                q.this.b(5);
                q.i(q.this);
            }
        };
        this.N = new b(this, (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        if (!this.G && !this.f17729f && this.F == 1) {
            this.f17735l.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.10
                @Override // java.lang.Runnable
                public final void run() {
                    q.this.O();
                }
            }, this.f17727d.a("interstitial_video_style.video_play_page.cta_animation_show_wait_time") * 1000);
        } else {
            if (this.f17728e == null || this.G || !this.f17729f || !this.f17728e.c("video_play_page.is_cta_show_animation")) {
                return;
            }
            O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        View findViewById;
        if (this.z == null || ((sg.bigo.ads.ad.interstitial.a) this).f17724a != 0 || !this.B || (findViewById = this.z.findViewById(R.id.inter_btn_cta_layout)) == null) {
            return;
        }
        sg.bigo.ads.ad.interstitial.b.e(findViewById);
        this.G = true;
    }

    private void P() {
        View findViewById;
        if (this.z == null || (findViewById = this.z.findViewById(R.id.layout_end_page)) == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    private int Q() {
        if (this.H) {
            return R.layout.bigo_ad_activity_interstitial_rich_video_end;
        }
        int a2 = this.f17729f ? this.f17728e.a("endpage.ad_component_layout") : 1;
        return a2 != 2 ? a2 != 3 ? a2 != 4 ? R.layout.bigo_ad_activity_interstitial_rich_video_end : R.layout.bigo_ad_activity_interstitial_rich_video_end_4 : R.layout.bigo_ad_activity_interstitial_rich_video_end_3 : R.layout.bigo_ad_activity_interstitial_rich_video_end_2;
    }

    private void R() {
        View findViewById;
        if (this.z == null) {
            return;
        }
        if (this.B) {
            View findViewById2 = this.z.findViewById(R.id.inter_ad_info);
            if (findViewById2 != null) {
                this.B = false;
                sg.bigo.ads.ad.interstitial.b.a(findViewById2);
            }
            View findViewById3 = this.z.findViewById(R.id.inter_ad_info_new);
            if (findViewById3 != null) {
                this.B = false;
                sg.bigo.ads.ad.interstitial.b.a(findViewById3);
            }
            View findViewById4 = this.z.findViewById(R.id.inter_ad_info_down);
            if (findViewById4 != null) {
                this.B = false;
                sg.bigo.ads.ad.interstitial.b.a(findViewById4);
            }
        }
        if (!this.E || (findViewById = this.z.findViewById(R.id.inter_media_container)) == null) {
            return;
        }
        this.E = false;
        sg.bigo.ads.ad.interstitial.b.c(findViewById);
        MediaView mediaView = (MediaView) findViewById.findViewById(R.id.inter_media);
        if (mediaView != null) {
            mediaView.c();
        }
    }

    private void a(View view, View view2) {
        if (this.z == null) {
            return;
        }
        if (!this.f17729f && this.f17727d.c("interstitial_video_style.endpage.is_global_click")) {
            if (this.z != null) {
                this.z.setTag(11);
                a(this.z, 4, ((m) this.v).f18111o, 0);
                return;
            }
            return;
        }
        if (!this.f17729f || this.f17728e == null) {
            return;
        }
        if (this.f17728e.c("endpage.media_view_clickable_switch")) {
            a(view, 9, ((m) this.v).f18111o, this.f17728e.a("endpage.click_type"));
        } else {
            a(view, 9, this.f17726c, 0);
        }
        if (this.f17728e.c("endpage.other_space_clickable_switch")) {
            a(view2, 9, ((m) this.v).f18111o, this.f17728e.a("endpage.click_type"));
        } else {
            a(view2, 9, this.f17726c, 0);
        }
    }

    private void a(sg.bigo.ads.ad.interstitial.a.a aVar, View view) {
        sg.bigo.ads.api.a.j jVar;
        String str;
        if (this.z != null) {
            this.z.addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
            view.setTag(20);
            this.z.setTag(20);
            a(view, this.z);
            aVar.a(1);
            if (this.f17729f) {
                jVar = this.f17728e;
                str = "endpage.close_click_seconds";
            } else {
                jVar = this.f17727d;
                str = "interstitial_video_style.endpage.impression_close_seconds";
            }
            a(jVar.a(str) * 1000);
            if (this.x != null) {
                this.x.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(sg.bigo.ads.ad.interstitial.a.b bVar) {
        if (bVar != null) {
            bVar.f17830d = new b.InterfaceC0334b() { // from class: sg.bigo.ads.ad.interstitial.q.6
                @Override // sg.bigo.ads.ad.interstitial.a.b.InterfaceC0334b
                public final void a() {
                    sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.6.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (((sg.bigo.ads.ad.interstitial.a) q.this).f17724a != 5 || q.this.x.getVisibility() == 0) {
                                return;
                            }
                            q.c(q.this);
                            q.this.r();
                        }
                    });
                }
            };
            bVar.a(new a(13));
            sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "begin to preload PlayableResource resource : ".concat(String.valueOf(bVar)));
            bVar.a(this.C);
        }
    }

    private boolean a(int i2, sg.bigo.ads.ad.interstitial.a.b bVar) {
        View view = bVar.f17832f.f17782n;
        if (!bVar.b()) {
            sg.bigo.ads.common.k.a.a(0, "RichInterstitialVideoActivityImpl", "playableAdCompanion is not ResourceReady");
            bVar.f17832f.d();
            return false;
        }
        if (this.z == null) {
            sg.bigo.ads.common.k.a.a(0, "RichInterstitialVideoActivityImpl", "nativeAdView == null.");
            return false;
        }
        if (((sg.bigo.ads.ad.interstitial.a) this).f17724a != 0 && ((sg.bigo.ads.ad.interstitial.a) this).f17724a != 10 && ((sg.bigo.ads.ad.interstitial.a) this).f17724a != 4) {
            sg.bigo.ads.common.k.a.a(0, "RichInterstitialVideoActivityImpl", "playable page can be shown but current page is not main or playable loading or mid page.");
            return false;
        }
        a(5);
        R();
        P();
        this.z.addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
        view.setTag(19);
        this.z.setTag(19);
        a(view, this.z);
        if (this.x != null) {
            a((this.f17729f ? this.f17728e.a("endpage.close_click_seconds") : sg.bigo.ads.api.a.f.f18255a.k().c()) * 1000);
            this.x.c();
        }
        this.N.a(view);
        bVar.a(1);
        sg.bigo.ads.core.d.a.a(((m) this.v).o(), ((sg.bigo.ads.ad.interstitial.a) this).f17724a, i2);
        return true;
    }

    private boolean a(sg.bigo.ads.ad.interstitial.a.b bVar, int i2) {
        if (this.z == null || ((sg.bigo.ads.ad.interstitial.a) this).f17724a != 0 || ((sg.bigo.ads.ad.interstitial.a) this).f17724a != 10) {
            return false;
        }
        a(4);
        R();
        e(false);
        s();
        b(bVar, i2);
        sg.bigo.ads.core.d.a.a(((m) this.v).o(), ((sg.bigo.ads.ad.interstitial.a) this).f17724a, 7);
        return true;
    }

    static /* synthetic */ boolean a(q qVar) {
        qVar.B = true;
        return true;
    }

    private void b(final sg.bigo.ads.ad.interstitial.a.b bVar, int i2) {
        View findViewById;
        if (this.z == null || (findViewById = this.z.findViewById(R.id.layout_playable_loading)) == null) {
            return;
        }
        findViewById.setVisibility(0);
        if (i2 <= 0) {
            i2 = 1;
        }
        Runnable runnable = this.I;
        if (runnable == null) {
            runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.2

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ int f18173b = 7;

                @Override // java.lang.Runnable
                public final void run() {
                    if (q.this.J != null) {
                        bVar.a(q.this.J);
                    }
                    q.this.c(this.f18173b);
                }
            };
            this.I = runnable;
        }
        sg.bigo.ads.common.f.c.a(2, runnable, i2 * 1000);
    }

    static /* synthetic */ boolean b(q qVar, sg.bigo.ads.ad.interstitial.a.b bVar) {
        return qVar.a(7, bVar);
    }

    static /* synthetic */ int c(q qVar) {
        qVar.K = 8;
        return 8;
    }

    private void e(boolean z) {
        sg.bigo.ads.api.a.j jVar;
        String str;
        if (this.z == null) {
            return;
        }
        View findViewById = this.z.findViewById(R.id.inter_end_page);
        if (findViewById == null) {
            sg.bigo.ads.common.utils.a.a(this.z.getContext(), Q(), this.z, this.z != null);
        }
        View findViewById2 = this.z.findViewById(R.id.layout_playable_loading);
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        View findViewById3 = this.z.findViewById(R.id.layout_end_page);
        if (findViewById3 != null) {
            findViewById3.setVisibility(0);
        }
        if (findViewById == null) {
            View findViewById4 = this.z.findViewById(R.id.inter_end_page);
            View findViewById5 = this.z.findViewById(R.id.end_page_image);
            if (findViewById4 != null && findViewById3 != null) {
                J().a(this.z, findViewById3, I(), this.f17729f ? 9 : 4, this.f17728e == null ? 0 : this.f17728e.a("endpage.click_type"), findViewById3);
                View view = findViewById5 == null ? findViewById4 : findViewById5;
                View view2 = findViewById5 == null ? findViewById3 : findViewById4;
                view.setTag(5);
                view2.setTag(9);
                a(view, view2);
                TextView textView = (TextView) findViewById4.findViewById(R.id.inter_advertiser);
                TextView textView2 = (TextView) findViewById4.findViewById(R.id.inter_ad_label);
                if (TextUtils.isEmpty(this.f17736m)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(this.f17736m);
                    textView2.setText(R.string.ad);
                }
                sg.bigo.ads.ad.interstitial.b.d(findViewById4);
                View findViewById6 = findViewById4.findViewById(R.id.inter_btn_cta);
                if ((!this.f17729f || this.f17728e.c("endpage.is_cta_show_animation")) && findViewById6 != null) {
                    if (this.f17729f) {
                        findViewById6.setBackgroundColor(this.f17738o);
                    }
                    sg.bigo.ads.ad.interstitial.b.e(findViewById6);
                }
                if (this.f17729f) {
                    jVar = this.f17728e;
                    str = "endpage.close_click_seconds";
                } else {
                    jVar = this.f17727d;
                    str = "interstitial_video_style.endpage.impression_close_seconds";
                }
                a(jVar.a(str) * 1000);
                this.x.c();
            }
        }
        if (!z || findViewById3 == null || this.f17728e == null) {
            return;
        }
        a(findViewById3, this.f17729f ? this.f17728e.a("endpage.below_area_dp") : 0, this.f17729f && this.f17728e.a("endpage.below_area_clickable") == 1, this.f17729f ? this.f17728e.a("endpage.up_area_dp") : 0, this.f17729f && this.f17728e.a("endpage.up_area_clickable") == 1, 9, this.f17728e.a("video_play_page.click_type"));
    }

    private int f(int i2) {
        sg.bigo.ads.ad.interstitial.a.a aVar;
        sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "try to show end page view.");
        if ((!this.f17729f || (this.f17728e != null && this.f17728e.a("endpage.ad_component_layout") == 5 && this.v != 0)) && (aVar = ((m) this.v).f18113q) != null) {
            if (aVar.f17764a && aVar.b()) {
                sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "[VastCompanion] companion resource is available and ready.");
                View a2 = aVar.a();
                if (a2 != null) {
                    if ((a2 instanceof ViewGroup) && !this.f17727d.c("interstitial_video_style.endpage.is_global_click")) {
                        a2.setOnClickListener(null);
                    }
                    sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "[VastCompanion] show companion end page view.");
                    a(aVar, a2);
                    return 7;
                }
            }
            if (!aVar.b()) {
                aVar.d();
            }
        }
        sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "show video end page view.");
        if (((m) this.v).u()) {
            g(i2);
            return 1;
        }
        this.H = false;
        e(true);
        return 1;
    }

    private void g(int i2) {
        sg.bigo.ads.api.a.j jVar;
        String str;
        if (((m) this.v).o() instanceof sg.bigo.ads.api.core.n) {
            sg.bigo.ads.api.core.n nVar = (sg.bigo.ads.api.core.n) ((m) this.v).o();
            if (nVar.aM() == null || this.z == null) {
                sg.bigo.ads.ad.interstitial.a.b bVar = ((m) this.v).f18112p;
                if (bVar == null || !bVar.b()) {
                    this.H = true;
                    e(true);
                    return;
                } else {
                    sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "video is not ready, endpage show HTML for backup.");
                    nVar.i(3);
                    a(i2, bVar);
                    return;
                }
            }
            ImageView imageView = new ImageView(this.z.getContext());
            imageView.setImageBitmap((Bitmap) nVar.aM().first);
            nVar.i(((Integer) nVar.aM().second).intValue());
            this.z.addView(imageView, new FrameLayout.LayoutParams(-1, -1, 17));
            imageView.setTag(15);
            this.z.setTag(20);
            a(imageView, this.z);
            if (this.f17729f) {
                jVar = this.f17728e;
                str = "endpage.close_click_seconds";
            } else {
                jVar = this.f17727d;
                str = "interstitial_video_style.endpage.impression_close_seconds";
            }
            a(jVar.a(str) * 1000);
            if (this.x != null) {
                this.x.c();
            }
        }
    }

    static /* synthetic */ boolean i(q qVar) {
        qVar.L = false;
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final int C() {
        switch (this.f17728e != null ? this.f17729f ? this.f17728e.a("video_play_page.ad_component_layout") : 1 : 0) {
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
            default:
                return R.layout.bigo_ad_activity_interstitial_rich_video;
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final boolean D() {
        return this.f17729f;
    }

    @Override // sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.ad.interstitial.e.b
    public final void H() {
        l();
        b(4);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected o a() {
        o oVar = new o();
        if (this.f17728e == null) {
            this.f17729f = false;
            oVar.f18146j = 1;
            oVar.f18137a = this.f17727d.c("interstitial_video_style.video_play_page.is_global_click");
            oVar.f18138b = this.f17727d.a("interstitial_video_style.video_play_page.impression_close_seconds");
            oVar.f18139c = this.f17727d.a("interstitial_video_style.video_play_page.close_click_seconds");
            oVar.f18140d = this.f17727d.c("interstitial_video_style.video_play_page.is_jump_layer");
            oVar.f18141e = this.f17727d.a("interstitial_video_style.layer.impression_layer_close_seconds");
            return oVar;
        }
        this.f17729f = true;
        oVar.f18142f = this.f17728e.c("video_play_page.media_view_clickable_switch");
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
    protected void a(final AdCountDownButton adCountDownButton) {
        adCountDownButton.setShowCloseButtonInCountdown(true);
        adCountDownButton.setTakeoverTickEvent(true ^ this.f17740q);
        final VideoController K = K();
        if (K == null) {
            return;
        }
        K.setProgressChangeListener(new VideoController.c() { // from class: sg.bigo.ads.ad.interstitial.q.8
            @Override // sg.bigo.ads.api.VideoController.c
            public final void a(int i2, int i3) {
                adCountDownButton.a(i3 - i2);
                if (!q.this.G && !q.this.f17729f && q.this.F == 2 && i2 / i3 >= q.this.f17727d.b("interstitial_video_style.video_play_page.cta_animation_show_wait_progress")) {
                    q.this.O();
                }
                if (q.this.f17728e == null || q.this.G || !q.this.f17729f || !q.this.f17728e.c("video_play_page.is_cta_show_animation")) {
                    return;
                }
                q.this.O();
            }
        });
        adCountDownButton.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: sg.bigo.ads.ad.interstitial.q.9
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                if (!z) {
                    if (q.this.f17742s != null) {
                        q.this.f17742s.d();
                    }
                    if (q.this.u != null) {
                        q.this.u.d();
                    }
                    if (q.this.t != null) {
                        q.this.t.d();
                    }
                    if (K.isPlaying()) {
                        K.pause();
                        return;
                    }
                    return;
                }
                if (!adCountDownButton.f17712c) {
                    adCountDownButton.b();
                }
                if (K.isPaused()) {
                    K.play();
                }
                if (q.this.f17742s != null && q.this.f17742s.e()) {
                    q.this.f17742s.c();
                }
                if (q.this.u != null && q.this.u.e()) {
                    q.this.u.c();
                }
                if (q.this.t == null || !q.this.t.e()) {
                    return;
                }
                q.this.t.c();
            }
        });
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final /* bridge */ /* synthetic */ int b() {
        return super.b();
    }

    public final void b(int i2) {
        p();
        h();
        if (((m) this.v).o() instanceof sg.bigo.ads.api.core.n) {
            ((sg.bigo.ads.api.core.n) ((m) this.v).o()).i(0);
        }
        final sg.bigo.ads.ad.interstitial.a.b bVar = ((m) this.v).f18112p;
        if ((!this.f17729f || (this.f17728e != null && this.f17728e.a("endpage.ad_component_layout") == 5 && bVar != null)) && bVar != null && !bVar.f17828b && bVar.f17827a) {
            if (bVar.b()) {
                a(i2, bVar);
                return;
            }
            if (sg.bigo.ads.ad.interstitial.a.b.e()) {
                Runnable runnable = this.J;
                if (runnable == null) {
                    runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.12
                        @Override // java.lang.Runnable
                        public final void run() {
                            sg.bigo.ads.common.f.c.a(q.this.I);
                            bVar.a(this);
                            sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.12.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    q.b(q.this, bVar);
                                }
                            });
                        }
                    };
                    this.J = runnable;
                }
                bVar.f17829c = runnable;
                if (a(bVar, sg.bigo.ads.ad.interstitial.a.b.f())) {
                    return;
                }
            } else if (a(i2, bVar)) {
                return;
            }
        }
        c(i2);
    }

    protected final void c(int i2) {
        if (this.z == null) {
            return;
        }
        if (((sg.bigo.ads.ad.interstitial.a) this).f17724a != 0 && ((sg.bigo.ads.ad.interstitial.a) this).f17724a != 10 && ((sg.bigo.ads.ad.interstitial.a) this).f17724a != 4) {
            sg.bigo.ads.common.k.a.a(0, "RichInterstitialVideoActivityImpl", "end page can be shown but current page is not main or playable loading or mid page.");
            return;
        }
        this.N.a();
        R();
        a(f(i2));
        sg.bigo.ads.core.d.a.a(((m) this.v).o(), ((sg.bigo.ads.ad.interstitial.a) this).f17724a, i2);
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected boolean c(boolean z) {
        sg.bigo.ads.api.a.j jVar;
        String str;
        int i2 = ((sg.bigo.ads.ad.interstitial.a) this).f17724a;
        if (i2 == 0 || i2 == 10) {
            if (i2 != 10 && this.f17741r != null && this.f17741r.u.a()) {
                return false;
            }
            b(2);
            return false;
        }
        if (i2 == 5) {
            boolean t = t();
            if (this.x != null) {
                this.x.c();
                if (!t) {
                    if (this.f17729f) {
                        jVar = this.f17728e;
                        str = "endpage.close_click_seconds";
                    } else {
                        jVar = this.f17727d;
                        str = "interstitial_video_style.endpage.impression_close_seconds";
                    }
                    a(jVar.a(str) * 1000);
                }
            }
            if (t) {
                sg.bigo.ads.core.d.a.a(((m) this.v).o(), 9, this.K);
                return false;
            }
        }
        if (i2 != 1 && i2 != 7) {
            return z;
        }
        boolean t2 = t();
        if (t2) {
            sg.bigo.ads.core.d.a.a(((m) this.v).o(), 9, 10);
        }
        return z && !t2;
    }

    @Override // sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void d() {
        super.d();
        if (((sg.bigo.ads.ad.interstitial.a) this).f17724a != 10) {
            if (this.f17742s != null && this.f17742s.e()) {
                this.f17742s.c();
            }
            if (this.u != null && this.u.e()) {
                this.u.c();
            }
        }
        sg.bigo.ads.ad.interstitial.a.b bVar = ((m) this.v).f18112p;
        if (bVar != null) {
            sg.bigo.ads.ad.interstitial.a.a.b bVar2 = bVar.f17832f;
            sg.bigo.ads.common.k.a.a(0, 3, "HtmlVastCompanion", CampaignEx.JSON_NATIVE_VIDEO_RESUME);
            if (bVar2.f17780l != null) {
                sg.bigo.ads.core.mraid.e eVar = bVar2.f17780l;
                eVar.f19794m = false;
                eVar.j();
                if (eVar.f19789h != null) {
                    eVar.f19789h.onResume();
                }
                if (eVar.f19790i != null) {
                    eVar.f19790i.onResume();
                }
            }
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
        sg.bigo.ads.ad.interstitial.a.b bVar = ((m) this.v).f18112p;
        if (bVar != null) {
            sg.bigo.ads.ad.interstitial.a.a.b bVar2 = bVar.f17832f;
            sg.bigo.ads.common.k.a.a(0, 3, "HtmlVastCompanion", CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
            if (bVar2.f17780l != null) {
                bVar2.f17780l.a(false);
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c
    protected void g() {
        sg.bigo.ads.ad.interstitial.a.a aVar;
        int i2;
        sg.bigo.ads.api.a.j jVar;
        String str;
        RoundedFrameLayout roundedFrameLayout;
        super.g();
        if (this.z == null) {
            return;
        }
        J().a(this.z);
        this.F = this.f17727d.a("interstitial_video_style.video_play_page.cta_animation_show_way");
        final TextView textView = (TextView) this.z.findViewById(R.id.inter_advertiser);
        TextView textView2 = (TextView) this.z.findViewById(R.id.inter_ad_label);
        if (TextUtils.isEmpty(this.f17736m)) {
            textView.setVisibility(8);
        } else if (textView2 != null) {
            textView.setText(this.f17736m);
            textView.setPadding(sg.bigo.ads.common.utils.e.a(this.z.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView.getContext(), 1), sg.bigo.ads.common.utils.e.a(textView.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView.getContext(), 1));
            textView2.setText(R.string.ad);
        }
        this.F = this.f17727d.a("interstitial_video_style.video_play_page.cta_animation_show_way");
        final View findViewById = this.z.findViewById(R.id.inter_ad_info);
        if (findViewById != null) {
            if (this.f17728e != null) {
                i2 = this.f17729f ? this.f17728e.a("video_play_page.below_area_dp") : 0;
                a(this.z, i2, this.f17729f && this.f17728e.a("video_play_page.below_area_clickable") == 1, this.f17729f ? this.f17728e.a("video_play_page.up_area_dp") : 0, this.f17729f && this.f17728e.a("video_play_page.up_area_clickable") == 1, 8, this.f17728e.a("video_play_page.click_type"));
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                Context context = findViewById.getContext();
                ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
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
                this.B = true;
                N();
            } else {
                if (this.f17729f) {
                    jVar = this.f17728e;
                    str = "video_play_page.ad_component_show_time";
                } else {
                    jVar = this.f17727d;
                    str = "interstitial_video_style.video_play_page.impression_ad_seconds";
                }
                this.f17742s = new sg.bigo.ads.common.utils.n(jVar.a(str) * 1000) { // from class: sg.bigo.ads.ad.interstitial.q.1
                    @Override // sg.bigo.ads.common.utils.n
                    public final void a() {
                        q.a(q.this);
                        findViewById.setVisibility(0);
                        sg.bigo.ads.ad.interstitial.b.a(findViewById, new b.a() { // from class: sg.bigo.ads.ad.interstitial.q.1.1
                            @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                                if (q.this.A == null || findViewById.getTop() <= 0 || q.this.A.getBottom() <= findViewById.getTop()) {
                                    return;
                                }
                                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) q.this.A.getLayoutParams();
                                layoutParams2.addRule(8, 0);
                                layoutParams2.addRule(2, R.id.inter_ad_info);
                                q.this.A.setLayoutParams(layoutParams2);
                            }
                        });
                        q.this.a(textView);
                        q.this.N();
                    }

                    @Override // sg.bigo.ads.common.utils.n
                    public final void a(long j2) {
                    }
                };
                this.f17742s.c();
            }
        }
        if ((!this.f17729f || (this.f17728e != null && this.f17728e.a("endpage.ad_component_layout") == 5)) && this.v != 0) {
            a(((m) this.v).f18112p);
            if (this.v == 0 || (aVar = ((m) this.v).f18113q) == null) {
                return;
            }
            a aVar2 = new a(15);
            if (aVar.f17765b instanceof sg.bigo.ads.ad.interstitial.a.a.b) {
                ((sg.bigo.ads.ad.interstitial.a.a.b) aVar.f17765b).f17779k = aVar2;
            }
            c.a aVar3 = new c.a() { // from class: sg.bigo.ads.ad.interstitial.q.7
                @Override // sg.bigo.ads.ad.interstitial.a.b.c.a
                public final void a(Point point, sg.bigo.ads.api.core.e eVar) {
                    ((m) q.this.v).f18111o.a(point, 15, 9, eVar);
                }
            };
            if (aVar.f17765b instanceof sg.bigo.ads.ad.interstitial.a.a.c) {
                ((sg.bigo.ads.ad.interstitial.a.a.c) aVar.f17765b).f17798e = aVar3;
            }
            sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "begin to preload EndPageCompanion resource : ".concat(String.valueOf(aVar)));
            aVar.a(this.C);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected void i() {
        super.i();
        if (this.f17734k.f18146j == 3) {
            this.f17730g = true;
            sg.bigo.ads.common.k.a.a(0, 4, "Interstitial Video", "auto click when video is end");
            ((m) this.v).f18111o.w();
        }
        if (this.f17741r == null || !this.f17741r.u.a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.11
            @Override // java.lang.Runnable
            public final void run() {
                q.this.b(1);
            }
        })) {
            b(1);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected final void j() {
        super.j();
        if (((sg.bigo.ads.ad.interstitial.a) this).f17724a != 0 || this.L) {
            return;
        }
        this.f17735l.postDelayed(this.M, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        this.L = true;
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected final void k() {
        sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "midpage is shown when video ready, all timer paused");
        this.x.d();
        VideoController K = K();
        if (this.f17742s != null) {
            this.f17742s.d();
        }
        if (this.u != null) {
            this.u.d();
        }
        if (this.t != null) {
            this.t.d();
        }
        if (K == null || !K.isPlaying()) {
            return;
        }
        K.pause();
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected final void l() {
        super.l();
        if (this.L) {
            this.f17735l.removeCallbacks(this.M);
            this.L = false;
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void m() {
        sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "begin to Load backup HTML events called");
        if (this.f17729f) {
            if (this.f17728e == null || this.f17728e.a("endpage.ad_component_layout") != 5) {
                sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (q.this.v != 0) {
                            ((m) q.this.v).f18111o.t().b(3);
                            m mVar = (m) q.this.v;
                            if (mVar.f18111o instanceof sg.bigo.ads.ad.a.d) {
                                sg.bigo.ads.ad.a.d dVar = (sg.bigo.ads.ad.a.d) mVar.f18111o;
                                mVar.f18112p = new sg.bigo.ads.ad.interstitial.a.b(mVar, mVar.f17602b.f18299b, dVar.t().al(), mVar.f17602b.f18298a, dVar.v, dVar.w);
                            }
                            q.this.a(mVar.f18112p);
                        }
                    }
                });
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    public final void n() {
        if (((m) this.v).u() && this.f17741r != null && this.f17741r.u.a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.4
            @Override // java.lang.Runnable
            public final void run() {
                q.this.b(1);
            }
        })) {
            sg.bigo.ads.common.k.a.a(0, 3, "RichInterstitialVideoActivityImpl", "backup image show mid_page success");
        } else {
            b(4);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a
    protected final boolean o() {
        int a2 = this.f17728e != null ? this.f17729f ? this.f17728e.a("video_play_page.ad_component_layout") : 1 : 0;
        return a2 == 6 || a2 == 7 || a2 == 8;
    }

    @Override // sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.ad.interstitial.e.b
    public void w() {
        if (!this.f17729f && ((sg.bigo.ads.ad.interstitial.a) this).f17724a == 0 && !this.f17730g) {
            b(3);
            return;
        }
        if (this.f17730g) {
            this.f17730g = false;
        }
        super.w();
    }

    @Override // sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void x() {
        if (this.v != 0) {
            sg.bigo.ads.ad.interstitial.a.b bVar = ((m) this.v).f18112p;
            if (bVar != null) {
                bVar.f17832f.c();
            }
            sg.bigo.ads.ad.interstitial.a.a aVar = ((m) this.v).f18113q;
            if (aVar != null) {
                aVar.c();
            }
        }
        Runnable runnable = this.I;
        if (runnable != null) {
            sg.bigo.ads.common.f.c.a(runnable);
        }
        super.x();
    }
}
