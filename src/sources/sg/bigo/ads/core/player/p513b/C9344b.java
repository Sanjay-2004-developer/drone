package sg.bigo.ads.core.player.p513b;

import android.R;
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
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p467h.C9071c;
import sg.bigo.ads.common.p467h.C9072d;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p479q.C9113b;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9134s;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.player.C9342b;
import sg.bigo.ads.core.player.C9348d;
import sg.bigo.ads.core.player.p513b.C9343a;

/* renamed from: sg.bigo.ads.core.player.b.b */
/* loaded from: classes4.dex */
public final class C9344b extends AbstractC9345c implements C9343a.a {

    /* renamed from: A */
    private boolean f27866A;

    /* renamed from: B */
    private int f27867B;

    /* renamed from: C */
    private boolean f27868C;

    /* renamed from: D */
    private int f27869D;

    /* renamed from: E */
    private boolean f27870E;

    /* renamed from: F */
    private long f27871F;

    /* renamed from: G */
    private final C9342b f27872G;

    /* renamed from: H */
    private String f27873H;

    /* renamed from: I */
    private String f27874I;

    /* renamed from: J */
    private boolean f27875J;

    /* renamed from: K */
    private View f27876K;

    /* renamed from: L */
    private final TextureView.SurfaceTextureListener f27877L;

    /* renamed from: M */
    private final View.OnClickListener f27878M;

    /* renamed from: a */
    public C9346d f27879a;

    /* renamed from: b */
    ImageView f27880b;

    /* renamed from: c */
    Context f27881c;

    /* renamed from: d */
    public ProgressBar f27882d;

    /* renamed from: e */
    public C9343a f27883e;

    /* renamed from: f */
    public boolean f27884f;

    /* renamed from: g */
    public Runnable f27885g;

    /* renamed from: h */
    public final InterfaceC9018n f27886h;

    /* renamed from: i */
    public boolean f27887i;

    /* renamed from: j */
    int f27888j;

    /* renamed from: k */
    Runnable f27889k;

    /* renamed from: l */
    private int f27890l;

    /* renamed from: m */
    private int f27891m;

    /* renamed from: n */
    private ImageView f27892n;

    /* renamed from: o */
    private AdImageView f27893o;

    /* renamed from: p */
    private String f27894p;

    /* renamed from: q */
    private int f27895q;

    /* renamed from: r */
    private int f27896r;

    /* renamed from: s */
    private boolean f27897s;

    /* renamed from: t */
    private boolean f27898t;

    /* renamed from: u */
    private long f27899u;

    /* renamed from: v */
    private Runnable f27900v;

    /* renamed from: w */
    private boolean f27901w;

    /* renamed from: x */
    private boolean f27902x;

    /* renamed from: y */
    private boolean f27903y;

    /* renamed from: z */
    private boolean f27904z;

    public C9344b(Context context, int i2, int i3, C9342b c9342b, InterfaceC9018n interfaceC9018n) {
        super(context);
        this.f27883e = new C9343a();
        this.f27895q = 0;
        this.f27896r = 0;
        this.f27884f = true;
        this.f27901w = false;
        this.f27902x = false;
        this.f27903y = true;
        this.f27904z = false;
        this.f27866A = false;
        this.f27868C = false;
        this.f27871F = 0L;
        this.f27873H = "";
        this.f27874I = "";
        this.f27875J = true;
        this.f27887i = false;
        TextureView.SurfaceTextureListener surfaceTextureListener = new TextureView.SurfaceTextureListener() { // from class: sg.bigo.ads.core.player.b.b.1

            /* renamed from: b */
            private long f27906b = SystemClock.elapsedRealtime();

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m31608a(final List<String> list, final int i4) {
                while (true) {
                    boolean z = false;
                    if (list.isEmpty()) {
                        C9080a.m30531a(0, 3, "VideoPlayView", "begin to preload HTML resource");
                        C9344b.this.m31611a("AdLoadHTMLforEndpage", (int[]) null);
                        return;
                    }
                    final String remove = list.remove(0);
                    if (URLUtil.isNetworkUrl(remove)) {
                        if (C9344b.this.f27883e.f27857d) {
                            C9080a.m30531a(0, 3, "VideoPlayView", "real video is onPrepared, stop to preload image. url: ".concat(String.valueOf(remove)));
                            return;
                        }
                        if (C9344b.this.f27886h != null && C9344b.this.f27886h.mo30100aa()) {
                            z = true;
                        }
                        C9071c.m30485a(remove, z, new InterfaceC9073e() { // from class: sg.bigo.ads.core.player.b.b.1.1
                            @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                            /* renamed from: a */
                            public final void mo29500a(int i5, String str, String str2) {
                                C9080a.m30531a(0, 3, "VideoPlayView", "load back up image failed: " + str + ", error url: " + remove);
                                m31608a(list, i4 + 1);
                            }

                            @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                            /* renamed from: a */
                            public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                                C9344b.this.m31576a((C9344b) bitmap);
                                AnonymousClass1.m31609a(AnonymousClass1.this, remove, bitmap);
                                C9080a.m30531a(0, 3, "VideoPlayView", "load back up image success. url: " + remove);
                            }
                        });
                        return;
                    }
                    C9080a.m30531a(0, 3, "VideoPlayView", "image url is invalid: " + remove + ", try to preload next image.");
                    i4++;
                }
            }

            /* renamed from: a */
            static /* synthetic */ void m31609a(AnonymousClass1 anonymousClass1, String str, Bitmap bitmap) {
                if (C9132q.m30789a((CharSequence) str) || C9344b.this.f27886h == null) {
                    return;
                }
                if (Objects.equals(str, C9344b.this.f27873H)) {
                    C9344b.this.f27886h.mo30225i(1);
                    C9344b.this.f27886h.mo30170a(new Pair<>(bitmap, 1));
                } else if (Objects.equals(str, C9344b.this.f27874I)) {
                    C9344b.this.f27886h.mo30225i(2);
                    C9344b.this.f27886h.mo30170a(new Pair<>(bitmap, 2));
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i5) {
                C9080a.m30531a(0, 3, "VideoPlayView", "onSurfaceTextureAvailable");
                C9344b.this.m31575a(13, SystemClock.elapsedRealtime() - this.f27906b);
                C9344b.this.f27871F = SystemClock.elapsedRealtime();
                Surface surface = new Surface(surfaceTexture);
                C9343a c9343a = C9344b.this.f27883e;
                try {
                    c9343a.f27854a.setSurface(surface);
                    c9343a.f27858e = true;
                } catch (IllegalStateException e2) {
                    if (c9343a.f27855b != null) {
                        c9343a.f27855b.mo31563a(12, Log.getStackTraceString(e2));
                    }
                    C9080a.m30532a(0, "MediaPlayerWrapper", "setSurface IllegalStateException");
                }
                if (C9344b.this.f27886h != null && C9344b.this.f27886h.mo30183aI()) {
                    C9344b.this.f27883e.m31553a(C9344b.this.f27894p);
                    C9344b.m31584d(C9344b.this);
                    return;
                }
                C9080a.m30531a(0, 3, "VideoPlayView", "real video is not ready, begin to load backup image");
                C9344b.m31585e(C9344b.this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(C9344b.this.f27873H);
                arrayList.add(C9344b.this.f27874I);
                m31608a(arrayList, 0);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                C9080a.m30535b("VideoPlayView", "onSurfaceTextureDestroyed");
                C9344b.this.m31601a(false);
                C9343a c9343a = C9344b.this.f27883e;
                try {
                    if (!c9343a.f27860g) {
                        c9343a.f27854a.reset();
                    }
                    C9060c.m30441a(c9343a.f27859f);
                } catch (IllegalStateException e2) {
                    if (c9343a.f27855b != null) {
                        c9343a.f27855b.mo31563a(11, Log.getStackTraceString(e2));
                    }
                    C9080a.m30532a(0, "MediaPlayerWrapper", "reset IllegalStateException");
                }
                c9343a.f27858e = false;
                c9343a.f27857d = false;
                if (!C9344b.this.f27897s) {
                    C9344b.m31590j(C9344b.this);
                    if (C9344b.this.f27895q > 0) {
                        C9344b c9344b = C9344b.this;
                        c9344b.f27896r = c9344b.f27895q;
                    }
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i5) {
                C9080a.m30531a(0, 3, "VideoPlayView", "onSurfaceTextureSizeChanged");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        };
        this.f27877L = surfaceTextureListener;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: sg.bigo.ads.core.player.b.b.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (view.getId()) {
                    case 200011:
                        C9344b.m31592l(C9344b.this);
                        break;
                    case 200012:
                        if (!C9344b.this.f27870E || !C9344b.this.f27866A) {
                            C9344b c9344b = C9344b.this;
                            if (c9344b.f27883e.f27857d) {
                                if (!c9344b.m31606k()) {
                                    c9344b.removeCallbacks(c9344b.f27889k);
                                    c9344b.m31602b(false);
                                    c9344b.f27880b.setVisibility(0);
                                    c9344b.f27880b.setImageDrawable(C9116a.m30691a(c9344b.f27881c, C8922R.drawable.bigo_ad_ic_media_pause));
                                    c9344b.postDelayed(c9344b.f27889k, 1500L);
                                    break;
                                } else {
                                    c9344b.removeCallbacks(c9344b.f27889k);
                                    c9344b.m31605j();
                                    c9344b.f27880b.setVisibility(0);
                                    c9344b.f27880b.setImageDrawable(C9116a.m30691a(c9344b.f27881c, C8922R.drawable.bigo_ad_ic_media_play));
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.f27878M = onClickListener;
        this.f27888j = 0;
        this.f27889k = new Runnable() { // from class: sg.bigo.ads.core.player.b.b.6
            @Override // java.lang.Runnable
            public final void run() {
                if (C9344b.this.f27880b != null) {
                    C9344b.this.f27880b.setVisibility(8);
                }
            }
        };
        this.f27881c = context;
        this.f27886h = interfaceC9018n;
        this.f27872G = c9342b;
        if (interfaceC9018n != null) {
            if (interfaceC9018n.mo30200ak() != null) {
                this.f27873H = interfaceC9018n.mo30200ak().f27471b;
                C9080a.m30531a(0, 3, "VideoPlayView", "backup vast.static url: " + this.f27873H);
            }
            this.f27874I = interfaceC9018n.mo30176aB();
            C9080a.m30531a(0, 3, "VideoPlayView", "backup getAd.image url: " + this.f27874I);
            if (interfaceC9018n.mo30183aI()) {
                interfaceC9018n.mo30224h(0);
            } else if (!C9132q.m30789a((CharSequence) this.f27873H)) {
                interfaceC9018n.mo30224h(1);
            } else if (!C9132q.m30789a((CharSequence) this.f27874I)) {
                interfaceC9018n.mo30224h(2);
            }
        }
        this.f27899u = c9342b.f27852g;
        this.f27897s = c9342b.f27851f;
        this.f27890l = i2;
        this.f27891m = i3;
        int i4 = c9342b.f27846a;
        this.f27898t = c9342b.f27847b;
        this.f27879a = new C9346d(this.f27881c, i2, i3, i4);
        C9136u.m30810a(this.f27879a, this, null, -1);
        this.f27879a.setSurfaceTextureListener(surfaceTextureListener);
        if (!c9342b.f27853h && interfaceC9018n != null && !TextUtils.isEmpty(interfaceC9018n.mo30210au())) {
            m31576a((C9344b) C9077j.m30517b(interfaceC9018n.mo30210au()));
        }
        this.f27884f = this.f27883e.m31556a(c9342b.f27849d);
        if (!c9342b.f27848c) {
            int m30696b = C9116a.m30696b(this.f27881c, C8922R.dimen.bigo_ad_volume_padding);
            ImageView imageView = new ImageView(this.f27881c);
            this.f27892n = imageView;
            imageView.setId(200011);
            this.f27892n.setOnClickListener(onClickListener);
            this.f27892n.setPadding(m30696b, m30696b, m30696b, m30696b);
            this.f27892n.setImageDrawable(C9116a.m30691a(this.f27881c, this.f27884f ? C8922R.drawable.bigo_ad_ic_media_mute : C8922R.drawable.bigo_ad_ic_media_unmute));
            int m30696b2 = C9116a.m30696b(this.f27881c, C8922R.dimen.bigo_ad_volume_size) + (m30696b * 2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m30696b2, m30696b2, 85);
            layoutParams.rightMargin = m30696b;
            layoutParams.bottomMargin = m30696b;
            this.f27892n.setVisibility(0);
            addView(this.f27892n, layoutParams);
        }
        boolean z = interfaceC9018n != null && interfaceC9018n.mo30211av();
        this.f27870E = z;
        if (z) {
            m31597o();
        }
        int m30696b3 = C9116a.m30696b(this.f27881c, C8922R.dimen.bigo_ad_replay_size);
        ImageView imageView2 = new ImageView(this.f27881c);
        this.f27880b = imageView2;
        imageView2.setImageDrawable(C9116a.m30691a(this.f27881c, C8922R.drawable.bigo_ad_ic_media_play));
        this.f27880b.setVisibility(this.f27897s ? 0 : 8);
        addView(this.f27880b, new FrameLayout.LayoutParams(m30696b3, m30696b3, 17));
        this.f27883e.f27855b = this;
        setId(200012);
        setOnClickListener(onClickListener);
        m31581b(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m31575a(int i2, long j2) {
        InterfaceC9018n interfaceC9018n = this.f27886h;
        C9252a.m31147a(interfaceC9018n, interfaceC9018n != null ? interfaceC9018n.mo30207ar() : "", i2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> void m31576a(T t) {
        if (t == 0) {
            return;
        }
        if (this.f27893o == null) {
            AdImageView adImageView = new AdImageView(this.f27881c);
            this.f27893o = adImageView;
            adImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        C9136u.m30810a(this.f27893o, this, new FrameLayout.LayoutParams(-1, -1, 17), -1);
        boolean z = false;
        if (t instanceof String) {
            String str = (String) t;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f27893o.setVisibility(0);
            AdImageView adImageView2 = this.f27893o;
            InterfaceC9018n interfaceC9018n = this.f27886h;
            if (interfaceC9018n != null && interfaceC9018n.mo30100aa()) {
                z = true;
            }
            adImageView2.m30815a(str, z);
            return;
        }
        if (!(t instanceof Bitmap) || this.f27887i) {
            return;
        }
        Bitmap bitmap = (Bitmap) t;
        this.f27893o.setVisibility(0);
        this.f27893o.setImageBitmap(bitmap);
        ImageView imageView = this.f27892n;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        this.f27879a.f27918a = bitmap.getWidth();
        this.f27879a.f27919b = bitmap.getHeight();
        this.f27879a.requestLayout();
    }

    /* renamed from: b */
    private void m31581b(int i2) {
        InterfaceC9018n interfaceC9018n = this.f27886h;
        if (interfaceC9018n != null) {
            C9252a.m31142a(interfaceC9018n, i2, interfaceC9018n.mo30207ar(), this.f27886h.mo30209at());
        }
    }

    /* renamed from: c */
    private void m31583c(boolean z) {
        this.f27902x = false;
        if (!this.f27883e.f27857d) {
            C9080a.m30535b("VideoPlayView", "incorrect status, the player is not prepared".concat(z ? " wating to play" : ", start ad failed"));
            this.f27901w = z;
            int i2 = this.f27888j;
            if (i2 < 8) {
                int i3 = i2 + 1;
                this.f27888j = i3;
                if (i3 == 8) {
                    C9252a.m31164b(this.f27886h, 3003, 10107, "Not prepared, src path = " + this.f27894p);
                    return;
                }
                return;
            }
            return;
        }
        if (!C9113b.m30673a()) {
            C9080a.m30535b("VideoPlayView", "screen is off, start ad cancel");
            return;
        }
        if (this.f27883e.m31554a()) {
            this.f27869D = getAdDuration();
            InterfaceC9018n interfaceC9018n = this.f27886h;
            if (interfaceC9018n != null) {
                interfaceC9018n.mo30225i(0);
            }
        }
        AdImageView adImageView = this.f27893o;
        if (adImageView != null) {
            adImageView.setVisibility(8);
        }
        this.f27880b.setVisibility(8);
        m31601a(true);
    }

    /* renamed from: d */
    static /* synthetic */ void m31584d(C9344b c9344b) {
        if (c9344b.m31595n()) {
            C9060c.m30441a(c9344b.f27900v);
            if (c9344b.f27900v == null) {
                c9344b.f27900v = new Runnable() { // from class: sg.bigo.ads.core.player.b.b.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C9344b.this.m31607l();
                        C9344b.this.m31611a("AdVideoTooLate", new int[]{10107});
                    }
                };
            }
            C9060c.m30440a(2, c9344b.f27900v, c9344b.f27899u);
        }
    }

    /* renamed from: e */
    static /* synthetic */ void m31585e(C9344b c9344b) {
        C9060c.m30441a(c9344b.f27885g);
        if (c9344b.f27885g == null) {
            c9344b.f27885g = new Runnable() { // from class: sg.bigo.ads.core.player.b.b.5
                @Override // java.lang.Runnable
                public final void run() {
                    C9344b.this.m31607l();
                    if (C9344b.this.f27886h != null) {
                        C9344b.this.f27886h.mo30186aL();
                    }
                    C9344b.this.m31611a("AdBackupImgTimeout", (int[]) null);
                }
            };
        }
        C9060c.m30440a(2, c9344b.f27885g, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* renamed from: j */
    static /* synthetic */ boolean m31590j(C9344b c9344b) {
        c9344b.f27902x = false;
        return false;
    }

    /* renamed from: l */
    static /* synthetic */ void m31592l(C9344b c9344b) {
        c9344b.setMute(!c9344b.f27884f);
    }

    /* renamed from: m */
    private void m31593m() {
        if (this.f27883e.f27857d && this.f27883e.m31557b()) {
            this.f27901w = false;
            if (this.f27870E) {
                m31600p();
            }
            this.f27868C = false;
            C9080a.m30531a(0, 3, "VideoPlayView", "pauseAd called");
        }
    }

    /* renamed from: n */
    private boolean m31595n() {
        return this.f27899u > 0;
    }

    /* renamed from: o */
    private void m31597o() {
        Context context = C9025a.f26104a;
        ProgressBar progressBar = new ProgressBar(context);
        this.f27882d = progressBar;
        progressBar.setBackgroundColor(C9116a.m30700c(context, R.color.transparent));
        C9134s.m30802a(context, this.f27882d, C8922R.drawable.bigo_ad_progressbar_white);
        this.f27882d.setVisibility(8);
        addView(this.f27882d, new FrameLayout.LayoutParams(-2, -2, 17));
    }

    /* renamed from: p */
    private void m31600p() {
        if (this.f27882d == null) {
            m31597o();
        }
        this.f27882d.setVisibility(8);
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: a */
    public final void mo31562a() {
        m31611a("AdVideoStart", (int[]) null);
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: a */
    public final void mo31563a(int i2, String str) {
        InterfaceC9018n interfaceC9018n = this.f27886h;
        C9252a.m31149a(interfaceC9018n, interfaceC9018n != null ? interfaceC9018n.mo30207ar() : "", i2, str);
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: a */
    public final void mo31564a(MediaPlayer mediaPlayer) {
        C9060c.m30441a(this.f27900v);
        boolean z = this.f27890l == 0 && this.f27891m == 0;
        this.f27890l = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.f27891m = videoHeight;
        if (this.f27887i || (z && this.f27890l > 0 && videoHeight > 0)) {
            this.f27879a.f27918a = this.f27890l;
            this.f27879a.f27919b = this.f27891m;
            this.f27879a.requestLayout();
        }
        new HashMap();
        if (this.f27871F > 0) {
            m31575a(10, SystemClock.elapsedRealtime() - this.f27871F);
            this.f27871F = 0L;
        }
        if (this.f27875J) {
            m31581b(18);
        }
        if (this.f27901w || m31595n()) {
            this.f27901w = false;
            m31603h();
        } else {
            if (this.f27902x || this.f27897s) {
                return;
            }
            m31601a(true);
        }
    }

    /* renamed from: a */
    public final void m31601a(boolean z) {
        C9348d c9348d;
        C9348d c9348d2;
        if (z) {
            c9348d2 = C9348d.a.f27937a;
            c9348d2.m31623a(this);
        } else {
            c9348d = C9348d.a.f27937a;
            c9348d.m31624b(this);
        }
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: a */
    public final boolean mo31565a(int i2) {
        C9080a.m30533a("VideoPlayView", "onInfo called, whatInfo = ".concat(String.valueOf(i2)));
        if (i2 == 3) {
            C9080a.m30533a("VideoPlayView", "player pushed first video frame for rendering, video started");
            AdImageView adImageView = this.f27893o;
            if (adImageView != null) {
                adImageView.setVisibility(8);
            }
            ImageView imageView = this.f27892n;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
        return false;
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: a */
    public final boolean mo31566a(int i2, int i3) {
        if (i2 == 100) {
            this.f27883e.m31560e();
            this.f27883e = new C9343a();
        }
        C9080a.m30532a(2, "VideoPlayView", "An error occurred during the video playback: ".concat(String.valueOf(i2)));
        m31611a("AdError", new int[]{i2, i3});
        if (i2 == -38) {
            C9080a.m30532a(0, "VideoPlayView", "onError code = -38, now reset status and init again.Range=" + this.f27895q);
            this.f27883e.m31553a(this.f27894p);
        }
        return true;
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: b */
    public final void mo31567b() {
        C9080a.m30531a(0, 3, "VideoPlayView", "onPlay");
        this.f27897s = false;
        int i2 = this.f27896r;
        if (i2 > 0) {
            this.f27883e.m31555a(i2);
            this.f27896r = -1;
        }
        m31611a("AdVideoPlaying", (int[]) null);
    }

    /* renamed from: b */
    public final void m31602b(boolean z) {
        if (this.f27902x) {
            m31581b(9);
        }
        m31583c(z);
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: c */
    public final void mo31568c() {
        C9080a.m30531a(0, 3, "VideoPlayView", C7198a.h.f17622t0);
        m31611a("AdVideoPaused", (int[]) null);
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: d */
    public final void mo31569d() {
        C9080a.m30531a(0, 3, "VideoPlayView", "onStop");
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: e */
    public final void mo31570e() {
        String str;
        int adRemainingTime = getAdRemainingTime();
        if (this.f27870E && (str = this.f27894p) != null && !str.startsWith("file:")) {
            if (this.f27867B == adRemainingTime) {
                if (!this.f27868C) {
                    if (this.f27882d == null) {
                        m31597o();
                    }
                    this.f27882d.setVisibility(0);
                    C9080a.m30531a(0, 3, "VideoPlayView", "onBuffering");
                    this.f27866A = true;
                    m31611a("AdVideoBuffering", (int[]) null);
                }
                this.f27868C = true;
            } else {
                if (this.f27868C) {
                    m31600p();
                    C9080a.m30531a(0, 3, "VideoPlayView", "onBuffered");
                    this.f27866A = false;
                    m31611a("AdVideoBuffered", (int[]) null);
                }
                this.f27868C = false;
            }
            this.f27867B = adRemainingTime;
        }
        if (this.f27869D <= 0) {
            int adDuration = getAdDuration();
            this.f27869D = adDuration;
            if (adDuration <= 0) {
                return;
            }
        }
        int i2 = this.f27869D;
        if (adRemainingTime > i2) {
            adRemainingTime = i2;
        }
        this.f27895q = adRemainingTime;
        m31611a("AdRemainingTimeChange", new int[]{adRemainingTime, i2, (int) ((adRemainingTime * 100.0f) / i2)});
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: f */
    public final void mo31571f() {
        this.f27897s = true;
        AdImageView adImageView = this.f27893o;
        if (adImageView != null) {
            adImageView.setVisibility(0);
        }
        this.f27880b.setVisibility(this.f27898t ? 8 : 0);
        this.f27880b.setImageDrawable(C9116a.m30691a(this.f27881c, C8922R.drawable.bigo_ad_ic_media_play));
        C9080a.m30531a(0, 3, "VideoPlayView", "onCompletion play");
        m31601a(false);
        m31611a("AdVideoComplete", (int[]) null);
    }

    @Override // sg.bigo.ads.core.player.p513b.C9343a.a
    /* renamed from: g */
    public final void mo31572g() {
        m31611a("AdSizeChange", (int[]) null);
    }

    public final String getAdCompanions() {
        return "";
    }

    public final int getAdDuration() {
        return this.f27883e.m31561f();
    }

    public final boolean getAdExpanded() {
        return false;
    }

    public final int getAdHeight() {
        return this.f27891m;
    }

    public final boolean getAdIcons() {
        return false;
    }

    public final boolean getAdLinear() {
        return false;
    }

    public final int getAdRemainingTime() {
        return this.f27883e.m31558c();
    }

    public final boolean getAdSkippableState() {
        return false;
    }

    public final int getAdVolume() {
        return 0;
    }

    public final int getAdWidth() {
        return this.f27890l;
    }

    public final ImageView getCoverView() {
        return this.f27893o;
    }

    public final int getCurrentPos() {
        return this.f27895q;
    }

    public final int getPlayStatus() {
        return this.f27883e.f27856c;
    }

    /* renamed from: h */
    public final void m31603h() {
        if (this.f27902x || this.f27897s) {
            C9080a.m30531a(0, 3, "VideoPlayView", "tryStartAd, video is completed play, unregister it from list");
            m31601a(false);
        } else {
            C9080a.m30531a(0, 3, "VideoPlayView", "try start play video ad");
            m31583c(false);
        }
    }

    /* renamed from: i */
    public final void m31604i() {
        if (m31606k()) {
            m31593m();
        }
    }

    /* renamed from: j */
    public final void m31605j() {
        this.f27902x = true;
        m31593m();
        m31581b(8);
    }

    /* renamed from: k */
    public final boolean m31606k() {
        return getPlayStatus() == 2;
    }

    /* renamed from: l */
    public final void m31607l() {
        this.f27883e.m31559d();
        this.f27883e.m31560e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C9080a.m30531a(0, 3, "VideoPlayView", "onDetachedFromWindow called");
        m31601a(false);
        this.f27882d = null;
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 != 0) {
            C9080a.m30531a(0, 3, "VideoPlayView", "onVisibilityChanged visibility != VISIBLE");
            m31601a(false);
        } else {
            C9080a.m30531a(0, 3, "VideoPlayView", "onVisibilityChanged visibility == VISIBLE");
            m31601a(true);
        }
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        C9080a.m30531a(0, 3, "VideoPlayView", "onWindowVisibilityChanged: ".concat(String.valueOf(i2)));
        View view = this.f27876K;
        if (view != null) {
            if (i2 == 0) {
                C9136u.m30809a(view);
                C9136u.m30810a(this.f27879a, this, null, 0);
            } else {
                C9136u.m30809a(this.f27879a);
                C9136u.m30810a(this.f27876K, this, new FrameLayout.LayoutParams(this.f27890l, this.f27891m), 0);
            }
        }
    }

    public final void setMute(boolean z) {
        if (this.f27884f == z) {
            this.f27903y = false;
            return;
        }
        boolean m31556a = this.f27883e.m31556a(z);
        this.f27884f = m31556a;
        ImageView imageView = this.f27892n;
        if (imageView != null) {
            imageView.setImageDrawable(C9116a.m30691a(this.f27881c, m31556a ? C8922R.drawable.bigo_ad_ic_media_mute : C8922R.drawable.bigo_ad_ic_media_unmute));
        }
        if (this.f27903y || this.f27904z) {
            this.f27903y = false;
            this.f27904z = false;
        } else {
            int[] iArr = new int[1];
            iArr[0] = this.f27884f ? 0 : 100;
            m31611a("AdVolumeChange", iArr);
        }
    }

    public final void setPlayInfo$505cff1c(String str) {
        C9080a.m30531a(0, 3, "VideoPlayView", "setPlayInfo path=" + str + ",position=0");
        this.f27894p = str;
        this.f27895q = 0;
    }

    public final void setSeekPos(int i2) {
        this.f27896r = i2;
    }

    public final void setStatPrepareEventOnce(boolean z) {
        this.f27875J = z;
    }
}
