package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderSurfaceView;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.core.widget.d;
import com.bytedance.sdk.openadsdk.core.widget.e;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: NativeVideoLayout.java */
/* loaded from: classes2.dex */
public class e implements com.bykv.vk.openvk.component.video.api.d.b<q>, com.bykv.vk.openvk.component.video.api.renderview.a, x.a, a.InterfaceC0137a, d.a, e.b {
    boolean A;
    com.com.bytedance.overseas.sdk.a.c B;
    com.bykv.vk.openvk.component.video.api.d.c C;
    com.bytedance.sdk.openadsdk.core.b.a D;
    com.bytedance.sdk.openadsdk.core.b.a E;
    boolean F;
    private NativeVideoTsView.a G;
    private long H;
    private final String I;

    /* renamed from: a, reason: collision with root package name */
    ViewGroup f6963a;

    /* renamed from: b, reason: collision with root package name */
    com.bykv.vk.openvk.component.video.api.renderview.b f6964b;

    /* renamed from: c, reason: collision with root package name */
    ImageView f6965c;

    /* renamed from: d, reason: collision with root package name */
    View f6966d;

    /* renamed from: e, reason: collision with root package name */
    View f6967e;

    /* renamed from: f, reason: collision with root package name */
    ImageView f6968f;

    /* renamed from: g, reason: collision with root package name */
    View f6969g;

    /* renamed from: h, reason: collision with root package name */
    View f6970h;

    /* renamed from: i, reason: collision with root package name */
    ImageView f6971i;

    /* renamed from: j, reason: collision with root package name */
    View f6972j;

    /* renamed from: k, reason: collision with root package name */
    CornerIV f6973k;

    /* renamed from: l, reason: collision with root package name */
    TextView f6974l;

    /* renamed from: m, reason: collision with root package name */
    TextView f6975m;

    /* renamed from: n, reason: collision with root package name */
    TextView f6976n;

    /* renamed from: o, reason: collision with root package name */
    int f6977o;

    /* renamed from: p, reason: collision with root package name */
    int f6978p;

    /* renamed from: q, reason: collision with root package name */
    int f6979q;

    /* renamed from: r, reason: collision with root package name */
    int f6980r;

    /* renamed from: s, reason: collision with root package name */
    boolean f6981s;
    boolean t;
    int u;
    int v;
    q w;
    Context x;
    com.bytedance.sdk.openadsdk.core.widget.e y;
    a z;

    public void a(long j2) {
    }

    public void a(long j2, long j3) {
    }

    public void a(Message message) {
    }

    public void a(View view, boolean z) {
    }

    public void a(ViewGroup viewGroup) {
    }

    public void a(String str) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.a
    public void b(SurfaceTexture surfaceTexture) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.a
    public void b(SurfaceTexture surfaceTexture, int i2, int i3) {
    }

    public void b(ViewGroup viewGroup) {
    }

    public void b(boolean z) {
    }

    public boolean b(int i2) {
        return false;
    }

    public void c(boolean z) {
    }

    public void e() {
    }

    public void f() {
    }

    public boolean j() {
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.b
    public /* bridge */ /* synthetic */ void a(q qVar, WeakReference weakReference, boolean z) {
        a(qVar, (WeakReference<Context>) weakReference, z);
    }

    public e(Context context, ViewGroup viewGroup, boolean z, int i2, q qVar, com.bykv.vk.openvk.component.video.api.d.c cVar, boolean z2) {
        this.f6981s = true;
        this.A = true;
        this.F = true;
        this.I = Build.MODEL;
        if (this instanceof d) {
            return;
        }
        this.x = o.a().getApplicationContext();
        d(z2);
        this.f6963a = viewGroup;
        this.f6981s = z;
        this.v = i2;
        this.C = cVar;
        this.w = qVar;
        d(8);
        a(context, this.f6963a);
        d();
        l();
    }

    public e(Context context, ViewGroup viewGroup, boolean z, int i2, q qVar, com.bykv.vk.openvk.component.video.api.d.c cVar) {
        this(context, viewGroup, z, i2, qVar, cVar, true);
    }

    void l() {
        String str;
        int i2;
        com.bytedance.sdk.openadsdk.core.b.a aVar;
        String str2 = this.A ? "embeded_ad" : "embeded_ad_landingpage";
        if (this.w.aW()) {
            str = "rewarded_video";
            i2 = 7;
        } else if (this.w.aX()) {
            str = "fullscreen_interstitial_ad";
            i2 = 5;
        } else if (this.w.aY()) {
            str = "banner_ad";
            i2 = 2;
        } else {
            str = str2;
            i2 = 1;
        }
        if (this.w.M() == 4) {
            this.B = com.com.bytedance.overseas.sdk.a.d.a(this.x, this.w, str);
        }
        com.bytedance.sdk.openadsdk.core.b.a aVar2 = new com.bytedance.sdk.openadsdk.core.b.a(this.x, this.w, str, i2);
        this.D = aVar2;
        aVar2.a(this);
        this.D.b(true);
        if (this.A) {
            this.D.a(true);
        } else {
            this.D.a(false);
            this.D.c(true);
        }
        this.D.a(this.C);
        this.D.d(true);
        this.D.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.1
            @Override // com.bytedance.sdk.openadsdk.core.b.b.a
            public void a(View view, int i3) {
                if (e.this.G != null) {
                    e.this.G.a(view, i3);
                }
            }
        });
        com.com.bytedance.overseas.sdk.a.c cVar = this.B;
        if (cVar != null && (aVar = this.D) != null) {
            aVar.a(cVar);
        }
        if (y()) {
            com.bytedance.sdk.openadsdk.core.b.a aVar3 = new com.bytedance.sdk.openadsdk.core.b.a(this.x, this.w, str, i2) { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.2
                @Override // com.bytedance.sdk.openadsdk.core.b.a
                public boolean b() {
                    boolean a2 = e.this.y != null ? e.this.y.a() : false;
                    StringBuilder sb = new StringBuilder("isVisible=");
                    sb.append(a2);
                    sb.append(",mPlayBtn.getVisibility() == VISIBLE->");
                    sb.append(e.this.f6965c.getVisibility() == 0);
                    l.c("ClickCreativeListener", sb.toString());
                    return a2 || e.this.f6965c.getVisibility() == 0;
                }

                @Override // com.bytedance.sdk.openadsdk.core.b.a
                public boolean c() {
                    return (e.this.f6970h != null && e.this.f6970h.getVisibility() == 0) || (e.this.f6972j != null && e.this.f6972j.getVisibility() == 0) || ((e.this.f6973k != null && e.this.f6973k.getVisibility() == 0) || (e.this.f6974l != null && e.this.f6974l.getVisibility() == 0));
                }
            };
            this.E = aVar3;
            aVar3.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.3
                @Override // com.bytedance.sdk.openadsdk.core.b.b.a
                public void a(View view, int i3) {
                    if (e.this.G != null) {
                        e.this.G.a(view, i3);
                    }
                }
            });
            this.E.b(true);
            this.E.a(this.A);
            this.E.a(this.C);
            this.E.d(true);
            com.com.bytedance.overseas.sdk.a.c cVar2 = this.B;
            if (cVar2 != null) {
                this.E.a(cVar2);
            }
            this.E.a(this);
        }
    }

    private boolean y() {
        return q.c(this.w) && this.w.I() == null && this.w.w() == 1;
    }

    public void a(NativeVideoTsView.a aVar) {
        this.G = aVar;
    }

    public void a(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.b.a aVar = this.D;
        if (aVar != null) {
            aVar.a(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.b.a aVar2 = this.E;
        if (aVar2 != null) {
            aVar2.a(pAGNativeAd);
        }
    }

    public com.bykv.vk.openvk.component.video.api.renderview.b m() {
        return this.f6964b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v20, types: [com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView] */
    void a(Context context, View view) {
        SSRenderSurfaceView sSRenderSurfaceView;
        long currentTimeMillis = System.currentTimeMillis();
        if (view != null) {
            view.setKeepScreenOn(true);
        }
        com.bykv.vk.openvk.component.video.api.d.c cVar = this.C;
        if (cVar != null && cVar.q()) {
            ?? sSRenderTextureView = new SSRenderTextureView(this.x);
            l.b("NewLiveViewLayout", "use TextureView......");
            sSRenderSurfaceView = sSRenderTextureView;
        } else {
            SSRenderSurfaceView sSRenderSurfaceView2 = new SSRenderSurfaceView(this.x);
            l.b("NewLiveViewLayout", "use SurfaceView......");
            sSRenderSurfaceView = sSRenderSurfaceView2;
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(sSRenderSurfaceView, 0, layoutParams);
        }
        ad.a((View) sSRenderSurfaceView, 8);
        this.f6964b = sSRenderSurfaceView;
        this.f6965c = (ImageView) view.findViewById(i.aJ);
        this.f6966d = view.findViewById(i.aG);
        this.f6967e = view.findViewById(i.aI);
        this.f6968f = (ImageView) view.findViewById(i.aH);
        this.f6969g = view.findViewById(i.aD);
        l.b("useTime", "NativeVideoLayout**findViews use time :" + (System.currentTimeMillis() - currentTimeMillis));
    }

    void a(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.f6969g) == null || view2.getParent() == null || this.f6970h != null) {
            return;
        }
        this.f6970h = this.f6969g;
        this.f6971i = (ImageView) view.findViewById(i.aF);
        this.f6972j = view.findViewById(i.aE);
        this.f6973k = (CornerIV) view.findViewById(i.K);
        this.f6974l = (TextView) view.findViewById(i.L);
        this.f6975m = (TextView) view.findViewById(i.M);
        this.f6976n = (TextView) view.findViewById(i.N);
    }

    void n() {
        if (this.z == null || this.y != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.widget.e eVar = new com.bytedance.sdk.openadsdk.core.widget.e();
        this.y = eVar;
        eVar.a(this.x, this.f6963a);
        this.y.a(this.z, this);
        l.b("useTime", "mVideoTrafficTipLayout use time :" + (System.currentTimeMillis() - currentTimeMillis));
    }

    public boolean a(int i2, com.bykv.vk.openvk.component.video.api.c.b bVar, boolean z) {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.y;
        return eVar == null || eVar.a(i2, bVar, z);
    }

    public void o() {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.y;
        if (eVar != null) {
            eVar.a(false);
        }
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.a aVar) {
        if (aVar instanceof a) {
            this.z = (a) aVar;
            n();
        }
    }

    boolean p() {
        if (this.z != null) {
            return true;
        }
        l.e("NewLiveViewLayout", "callback is null");
        return false;
    }

    void d() {
        this.f6964b.a(this);
        this.f6965c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (e.this.p()) {
                    if (e.this.f6976n == null || e.this.f6976n.getVisibility() != 0) {
                        e.this.z.a(e.this, view);
                    }
                }
            }
        });
    }

    public void c(int i2) {
        ad.a((View) this.f6963a, 0);
        com.bykv.vk.openvk.component.video.api.renderview.b bVar = this.f6964b;
        if (bVar != null) {
            bVar.setVisibility(i2);
        }
    }

    public void d(boolean z) {
        this.A = z;
        if (z) {
            com.bytedance.sdk.openadsdk.core.b.a aVar = this.D;
            if (aVar != null) {
                aVar.a(true);
            }
            com.bytedance.sdk.openadsdk.core.b.a aVar2 = this.E;
            if (aVar2 != null) {
                aVar2.a(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.b.a aVar3 = this.D;
        if (aVar3 != null) {
            aVar3.a(false);
        }
        com.bytedance.sdk.openadsdk.core.b.a aVar4 = this.E;
        if (aVar4 != null) {
            aVar4.a(false);
        }
    }

    public void a(int i2, int i3) {
        if (i2 == -1) {
            i2 = ad.c(this.x);
        }
        if (i2 <= 0) {
            return;
        }
        this.f6977o = i2;
        if (u() || j() || (this.v & 8) == 8) {
            this.f6978p = i3;
        } else {
            this.f6978p = e(i2);
        }
        b(this.f6977o, this.f6978p);
    }

    public void b(boolean z, boolean z2) {
        ImageView imageView = this.f6965c;
        if (imageView != null) {
            if (z) {
                imageView.setImageResource(s.d(this.x, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageResource(s.d(this.x, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void b(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = this.f6963a.getLayoutParams();
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.width = i2;
        }
        if (i3 == -1 || i3 == -2 || i3 > 0) {
            layoutParams.height = i3;
        }
        this.f6963a.setLayoutParams(layoutParams);
    }

    private int e(int i2) {
        if (this.f6979q <= 0 || this.f6980r <= 0) {
            return 0;
        }
        int dimensionPixelSize = this.x.getResources().getDimensionPixelSize(s.g(this.x, "tt_video_container_maxheight"));
        int dimensionPixelSize2 = this.x.getResources().getDimensionPixelSize(s.g(this.x, "tt_video_container_minheight"));
        int i3 = (int) (this.f6980r * ((i2 * 1.0f) / this.f6979q));
        return i3 > dimensionPixelSize ? dimensionPixelSize : i3 < dimensionPixelSize2 ? dimensionPixelSize2 : i3;
    }

    public void c(int i2, int i3) {
        this.f6979q = i2;
        this.f6980r = i3;
    }

    public void a(int i2) {
        l.c("Progress", "setSeekProgress-percent=" + i2);
    }

    public void c(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.f6963a.getParent() == null) {
            viewGroup.addView(this.f6963a);
        }
        d(0);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.b
    public View c() {
        return this.f6963a;
    }

    public void g() {
        q qVar;
        ad.f(this.f6966d);
        ad.f(this.f6967e);
        if (this.f6968f != null && (qVar = this.w) != null && qVar.K() != null && this.w.K().j() != null) {
            ad.f(this.f6968f);
            com.bytedance.sdk.openadsdk.k.c.a().a(this.w.K().j(), this.w.K().c(), this.w.K().b(), this.f6968f, this.w);
        }
        if (this.f6965c.getVisibility() == 0) {
            ad.a((View) this.f6965c, 8);
        }
    }

    public void q() {
        ad.f(this.f6966d);
        ad.f(this.f6967e);
        if (this.f6965c.getVisibility() == 0) {
            ad.a((View) this.f6965c, 8);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.b
    public void a() {
        a(false, this.f6981s);
        s();
    }

    public void r() {
        ad.a((View) this.f6963a, 0);
        com.bykv.vk.openvk.component.video.api.renderview.b bVar = this.f6964b;
        if (bVar != null) {
            ad.a(bVar.getView(), 0);
        }
    }

    void s() {
        try {
            ad.a(this.f6970h, 8);
            ad.a((View) this.f6971i, 8);
            ad.a(this.f6972j, 8);
            ad.a((View) this.f6973k, 8);
            ad.a((View) this.f6974l, 8);
            ad.a((View) this.f6975m, 8);
            ad.a((View) this.f6976n, 8);
        } catch (Exception unused) {
        }
    }

    public void t() {
        ImageView imageView = this.f6971i;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        CornerIV cornerIV = this.f6973k;
        if (cornerIV != null) {
            cornerIV.setImageBitmap(null);
        }
    }

    private void f(int i2) {
        ad.a(this.f6972j, i2);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.b
    public void a(boolean z) {
        this.F = z;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    public void a(final q qVar, WeakReference<Context> weakReference, boolean z) {
        String W;
        q qVar2;
        q qVar3;
        if (qVar == null) {
            return;
        }
        a(false, this.f6981s);
        a(this.f6963a, o.a());
        View view = this.f6970h;
        if (view != null) {
            ad.a(view, 0);
        }
        ImageView imageView = this.f6971i;
        if (imageView != null) {
            ad.a((View) imageView, 0);
        }
        ad.a(this.f6972j, 0);
        if (this.f6971i != null && (qVar3 = this.w) != null && qVar3.K() != null && this.w.K().j() != null) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.w.K().j(), this.w.K().c(), this.w.K().b(), this.f6971i, qVar);
        }
        if (!TextUtils.isEmpty(qVar.L())) {
            W = qVar.L();
        } else if (!TextUtils.isEmpty(qVar.V())) {
            W = qVar.V();
        } else {
            W = !TextUtils.isEmpty(qVar.W()) ? qVar.W() : "";
        }
        if (this.f6973k != null && (qVar2 = this.w) != null && qVar2.N() != null && this.w.N().a() != null) {
            ad.a((View) this.f6973k, 0);
            ad.a((View) this.f6974l, 4);
            q qVar4 = this.w;
            if (qVar4 != null && qVar4.at()) {
                com.bytedance.sdk.openadsdk.f.d.a(this.w.N()).a(u.BITMAP).a(new com.bytedance.sdk.openadsdk.f.b(qVar, this.w.N().a(), new com.bytedance.sdk.component.d.o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.5
                    @Override // com.bytedance.sdk.component.d.o
                    public void a(k<Bitmap> kVar) {
                        if (kVar == null || kVar.b() == null) {
                            return;
                        }
                        if (e.this.f6973k != null) {
                            e.this.f6973k.setImageBitmap(kVar.b());
                        }
                        com.bytedance.sdk.openadsdk.b.c.b(e.this.w, e.this.w != null ? ac.c(qVar.aS()) : null, "load_vast_icon_success", (JSONObject) null);
                    }

                    @Override // com.bytedance.sdk.component.d.o
                    public void a(int i2, String str, Throwable th) {
                        e.this.a(i2, str, qVar);
                    }
                }));
                if (this.w.au() != null && this.w.au().b() != null) {
                    this.w.au().b().b(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.k.c.a().a(this.w.N(), this.f6973k, qVar);
            }
            q qVar5 = this.w;
            if (qVar5 != null && qVar5.at()) {
                try {
                    this.f6973k.setTag(570425345, "VAST_ICON");
                } catch (Throwable unused) {
                }
            }
            q qVar6 = this.w;
            if (qVar6 != null && qVar6.au() != null && this.w.au().b() != null) {
                final com.bytedance.sdk.openadsdk.core.g.b b2 = this.w.au().b();
                CornerIV cornerIV = this.f6973k;
                if (cornerIV != null) {
                    cornerIV.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.6
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.openadsdk.core.g.b bVar;
                            if (e.this.f6973k == null || !e.this.f6973k.isShown() || (bVar = b2) == null) {
                                return;
                            }
                            bVar.b(e.this.getVideoProgress());
                        }
                    });
                }
            }
            if (y()) {
                this.f6973k.setOnClickListener(this.E);
                this.f6973k.setOnTouchListener(this.E);
            } else {
                this.f6973k.setOnClickListener(this.D);
                this.f6973k.setOnTouchListener(this.D);
            }
        } else if (!TextUtils.isEmpty(W)) {
            ad.a((View) this.f6973k, 4);
            ad.a((View) this.f6974l, 0);
            TextView textView = this.f6974l;
            if (textView != null) {
                textView.setText(W.substring(0, 1));
                if (y()) {
                    this.f6974l.setOnClickListener(this.E);
                    this.f6974l.setOnTouchListener(this.E);
                } else {
                    this.f6974l.setOnClickListener(this.D);
                    this.f6974l.setOnTouchListener(this.D);
                }
            }
        }
        if (this.f6975m != null && !TextUtils.isEmpty(W)) {
            this.f6975m.setText(W);
            this.f6975m.setTag(570425345, "VAST_TITLE");
        }
        ad.a((View) this.f6975m, 0);
        ad.a((View) this.f6976n, 0);
        String X = qVar.X();
        if (TextUtils.isEmpty(X)) {
            int M = qVar.M();
            if (M == 2 || M == 3) {
                X = s.a(this.x, "tt_video_mobile_go_detail");
            } else if (M == 4) {
                X = s.a(this.x, "tt_video_download_apk");
            } else if (M == 5) {
                X = s.a(this.x, "tt_video_dial_phone");
            } else {
                X = s.a(this.x, "tt_video_mobile_go_detail");
            }
        }
        TextView textView2 = this.f6976n;
        if (textView2 != null) {
            textView2.setText(X);
            this.f6976n.setOnClickListener(this.D);
            this.f6976n.setOnTouchListener(this.D);
        }
        if (this.F) {
            return;
        }
        f(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i2, final String str, final q qVar) {
        com.bytedance.sdk.openadsdk.b.c.a(new h("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i2);
                    jSONObject.put("description", i2 + ":" + str);
                    jSONObject.put("url", e.this.w.N().a());
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.b.c.b(e.this.w, e.this.w != null ? ac.c(qVar.aS()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.b
    public void b() {
        ad.e(this.f6966d);
        ad.e(this.f6967e);
        ImageView imageView = this.f6968f;
        if (imageView != null) {
            ad.e(imageView);
        }
    }

    public void h() {
        ad.e(this.f6966d);
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.a
    public void a(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.f6964b.getHolder()) {
            return;
        }
        this.t = true;
        if (p()) {
            this.z.a(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.a
    public void a(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        if (surfaceHolder == this.f6964b.getHolder() && p()) {
            this.z.a(this, surfaceHolder, i2, i3, i4);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.a
    public void b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.f6964b.getHolder()) {
            return;
        }
        this.t = false;
        if (p()) {
            this.z.b(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.a
    public void a(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.t = true;
        if (p()) {
            this.z.a(this, surfaceTexture);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.a
    public boolean a(SurfaceTexture surfaceTexture) {
        this.t = false;
        if (!p()) {
            return true;
        }
        this.z.b(this, surfaceTexture);
        return true;
    }

    public void i() {
        d(8);
        if (x()) {
            this.f6964b.setVisibility(8);
        }
        ImageView imageView = this.f6968f;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        d(8);
        ad.a(this.f6970h, 8);
        ad.a((View) this.f6971i, 8);
        ad.a(this.f6972j, 8);
        ad.a((View) this.f6973k, 8);
        ad.a((View) this.f6974l, 8);
        ad.a((View) this.f6975m, 8);
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.y;
        if (eVar != null) {
            eVar.a(true);
        }
    }

    public boolean u() {
        return this.f6981s;
    }

    public void a(boolean z, boolean z2, boolean z3) {
        ad.a((View) this.f6965c, (!z || this.f6966d.getVisibility() == 0) ? 8 : 0);
    }

    public void a(boolean z, boolean z2) {
        ad.a((View) this.f6965c, 8);
    }

    public void k() {
        a(true, false);
    }

    public boolean v() {
        return this.t;
    }

    public void d(int i2) {
        this.u = i2;
        ad.a((View) this.f6963a, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.d.a
    public boolean w() {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.y;
        return eVar != null && eVar.a();
    }

    boolean x() {
        return (this.v & 4) != 4 || this.f6981s;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.b
    public void a(Drawable drawable) {
        ViewGroup viewGroup = this.f6963a;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.a.InterfaceC0137a
    public long getVideoProgress() {
        if (this.H <= 0) {
            q qVar = this.w;
            if (qVar != null && qVar.K() != null) {
                this.H = (long) (this.w.K().f() * 1000.0d);
            }
            com.bykv.vk.openvk.component.video.api.d.c cVar = this.C;
            if (cVar != null) {
                this.H = cVar.h();
            }
        }
        return this.H;
    }
}
