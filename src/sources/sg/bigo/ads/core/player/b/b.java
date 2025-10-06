package sg.bigo.ads.core.player.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import sg.bigo.ads.R;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.common.h.e;
import sg.bigo.ads.common.j;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.s;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.player.b.a;
import sg.bigo.ads.core.player.d;

/* loaded from: classes4.dex */
public final class b extends c implements a.InterfaceC0375a {
    private boolean A;
    private int B;
    private boolean C;
    private int D;
    private boolean E;
    private long F;
    private final sg.bigo.ads.core.player.b G;
    private String H;
    private String I;
    private boolean J;
    private View K;
    private final TextureView.SurfaceTextureListener L;
    private final View.OnClickListener M;

    /* renamed from: a, reason: collision with root package name */
    public d f19980a;

    /* renamed from: b, reason: collision with root package name */
    ImageView f19981b;

    /* renamed from: c, reason: collision with root package name */
    Context f19982c;

    /* renamed from: d, reason: collision with root package name */
    public ProgressBar f19983d;

    /* renamed from: e, reason: collision with root package name */
    public a f19984e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f19985f;

    /* renamed from: g, reason: collision with root package name */
    public Runnable f19986g;

    /* renamed from: h, reason: collision with root package name */
    public final n f19987h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f19988i;

    /* renamed from: j, reason: collision with root package name */
    int f19989j;

    /* renamed from: k, reason: collision with root package name */
    Runnable f19990k;

    /* renamed from: l, reason: collision with root package name */
    private int f19991l;

    /* renamed from: m, reason: collision with root package name */
    private int f19992m;

    /* renamed from: n, reason: collision with root package name */
    private ImageView f19993n;

    /* renamed from: o, reason: collision with root package name */
    private AdImageView f19994o;

    /* renamed from: p, reason: collision with root package name */
    private String f19995p;

    /* renamed from: q, reason: collision with root package name */
    private int f19996q;

    /* renamed from: r, reason: collision with root package name */
    private int f19997r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f19998s;
    private boolean t;
    private long u;
    private Runnable v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    public b(Context context, int i2, int i3, sg.bigo.ads.core.player.b bVar, n nVar) {
        super(context);
        this.f19984e = new a();
        this.f19996q = 0;
        this.f19997r = 0;
        this.f19985f = true;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = false;
        this.A = false;
        this.C = false;
        this.F = 0L;
        this.H = "";
        this.I = "";
        this.J = true;
        this.f19988i = false;
        TextureView.SurfaceTextureListener surfaceTextureListener = new TextureView.SurfaceTextureListener() { // from class: sg.bigo.ads.core.player.b.b.1

            /* renamed from: b, reason: collision with root package name */
            private long f20000b = SystemClock.elapsedRealtime();

            /* JADX INFO: Access modifiers changed from: private */
            public void a(final List<String> list, final int i4) {
                while (true) {
                    boolean z = false;
                    if (list.isEmpty()) {
                        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "begin to preload HTML resource");
                        b.this.a("AdLoadHTMLforEndpage", (int[]) null);
                        return;
                    }
                    final String remove = list.remove(0);
                    if (URLUtil.isNetworkUrl(remove)) {
                        if (b.this.f19984e.f19971d) {
                            sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "real video is onPrepared, stop to preload image. url: ".concat(String.valueOf(remove)));
                            return;
                        }
                        if (b.this.f19987h != null && b.this.f19987h.aa()) {
                            z = true;
                        }
                        sg.bigo.ads.common.h.c.a(remove, z, new e() { // from class: sg.bigo.ads.core.player.b.b.1.1
                            @Override // sg.bigo.ads.common.h.e
                            public final void a(int i5, String str, String str2) {
                                sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "load back up image failed: " + str + ", error url: " + remove);
                                a(list, i4 + 1);
                            }

                            @Override // sg.bigo.ads.common.h.e
                            public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar) {
                                b.this.a((b) bitmap);
                                AnonymousClass1.a(AnonymousClass1.this, remove, bitmap);
                                sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "load back up image success. url: " + remove);
                            }
                        });
                        return;
                    }
                    sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "image url is invalid: " + remove + ", try to preload next image.");
                    i4++;
                }
            }

            static /* synthetic */ void a(AnonymousClass1 anonymousClass1, String str, Bitmap bitmap) {
                if (q.a((CharSequence) str) || b.this.f19987h == null) {
                    return;
                }
                if (Objects.equals(str, b.this.H)) {
                    b.this.f19987h.i(1);
                    b.this.f19987h.a(new Pair<>(bitmap, 1));
                } else if (Objects.equals(str, b.this.I)) {
                    b.this.f19987h.i(2);
                    b.this.f19987h.a(new Pair<>(bitmap, 2));
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i5) {
                sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onSurfaceTextureAvailable");
                b.this.a(13, SystemClock.elapsedRealtime() - this.f20000b);
                b.this.F = SystemClock.elapsedRealtime();
                Surface surface = new Surface(surfaceTexture);
                a aVar = b.this.f19984e;
                try {
                    aVar.f19968a.setSurface(surface);
                    aVar.f19972e = true;
                } catch (IllegalStateException e2) {
                    if (aVar.f19969b != null) {
                        aVar.f19969b.a(12, Log.getStackTraceString(e2));
                    }
                    sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "setSurface IllegalStateException");
                }
                if (b.this.f19987h != null && b.this.f19987h.aI()) {
                    b.this.f19984e.a(b.this.f19995p);
                    b.d(b.this);
                    return;
                }
                sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "real video is not ready, begin to load backup image");
                b.e(b.this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(b.this.H);
                arrayList.add(b.this.I);
                a(arrayList, 0);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                sg.bigo.ads.common.k.a.b("VideoPlayView", "onSurfaceTextureDestroyed");
                b.this.a(false);
                a aVar = b.this.f19984e;
                try {
                    if (!aVar.f19974g) {
                        aVar.f19968a.reset();
                    }
                    sg.bigo.ads.common.f.c.a(aVar.f19973f);
                } catch (IllegalStateException e2) {
                    if (aVar.f19969b != null) {
                        aVar.f19969b.a(11, Log.getStackTraceString(e2));
                    }
                    sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "reset IllegalStateException");
                }
                aVar.f19972e = false;
                aVar.f19971d = false;
                if (!b.this.f19998s) {
                    b.j(b.this);
                    if (b.this.f19996q > 0) {
                        b bVar2 = b.this;
                        bVar2.f19997r = bVar2.f19996q;
                    }
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i5) {
                sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onSurfaceTextureSizeChanged");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        };
        this.L = surfaceTextureListener;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: sg.bigo.ads.core.player.b.b.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (view.getId()) {
                    case 200011:
                        b.l(b.this);
                        break;
                    case 200012:
                        if (!b.this.E || !b.this.A) {
                            b bVar2 = b.this;
                            if (bVar2.f19984e.f19971d) {
                                if (!bVar2.k()) {
                                    bVar2.removeCallbacks(bVar2.f19990k);
                                    bVar2.b(false);
                                    bVar2.f19981b.setVisibility(0);
                                    bVar2.f19981b.setImageDrawable(sg.bigo.ads.common.utils.a.a(bVar2.f19982c, R.drawable.bigo_ad_ic_media_pause));
                                    bVar2.postDelayed(bVar2.f19990k, 1500L);
                                    break;
                                } else {
                                    bVar2.removeCallbacks(bVar2.f19990k);
                                    bVar2.j();
                                    bVar2.f19981b.setVisibility(0);
                                    bVar2.f19981b.setImageDrawable(sg.bigo.ads.common.utils.a.a(bVar2.f19982c, R.drawable.bigo_ad_ic_media_play));
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.M = onClickListener;
        this.f19989j = 0;
        this.f19990k = new Runnable() { // from class: sg.bigo.ads.core.player.b.b.6
            @Override // java.lang.Runnable
            public final void run() {
                if (b.this.f19981b != null) {
                    b.this.f19981b.setVisibility(8);
                }
            }
        };
        this.f19982c = context;
        this.f19987h = nVar;
        this.G = bVar;
        if (nVar != null) {
            if (nVar.ak() != null) {
                this.H = nVar.ak().f19605b;
                sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "backup vast.static url: " + this.H);
            }
            this.I = nVar.aB();
            sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "backup getAd.image url: " + this.I);
            if (nVar.aI()) {
                nVar.h(0);
            } else if (!q.a((CharSequence) this.H)) {
                nVar.h(1);
            } else if (!q.a((CharSequence) this.I)) {
                nVar.h(2);
            }
        }
        this.u = bVar.f19966g;
        this.f19998s = bVar.f19965f;
        this.f19991l = i2;
        this.f19992m = i3;
        int i4 = bVar.f19960a;
        this.t = bVar.f19961b;
        this.f19980a = new d(this.f19982c, i2, i3, i4);
        u.a(this.f19980a, this, null, -1);
        this.f19980a.setSurfaceTextureListener(surfaceTextureListener);
        if (!bVar.f19967h && nVar != null && !TextUtils.isEmpty(nVar.au())) {
            a((b) j.b(nVar.au()));
        }
        this.f19985f = this.f19984e.a(bVar.f19963d);
        if (!bVar.f19962c) {
            int b2 = sg.bigo.ads.common.utils.a.b(this.f19982c, R.dimen.bigo_ad_volume_padding);
            ImageView imageView = new ImageView(this.f19982c);
            this.f19993n = imageView;
            imageView.setId(200011);
            this.f19993n.setOnClickListener(onClickListener);
            this.f19993n.setPadding(b2, b2, b2, b2);
            this.f19993n.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.f19982c, this.f19985f ? R.drawable.bigo_ad_ic_media_mute : R.drawable.bigo_ad_ic_media_unmute));
            int b3 = sg.bigo.ads.common.utils.a.b(this.f19982c, R.dimen.bigo_ad_volume_size) + (b2 * 2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b3, b3, 85);
            layoutParams.rightMargin = b2;
            layoutParams.bottomMargin = b2;
            this.f19993n.setVisibility(0);
            addView(this.f19993n, layoutParams);
        }
        boolean z = nVar != null && nVar.av();
        this.E = z;
        if (z) {
            o();
        }
        int b4 = sg.bigo.ads.common.utils.a.b(this.f19982c, R.dimen.bigo_ad_replay_size);
        ImageView imageView2 = new ImageView(this.f19982c);
        this.f19981b = imageView2;
        imageView2.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.f19982c, R.drawable.bigo_ad_ic_media_play));
        this.f19981b.setVisibility(this.f19998s ? 0 : 8);
        addView(this.f19981b, new FrameLayout.LayoutParams(b4, b4, 17));
        this.f19984e.f19969b = this;
        setId(200012);
        setOnClickListener(onClickListener);
        b(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, long j2) {
        n nVar = this.f19987h;
        sg.bigo.ads.core.d.a.a(nVar, nVar != null ? nVar.ar() : "", i2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> void a(T t) {
        if (t == 0) {
            return;
        }
        if (this.f19994o == null) {
            AdImageView adImageView = new AdImageView(this.f19982c);
            this.f19994o = adImageView;
            adImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        u.a(this.f19994o, this, new FrameLayout.LayoutParams(-1, -1, 17), -1);
        boolean z = false;
        if (t instanceof String) {
            String str = (String) t;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f19994o.setVisibility(0);
            AdImageView adImageView2 = this.f19994o;
            n nVar = this.f19987h;
            if (nVar != null && nVar.aa()) {
                z = true;
            }
            adImageView2.a(str, z);
            return;
        }
        if (!(t instanceof Bitmap) || this.f19988i) {
            return;
        }
        Bitmap bitmap = (Bitmap) t;
        this.f19994o.setVisibility(0);
        this.f19994o.setImageBitmap(bitmap);
        ImageView imageView = this.f19993n;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        this.f19980a.f20012a = bitmap.getWidth();
        this.f19980a.f20013b = bitmap.getHeight();
        this.f19980a.requestLayout();
    }

    private void b(int i2) {
        n nVar = this.f19987h;
        if (nVar != null) {
            sg.bigo.ads.core.d.a.a(nVar, i2, nVar.ar(), this.f19987h.at());
        }
    }

    private void c(boolean z) {
        this.x = false;
        if (!this.f19984e.f19971d) {
            sg.bigo.ads.common.k.a.b("VideoPlayView", "incorrect status, the player is not prepared".concat(z ? " wating to play" : ", start ad failed"));
            this.w = z;
            int i2 = this.f19989j;
            if (i2 < 8) {
                int i3 = i2 + 1;
                this.f19989j = i3;
                if (i3 == 8) {
                    sg.bigo.ads.core.d.a.b(this.f19987h, 3003, 10107, "Not prepared, src path = " + this.f19995p);
                    return;
                }
                return;
            }
            return;
        }
        if (!sg.bigo.ads.common.q.b.a()) {
            sg.bigo.ads.common.k.a.b("VideoPlayView", "screen is off, start ad cancel");
            return;
        }
        if (this.f19984e.a()) {
            this.D = getAdDuration();
            n nVar = this.f19987h;
            if (nVar != null) {
                nVar.i(0);
            }
        }
        AdImageView adImageView = this.f19994o;
        if (adImageView != null) {
            adImageView.setVisibility(8);
        }
        this.f19981b.setVisibility(8);
        a(true);
    }

    static /* synthetic */ void d(b bVar) {
        if (bVar.n()) {
            sg.bigo.ads.common.f.c.a(bVar.v);
            if (bVar.v == null) {
                bVar.v = new Runnable() { // from class: sg.bigo.ads.core.player.b.b.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.l();
                        b.this.a("AdVideoTooLate", new int[]{10107});
                    }
                };
            }
            sg.bigo.ads.common.f.c.a(2, bVar.v, bVar.u);
        }
    }

    static /* synthetic */ void e(b bVar) {
        sg.bigo.ads.common.f.c.a(bVar.f19986g);
        if (bVar.f19986g == null) {
            bVar.f19986g = new Runnable() { // from class: sg.bigo.ads.core.player.b.b.5
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.l();
                    if (b.this.f19987h != null) {
                        b.this.f19987h.aL();
                    }
                    b.this.a("AdBackupImgTimeout", (int[]) null);
                }
            };
        }
        sg.bigo.ads.common.f.c.a(2, bVar.f19986g, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    static /* synthetic */ boolean j(b bVar) {
        bVar.x = false;
        return false;
    }

    static /* synthetic */ void l(b bVar) {
        bVar.setMute(!bVar.f19985f);
    }

    private void m() {
        if (this.f19984e.f19971d && this.f19984e.b()) {
            this.w = false;
            if (this.E) {
                p();
            }
            this.C = false;
            sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "pauseAd called");
        }
    }

    private boolean n() {
        return this.u > 0;
    }

    private void o() {
        Context context = sg.bigo.ads.common.b.a.f18332a;
        ProgressBar progressBar = new ProgressBar(context);
        this.f19983d = progressBar;
        progressBar.setBackgroundColor(sg.bigo.ads.common.utils.a.c(context, android.R.color.transparent));
        s.a(context, this.f19983d, R.drawable.bigo_ad_progressbar_white);
        this.f19983d.setVisibility(8);
        addView(this.f19983d, new FrameLayout.LayoutParams(-2, -2, 17));
    }

    private void p() {
        if (this.f19983d == null) {
            o();
        }
        this.f19983d.setVisibility(8);
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final void a() {
        a("AdVideoStart", (int[]) null);
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final void a(int i2, String str) {
        n nVar = this.f19987h;
        sg.bigo.ads.core.d.a.a(nVar, nVar != null ? nVar.ar() : "", i2, str);
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final void a(MediaPlayer mediaPlayer) {
        sg.bigo.ads.common.f.c.a(this.v);
        boolean z = this.f19991l == 0 && this.f19992m == 0;
        this.f19991l = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.f19992m = videoHeight;
        if (this.f19988i || (z && this.f19991l > 0 && videoHeight > 0)) {
            this.f19980a.f20012a = this.f19991l;
            this.f19980a.f20013b = this.f19992m;
            this.f19980a.requestLayout();
        }
        new HashMap();
        if (this.F > 0) {
            a(10, SystemClock.elapsedRealtime() - this.F);
            this.F = 0L;
        }
        if (this.J) {
            b(18);
        }
        if (this.w || n()) {
            this.w = false;
            h();
        } else {
            if (this.x || this.f19998s) {
                return;
            }
            a(true);
        }
    }

    public final void a(boolean z) {
        sg.bigo.ads.core.player.d dVar;
        sg.bigo.ads.core.player.d dVar2;
        if (z) {
            dVar2 = d.a.f20031a;
            dVar2.a(this);
        } else {
            dVar = d.a.f20031a;
            dVar.b(this);
        }
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final boolean a(int i2) {
        sg.bigo.ads.common.k.a.a("VideoPlayView", "onInfo called, whatInfo = ".concat(String.valueOf(i2)));
        if (i2 == 3) {
            sg.bigo.ads.common.k.a.a("VideoPlayView", "player pushed first video frame for rendering, video started");
            AdImageView adImageView = this.f19994o;
            if (adImageView != null) {
                adImageView.setVisibility(8);
            }
            ImageView imageView = this.f19993n;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
        return false;
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final boolean a(int i2, int i3) {
        if (i2 == 100) {
            this.f19984e.e();
            this.f19984e = new a();
        }
        sg.bigo.ads.common.k.a.a(2, "VideoPlayView", "An error occurred during the video playback: ".concat(String.valueOf(i2)));
        a("AdError", new int[]{i2, i3});
        if (i2 == -38) {
            sg.bigo.ads.common.k.a.a(0, "VideoPlayView", "onError code = -38, now reset status and init again.Range=" + this.f19996q);
            this.f19984e.a(this.f19995p);
        }
        return true;
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final void b() {
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onPlay");
        this.f19998s = false;
        int i2 = this.f19997r;
        if (i2 > 0) {
            this.f19984e.a(i2);
            this.f19997r = -1;
        }
        a("AdVideoPlaying", (int[]) null);
    }

    public final void b(boolean z) {
        if (this.x) {
            b(9);
        }
        c(z);
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final void c() {
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", a.h.t0);
        a("AdVideoPaused", (int[]) null);
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final void d() {
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onStop");
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final void e() {
        String str;
        int adRemainingTime = getAdRemainingTime();
        if (this.E && (str = this.f19995p) != null && !str.startsWith("file:")) {
            if (this.B == adRemainingTime) {
                if (!this.C) {
                    if (this.f19983d == null) {
                        o();
                    }
                    this.f19983d.setVisibility(0);
                    sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onBuffering");
                    this.A = true;
                    a("AdVideoBuffering", (int[]) null);
                }
                this.C = true;
            } else {
                if (this.C) {
                    p();
                    sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onBuffered");
                    this.A = false;
                    a("AdVideoBuffered", (int[]) null);
                }
                this.C = false;
            }
            this.B = adRemainingTime;
        }
        if (this.D <= 0) {
            int adDuration = getAdDuration();
            this.D = adDuration;
            if (adDuration <= 0) {
                return;
            }
        }
        int i2 = this.D;
        if (adRemainingTime > i2) {
            adRemainingTime = i2;
        }
        this.f19996q = adRemainingTime;
        a("AdRemainingTimeChange", new int[]{adRemainingTime, i2, (int) ((adRemainingTime * 100.0f) / i2)});
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final void f() {
        this.f19998s = true;
        AdImageView adImageView = this.f19994o;
        if (adImageView != null) {
            adImageView.setVisibility(0);
        }
        this.f19981b.setVisibility(this.t ? 8 : 0);
        this.f19981b.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.f19982c, R.drawable.bigo_ad_ic_media_play));
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onCompletion play");
        a(false);
        a("AdVideoComplete", (int[]) null);
    }

    @Override // sg.bigo.ads.core.player.b.a.InterfaceC0375a
    public final void g() {
        a("AdSizeChange", (int[]) null);
    }

    public final String getAdCompanions() {
        return "";
    }

    public final int getAdDuration() {
        return this.f19984e.f();
    }

    public final boolean getAdExpanded() {
        return false;
    }

    public final int getAdHeight() {
        return this.f19992m;
    }

    public final boolean getAdIcons() {
        return false;
    }

    public final boolean getAdLinear() {
        return false;
    }

    public final int getAdRemainingTime() {
        return this.f19984e.c();
    }

    public final boolean getAdSkippableState() {
        return false;
    }

    public final int getAdVolume() {
        return 0;
    }

    public final int getAdWidth() {
        return this.f19991l;
    }

    public final ImageView getCoverView() {
        return this.f19994o;
    }

    public final int getCurrentPos() {
        return this.f19996q;
    }

    public final int getPlayStatus() {
        return this.f19984e.f19970c;
    }

    public final void h() {
        if (this.x || this.f19998s) {
            sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "tryStartAd, video is completed play, unregister it from list");
            a(false);
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "try start play video ad");
            c(false);
        }
    }

    public final void i() {
        if (k()) {
            m();
        }
    }

    public final void j() {
        this.x = true;
        m();
        b(8);
    }

    public final boolean k() {
        return getPlayStatus() == 2;
    }

    public final void l() {
        this.f19984e.d();
        this.f19984e.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onDetachedFromWindow called");
        a(false);
        this.f19983d = null;
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 != 0) {
            sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onVisibilityChanged visibility != VISIBLE");
            a(false);
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onVisibilityChanged visibility == VISIBLE");
            a(true);
        }
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "onWindowVisibilityChanged: ".concat(String.valueOf(i2)));
        View view = this.K;
        if (view != null) {
            if (i2 == 0) {
                u.a(view);
                u.a(this.f19980a, this, null, 0);
            } else {
                u.a(this.f19980a);
                u.a(this.K, this, new FrameLayout.LayoutParams(this.f19991l, this.f19992m), 0);
            }
        }
    }

    public final void setMute(boolean z) {
        if (this.f19985f == z) {
            this.y = false;
            return;
        }
        boolean a2 = this.f19984e.a(z);
        this.f19985f = a2;
        ImageView imageView = this.f19993n;
        if (imageView != null) {
            imageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(this.f19982c, a2 ? R.drawable.bigo_ad_ic_media_mute : R.drawable.bigo_ad_ic_media_unmute));
        }
        if (this.y || this.z) {
            this.y = false;
            this.z = false;
        } else {
            int[] iArr = new int[1];
            iArr[0] = this.f19985f ? 0 : 100;
            a("AdVolumeChange", iArr);
        }
    }

    public final void setPlayInfo$505cff1c(String str) {
        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "setPlayInfo path=" + str + ",position=0");
        this.f19995p = str;
        this.f19996q = 0;
    }

    public final void setSeekPos(int i2) {
        this.f19997r = i2;
    }

    public final void setStatPrepareEventOnce(boolean z) {
        this.J = z;
    }
}
