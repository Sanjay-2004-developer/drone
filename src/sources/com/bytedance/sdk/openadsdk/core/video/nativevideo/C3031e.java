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
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1936a;
import com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b;
import com.bykv.p106vk.openvk.component.video.api.renderview.SSRenderSurfaceView;
import com.bykv.p106vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.bytedance.sdk.openadsdk.core.p246g.C2906b;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.C3044d;
import com.bytedance.sdk.openadsdk.core.widget.C3045e;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: NativeVideoLayout.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.e */
/* loaded from: classes2.dex */
public class C3031e implements InterfaceC1929b<AbstractC2944q>, InterfaceC1936a, HandlerC2540x.a, C2856a.a, C3044d.a, C3045e.b {

    /* renamed from: A */
    boolean f12202A;

    /* renamed from: B */
    InterfaceC3194c f12203B;

    /* renamed from: C */
    InterfaceC1930c f12204C;

    /* renamed from: D */
    C2856a f12205D;

    /* renamed from: E */
    C2856a f12206E;

    /* renamed from: F */
    boolean f12207F;

    /* renamed from: G */
    private NativeVideoTsView.InterfaceC3025a f12208G;

    /* renamed from: H */
    private long f12209H;

    /* renamed from: I */
    private final String f12210I;

    /* renamed from: a */
    ViewGroup f12211a;

    /* renamed from: b */
    InterfaceC1937b f12212b;

    /* renamed from: c */
    ImageView f12213c;

    /* renamed from: d */
    View f12214d;

    /* renamed from: e */
    View f12215e;

    /* renamed from: f */
    ImageView f12216f;

    /* renamed from: g */
    View f12217g;

    /* renamed from: h */
    View f12218h;

    /* renamed from: i */
    ImageView f12219i;

    /* renamed from: j */
    View f12220j;

    /* renamed from: k */
    CornerIV f12221k;

    /* renamed from: l */
    TextView f12222l;

    /* renamed from: m */
    TextView f12223m;

    /* renamed from: n */
    TextView f12224n;

    /* renamed from: o */
    int f12225o;

    /* renamed from: p */
    int f12226p;

    /* renamed from: q */
    int f12227q;

    /* renamed from: r */
    int f12228r;

    /* renamed from: s */
    boolean f12229s;

    /* renamed from: t */
    boolean f12230t;

    /* renamed from: u */
    int f12231u;

    /* renamed from: v */
    int f12232v;

    /* renamed from: w */
    AbstractC2944q f12233w;

    /* renamed from: x */
    Context f12234x;

    /* renamed from: y */
    C3045e f12235y;

    /* renamed from: z */
    InterfaceC3027a f12236z;

    /* renamed from: a */
    public void mo17358a(long j2) {
    }

    /* renamed from: a */
    public void mo17359a(long j2, long j3) {
    }

    /* renamed from: a */
    public void mo10470a(Message message) {
    }

    /* renamed from: a */
    public void mo17361a(View view, boolean z) {
    }

    /* renamed from: a */
    public void mo17362a(ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public void mo17364a(String str) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1936a
    /* renamed from: b */
    public void mo10709b(SurfaceTexture surfaceTexture) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1936a
    /* renamed from: b */
    public void mo10710b(SurfaceTexture surfaceTexture, int i2, int i3) {
    }

    /* renamed from: b */
    public void mo17367b(ViewGroup viewGroup) {
    }

    /* renamed from: b */
    public void mo17368b(boolean z) {
    }

    /* renamed from: b */
    public boolean mo17369b(int i2) {
        return false;
    }

    /* renamed from: c */
    public void mo17370c(boolean z) {
    }

    /* renamed from: e */
    public void mo17372e() {
    }

    /* renamed from: f */
    public void mo17373f() {
    }

    /* renamed from: j */
    public boolean mo17377j() {
        return false;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo10631a(AbstractC2944q abstractC2944q, WeakReference weakReference, boolean z) {
        mo17363a(abstractC2944q, (WeakReference<Context>) weakReference, z);
    }

    public C3031e(Context context, ViewGroup viewGroup, boolean z, int i2, AbstractC2944q abstractC2944q, InterfaceC1930c interfaceC1930c, boolean z2) {
        this.f12229s = true;
        this.f12202A = true;
        this.f12207F = true;
        this.f12210I = Build.MODEL;
        if (this instanceof C3030d) {
            return;
        }
        this.f12234x = C2985o.m16723a().getApplicationContext();
        m17397d(z2);
        this.f12211a = viewGroup;
        this.f12229s = z;
        this.f12232v = i2;
        this.f12204C = interfaceC1930c;
        this.f12233w = abstractC2944q;
        m17396d(8);
        mo17360a(context, this.f12211a);
        mo17371d();
        m17398l();
    }

    public C3031e(Context context, ViewGroup viewGroup, boolean z, int i2, AbstractC2944q abstractC2944q, InterfaceC1930c interfaceC1930c) {
        this(context, viewGroup, z, i2, abstractC2944q, interfaceC1930c, true);
    }

    /* renamed from: l */
    void m17398l() {
        String str;
        int i2;
        C2856a c2856a;
        String str2 = this.f12202A ? "embeded_ad" : "embeded_ad_landingpage";
        if (this.f12233w.mo16297aW()) {
            str = "rewarded_video";
            i2 = 7;
        } else if (this.f12233w.mo16298aX()) {
            str = "fullscreen_interstitial_ad";
            i2 = 5;
        } else if (this.f12233w.mo16299aY()) {
            str = "banner_ad";
            i2 = 2;
        } else {
            str = str2;
            i2 = 1;
        }
        if (this.f12233w.mo16238M() == 4) {
            this.f12203B = C3195d.m18516a(this.f12234x, this.f12233w, str);
        }
        C2856a c2856a2 = new C2856a(this.f12234x, this.f12233w, str, i2);
        this.f12205D = c2856a2;
        c2856a2.m15467a(this);
        this.f12205D.m15470b(true);
        if (this.f12202A) {
            this.f12205D.m15468a(true);
        } else {
            this.f12205D.m15468a(false);
            this.f12205D.m15472c(true);
        }
        this.f12205D.m15480a(this.f12204C);
        this.f12205D.m15496d(true);
        this.f12205D.m15483a(new C2857b.a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.1
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b.a
            /* renamed from: a */
            public void mo14578a(View view, int i3) {
                if (C3031e.this.f12208G != null) {
                    C3031e.this.f12208G.mo14078a(view, i3);
                }
            }
        });
        InterfaceC3194c interfaceC3194c = this.f12203B;
        if (interfaceC3194c != null && (c2856a = this.f12205D) != null) {
            c2856a.m15485a(interfaceC3194c);
        }
        if (m17384y()) {
            C2856a c2856a3 = new C2856a(this.f12234x, this.f12233w, str, i2) { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.2
                @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a
                /* renamed from: b */
                public boolean mo15471b() {
                    boolean m17503a = C3031e.this.f12235y != null ? C3031e.this.f12235y.m17503a() : false;
                    StringBuilder sb = new StringBuilder("isVisible=");
                    sb.append(m17503a);
                    sb.append(",mPlayBtn.getVisibility() == VISIBLE->");
                    sb.append(C3031e.this.f12213c.getVisibility() == 0);
                    C2528l.m13482c("ClickCreativeListener", sb.toString());
                    return m17503a || C3031e.this.f12213c.getVisibility() == 0;
                }

                @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a
                /* renamed from: c */
                public boolean mo15473c() {
                    return (C3031e.this.f12218h != null && C3031e.this.f12218h.getVisibility() == 0) || (C3031e.this.f12220j != null && C3031e.this.f12220j.getVisibility() == 0) || ((C3031e.this.f12221k != null && C3031e.this.f12221k.getVisibility() == 0) || (C3031e.this.f12222l != null && C3031e.this.f12222l.getVisibility() == 0));
                }
            };
            this.f12206E = c2856a3;
            c2856a3.m15483a(new C2857b.a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.3
                @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b.a
                /* renamed from: a */
                public void mo14578a(View view, int i3) {
                    if (C3031e.this.f12208G != null) {
                        C3031e.this.f12208G.mo14078a(view, i3);
                    }
                }
            });
            this.f12206E.m15470b(true);
            this.f12206E.m15468a(this.f12202A);
            this.f12206E.m15480a(this.f12204C);
            this.f12206E.m15496d(true);
            InterfaceC3194c interfaceC3194c2 = this.f12203B;
            if (interfaceC3194c2 != null) {
                this.f12206E.m15485a(interfaceC3194c2);
            }
            this.f12206E.m15467a(this);
        }
    }

    /* renamed from: y */
    private boolean m17384y() {
        return AbstractC2944q.m16212c(this.f12233w) && this.f12233w.mo16232I() == null && this.f12233w.mo16422w() == 1;
    }

    /* renamed from: a */
    public void m17389a(NativeVideoTsView.InterfaceC3025a interfaceC3025a) {
        this.f12208G = interfaceC3025a;
    }

    /* renamed from: a */
    public void m17388a(PAGNativeAd pAGNativeAd) {
        C2856a c2856a = this.f12205D;
        if (c2856a != null) {
            c2856a.m15482a(pAGNativeAd);
        }
        C2856a c2856a2 = this.f12206E;
        if (c2856a2 != null) {
            c2856a2.m15482a(pAGNativeAd);
        }
    }

    /* renamed from: m */
    public InterfaceC1937b m17399m() {
        return this.f12212b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v20, types: [com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView] */
    /* renamed from: a */
    void mo17360a(Context context, View view) {
        SSRenderSurfaceView sSRenderSurfaceView;
        long currentTimeMillis = System.currentTimeMillis();
        if (view != null) {
            view.setKeepScreenOn(true);
        }
        InterfaceC1930c interfaceC1930c = this.f12204C;
        if (interfaceC1930c != null && interfaceC1930c.mo10666q()) {
            ?? sSRenderTextureView = new SSRenderTextureView(this.f12234x);
            C2528l.m13477b("NewLiveViewLayout", "use TextureView......");
            sSRenderSurfaceView = sSRenderTextureView;
        } else {
            SSRenderSurfaceView sSRenderSurfaceView2 = new SSRenderSurfaceView(this.f12234x);
            C2528l.m13477b("NewLiveViewLayout", "use SurfaceView......");
            sSRenderSurfaceView = sSRenderSurfaceView2;
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(sSRenderSurfaceView, 0, layoutParams);
        }
        C3165ad.m18358a((View) sSRenderSurfaceView, 8);
        this.f12212b = sSRenderSurfaceView;
        this.f12213c = (ImageView) view.findViewById(C3174i.f13121aJ);
        this.f12214d = view.findViewById(C3174i.f13118aG);
        this.f12215e = view.findViewById(C3174i.f13120aI);
        this.f12216f = (ImageView) view.findViewById(C3174i.f13119aH);
        this.f12217g = view.findViewById(C3174i.f13115aD);
        C2528l.m13477b("useTime", "NativeVideoLayout**findViews use time :" + (System.currentTimeMillis() - currentTimeMillis));
    }

    /* renamed from: a */
    void m17386a(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.f12217g) == null || view2.getParent() == null || this.f12218h != null) {
            return;
        }
        this.f12218h = this.f12217g;
        this.f12219i = (ImageView) view.findViewById(C3174i.f13117aF);
        this.f12220j = view.findViewById(C3174i.f13116aE);
        this.f12221k = (CornerIV) view.findViewById(C3174i.f13095K);
        this.f12222l = (TextView) view.findViewById(C3174i.f13096L);
        this.f12223m = (TextView) view.findViewById(C3174i.f13097M);
        this.f12224n = (TextView) view.findViewById(C3174i.f13098N);
    }

    /* renamed from: n */
    void m17400n() {
        if (this.f12236z == null || this.f12235y != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        C3045e c3045e = new C3045e();
        this.f12235y = c3045e;
        c3045e.m17500a(this.f12234x, this.f12211a);
        this.f12235y.m17501a(this.f12236z, this);
        C2528l.m13477b("useTime", "mVideoTrafficTipLayout use time :" + (System.currentTimeMillis() - currentTimeMillis));
    }

    /* renamed from: a */
    public boolean m17390a(int i2, C1926b c1926b, boolean z) {
        C3045e c3045e = this.f12235y;
        return c3045e == null || c3045e.m17504a(i2, c1926b, z);
    }

    /* renamed from: o */
    public void m17401o() {
        C3045e c3045e = this.f12235y;
        if (c3045e != null) {
            c3045e.m17502a(false);
        }
    }

    /* renamed from: a */
    public void m17387a(InterfaceC1928a interfaceC1928a) {
        if (interfaceC1928a instanceof InterfaceC3027a) {
            this.f12236z = (InterfaceC3027a) interfaceC1928a;
            m17400n();
        }
    }

    /* renamed from: p */
    boolean m17402p() {
        if (this.f12236z != null) {
            return true;
        }
        C2528l.m13490e("NewLiveViewLayout", "callback is null");
        return false;
    }

    /* renamed from: d */
    void mo17371d() {
        this.f12212b.mo10704a(this);
        this.f12213c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C3031e.this.m17402p()) {
                    if (C3031e.this.f12224n == null || C3031e.this.f12224n.getVisibility() != 0) {
                        C3031e.this.f12236z.mo10619a(C3031e.this, view);
                    }
                }
            }
        });
    }

    /* renamed from: c */
    public void m17393c(int i2) {
        C3165ad.m18358a((View) this.f12211a, 0);
        InterfaceC1937b interfaceC1937b = this.f12212b;
        if (interfaceC1937b != null) {
            interfaceC1937b.setVisibility(i2);
        }
    }

    /* renamed from: d */
    public void m17397d(boolean z) {
        this.f12202A = z;
        if (z) {
            C2856a c2856a = this.f12205D;
            if (c2856a != null) {
                c2856a.m15468a(true);
            }
            C2856a c2856a2 = this.f12206E;
            if (c2856a2 != null) {
                c2856a2.m15468a(true);
                return;
            }
            return;
        }
        C2856a c2856a3 = this.f12205D;
        if (c2856a3 != null) {
            c2856a3.m15468a(false);
        }
        C2856a c2856a4 = this.f12206E;
        if (c2856a4 != null) {
            c2856a4.m15468a(false);
        }
    }

    /* renamed from: a */
    public void m17385a(int i2, int i3) {
        if (i2 == -1) {
            i2 = C3165ad.m18382c(this.f12234x);
        }
        if (i2 <= 0) {
            return;
        }
        this.f12225o = i2;
        if (m17407u() || mo17377j() || (this.f12232v & 8) == 8) {
            this.f12226p = i3;
        } else {
            this.f12226p = m17382e(i2);
        }
        m17391b(this.f12225o, this.f12226p);
    }

    /* renamed from: b */
    public void m17392b(boolean z, boolean z2) {
        ImageView imageView = this.f12213c;
        if (imageView != null) {
            if (z) {
                imageView.setImageResource(C2535s.m13529d(this.f12234x, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageResource(C2535s.m13529d(this.f12234x, "tt_stop_movebar_textpage"));
            }
        }
    }

    /* renamed from: b */
    public void m17391b(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = this.f12211a.getLayoutParams();
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.width = i2;
        }
        if (i3 == -1 || i3 == -2 || i3 > 0) {
            layoutParams.height = i3;
        }
        this.f12211a.setLayoutParams(layoutParams);
    }

    /* renamed from: e */
    private int m17382e(int i2) {
        if (this.f12227q <= 0 || this.f12228r <= 0) {
            return 0;
        }
        int dimensionPixelSize = this.f12234x.getResources().getDimensionPixelSize(C2535s.m13532g(this.f12234x, "tt_video_container_maxheight"));
        int dimensionPixelSize2 = this.f12234x.getResources().getDimensionPixelSize(C2535s.m13532g(this.f12234x, "tt_video_container_minheight"));
        int i3 = (int) (this.f12228r * ((i2 * 1.0f) / this.f12227q));
        return i3 > dimensionPixelSize ? dimensionPixelSize : i3 < dimensionPixelSize2 ? dimensionPixelSize2 : i3;
    }

    /* renamed from: c */
    public void m17394c(int i2, int i3) {
        this.f12227q = i2;
        this.f12228r = i3;
    }

    /* renamed from: a */
    public void mo17357a(int i2) {
        C2528l.m13482c("Progress", "setSeekProgress-percent=" + i2);
    }

    /* renamed from: c */
    public void m17395c(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.f12211a.getParent() == null) {
            viewGroup.addView(this.f12211a);
        }
        m17396d(0);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b
    /* renamed from: c */
    public View mo10634c() {
        return this.f12211a;
    }

    /* renamed from: g */
    public void mo17374g() {
        AbstractC2944q abstractC2944q;
        C3165ad.m18393f(this.f12214d);
        C3165ad.m18393f(this.f12215e);
        if (this.f12216f != null && (abstractC2944q = this.f12233w) != null && abstractC2944q.mo16236K() != null && this.f12233w.mo16236K().m10563j() != null) {
            C3165ad.m18393f(this.f12216f);
            C3105c.m17819a().m17823a(this.f12233w.mo16236K().m10563j(), this.f12233w.mo16236K().m10545c(), this.f12233w.mo16236K().m10542b(), this.f12216f, this.f12233w);
        }
        if (this.f12213c.getVisibility() == 0) {
            C3165ad.m18358a((View) this.f12213c, 8);
        }
    }

    /* renamed from: q */
    public void m17403q() {
        C3165ad.m18393f(this.f12214d);
        C3165ad.m18393f(this.f12215e);
        if (this.f12213c.getVisibility() == 0) {
            C3165ad.m18358a((View) this.f12213c, 8);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b
    /* renamed from: a */
    public void mo10629a() {
        mo17365a(false, this.f12229s);
        m17405s();
    }

    /* renamed from: r */
    public void m17404r() {
        C3165ad.m18358a((View) this.f12211a, 0);
        InterfaceC1937b interfaceC1937b = this.f12212b;
        if (interfaceC1937b != null) {
            C3165ad.m18358a(interfaceC1937b.getView(), 0);
        }
    }

    /* renamed from: s */
    void m17405s() {
        try {
            C3165ad.m18358a(this.f12218h, 8);
            C3165ad.m18358a((View) this.f12219i, 8);
            C3165ad.m18358a(this.f12220j, 8);
            C3165ad.m18358a((View) this.f12221k, 8);
            C3165ad.m18358a((View) this.f12222l, 8);
            C3165ad.m18358a((View) this.f12223m, 8);
            C3165ad.m18358a((View) this.f12224n, 8);
        } catch (Exception unused) {
        }
    }

    /* renamed from: t */
    public void m17406t() {
        ImageView imageView = this.f12219i;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        CornerIV cornerIV = this.f12221k;
        if (cornerIV != null) {
            cornerIV.setImageBitmap(null);
        }
    }

    /* renamed from: f */
    private void m17383f(int i2) {
        C3165ad.m18358a(this.f12220j, i2);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b
    /* renamed from: a */
    public void mo10632a(boolean z) {
        this.f12207F = z;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* renamed from: a */
    public void mo17363a(final AbstractC2944q abstractC2944q, WeakReference<Context> weakReference, boolean z) {
        String mo16248W;
        AbstractC2944q abstractC2944q2;
        AbstractC2944q abstractC2944q3;
        if (abstractC2944q == null) {
            return;
        }
        mo17365a(false, this.f12229s);
        m17386a(this.f12211a, C2985o.m16723a());
        View view = this.f12218h;
        if (view != null) {
            C3165ad.m18358a(view, 0);
        }
        ImageView imageView = this.f12219i;
        if (imageView != null) {
            C3165ad.m18358a((View) imageView, 0);
        }
        C3165ad.m18358a(this.f12220j, 0);
        if (this.f12219i != null && (abstractC2944q3 = this.f12233w) != null && abstractC2944q3.mo16236K() != null && this.f12233w.mo16236K().m10563j() != null) {
            C3105c.m17819a().m17823a(this.f12233w.mo16236K().m10563j(), this.f12233w.mo16236K().m10545c(), this.f12233w.mo16236K().m10542b(), this.f12219i, abstractC2944q);
        }
        if (!TextUtils.isEmpty(abstractC2944q.mo16237L())) {
            mo16248W = abstractC2944q.mo16237L();
        } else if (!TextUtils.isEmpty(abstractC2944q.mo16247V())) {
            mo16248W = abstractC2944q.mo16247V();
        } else {
            mo16248W = !TextUtils.isEmpty(abstractC2944q.mo16248W()) ? abstractC2944q.mo16248W() : "";
        }
        if (this.f12221k != null && (abstractC2944q2 = this.f12233w) != null && abstractC2944q2.mo16239N() != null && this.f12233w.mo16239N().m16133a() != null) {
            C3165ad.m18358a((View) this.f12221k, 0);
            C3165ad.m18358a((View) this.f12222l, 4);
            AbstractC2944q abstractC2944q4 = this.f12233w;
            if (abstractC2944q4 != null && abstractC2944q4.mo16320at()) {
                C3067d.m17703a(this.f12233w.mo16239N()).mo12675a(EnumC2414u.BITMAP).mo12668a(new C3065b(abstractC2944q, this.f12233w.mo16239N().m16133a(), new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.5
                    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                    /* renamed from: a */
                    public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                        if (interfaceC2404k == null || interfaceC2404k.mo12690b() == null) {
                            return;
                        }
                        if (C3031e.this.f12221k != null) {
                            C3031e.this.f12221k.setImageBitmap(interfaceC2404k.mo12690b());
                        }
                        C2703c.m14240b(C3031e.this.f12233w, C3031e.this.f12233w != null ? C3164ac.m18296c(abstractC2944q.mo16293aS()) : null, "load_vast_icon_success", (JSONObject) null);
                    }

                    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                    /* renamed from: a */
                    public void mo12075a(int i2, String str, Throwable th) {
                        C3031e.this.m17380a(i2, str, abstractC2944q);
                    }
                }));
                if (this.f12233w.mo16321au() != null && this.f12233w.mo16321au().m15688b() != null) {
                    this.f12233w.mo16321au().m15688b().m15778b(0L);
                }
            } else {
                C3105c.m17819a().m17822a(this.f12233w.mo16239N(), this.f12221k, abstractC2944q);
            }
            AbstractC2944q abstractC2944q5 = this.f12233w;
            if (abstractC2944q5 != null && abstractC2944q5.mo16320at()) {
                try {
                    this.f12221k.setTag(570425345, "VAST_ICON");
                } catch (Throwable unused) {
                }
            }
            AbstractC2944q abstractC2944q6 = this.f12233w;
            if (abstractC2944q6 != null && abstractC2944q6.mo16321au() != null && this.f12233w.mo16321au().m15688b() != null) {
                final C2906b m15688b = this.f12233w.mo16321au().m15688b();
                CornerIV cornerIV = this.f12221k;
                if (cornerIV != null) {
                    cornerIV.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.6
                        @Override // java.lang.Runnable
                        public void run() {
                            C2906b c2906b;
                            if (C3031e.this.f12221k == null || !C3031e.this.f12221k.isShown() || (c2906b = m15688b) == null) {
                                return;
                            }
                            c2906b.m15778b(C3031e.this.getVideoProgress());
                        }
                    });
                }
            }
            if (m17384y()) {
                this.f12221k.setOnClickListener(this.f12206E);
                this.f12221k.setOnTouchListener(this.f12206E);
            } else {
                this.f12221k.setOnClickListener(this.f12205D);
                this.f12221k.setOnTouchListener(this.f12205D);
            }
        } else if (!TextUtils.isEmpty(mo16248W)) {
            C3165ad.m18358a((View) this.f12221k, 4);
            C3165ad.m18358a((View) this.f12222l, 0);
            TextView textView = this.f12222l;
            if (textView != null) {
                textView.setText(mo16248W.substring(0, 1));
                if (m17384y()) {
                    this.f12222l.setOnClickListener(this.f12206E);
                    this.f12222l.setOnTouchListener(this.f12206E);
                } else {
                    this.f12222l.setOnClickListener(this.f12205D);
                    this.f12222l.setOnTouchListener(this.f12205D);
                }
            }
        }
        if (this.f12223m != null && !TextUtils.isEmpty(mo16248W)) {
            this.f12223m.setText(mo16248W);
            this.f12223m.setTag(570425345, "VAST_TITLE");
        }
        C3165ad.m18358a((View) this.f12223m, 0);
        C3165ad.m18358a((View) this.f12224n, 0);
        String mo16249X = abstractC2944q.mo16249X();
        if (TextUtils.isEmpty(mo16249X)) {
            int mo16238M = abstractC2944q.mo16238M();
            if (mo16238M == 2 || mo16238M == 3) {
                mo16249X = C2535s.m13523a(this.f12234x, "tt_video_mobile_go_detail");
            } else if (mo16238M == 4) {
                mo16249X = C2535s.m13523a(this.f12234x, "tt_video_download_apk");
            } else if (mo16238M == 5) {
                mo16249X = C2535s.m13523a(this.f12234x, "tt_video_dial_phone");
            } else {
                mo16249X = C2535s.m13523a(this.f12234x, "tt_video_mobile_go_detail");
            }
        }
        TextView textView2 = this.f12224n;
        if (textView2 != null) {
            textView2.setText(mo16249X);
            this.f12224n.setOnClickListener(this.f12205D);
            this.f12224n.setOnTouchListener(this.f12205D);
        }
        if (this.f12207F) {
            return;
        }
        m17383f(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17380a(final int i2, final String str, final AbstractC2944q abstractC2944q) {
        C2703c.m14204a(new AbstractRunnableC2513h("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.e.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i2);
                    jSONObject.put("description", i2 + ":" + str);
                    jSONObject.put("url", C3031e.this.f12233w.mo16239N().m16133a());
                } catch (Throwable unused) {
                }
                C2703c.m14240b(C3031e.this.f12233w, C3031e.this.f12233w != null ? C3164ac.m18296c(abstractC2944q.mo16293aS()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b
    /* renamed from: b */
    public void mo10633b() {
        C3165ad.m18391e(this.f12214d);
        C3165ad.m18391e(this.f12215e);
        ImageView imageView = this.f12216f;
        if (imageView != null) {
            C3165ad.m18391e(imageView);
        }
    }

    /* renamed from: h */
    public void mo17375h() {
        C3165ad.m18391e(this.f12214d);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1936a
    /* renamed from: a */
    public void mo10706a(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.f12212b.getHolder()) {
            return;
        }
        this.f12230t = true;
        if (m17402p()) {
            this.f12236z.mo10617a(this, surfaceHolder);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1936a
    /* renamed from: a */
    public void mo10707a(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        if (surfaceHolder == this.f12212b.getHolder() && m17402p()) {
            this.f12236z.mo10618a(this, surfaceHolder, i2, i3, i4);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1936a
    /* renamed from: b */
    public void mo10711b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.f12212b.getHolder()) {
            return;
        }
        this.f12230t = false;
        if (m17402p()) {
            this.f12236z.mo10623b(this, surfaceHolder);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1936a
    /* renamed from: a */
    public void mo10705a(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.f12230t = true;
        if (m17402p()) {
            this.f12236z.mo10616a(this, surfaceTexture);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1936a
    /* renamed from: a */
    public boolean mo10708a(SurfaceTexture surfaceTexture) {
        this.f12230t = false;
        if (!m17402p()) {
            return true;
        }
        this.f12236z.mo10622b(this, surfaceTexture);
        return true;
    }

    /* renamed from: i */
    public void mo17376i() {
        m17396d(8);
        if (m17410x()) {
            this.f12212b.setVisibility(8);
        }
        ImageView imageView = this.f12216f;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        m17396d(8);
        C3165ad.m18358a(this.f12218h, 8);
        C3165ad.m18358a((View) this.f12219i, 8);
        C3165ad.m18358a(this.f12220j, 8);
        C3165ad.m18358a((View) this.f12221k, 8);
        C3165ad.m18358a((View) this.f12222l, 8);
        C3165ad.m18358a((View) this.f12223m, 8);
        C3045e c3045e = this.f12235y;
        if (c3045e != null) {
            c3045e.m17502a(true);
        }
    }

    /* renamed from: u */
    public boolean m17407u() {
        return this.f12229s;
    }

    /* renamed from: a */
    public void mo17366a(boolean z, boolean z2, boolean z3) {
        C3165ad.m18358a((View) this.f12213c, (!z || this.f12214d.getVisibility() == 0) ? 8 : 0);
    }

    /* renamed from: a */
    public void mo17365a(boolean z, boolean z2) {
        C3165ad.m18358a((View) this.f12213c, 8);
    }

    /* renamed from: k */
    public void mo17378k() {
        mo17365a(true, false);
    }

    /* renamed from: v */
    public boolean m17408v() {
        return this.f12230t;
    }

    /* renamed from: d */
    public void m17396d(int i2) {
        this.f12231u = i2;
        C3165ad.m18358a((View) this.f12211a, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.C3044d.a
    /* renamed from: w */
    public boolean mo17409w() {
        C3045e c3045e = this.f12235y;
        return c3045e != null && c3045e.m17503a();
    }

    /* renamed from: x */
    boolean m17410x() {
        return (this.f12232v & 4) != 4 || this.f12229s;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b
    /* renamed from: a */
    public void mo10630a(Drawable drawable) {
        ViewGroup viewGroup = this.f12211a;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a.a
    public long getVideoProgress() {
        if (this.f12209H <= 0) {
            AbstractC2944q abstractC2944q = this.f12233w;
            if (abstractC2944q != null && abstractC2944q.mo16236K() != null) {
                this.f12209H = (long) (this.f12233w.mo16236K().m10554f() * 1000.0d);
            }
            InterfaceC1930c interfaceC1930c = this.f12204C;
            if (interfaceC1930c != null) {
                this.f12209H = interfaceC1930c.mo10657h();
            }
        }
        return this.f12209H;
    }
}
