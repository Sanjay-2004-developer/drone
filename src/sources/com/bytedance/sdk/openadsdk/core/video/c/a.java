package com.bytedance.sdk.openadsdk.core.video.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.video.c.d;
import com.bytedance.sdk.openadsdk.layout.TTVideoPlayLayoutForLiveLayout;
import com.bytedance.sdk.openadsdk.n.a.e;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;

/* compiled from: BaseVideoController.java */
/* loaded from: classes2.dex */
public class a extends com.bytedance.sdk.openadsdk.core.video.a.a {
    protected long D;
    protected boolean E;
    f F;
    final d.b G;
    private final g H;
    private long I;
    private long J;
    private boolean K;
    private final int L;
    private final Runnable M;

    protected void r() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.a.a
    public boolean x() {
        return true;
    }

    public void F() {
        this.G.a((com.bykv.vk.openvk.component.video.api.a) null, 0, 0);
    }

    protected void g(boolean z) {
        try {
            l.c(this.f6834a, "landingPageChangeVideoSize start......." + this.f6840g.D());
            if (!O() || z) {
                l.c(this.f6834a, "landingPageChangeVideoSize start check condition complete ... go ..");
                float d2 = this.f6838e.d();
                float e2 = this.f6838e.e();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) d2, (int) e2);
                layoutParams.addRule(13);
                if (H() != null) {
                    if (H() instanceof TextureView) {
                        ((TextureView) H()).setLayoutParams(layoutParams);
                    } else if (H() instanceof SurfaceView) {
                        ((SurfaceView) H()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.x.getLayoutParams();
                    if (this.x.getHeight() > 0) {
                        float min = Math.min(this.x.getWidth() / d2, this.x.getHeight() / e2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (d2 * min);
                            layoutParams.height = (int) (e2 * min);
                            if (H() instanceof TextureView) {
                                ((TextureView) H()).setLayoutParams(layoutParams);
                            } else if (H() instanceof SurfaceView) {
                                ((SurfaceView) H()).setLayoutParams(layoutParams);
                            }
                            if (this.v.f6858e == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.x.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
                l.b(this.f6834a, "changeVideoSize .... complete ... end !!!");
            }
        } catch (Throwable th) {
            l.c(this.f6834a, "changeSize error", th);
        }
    }

    public a(Context context, ViewGroup viewGroup, q qVar, g gVar) {
        super(context, qVar, viewGroup);
        this.I = 0L;
        this.J = 0L;
        this.K = false;
        this.D = 0L;
        this.E = false;
        this.G = new d.b() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1

            /* renamed from: b, reason: collision with root package name */
            private boolean f6882b = true;

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void b(com.bykv.vk.openvk.component.video.api.a aVar, int i2) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar) {
                l.c(a.this.f6834a, "onCompletion: ");
                a.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.L();
                    }
                });
                com.bytedance.sdk.openadsdk.core.g.a au = a.this.f6840g.au();
                if (au != null && au.a() != null) {
                    long e2 = a.this.e();
                    au.a().d(e2);
                    au.a().e(e2);
                }
                e.a(a.this.f6840g, 5);
                if (a.this.F != null) {
                    a.this.F.a(9);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, long j2) {
                l.c(a.this.f6834a, "onRenderStart: ");
                a.this.w = false;
                a.this.f6835b.removeCallbacks(a.this.M);
                a.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f6839f != null) {
                            a.this.f6839f.b();
                        }
                    }
                });
                if (!a.this.f6852s.get()) {
                    a.this.D = j2;
                    a aVar2 = a.this;
                    aVar2.a(aVar2.H);
                    a.this.E();
                }
                if (a.this.F != null) {
                    a.this.F.c();
                }
                e.a(a.this.f6840g, 0);
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void b(com.bykv.vk.openvk.component.video.api.a aVar) {
                l.c(a.this.f6834a, "onPrepared: ");
                a.this.f6835b.removeCallbacks(a.this.M);
                a.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f6839f != null) {
                            a.this.f6839f.b();
                        }
                    }
                });
                if (a.this.F != null) {
                    a.this.F.a(a.this.h(), a.this.n());
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, com.bykv.vk.openvk.component.video.api.c.a aVar2) {
                l.e(a.this.f6834a, "onError: " + aVar2.a() + "," + aVar2.b() + "," + aVar2.c());
                a.this.f6835b.removeCallbacks(a.this.M);
                a.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f6839f != null) {
                            a.this.f6839f.b();
                        }
                        if (a.this.z != null) {
                            a.this.z.b(a.this.J, com.bykv.vk.openvk.component.video.a.e.a.a(a.this.f6841h, a.this.B));
                        }
                    }
                });
                a.this.a(aVar2);
                e.a(a.this.f6840g, 6);
                if (a.this.F != null) {
                    a.this.F.a(14);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, boolean z) {
                l.c(a.this.f6834a, "onSeekCompletion: " + z);
                a.this.f6835b.removeCallbacks(a.this.M);
                a.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f6839f != null) {
                            a.this.f6839f.b();
                        }
                    }
                });
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void c(com.bykv.vk.openvk.component.video.api.a aVar) {
                l.c(a.this.f6834a, "IVideoPlayerCallback onRelease: ");
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, int i2, int i3) {
                l.c(a.this.f6834a, "IVideoPlayerCallback onVideoSizeChanged: " + i2 + "x" + i3);
                a.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.M()) {
                            if (!o.b(a.this.f6840g) && a.this.v.f6858e != 4) {
                                if (a.this.f6840g.A() != 3) {
                                    if (a.this.f6840g.A() == 0) {
                                        a.this.Q();
                                        return;
                                    } else {
                                        a.this.P();
                                        return;
                                    }
                                }
                                a.this.g(true);
                                return;
                            }
                            a.this.g(true);
                            return;
                        }
                        a.this.N();
                    }
                });
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, int i2, int i3, int i4) {
                l.c(a.this.f6834a, "IVideoPlayerCallback onBufferStart: " + i2 + ", " + i3 + ", " + i4);
                a.this.w = true;
                a.this.K();
                a.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f6839f != null) {
                            a.this.f6839f.q();
                        }
                    }
                });
                e.a(a.this.f6840g, 3);
                if (a.this.F != null) {
                    a.this.F.a(4);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, int i2) {
                l.c(a.this.f6834a, "IVideoPlayerCallback onBufferEnd: " + i2);
                a.this.w = false;
                a.this.f6835b.removeCallbacks(a.this.M);
                a.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.f6839f != null) {
                            a.this.f6839f.b();
                        }
                    }
                });
                e.a(a.this.f6840g, 0);
                if (a.this.F != null) {
                    a.this.F.a(5);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, long j2, long j3) {
                if (Math.abs(j2 - a.this.f6841h) < 50) {
                    return;
                }
                a aVar2 = a.this;
                aVar2.a(aVar2.H);
                a.this.a(j2, j3);
                com.bytedance.sdk.openadsdk.core.g.a au = a.this.f6840g.au();
                if (au != null && au.a() != null) {
                    au.a().a(j2, j3, a.this.F);
                }
                if (!this.f6882b || j3 - j2 >= 500) {
                    return;
                }
                this.f6882b = false;
                a(aVar);
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void d(com.bykv.vk.openvk.component.video.api.a aVar) {
                com.bytedance.sdk.openadsdk.core.g.a au = a.this.f6840g.au();
                if (au != null && au.a() != null) {
                    au.a().b(a.this.f6841h);
                }
                e.a(a.this.f6840g, 3);
                if (a.this.F != null) {
                    a.this.F.a(0);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void e(com.bykv.vk.openvk.component.video.api.a aVar) {
                e.a(a.this.f6840g, 0);
                if (a.this.F != null) {
                    a.this.F.a(1);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.c.d.b
            public void a(int i2, int i3) {
                a aVar = a.this;
                aVar.b(aVar.H);
                a.this.v.f1710d = a.this.f6838e.t();
                a.this.C();
                a.this.f6852s.set(false);
                a aVar2 = a.this;
                aVar2.a(aVar2.H);
            }
        };
        this.M = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.z != null) {
                    a.this.r();
                    a.this.z.a();
                }
            }
        };
        this.H = gVar;
        this.L = qVar.aZ();
        if (qVar.at() && qVar.au() != null && this.x != null) {
            if (this.F == null) {
                this.F = f.a();
            }
            this.F.a(this.x, qVar.au().n());
        }
        this.f6839f = new com.bytedance.sdk.openadsdk.core.video.nativevideo.e(context.getApplicationContext(), new TTVideoPlayLayoutForLiveLayout(context), true, 17, this.f6840g, this);
        this.f6839f.a(this);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean a(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        int q2;
        View view;
        if (this.f6838e != null) {
            l.e(this.f6834a, "playVideoUrl: already invoked");
            return false;
        }
        l.b(this.f6834a, "video local url " + cVar.m());
        if (TextUtils.isEmpty(cVar.m())) {
            l.e(this.f6834a, "No video info");
            return false;
        }
        b(cVar);
        cVar.c(1);
        this.E = !cVar.m().startsWith("http");
        if (this.F != null) {
            if (this.v.f6858e == 1) {
                q2 = com.bytedance.sdk.openadsdk.core.o.d().j(String.valueOf(this.L));
            } else {
                q2 = com.bytedance.sdk.openadsdk.core.o.d().q(String.valueOf(this.L));
            }
            if (this.x != null && (view = (View) this.x.getParent()) != null) {
                try {
                    View findViewById = view.findViewById(i.f7728l);
                    View findViewById2 = view.findViewById(520093757);
                    View findViewById3 = view.findViewById(i.bs);
                    this.F.a(findViewById, FriendlyObstructionPurpose.OTHER);
                    this.F.a(findViewById3, FriendlyObstructionPurpose.OTHER);
                    this.F.a(findViewById2, FriendlyObstructionPurpose.OTHER);
                } catch (Throwable unused) {
                }
            }
            this.F.a(q2 > 0, q2 / 1000.0f);
        }
        C();
        if (cVar.g() > 0) {
            this.f6841h = cVar.g();
            this.f6842i = Math.max(this.f6842i, this.f6841h);
        }
        if (this.f6839f != null) {
            this.f6839f.a();
            this.f6839f.g();
            this.f6839f.c(cVar.e(), cVar.f());
            this.f6839f.c(this.x);
        }
        this.f6838e = new d();
        this.f6838e.a(this.G);
        s();
        this.J = 0L;
        J();
        return true;
    }

    private void J() {
        this.f6838e.c(D());
        this.f6838e.a(this.v);
        this.I = System.currentTimeMillis();
        this.f6839f.c(8);
        this.f6839f.c(0);
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f6838e == null) {
                    return;
                }
                a.this.I = System.currentTimeMillis();
                a.this.f6839f.d(0);
                a.this.f6838e.a(true, a.this.f6841h, a.this.f6848o);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        int O;
        int i2 = this.v.f6858e;
        if (i2 == 2 || i2 == 1) {
            O = com.bytedance.sdk.openadsdk.core.o.d().O() * 1000;
        } else {
            O = i2 == 4 ? com.bytedance.sdk.openadsdk.core.o.d().i(String.valueOf(this.L)) : 5000;
        }
        this.f6835b.removeCallbacks(this.M);
        this.f6835b.postDelayed(this.M, O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        if (this.f6839f == null) {
            return;
        }
        this.f6835b.removeCallbacks(this.M);
        this.f6839f.b();
        this.J = System.currentTimeMillis() - this.I;
        if (!this.K) {
            this.K = true;
            a(this.B, this.B);
            long j2 = this.B;
            this.f6841h = j2;
            this.f6842i = j2;
            b(this.H);
        }
        if (this.z != null) {
            this.z.a(this.J, com.bykv.vk.openvk.component.video.a.e.a.a(this.f6841h, this.B));
        }
        this.f6846m = true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void b() {
        if (this.f6839f != null) {
            this.f6839f.a();
            this.f6839f.o();
            this.f6839f.r();
        }
        l.b(this.f6834a, "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.f6845l));
        if (this.f6838e != null) {
            if (this.f6838e.g()) {
                if (this.f6845l) {
                    if (h.v()) {
                        this.f6838e.b(3);
                        this.f6838e.a(false, this.f6838e.q(), this.f6848o);
                    } else {
                        u();
                    }
                } else {
                    b(this.C);
                }
                l.b(this.f6834a, "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.f6845l));
            } else {
                this.f6838e.a(false, this.f6841h, this.f6848o);
            }
        }
        if (this.K || !this.f6852s.get()) {
            return;
        }
        A();
        com.bytedance.sdk.openadsdk.core.g.a au = this.f6840g.au();
        if (au == null || au.a() == null) {
            return;
        }
        au.a().c(e());
    }

    public void G() {
        if (this.K || !this.f6852s.get()) {
            return;
        }
        A();
        com.bytedance.sdk.openadsdk.core.g.a au = this.f6840g.au();
        if (au == null || au.a() == null) {
            return;
        }
        au.a().c(e());
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void c() {
        if (this.f6838e == null) {
            return;
        }
        this.f6838e.l();
        this.f6838e = null;
        if (this.f6839f != null) {
            this.f6839f.i();
        }
        this.f6835b.removeCallbacks(this.M);
        this.f6835b.removeCallbacksAndMessages(null);
        f fVar = this.F;
        if (fVar != null) {
            fVar.d();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(boolean z, int i2) {
        c();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void d() {
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean M() {
        return this.f6840g.al() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        try {
            if (H() != null && this.f6838e != null && this.x != null) {
                int width = this.x.getWidth();
                int height = this.x.getHeight();
                float d2 = this.f6838e.d();
                float e2 = this.f6838e.e();
                float f2 = width;
                float f3 = height;
                if (d2 / (f2 * 1.0f) <= e2 / (1.0f * f3)) {
                    f2 = (f3 / e2) * d2;
                } else {
                    f3 = (f2 / d2) * e2;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f2, (int) f3);
                layoutParams.addRule(13);
                if (H() instanceof TextureView) {
                    ((TextureView) H()).setLayoutParams(layoutParams);
                } else if (H() instanceof SurfaceView) {
                    ((SurfaceView) H()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            l.c(this.f6834a, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private boolean O() {
        return H() == null || this.f6838e == null || this.f6840g.I() != null || this.f6840g.B() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        boolean z;
        try {
            l.c(this.f6834a, "changeVideoSize start.......slot=" + this.f6840g.D());
            if (O()) {
                return;
            }
            l.c(this.f6834a, "changeVideoSize start check condition complete ... go ..");
            int[] b2 = ad.b(com.bytedance.sdk.openadsdk.core.o.a());
            boolean z2 = this.f6840g.ak() == 1;
            float f2 = b2[0];
            float f3 = b2[1];
            float d2 = this.f6838e.d();
            float e2 = this.f6838e.e();
            if (z2) {
                if (d2 > e2) {
                    l.b(this.f6834a, "Separate adaptation for landscape to portrait .....");
                    a(f2, f3, d2, e2, true);
                    return;
                }
            } else if (d2 < e2) {
                l.b(this.f6834a, "Separate adaptation for portrait to landscape.....");
                a(f2, f3, d2, e2, false);
                return;
            }
            float f4 = d2 / e2;
            float f5 = f2 / f3;
            l.b(this.f6834a, "screenHeight=" + f3 + ",screenWidth=" + f2);
            l.b(this.f6834a, "videoHeight=" + e2 + ",videoWidth=" + d2);
            l.b(this.f6834a, "video w/h,videoScale=" + f4 + ",screen  w/h .screenScale=" + f5 + ",VERTICAL_SCALE(9:16)=0.5625,HORIZONTAL_SCALE(16:9) =1.7777778");
            if (z2) {
                if (f5 < 0.5625f && f4 == 0.5625f) {
                    d2 = (9.0f * f3) / 16.0f;
                    e2 = f3;
                    z = true;
                }
                z = false;
            } else {
                if (f5 > 1.7777778f && f4 == 1.7777778f) {
                    e2 = (9.0f * f2) / 16.0f;
                    d2 = f2;
                    z = true;
                }
                z = false;
            }
            l.c(this.f6834a, "Width and height after adaptation：videoHeight=" + e2 + ",videoWidth=" + d2);
            if (z) {
                f2 = d2;
                f3 = e2;
            } else {
                l.c(this.f6834a, " Screen w/h == Video w/h and in other cases，use screen width and height，videoHeight=" + f3 + "，videoWidth=" + f2);
            }
            int i2 = (int) f2;
            int i3 = (int) f3;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i3);
            layoutParams.addRule(13);
            if (H() != null) {
                if (H() instanceof TextureView) {
                    ((TextureView) H()).setLayoutParams(layoutParams);
                } else if (H() instanceof SurfaceView) {
                    ((SurfaceView) H()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.x.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i3;
                    layoutParams2.width = i2;
                    this.x.setLayoutParams(layoutParams2);
                }
            }
            l.b(this.f6834a, "changeVideoSize .... complete ... end !!!");
        } catch (Throwable th) {
            l.c(this.f6834a, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        try {
            if (H() != null && this.f6838e != null) {
                boolean z = this.f6840g.ak() == 1;
                int[] b2 = ad.b(com.bytedance.sdk.openadsdk.core.o.a());
                a(b2[0], b2[1], this.f6838e.d(), this.f6838e.e(), z);
                l.b(this.f6834a, "changeSize=end");
            }
        } catch (Throwable th) {
            l.a(this.f6834a, "changeSize error", th);
        }
    }

    private void a(float f2, float f3, float f4, float f5, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        try {
            l.b(this.f6834a, "sWh=" + f2 + "x" + f3 + ", vWH=" + f4 + "x" + f5 + ", " + z);
            if (f4 <= 0.0f || f5 <= 0.0f) {
                f4 = this.f6840g.K().c();
                f5 = this.f6840g.K().b();
            }
            if (f5 > 0.0f && f4 > 0.0f) {
                if (z) {
                    if (f4 < f5) {
                        return;
                    }
                    l.b(this.f6834a, "Vertical screen mode use video width compute scale value");
                    layoutParams = new RelativeLayout.LayoutParams((int) f2, (int) ((f5 * f2) / f4));
                } else {
                    if (f4 > f5) {
                        return;
                    }
                    l.b(this.f6834a, "Landscape screen mode use video height compute scale value");
                    layoutParams = new RelativeLayout.LayoutParams((int) ((f4 * f3) / f5), (int) f3);
                }
                layoutParams.addRule(13);
                if (H() != null) {
                    if (H() instanceof TextureView) {
                        ((TextureView) H()).setLayoutParams(layoutParams);
                    } else if (H() instanceof SurfaceView) {
                        ((SurfaceView) H()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.x.getLayoutParams();
                    if (!com.bytedance.sdk.component.adexpress.c.b.a(com.bytedance.sdk.openadsdk.core.o.a()) || this.x.getHeight() <= 0 || layoutParams2 == null) {
                        return;
                    }
                    layoutParams2.width = layoutParams.width;
                    layoutParams2.height = layoutParams.height;
                    this.x.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            l.a(this.f6834a, "changeSize error", th);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.a
    public void a(com.bykv.vk.openvk.component.video.api.d.b bVar, View view) {
        if (this.f6838e == null) {
            return;
        }
        if (this.f6838e.f()) {
            a();
            this.f6839f.b(true, false);
            this.f6839f.f();
        } else {
            if (!this.f6838e.g()) {
                if (this.f6839f != null) {
                    this.f6839f.c(this.x);
                }
                d(this.f6841h);
                if (this.f6839f != null) {
                    this.f6839f.b(false, false);
                    return;
                }
                return;
            }
            b();
            if (this.f6839f != null) {
                this.f6839f.b(false, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final long j2, final long j3) {
        this.f6840g.c(j2);
        this.f6841h = j2;
        this.B = j3;
        final int a2 = com.bykv.vk.openvk.component.video.a.e.a.a(j2, j3);
        this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.4
            @Override // java.lang.Runnable
            public void run() {
                a.this.f6839f.a(j2, j3);
                a.this.f6839f.a(a2);
                try {
                    if (a.this.z != null) {
                        a.this.z.a(j2, j3);
                    }
                } catch (Throwable th) {
                    l.c(a.this.f6834a, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    public com.bykv.vk.openvk.component.video.api.renderview.b H() {
        if (this.f6839f != null) {
            return this.f6839f.m();
        }
        return null;
    }

    public void I() {
        f fVar = this.F;
        if (fVar != null) {
            fVar.a(2);
        }
    }
}
