package sg.bigo.ads.p447ad.interstitial;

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
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.AbstractC9129n;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9117b;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.core.mraid.C9317e;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.banner.InterfaceC8949f;
import sg.bigo.ads.p447ad.interstitial.p451a.C8956a;
import sg.bigo.ads.p447ad.interstitial.p451a.C8960b;
import sg.bigo.ads.p447ad.interstitial.p451a.p452a.C8958b;
import sg.bigo.ads.p447ad.interstitial.p451a.p452a.C8959c;
import sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8963c;
import sg.bigo.ads.p447ad.p448a.C8937d;

/* renamed from: sg.bigo.ads.ad.interstitial.q */
/* loaded from: classes4.dex */
public class C8979q extends AbstractC8955a {

    /* renamed from: B */
    private boolean f25917B;

    /* renamed from: E */
    private boolean f25918E;

    /* renamed from: F */
    private int f25919F;

    /* renamed from: G */
    private boolean f25920G;

    /* renamed from: H */
    private boolean f25921H;

    /* renamed from: I */
    private Runnable f25922I;

    /* renamed from: J */
    private Runnable f25923J;

    /* renamed from: K */
    private int f25924K;

    /* renamed from: L */
    private volatile boolean f25925L;

    /* renamed from: M */
    private final Runnable f25926M;

    /* renamed from: N */
    private final b f25927N;

    /* renamed from: sg.bigo.ads.ad.interstitial.q$a */
    class a implements InterfaceC8949f {

        /* renamed from: b */
        private int f25952b;

        /* renamed from: c */
        private int f25953c = 9;

        public a(int i2) {
            this.f25952b = i2;
        }

        @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
        /* renamed from: a */
        public final void mo29670a() {
            if (((AbstractC8955a) C8979q.this).f25447a == 5 || ((AbstractC8955a) C8979q.this).f25447a == 1 || ((AbstractC8955a) C8979q.this).f25447a == 7 || ((AbstractC8955a) C8979q.this).f25447a == 8) {
                C8979q.this.m29725b(true);
            }
        }

        @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
        /* renamed from: a */
        public final void mo29671a(Point point, C9009e c9009e) {
            ((C8975m) C8979q.this.f25579v).f25863o.m29552a(point, this.f25952b, this.f25953c, c9009e);
        }

        @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
        /* renamed from: a */
        public final void mo29672a(String str) {
        }

        @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
        /* renamed from: b */
        public final void mo29673b() {
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.q$b */
    final class b {

        /* renamed from: b */
        private final List<View> f25955b;

        private b() {
            this.f25955b = new ArrayList();
        }

        /* synthetic */ b(C8979q c8979q, byte b2) {
            this();
        }

        /* renamed from: a */
        final void m29937a() {
            if (C8979q.this.f25862z != null) {
                Iterator<View> it = this.f25955b.iterator();
                while (it.hasNext()) {
                    C8979q.this.f25862z.removeView(it.next());
                }
            }
        }

        /* renamed from: a */
        final void m29938a(View view) {
            this.f25955b.add(view);
        }
    }

    protected C8979q(Activity activity) {
        super(activity);
        this.f25917B = false;
        this.f25918E = true;
        this.f25919F = 1;
        this.f25920G = false;
        this.f25921H = false;
        this.f25924K = 9;
        this.f25926M = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.3
            @Override // java.lang.Runnable
            public final void run() {
                C8979q.this.m29934b(5);
                C8979q.m29933i(C8979q.this);
            }
        };
        this.f25927N = new b(this, (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m29909N() {
        if (!this.f25920G && !this.f25452f && this.f25919F == 1) {
            this.f25458l.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.10
                @Override // java.lang.Runnable
                public final void run() {
                    C8979q.this.m29910O();
                }
            }, this.f25450d.mo30028a("interstitial_video_style.video_play_page.cta_animation_show_wait_time") * 1000);
        } else {
            if (this.f25451e == null || this.f25920G || !this.f25452f || !this.f25451e.mo30030c("video_play_page.is_cta_show_animation")) {
                return;
            }
            m29910O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m29910O() {
        View findViewById;
        if (this.f25862z == null || ((AbstractC8955a) this).f25447a != 0 || !this.f25917B || (findViewById = this.f25862z.findViewById(C8922R.id.inter_btn_cta_layout)) == null) {
            return;
        }
        C8964b.m29797e(findViewById);
        this.f25920G = true;
    }

    /* renamed from: P */
    private void m29911P() {
        View findViewById;
        if (this.f25862z == null || (findViewById = this.f25862z.findViewById(C8922R.id.layout_end_page)) == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    /* renamed from: Q */
    private int m29912Q() {
        if (this.f25921H) {
            return C8922R.layout.bigo_ad_activity_interstitial_rich_video_end;
        }
        int mo30028a = this.f25452f ? this.f25451e.mo30028a("endpage.ad_component_layout") : 1;
        return mo30028a != 2 ? mo30028a != 3 ? mo30028a != 4 ? C8922R.layout.bigo_ad_activity_interstitial_rich_video_end : C8922R.layout.bigo_ad_activity_interstitial_rich_video_end_4 : C8922R.layout.bigo_ad_activity_interstitial_rich_video_end_3 : C8922R.layout.bigo_ad_activity_interstitial_rich_video_end_2;
    }

    /* renamed from: R */
    private void m29913R() {
        View findViewById;
        if (this.f25862z == null) {
            return;
        }
        if (this.f25917B) {
            View findViewById2 = this.f25862z.findViewById(C8922R.id.inter_ad_info);
            if (findViewById2 != null) {
                this.f25917B = false;
                C8964b.m29786a(findViewById2);
            }
            View findViewById3 = this.f25862z.findViewById(C8922R.id.inter_ad_info_new);
            if (findViewById3 != null) {
                this.f25917B = false;
                C8964b.m29786a(findViewById3);
            }
            View findViewById4 = this.f25862z.findViewById(C8922R.id.inter_ad_info_down);
            if (findViewById4 != null) {
                this.f25917B = false;
                C8964b.m29786a(findViewById4);
            }
        }
        if (!this.f25918E || (findViewById = this.f25862z.findViewById(C8922R.id.inter_media_container)) == null) {
            return;
        }
        this.f25918E = false;
        C8964b.m29794c(findViewById);
        MediaView mediaView = (MediaView) findViewById.findViewById(C8922R.id.inter_media);
        if (mediaView != null) {
            mediaView.m29976c();
        }
    }

    /* renamed from: a */
    private void m29914a(View view, View view2) {
        if (this.f25862z == null) {
            return;
        }
        if (!this.f25452f && this.f25450d.mo30030c("interstitial_video_style.endpage.is_global_click")) {
            if (this.f25862z != null) {
                this.f25862z.setTag(11);
                m29720a(this.f25862z, 4, ((C8975m) this.f25579v).f25863o, 0);
                return;
            }
            return;
        }
        if (!this.f25452f || this.f25451e == null) {
            return;
        }
        if (this.f25451e.mo30030c("endpage.media_view_clickable_switch")) {
            m29720a(view, 9, ((C8975m) this.f25579v).f25863o, this.f25451e.mo30028a("endpage.click_type"));
        } else {
            m29720a(view, 9, this.f25449c, 0);
        }
        if (this.f25451e.mo30030c("endpage.other_space_clickable_switch")) {
            m29720a(view2, 9, ((C8975m) this.f25579v).f25863o, this.f25451e.mo30028a("endpage.click_type"));
        } else {
            m29720a(view2, 9, this.f25449c, 0);
        }
    }

    /* renamed from: a */
    private void m29915a(C8956a c8956a, View view) {
        InterfaceC9000j interfaceC9000j;
        String str;
        if (this.f25862z != null) {
            this.f25862z.addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
            view.setTag(20);
            this.f25862z.setTag(20);
            m29914a(view, this.f25862z);
            c8956a.mo29753a(1);
            if (this.f25452f) {
                interfaceC9000j = this.f25451e;
                str = "endpage.close_click_seconds";
            } else {
                interfaceC9000j = this.f25450d;
                str = "interstitial_video_style.endpage.impression_close_seconds";
            }
            m29719a(interfaceC9000j.mo30028a(str) * 1000);
            if (this.f25581x != null) {
                this.f25581x.m29704c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29916a(C8960b c8960b) {
        if (c8960b != null) {
            c8960b.f25557d = new C8960b.b() { // from class: sg.bigo.ads.ad.interstitial.q.6
                @Override // sg.bigo.ads.p447ad.interstitial.p451a.C8960b.b
                /* renamed from: a */
                public final void mo29784a() {
                    C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.6.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (((AbstractC8955a) C8979q.this).f25447a != 5 || C8979q.this.f25581x.getVisibility() == 0) {
                                return;
                            }
                            C8979q.m29924c(C8979q.this);
                            C8979q.this.mo29739r();
                        }
                    });
                }
            };
            c8960b.m29781a(new a(13));
            C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "begin to preload PlayableResource resource : ".concat(String.valueOf(c8960b)));
            c8960b.mo29754a(this.f26047C);
        }
    }

    /* renamed from: a */
    private boolean m29918a(int i2, C8960b c8960b) {
        View view = c8960b.f25559f.f25507n;
        if (!c8960b.mo29755b()) {
            C9080a.m30532a(0, "RichInterstitialVideoActivityImpl", "playableAdCompanion is not ResourceReady");
            c8960b.f25559f.mo29757d();
            return false;
        }
        if (this.f25862z == null) {
            C9080a.m30532a(0, "RichInterstitialVideoActivityImpl", "nativeAdView == null.");
            return false;
        }
        if (((AbstractC8955a) this).f25447a != 0 && ((AbstractC8955a) this).f25447a != 10 && ((AbstractC8955a) this).f25447a != 4) {
            C9080a.m30532a(0, "RichInterstitialVideoActivityImpl", "playable page can be shown but current page is not main or playable loading or mid page.");
            return false;
        }
        m29718a(5);
        m29913R();
        m29911P();
        this.f25862z.addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
        view.setTag(19);
        this.f25862z.setTag(19);
        m29914a(view, this.f25862z);
        if (this.f25581x != null) {
            m29719a((this.f25452f ? this.f25451e.mo30028a("endpage.close_click_seconds") : C8996f.f26026a.mo29997k().mo29987c()) * 1000);
            this.f25581x.m29704c();
        }
        this.f25927N.m29938a(view);
        c8960b.mo29753a(1);
        C9252a.m31130a(((C8975m) this.f25579v).mo29513o(), ((AbstractC8955a) this).f25447a, i2);
        return true;
    }

    /* renamed from: a */
    private boolean m29919a(C8960b c8960b, int i2) {
        if (this.f25862z == null || ((AbstractC8955a) this).f25447a != 0 || ((AbstractC8955a) this).f25447a != 10) {
            return false;
        }
        m29718a(4);
        m29913R();
        m29927e(false);
        m29740s();
        m29921b(c8960b, i2);
        C9252a.m31130a(((C8975m) this.f25579v).mo29513o(), ((AbstractC8955a) this).f25447a, 7);
        return true;
    }

    /* renamed from: a */
    static /* synthetic */ boolean m29920a(C8979q c8979q) {
        c8979q.f25917B = true;
        return true;
    }

    /* renamed from: b */
    private void m29921b(final C8960b c8960b, int i2) {
        View findViewById;
        if (this.f25862z == null || (findViewById = this.f25862z.findViewById(C8922R.id.layout_playable_loading)) == null) {
            return;
        }
        findViewById.setVisibility(0);
        if (i2 <= 0) {
            i2 = 1;
        }
        Runnable runnable = this.f25922I;
        if (runnable == null) {
            runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.2

                /* renamed from: b */
                final /* synthetic */ int f25938b = 7;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C8979q.this.f25923J != null) {
                        c8960b.m29780a(C8979q.this.f25923J);
                    }
                    C8979q.this.m29935c(this.f25938b);
                }
            };
            this.f25922I = runnable;
        }
        C9060c.m30440a(2, runnable, i2 * 1000);
    }

    /* renamed from: b */
    static /* synthetic */ boolean m29923b(C8979q c8979q, C8960b c8960b) {
        return c8979q.m29918a(7, c8960b);
    }

    /* renamed from: c */
    static /* synthetic */ int m29924c(C8979q c8979q) {
        c8979q.f25924K = 8;
        return 8;
    }

    /* renamed from: e */
    private void m29927e(boolean z) {
        InterfaceC9000j interfaceC9000j;
        String str;
        if (this.f25862z == null) {
            return;
        }
        View findViewById = this.f25862z.findViewById(C8922R.id.inter_end_page);
        if (findViewById == null) {
            C9116a.m30692a(this.f25862z.getContext(), m29912Q(), this.f25862z, this.f25862z != null);
        }
        View findViewById2 = this.f25862z.findViewById(C8922R.id.layout_playable_loading);
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        View findViewById3 = this.f25862z.findViewById(C8922R.id.layout_end_page);
        if (findViewById3 != null) {
            findViewById3.setVisibility(0);
        }
        if (findViewById == null) {
            View findViewById4 = this.f25862z.findViewById(C8922R.id.inter_end_page);
            View findViewById5 = this.f25862z.findViewById(C8922R.id.end_page_image);
            if (findViewById4 != null && findViewById3 != null) {
                m29883J().m29904a(this.f25862z, findViewById3, mo29589I(), this.f25452f ? 9 : 4, this.f25451e == null ? 0 : this.f25451e.mo30028a("endpage.click_type"), findViewById3);
                View view = findViewById5 == null ? findViewById4 : findViewById5;
                View view2 = findViewById5 == null ? findViewById3 : findViewById4;
                view.setTag(5);
                view2.setTag(9);
                m29914a(view, view2);
                TextView textView = (TextView) findViewById4.findViewById(C8922R.id.inter_advertiser);
                TextView textView2 = (TextView) findViewById4.findViewById(C8922R.id.inter_ad_label);
                if (TextUtils.isEmpty(this.f25459m)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(this.f25459m);
                    textView2.setText(C8922R.string.f25152ad);
                }
                C8964b.m29796d(findViewById4);
                View findViewById6 = findViewById4.findViewById(C8922R.id.inter_btn_cta);
                if ((!this.f25452f || this.f25451e.mo30030c("endpage.is_cta_show_animation")) && findViewById6 != null) {
                    if (this.f25452f) {
                        findViewById6.setBackgroundColor(this.f25461o);
                    }
                    C8964b.m29797e(findViewById6);
                }
                if (this.f25452f) {
                    interfaceC9000j = this.f25451e;
                    str = "endpage.close_click_seconds";
                } else {
                    interfaceC9000j = this.f25450d;
                    str = "interstitial_video_style.endpage.impression_close_seconds";
                }
                m29719a(interfaceC9000j.mo30028a(str) * 1000);
                this.f25581x.m29704c();
            }
        }
        if (!z || findViewById3 == null || this.f25451e == null) {
            return;
        }
        m29721a(findViewById3, this.f25452f ? this.f25451e.mo30028a("endpage.below_area_dp") : 0, this.f25452f && this.f25451e.mo30028a("endpage.below_area_clickable") == 1, this.f25452f ? this.f25451e.mo30028a("endpage.up_area_dp") : 0, this.f25452f && this.f25451e.mo30028a("endpage.up_area_clickable") == 1, 9, this.f25451e.mo30028a("video_play_page.click_type"));
    }

    /* renamed from: f */
    private int m29928f(int i2) {
        C8956a c8956a;
        C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "try to show end page view.");
        if ((!this.f25452f || (this.f25451e != null && this.f25451e.mo30028a("endpage.ad_component_layout") == 5 && this.f25579v != 0)) && (c8956a = ((C8975m) this.f25579v).f25865q) != null) {
            if (c8956a.f25489a && c8956a.mo29755b()) {
                C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "[VastCompanion] companion resource is available and ready.");
                View mo29752a = c8956a.mo29752a();
                if (mo29752a != null) {
                    if ((mo29752a instanceof ViewGroup) && !this.f25450d.mo30030c("interstitial_video_style.endpage.is_global_click")) {
                        mo29752a.setOnClickListener(null);
                    }
                    C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "[VastCompanion] show companion end page view.");
                    m29915a(c8956a, mo29752a);
                    return 7;
                }
            }
            if (!c8956a.mo29755b()) {
                c8956a.mo29757d();
            }
        }
        C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "show video end page view.");
        if (((C8975m) this.f25579v).m29896u()) {
            m29931g(i2);
            return 1;
        }
        this.f25921H = false;
        m29927e(true);
        return 1;
    }

    /* renamed from: g */
    private void m29931g(int i2) {
        InterfaceC9000j interfaceC9000j;
        String str;
        if (((C8975m) this.f25579v).mo29513o() instanceof InterfaceC9018n) {
            InterfaceC9018n interfaceC9018n = (InterfaceC9018n) ((C8975m) this.f25579v).mo29513o();
            if (interfaceC9018n.mo30187aM() == null || this.f25862z == null) {
                C8960b c8960b = ((C8975m) this.f25579v).f25864p;
                if (c8960b == null || !c8960b.mo29755b()) {
                    this.f25921H = true;
                    m29927e(true);
                    return;
                } else {
                    C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "video is not ready, endpage show HTML for backup.");
                    interfaceC9018n.mo30225i(3);
                    m29918a(i2, c8960b);
                    return;
                }
            }
            ImageView imageView = new ImageView(this.f25862z.getContext());
            imageView.setImageBitmap((Bitmap) interfaceC9018n.mo30187aM().first);
            interfaceC9018n.mo30225i(((Integer) interfaceC9018n.mo30187aM().second).intValue());
            this.f25862z.addView(imageView, new FrameLayout.LayoutParams(-1, -1, 17));
            imageView.setTag(15);
            this.f25862z.setTag(20);
            m29914a(imageView, this.f25862z);
            if (this.f25452f) {
                interfaceC9000j = this.f25451e;
                str = "endpage.close_click_seconds";
            } else {
                interfaceC9000j = this.f25450d;
                str = "interstitial_video_style.endpage.impression_close_seconds";
            }
            m29719a(interfaceC9000j.mo30028a(str) * 1000);
            if (this.f25581x != null) {
                this.f25581x.m29704c();
            }
        }
    }

    /* renamed from: i */
    static /* synthetic */ boolean m29933i(C8979q c8979q) {
        c8979q.f25925L = false;
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: C */
    protected final int mo29801C() {
        switch (this.f25451e != null ? this.f25452f ? this.f25451e.mo30028a("video_play_page.ad_component_layout") : 1 : 0) {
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
            default:
                return C8922R.layout.bigo_ad_activity_interstitial_rich_video;
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: D */
    protected final boolean mo29802D() {
        return this.f25452f;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.p447ad.interstitial.AbstractC8967e.b
    /* renamed from: H */
    public final void mo29805H() {
        mo29733l();
        m29934b(4);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: a */
    protected C8977o mo29590a() {
        C8977o c8977o = new C8977o();
        if (this.f25451e == null) {
            this.f25452f = false;
            c8977o.f25898j = 1;
            c8977o.f25889a = this.f25450d.mo30030c("interstitial_video_style.video_play_page.is_global_click");
            c8977o.f25890b = this.f25450d.mo30028a("interstitial_video_style.video_play_page.impression_close_seconds");
            c8977o.f25891c = this.f25450d.mo30028a("interstitial_video_style.video_play_page.close_click_seconds");
            c8977o.f25892d = this.f25450d.mo30030c("interstitial_video_style.video_play_page.is_jump_layer");
            c8977o.f25893e = this.f25450d.mo30028a("interstitial_video_style.layer.impression_layer_close_seconds");
            return c8977o;
        }
        this.f25452f = true;
        c8977o.f25894f = this.f25451e.mo30030c("video_play_page.media_view_clickable_switch");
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
    protected void mo29591a(final AdCountDownButton adCountDownButton) {
        adCountDownButton.setShowCloseButtonInCountdown(true);
        adCountDownButton.setTakeoverTickEvent(true ^ this.f25463q);
        final VideoController K = m29884K();
        if (K == null) {
            return;
        }
        K.setProgressChangeListener(new VideoController.InterfaceC8989c() { // from class: sg.bigo.ads.ad.interstitial.q.8
            @Override // sg.bigo.ads.api.VideoController.InterfaceC8989c
            /* renamed from: a */
            public final void mo29936a(int i2, int i3) {
                adCountDownButton.m29702a(i3 - i2);
                if (!C8979q.this.f25920G && !C8979q.this.f25452f && C8979q.this.f25919F == 2 && i2 / i3 >= C8979q.this.f25450d.mo30029b("interstitial_video_style.video_play_page.cta_animation_show_wait_progress")) {
                    C8979q.this.m29910O();
                }
                if (C8979q.this.f25451e == null || C8979q.this.f25920G || !C8979q.this.f25452f || !C8979q.this.f25451e.mo30030c("video_play_page.is_cta_show_animation")) {
                    return;
                }
                C8979q.this.m29910O();
            }
        });
        adCountDownButton.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: sg.bigo.ads.ad.interstitial.q.9
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                if (!z) {
                    if (C8979q.this.f25465s != null) {
                        C8979q.this.f25465s.m30758d();
                    }
                    if (C8979q.this.f25467u != null) {
                        C8979q.this.f25467u.m30758d();
                    }
                    if (C8979q.this.f25466t != null) {
                        C8979q.this.f25466t.m30758d();
                    }
                    if (K.isPlaying()) {
                        K.pause();
                        return;
                    }
                    return;
                }
                if (!adCountDownButton.f25429c) {
                    adCountDownButton.m29703b();
                }
                if (K.isPaused()) {
                    K.play();
                }
                if (C8979q.this.f25465s != null && C8979q.this.f25465s.m30759e()) {
                    C8979q.this.f25465s.m30757c();
                }
                if (C8979q.this.f25467u != null && C8979q.this.f25467u.m30759e()) {
                    C8979q.this.f25467u.m30757c();
                }
                if (C8979q.this.f25466t == null || !C8979q.this.f25466t.m30759e()) {
                    return;
                }
                C8979q.this.f25466t.m30757c();
            }
        });
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ int mo29724b() {
        return super.mo29724b();
    }

    /* renamed from: b */
    public final void m29934b(int i2) {
        m29737p();
        m29730h();
        if (((C8975m) this.f25579v).mo29513o() instanceof InterfaceC9018n) {
            ((InterfaceC9018n) ((C8975m) this.f25579v).mo29513o()).mo30225i(0);
        }
        final C8960b c8960b = ((C8975m) this.f25579v).f25864p;
        if ((!this.f25452f || (this.f25451e != null && this.f25451e.mo30028a("endpage.ad_component_layout") == 5 && c8960b != null)) && c8960b != null && !c8960b.f25555b && c8960b.f25554a) {
            if (c8960b.mo29755b()) {
                m29918a(i2, c8960b);
                return;
            }
            if (C8960b.m29778e()) {
                Runnable runnable = this.f25923J;
                if (runnable == null) {
                    runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.12
                        @Override // java.lang.Runnable
                        public final void run() {
                            C9060c.m30441a(C8979q.this.f25922I);
                            c8960b.m29780a(this);
                            C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.12.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C8979q.m29923b(C8979q.this, c8960b);
                                }
                            });
                        }
                    };
                    this.f25923J = runnable;
                }
                c8960b.f25556c = runnable;
                if (m29919a(c8960b, C8960b.m29779f())) {
                    return;
                }
            } else if (m29918a(i2, c8960b)) {
                return;
            }
        }
        m29935c(i2);
    }

    /* renamed from: c */
    protected final void m29935c(int i2) {
        if (this.f25862z == null) {
            return;
        }
        if (((AbstractC8955a) this).f25447a != 0 && ((AbstractC8955a) this).f25447a != 10 && ((AbstractC8955a) this).f25447a != 4) {
            C9080a.m30532a(0, "RichInterstitialVideoActivityImpl", "end page can be shown but current page is not main or playable loading or mid page.");
            return;
        }
        this.f25927N.m29937a();
        m29913R();
        m29718a(m29928f(i2));
        C9252a.m31130a(((C8975m) this.f25579v).mo29513o(), ((AbstractC8955a) this).f25447a, i2);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: c */
    protected boolean mo29592c(boolean z) {
        InterfaceC9000j interfaceC9000j;
        String str;
        int i2 = ((AbstractC8955a) this).f25447a;
        if (i2 == 0 || i2 == 10) {
            if (i2 != 10 && this.f25464r != null && this.f25464r.f25741u.m29875a()) {
                return false;
            }
            m29934b(2);
            return false;
        }
        if (i2 == 5) {
            boolean t = m29741t();
            if (this.f25581x != null) {
                this.f25581x.m29704c();
                if (!t) {
                    if (this.f25452f) {
                        interfaceC9000j = this.f25451e;
                        str = "endpage.close_click_seconds";
                    } else {
                        interfaceC9000j = this.f25450d;
                        str = "interstitial_video_style.endpage.impression_close_seconds";
                    }
                    m29719a(interfaceC9000j.mo30028a(str) * 1000);
                }
            }
            if (t) {
                C9252a.m31130a(((C8975m) this.f25579v).mo29513o(), 9, this.f25924K);
                return false;
            }
        }
        if (i2 != 1 && i2 != 7) {
            return z;
        }
        boolean t2 = m29741t();
        if (t2) {
            C9252a.m31130a(((C8975m) this.f25579v).mo29513o(), 9, 10);
        }
        return z && !t2;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a, sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: d */
    public final void mo29727d() {
        super.mo29727d();
        if (((AbstractC8955a) this).f25447a != 10) {
            if (this.f25465s != null && this.f25465s.m30759e()) {
                this.f25465s.m30757c();
            }
            if (this.f25467u != null && this.f25467u.m30759e()) {
                this.f25467u.m30757c();
            }
        }
        C8960b c8960b = ((C8975m) this.f25579v).f25864p;
        if (c8960b != null) {
            C8958b c8958b = c8960b.f25559f;
            C9080a.m30531a(0, 3, "HtmlVastCompanion", CampaignEx.JSON_NATIVE_VIDEO_RESUME);
            if (c8958b.f25505l != null) {
                C9317e c9317e = c8958b.f25505l;
                c9317e.f27673m = false;
                c9317e.m31471j();
                if (c9317e.f27668h != null) {
                    c9317e.f27668h.onResume();
                }
                if (c9317e.f27669i != null) {
                    c9317e.f27669i.onResume();
                }
            }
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
        C8960b c8960b = ((C8975m) this.f25579v).f25864p;
        if (c8960b != null) {
            C8958b c8958b = c8960b.f25559f;
            C9080a.m30531a(0, 3, "HtmlVastCompanion", CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
            if (c8958b.f25505l != null) {
                c8958b.f25505l.m31458a(false);
            }
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a, sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: g */
    protected void mo29593g() {
        C8956a c8956a;
        int i2;
        InterfaceC9000j interfaceC9000j;
        String str;
        RoundedFrameLayout roundedFrameLayout;
        super.mo29593g();
        if (this.f25862z == null) {
            return;
        }
        m29883J().m29903a(this.f25862z);
        this.f25919F = this.f25450d.mo30028a("interstitial_video_style.video_play_page.cta_animation_show_way");
        final TextView textView = (TextView) this.f25862z.findViewById(C8922R.id.inter_advertiser);
        TextView textView2 = (TextView) this.f25862z.findViewById(C8922R.id.inter_ad_label);
        if (TextUtils.isEmpty(this.f25459m)) {
            textView.setVisibility(8);
        } else if (textView2 != null) {
            textView.setText(this.f25459m);
            textView.setPadding(C9120e.m30723a(this.f25862z.getContext(), 4), C9120e.m30723a(textView.getContext(), 1), C9120e.m30723a(textView.getContext(), 4), C9120e.m30723a(textView.getContext(), 1));
            textView2.setText(C8922R.string.f25152ad);
        }
        this.f25919F = this.f25450d.mo30028a("interstitial_video_style.video_play_page.cta_animation_show_way");
        final View findViewById = this.f25862z.findViewById(C8922R.id.inter_ad_info);
        if (findViewById != null) {
            if (this.f25451e != null) {
                i2 = this.f25452f ? this.f25451e.mo30028a("video_play_page.below_area_dp") : 0;
                m29721a(this.f25862z, i2, this.f25452f && this.f25451e.mo30028a("video_play_page.below_area_clickable") == 1, this.f25452f ? this.f25451e.mo30028a("video_play_page.up_area_dp") : 0, this.f25452f && this.f25451e.mo30028a("video_play_page.up_area_clickable") == 1, 8, this.f25451e.mo30028a("video_play_page.click_type"));
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                Context context = findViewById.getContext();
                ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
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
                this.f25917B = true;
                m29909N();
            } else {
                if (this.f25452f) {
                    interfaceC9000j = this.f25451e;
                    str = "video_play_page.ad_component_show_time";
                } else {
                    interfaceC9000j = this.f25450d;
                    str = "interstitial_video_style.video_play_page.impression_ad_seconds";
                }
                this.f25465s = new AbstractC9129n(interfaceC9000j.mo30028a(str) * 1000) { // from class: sg.bigo.ads.ad.interstitial.q.1
                    @Override // sg.bigo.ads.common.utils.AbstractC9129n
                    /* renamed from: a */
                    public final void mo29706a() {
                        C8979q.m29920a(C8979q.this);
                        findViewById.setVisibility(0);
                        C8964b.m29791a(findViewById, new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.q.1.1
                            @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                                if (C8979q.this.f25859A == null || findViewById.getTop() <= 0 || C8979q.this.f25859A.getBottom() <= findViewById.getTop()) {
                                    return;
                                }
                                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) C8979q.this.f25859A.getLayoutParams();
                                layoutParams2.addRule(8, 0);
                                layoutParams2.addRule(2, C8922R.id.inter_ad_info);
                                C8979q.this.f25859A.setLayoutParams(layoutParams2);
                            }
                        });
                        C8979q.this.m29722a(textView);
                        C8979q.this.m29909N();
                    }

                    @Override // sg.bigo.ads.common.utils.AbstractC9129n
                    /* renamed from: a */
                    public final void mo29707a(long j2) {
                    }
                };
                this.f25465s.m30757c();
            }
        }
        if ((!this.f25452f || (this.f25451e != null && this.f25451e.mo30028a("endpage.ad_component_layout") == 5)) && this.f25579v != 0) {
            m29916a(((C8975m) this.f25579v).f25864p);
            if (this.f25579v == 0 || (c8956a = ((C8975m) this.f25579v).f25865q) == null) {
                return;
            }
            a aVar = new a(15);
            if (c8956a.f25490b instanceof C8958b) {
                ((C8958b) c8956a.f25490b).f25504k = aVar;
            }
            InterfaceC8963c.a aVar2 = new InterfaceC8963c.a() { // from class: sg.bigo.ads.ad.interstitial.q.7
                @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8963c.a
                /* renamed from: a */
                public final void mo29785a(Point point, C9009e c9009e) {
                    ((C8975m) C8979q.this.f25579v).f25863o.m29552a(point, 15, 9, c9009e);
                }
            };
            if (c8956a.f25490b instanceof C8959c) {
                ((C8959c) c8956a.f25490b).f25525e = aVar2;
            }
            C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "begin to preload EndPageCompanion resource : ".concat(String.valueOf(c8956a)));
            c8956a.mo29754a(this.f26047C);
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: i */
    protected void mo29594i() {
        super.mo29594i();
        if (this.f25457k.f25898j == 3) {
            this.f25453g = true;
            C9080a.m30531a(0, 4, "Interstitial Video", "auto click when video is end");
            ((C8975m) this.f25579v).f25863o.m29517w();
        }
        if (this.f25464r == null || !this.f25464r.f25741u.m29876a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.11
            @Override // java.lang.Runnable
            public final void run() {
                C8979q.this.m29934b(1);
            }
        })) {
            m29934b(1);
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: j */
    protected final void mo29731j() {
        super.mo29731j();
        if (((AbstractC8955a) this).f25447a != 0 || this.f25925L) {
            return;
        }
        this.f25458l.postDelayed(this.f25926M, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        this.f25925L = true;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: k */
    protected final void mo29732k() {
        C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "midpage is shown when video ready, all timer paused");
        this.f25581x.m29705d();
        VideoController K = m29884K();
        if (this.f25465s != null) {
            this.f25465s.m30758d();
        }
        if (this.f25467u != null) {
            this.f25467u.m30758d();
        }
        if (this.f25466t != null) {
            this.f25466t.m30758d();
        }
        if (K == null || !K.isPlaying()) {
            return;
        }
        K.pause();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: l */
    protected final void mo29733l() {
        super.mo29733l();
        if (this.f25925L) {
            this.f25458l.removeCallbacks(this.f25926M);
            this.f25925L = false;
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: m */
    public final void mo29734m() {
        C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "begin to Load backup HTML events called");
        if (this.f25452f) {
            if (this.f25451e == null || this.f25451e.mo30028a("endpage.ad_component_layout") != 5) {
                C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C8979q.this.f25579v != 0) {
                            ((C8975m) C8979q.this.f25579v).f25863o.m29514t().mo30103b(3);
                            C8975m c8975m = (C8975m) C8979q.this.f25579v;
                            if (c8975m.f25863o instanceof C8937d) {
                                C8937d c8937d = (C8937d) c8975m.f25863o;
                                c8975m.f25864p = new C8960b(c8975m, c8975m.f25308b.f26071b, c8937d.m29514t().mo30201al(), c8975m.f25308b.f26070a, c8937d.f25292v, c8937d.f25293w);
                            }
                            C8979q.this.m29916a(c8975m.f25864p);
                        }
                    }
                });
            }
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: n */
    public final void mo29735n() {
        if (((C8975m) this.f25579v).m29896u() && this.f25464r != null && this.f25464r.f25741u.m29876a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.4
            @Override // java.lang.Runnable
            public final void run() {
                C8979q.this.m29934b(1);
            }
        })) {
            C9080a.m30531a(0, 3, "RichInterstitialVideoActivityImpl", "backup image show mid_page success");
        } else {
            m29934b(4);
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: o */
    protected final boolean mo29736o() {
        int mo30028a = this.f25451e != null ? this.f25452f ? this.f25451e.mo30028a("video_play_page.ad_component_layout") : 1 : 0;
        return mo30028a == 6 || mo30028a == 7 || mo30028a == 8;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a, sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.p447ad.interstitial.AbstractC8967e.b
    /* renamed from: w */
    public void mo29595w() {
        if (!this.f25452f && ((AbstractC8955a) this).f25447a == 0 && !this.f25453g) {
            m29934b(3);
            return;
        }
        if (this.f25453g) {
            this.f25453g = false;
        }
        super.mo29595w();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8955a, sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: x */
    public final void mo29744x() {
        if (this.f25579v != 0) {
            C8960b c8960b = ((C8975m) this.f25579v).f25864p;
            if (c8960b != null) {
                c8960b.f25559f.mo29756c();
            }
            C8956a c8956a = ((C8975m) this.f25579v).f25865q;
            if (c8956a != null) {
                c8956a.mo29756c();
            }
        }
        Runnable runnable = this.f25922I;
        if (runnable != null) {
            C9060c.m30441a(runnable);
        }
        super.mo29744x();
    }
}
