package sg.bigo.ads.p447ad.banner;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.api.core.C9008d;
import sg.bigo.ads.api.core.InterfaceC9013i;
import sg.bigo.ads.api.core.InterfaceC9016l;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.core.mraid.C9317e;
import sg.bigo.ads.core.mraid.EnumC9326n;
import sg.bigo.ads.core.p497c.C9250b;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p509h.C9303b;
import sg.bigo.ads.p447ad.AbstractC8940b;
import sg.bigo.ads.p447ad.banner.C8945b;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: sg.bigo.ads.ad.banner.c */
/* loaded from: classes4.dex */
public final class C8946c<T extends InterfaceC8983Ad> implements C8945b.b {

    /* renamed from: a */
    WebView f25342a;

    /* renamed from: c */
    a f25344c;

    /* renamed from: g */
    Runnable f25348g;

    /* renamed from: h */
    C9250b f25349h;

    /* renamed from: i */
    InterfaceC8949f f25350i;

    /* renamed from: j */
    final Context f25351j;

    /* renamed from: k */
    final T f25352k;

    /* renamed from: l */
    final InterfaceC9013i f25353l;

    /* renamed from: m */
    final boolean f25354m;

    /* renamed from: o */
    AdOptionsView f25356o;

    /* renamed from: p */
    View f25357p;

    /* renamed from: q */
    boolean f25358q;

    /* renamed from: r */
    private C9317e f25359r;

    /* renamed from: s */
    private View f25360s;

    /* renamed from: t */
    private final EnumC9326n f25361t;

    /* renamed from: b */
    public int f25343b = 1;

    /* renamed from: d */
    boolean f25345d = false;

    /* renamed from: e */
    boolean f25346e = false;

    /* renamed from: f */
    boolean f25347f = false;

    /* renamed from: u */
    private boolean f25362u = false;

    /* renamed from: v */
    private final View.OnAttachStateChangeListener f25363v = new View.OnAttachStateChangeListener() { // from class: sg.bigo.ads.ad.banner.c.1
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            C8945b.m29607e(C8946c.this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            C8945b.m29608f(C8946c.this);
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: n */
    final AtomicBoolean f25355n = new AtomicBoolean(false);

    /* renamed from: sg.bigo.ads.ad.banner.c$a */
    static class a implements AbstractC8940b.b {

        /* renamed from: c */
        private AbstractC8940b.b f25378c;

        /* renamed from: b */
        private boolean f25377b = false;

        /* renamed from: a */
        Handler f25376a = new Handler();

        a(AbstractC8940b.b bVar) {
            this.f25378c = bVar;
        }

        /* renamed from: c */
        private boolean m29636c() {
            if (this.f25377b) {
                return true;
            }
            this.f25376a.removeCallbacks(null);
            this.f25377b = true;
            return false;
        }

        @Override // sg.bigo.ads.p447ad.AbstractC8940b.b
        /* renamed from: a */
        public final void mo29574a() {
            AbstractC8940b.b bVar;
            if (m29636c() || (bVar = this.f25378c) == null) {
                return;
            }
            bVar.mo29574a();
        }

        @Override // sg.bigo.ads.p447ad.AbstractC8940b.b
        /* renamed from: a */
        public final void mo29575a(C9008d c9008d) {
            AbstractC8940b.b bVar;
            if (m29636c() || (bVar = this.f25378c) == null) {
                return;
            }
            bVar.mo29575a(c9008d);
        }

        /* renamed from: b */
        final void m29637b() {
            mo29575a(new C9008d(3001, IjkMediaPlayer.PROP_FLOAT_VIDEO_FORCE_FRAMERATE, "Adx media load error because of destroying before loaded"));
        }
    }

    public C8946c(Context context, T t, InterfaceC9013i interfaceC9013i, EnumC9326n enumC9326n, InterfaceC8949f interfaceC8949f, boolean z) {
        this.f25351j = context;
        this.f25352k = t;
        this.f25353l = interfaceC9013i;
        this.f25361t = enumC9326n;
        this.f25350i = interfaceC8949f;
        this.f25354m = z;
    }

    /* renamed from: a */
    static TextView m29613a(Context context, boolean z) {
        if (!z) {
            return null;
        }
        TextView textView = new TextView(context);
        textView.setText(C9116a.m30693a(context, C8922R.string.f25152ad, new Object[0]));
        textView.setBackgroundResource(C8922R.drawable.bigo_ad_bg_ad_tag_white_border);
        textView.setTextColor(C9132q.m30791b("#B2FFFFFF", -1));
        textView.setTextSize(9.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(C9120e.m30723a(context, 3), C9120e.m30723a(context, 1), C9120e.m30723a(context, 3), C9120e.m30723a(context, 1));
        return textView;
    }

    /* renamed from: a */
    static TextView m29614a(Context context, boolean z, String str) {
        if (!z || C9132q.m30789a((CharSequence) str)) {
            return null;
        }
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setBackgroundResource(C8922R.drawable.bigo_ad_advertiser_background);
        textView.setTextColor(-1);
        textView.setTextSize(9.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxWidth(C9120e.m30723a(context, PsExtractor.VIDEO_STREAM_MASK));
        textView.setBackgroundColor(C9132q.m30791b("#FFD6D9DB", -7829368));
        textView.setPadding(C9120e.m30723a(context, 4), C9120e.m30723a(context, 1), C9120e.m30723a(context, 4), C9120e.m30723a(context, 1));
        return textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0216  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m29615c(final sg.bigo.ads.p447ad.AbstractC8940b.b r13) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.banner.C8946c.m29615c(sg.bigo.ads.ad.b$b):boolean");
    }

    /* renamed from: a */
    public final void m29616a() {
        C8945b.m29610h(this);
        C9250b c9250b = this.f25349h;
        if (c9250b != null) {
            c9250b.m31103b();
        }
        a aVar = this.f25344c;
        if (aVar != null) {
            aVar.m29637b();
        }
        if (this.f25348g != null) {
            this.f25348g = null;
        }
        C9317e c9317e = this.f25359r;
        if (c9317e != null) {
            c9317e.m31465d();
            this.f25359r = null;
        }
        View view = this.f25360s;
        if (view != null) {
            view.removeOnAttachStateChangeListener(this.f25363v);
            this.f25360s = null;
        }
        WebView webView = this.f25342a;
        if (webView != null) {
            C9136u.m30809a(webView);
            this.f25342a = null;
        }
        T t = this.f25352k;
        if (t instanceof InterfaceC9016l) {
            ((InterfaceC9016l) t).mo29566m();
        }
    }

    /* renamed from: a */
    public final void m29617a(final AbstractC8940b.b bVar) {
        C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.2
            @Override // java.lang.Runnable
            public final void run() {
                if (C8946c.this.f25343b != 0) {
                    if (C8946c.this.m29619b(bVar)) {
                        return;
                    }
                    bVar.mo29575a(new C9008d(3001, IjkMediaPlayer.PROP_FLOAT_VIDEO_FORCE_FRAMERATE, "Adx media load error when preload"));
                    return;
                }
                if (C8946c.this.f25344c != null) {
                    C8946c.this.f25344c.m29637b();
                }
                C8946c.this.f25344c = new a(bVar);
                final a aVar = C8946c.this.f25344c;
                aVar.f25376a.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.banner.c.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.mo29574a();
                    }
                }, MBInterstitialActivity.WEB_LOAD_TIME);
                C8946c c8946c = C8946c.this;
                if (c8946c.m29619b(c8946c.f25344c)) {
                    return;
                }
                C8946c.this.f25344c.mo29575a(new C9008d(3001, IjkMediaPlayer.PROP_FLOAT_VIDEO_FORCE_FRAMERATE, "Adx media load error when preload"));
            }
        });
    }

    /* renamed from: b */
    public final View m29618b() {
        if (this.f25360s == null) {
            C9080a.m30532a(2, "BannerAd", "The banner ad is not ready, an empty view will be retrieved.");
            this.f25360s = new FrameLayout(this.f25351j);
        }
        C8945b.m29606d(this);
        this.f25360s.addOnAttachStateChangeListener(this.f25363v);
        return this.f25360s;
    }

    /* renamed from: b */
    public final boolean m29619b(AbstractC8940b.b bVar) {
        if (this.f25358q) {
            return true;
        }
        boolean m29615c = m29615c(bVar);
        this.f25358q = m29615c;
        return m29615c;
    }

    /* renamed from: c */
    public final String m29620c() {
        InterfaceC9013i interfaceC9013i = this.f25353l;
        return interfaceC9013i != null ? interfaceC9013i.mo30125w() : "";
    }

    /* renamed from: d */
    public final void m29621d() {
        C9080a.m30531a(0, 3, "BannerAd", "performImpression");
        C8945b.m29609g(this);
        T t = this.f25352k;
        if (t instanceof C8947d) {
            ((C8947d) t).m29669a(C8945b.m29611i(this));
        }
        if (this.f25345d) {
            return;
        }
        this.f25345d = true;
        if (this.f25346e) {
            m29623f();
            m29622e();
            C9250b c9250b = this.f25349h;
            if (c9250b != null) {
                c9250b.m31099a();
            }
        }
    }

    /* renamed from: e */
    final void m29622e() {
        if (this.f25342a != null) {
            C9080a.m30531a(0, 3, "BannerAd", "javascript:onViewImpression()");
            this.f25342a.loadUrl("javascript:onViewImpression()");
        }
    }

    /* renamed from: f */
    final void m29623f() {
        final WebView webView = this.f25342a;
        if (this.f25362u || !(webView instanceof C9303b)) {
            return;
        }
        this.f25362u = true;
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.7
            @Override // java.lang.Runnable
            public final void run() {
                C9303b.b bVar;
                long j2;
                long j3;
                long j4;
                long j5;
                long j6;
                byte b2 = 0;
                C9080a.m30531a(0, 3, "BannerAd", "Notify webView performance stat.");
                C9303b c9303b = (C9303b) webView;
                if (C8996f.f26026a.mo29995i().mo30001a(0) || C8996f.f26026a.mo29995i().mo30001a(1)) {
                    C9303b.b bVar2 = c9303b.f27575c;
                    C9303b.m31346a(bVar2);
                    if (C8996f.f26026a.mo29995i().mo30001a(1)) {
                        if (c9303b.f27576d == null) {
                            c9303b.f27576d = new C9303b.c(c9303b, b2);
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        bVar2.f27583d = c9303b.f27576d.m31350a();
                        bVar2.f27586g = SystemClock.elapsedRealtime() - elapsedRealtime;
                        bVar2.f27585f = SystemClock.elapsedRealtime();
                    }
                    bVar = bVar2;
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    if (bVar.f27582c == null && bVar.f27583d == null) {
                        return;
                    }
                    Boolean bool = bVar.f27582c;
                    Boolean bool2 = bVar.f27583d;
                    if (bool != null) {
                        long j7 = bool.booleanValue() ? 1L : 0L;
                        j3 = C8945b.m29601a(C8946c.this, bVar.f27584e);
                        j2 = j7;
                    } else {
                        j2 = -1;
                        j3 = -1;
                    }
                    if (bool2 != null) {
                        long j8 = bool2.booleanValue() ? 1L : 0L;
                        long j9 = bVar.f27586g;
                        j5 = C8945b.m29601a(C8946c.this, bVar.f27585f);
                        j4 = j8;
                        j6 = j9;
                    } else {
                        j4 = -1;
                        j5 = -1;
                        j6 = -1;
                    }
                    C9080a.m30531a(0, 3, "BannerAd", "Stat check blank resutl.");
                    C9252a.m31159a(C8946c.this.f25353l, j2, j3, j4, j5, j6);
                }
            }
        });
    }
}
