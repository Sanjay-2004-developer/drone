package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.component.video.api.a;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.o;
import com.bytedance.sdk.component.utils.v;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.p;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.layout.TTVideoDetailLayout;
import com.bytedance.sdk.openadsdk.layout.TTVideoPlayLayoutForLiveLayout;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: NativeVideoController.java */
/* loaded from: classes2.dex */
public class c extends com.bytedance.sdk.openadsdk.core.video.a.a {
    private long D;
    private long E;
    private final boolean F;
    private final String G;
    private final boolean H;
    private final boolean I;
    private boolean J;
    private WeakReference<c.d> K;
    private WeakReference<a> L;
    private int M;
    private int N;
    private g O;
    private b P;
    private final a.InterfaceC0097a Q;
    private int R;
    private final Runnable S;
    private final v.a T;
    private int U;
    private boolean V;

    /* compiled from: NativeVideoController.java */
    public interface a {
        void a(int i2);

        void f();
    }

    public void g(boolean z) {
        this.J = z;
    }

    public void a(final NativeVideoTsView.a aVar) {
        if (!this.f6847n || this.f6839f == null) {
            return;
        }
        this.f6839f.a(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.2
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
            public void a(View view, int i2) {
                NativeVideoTsView.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(view, i2);
                }
            }
        });
    }

    public void a(PAGNativeAd pAGNativeAd) {
        if (!this.f6847n || this.f6839f == null) {
            return;
        }
        this.f6839f.a(pAGNativeAd);
    }

    public void a(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return;
        }
        this.M = i2;
        this.N = i3;
        l.b(this.f6834a, "width=" + i2 + "height=" + i3);
    }

    public void a(b bVar) {
        this.P = bVar;
    }

    private void a(Context context) {
        ViewGroup tTVideoDetailLayout;
        if (this.f6847n) {
            tTVideoDetailLayout = new TTVideoPlayLayoutForLiveLayout(context);
        } else {
            tTVideoDetailLayout = new TTVideoDetailLayout(context);
        }
        ViewGroup viewGroup = tTVideoDetailLayout;
        if (this.f6847n) {
            this.f6839f = new e(context, viewGroup, true, 17, this.f6840g, this, w());
        } else {
            this.f6839f = new d(context, viewGroup, true, 17, this.f6840g, this, false);
        }
        this.f6839f.a(this);
    }

    public c(Context context, ViewGroup viewGroup, q qVar, String str, boolean z, boolean z2, boolean z3, g gVar) {
        super(context, qVar, viewGroup);
        this.D = 0L;
        this.E = 0L;
        this.J = true;
        this.M = 0;
        this.N = 0;
        this.Q = new a.InterfaceC0097a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1
            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void b(com.bykv.vk.openvk.component.video.api.a aVar, int i2) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void c(com.bykv.vk.openvk.component.video.api.a aVar) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar) {
                c.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.H();
                        com.bytedance.sdk.openadsdk.n.a.e.a(c.this.f6840g, 5);
                        if (c.this.A != null) {
                            c.this.A.a(9);
                        }
                    }
                });
                c.this.c(4);
                if (c.this.f6840g.au() == null || c.this.f6840g.au().a() == null) {
                    return;
                }
                c.this.f6840g.au().a().d(c.this.f6841h);
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, long j2) {
                c.this.w = false;
                c.this.f6835b.removeCallbacks(c.this.S);
                c.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (c.this.f6839f != null) {
                            c.this.f6839f.b();
                        }
                        if (!c.this.f6847n || c.this.L == null || c.this.L.get() == null) {
                            return;
                        }
                        ((a) c.this.L.get()).f();
                    }
                });
                c.this.E();
                com.bytedance.sdk.openadsdk.n.a.e.a(c.this.f6840g, 0);
                if (c.this.A != null) {
                    c.this.A.c();
                }
                c cVar = c.this;
                cVar.a(cVar.O);
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void b(com.bykv.vk.openvk.component.video.api.a aVar) {
                c.this.f6835b.removeCallbacks(c.this.S);
                c.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (c.this.K != null && c.this.K.get() != null) {
                            ((c.d) c.this.K.get()).g_();
                        }
                        if (c.this.f6839f != null) {
                            c.this.f6839f.b();
                        }
                    }
                });
                if (!c.this.F) {
                    c cVar = c.this;
                    cVar.a(cVar.O);
                }
                if (c.this.A != null) {
                    c.this.A.a(c.this.h(), c.this.n());
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, final com.bykv.vk.openvk.component.video.api.c.a aVar2) {
                l.e(c.this.f6834a, "onError: " + aVar2.a() + ", " + aVar2.b() + ", " + aVar2.c());
                c.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        int a2 = aVar2.a();
                        int b2 = aVar2.b();
                        if (!c.this.z() || b2 == -1004) {
                            if (c.this.c(a2, b2)) {
                                l.e(c.this.f6834a, "Play video error，show result page、、、、、、、");
                                c.this.f6839f.a(c.this.f6840g, (WeakReference<Context>) null, false);
                                c.this.c(true);
                                c.this.d();
                            }
                            if (c.this.f6839f != null) {
                                c.this.f6839f.b();
                            }
                            if (c.this.z != null) {
                                c.this.z.b(c.this.E, com.bykv.vk.openvk.component.video.a.e.a.a(c.this.f6841h, c.this.B));
                            }
                            if (c.this.K == null || c.this.K.get() == null || c.this.z()) {
                                return;
                            }
                            ((c.d) c.this.K.get()).a(a2, b2);
                        }
                    }
                });
                c.this.a(aVar2);
                com.bytedance.sdk.openadsdk.core.g.a au = c.this.f6840g.au();
                if (au != null && au.a() != null) {
                    au.a().a(com.bytedance.sdk.openadsdk.core.g.a.a.GENERAL_LINEAR_AD_ERROR);
                }
                com.bytedance.sdk.openadsdk.n.a.e.a(c.this.f6840g, 6);
                if (c.this.A != null) {
                    c.this.A.a(14);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, boolean z4) {
                c.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (c.this.f6839f != null) {
                            c.this.f6839f.b();
                        }
                    }
                });
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, int i2, int i3) {
                h.a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.J();
                    }
                });
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, int i2, int i3, int i4) {
                c.this.w = true;
                c.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (c.this.f6839f != null) {
                            c.this.f6839f.q();
                            c.this.f6835b.postDelayed(c.this.S, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.n.a.e.a(c.this.f6840g, 2);
                if (c.this.A != null) {
                    c.this.A.a(4);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, int i2) {
                c.this.w = false;
                c.this.f6835b.removeCallbacks(c.this.S);
                c.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.f6839f.b();
                    }
                });
                com.bytedance.sdk.openadsdk.n.a.e.a(c.this.f6840g, 0);
                if (c.this.A != null) {
                    c.this.A.a(5);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void a(com.bykv.vk.openvk.component.video.api.a aVar, final long j2, final long j3) {
                if (Math.abs(j2 - c.this.f6841h) < 50) {
                    return;
                }
                c cVar = c.this;
                cVar.a(cVar.O);
                c.this.f6835b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.a(j2, j3);
                    }
                });
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void d(com.bykv.vk.openvk.component.video.api.a aVar) {
                com.bytedance.sdk.openadsdk.core.g.a au = c.this.f6840g.au();
                if (au != null && au.a() != null) {
                    au.a().b(c.this.f6841h);
                }
                com.bytedance.sdk.openadsdk.n.a.e.a(c.this.f6840g, 3);
                if (c.this.A != null) {
                    c.this.A.a(0);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.a.InterfaceC0097a
            public void e(com.bykv.vk.openvk.component.video.api.a aVar) {
                com.bytedance.sdk.openadsdk.core.g.a au = c.this.f6840g.au();
                if (au != null && au.a() != null) {
                    au.a().c(c.this.f6841h);
                }
                if (c.this.A != null) {
                    c.this.A.a(1);
                }
            }
        };
        this.R = 0;
        this.S = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.4
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f6839f != null) {
                    c.this.f6839f.a(c.this.f6840g, (WeakReference<Context>) null, false);
                    c.this.f6839f.b();
                    c.this.c(true);
                    l.e(c.this.f6834a, "Show result page after error.......showAdCard");
                }
            }
        };
        this.T = new v.a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.6
            @Override // com.bytedance.sdk.component.utils.v.a
            public void a(Context context2, Intent intent, boolean z4, final int i2) {
                aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.f(i2);
                    }
                });
            }
        };
        this.V = false;
        this.U = o.c(context);
        a(z);
        this.G = str;
        try {
            this.M = viewGroup.getWidth();
            this.N = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        a(context);
        this.F = true;
        this.H = z2;
        this.I = z3;
        if (gVar != null) {
            this.O = gVar;
        }
    }

    public f a(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.f6840g.at()) {
            return null;
        }
        if (this.A == null) {
            this.A = f.a();
        }
        this.A.a(view, this.f6840g.au().n());
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    this.A.a((View) pair.first, pair.second == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) pair.second);
                }
            }
        }
        return this.A;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.a.a, com.bykv.vk.openvk.component.video.api.d.c
    public void a(c.d dVar) {
        this.K = new WeakReference<>(dVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean a(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        if (this.f6838e != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty(cVar.m())) {
            l.e(this.f6834a, "[video] play video stop , because no video info");
            return false;
        }
        b bVar = this.P;
        if (bVar != null) {
            bVar.a();
        }
        c(false);
        l.b(this.f6834a, "url is " + cVar.m());
        b(cVar);
        C();
        if (this.A != null) {
            this.A.a(false, 0.0f);
        }
        if (!p.b(this.G) || this.f6841h <= 0) {
            this.f6841h = cVar.g();
        }
        if (cVar.g() <= 0) {
            this.t = false;
            this.f6852s.set(false);
        } else {
            this.f6841h = cVar.g();
            this.f6842i = Math.max(this.f6842i, this.f6841h);
        }
        if (this.f6839f != null) {
            this.f6839f.a();
            if (this.R == 0) {
                this.f6839f.g();
            }
            this.f6839f.c(cVar.e(), cVar.f());
            this.f6839f.c(this.x);
            this.f6839f.a(cVar.e(), cVar.f());
        }
        if (this.f6838e == null) {
            this.f6838e = new com.bytedance.sdk.openadsdk.core.video.c.d();
            this.f6838e.a(this.Q);
        }
        s();
        this.E = 0L;
        try {
            c(cVar);
            return true;
        } catch (Exception e2) {
            l.e(this.f6834a, "[video] invoke NativeVideoController#playVideo cause exception :" + e2);
            return false;
        }
    }

    private void c(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        l.b(this.f6834a, "[video] playVideo has invoke !");
        cVar.c(0);
        this.f6838e.a(cVar);
        this.D = System.currentTimeMillis();
        this.f6839f.c(8);
        this.f6839f.c(0);
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.3
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f6838e == null) {
                    return;
                }
                c.this.D = System.currentTimeMillis();
                c.this.f6839f.d(0);
                c.this.f6838e.a(true, c.this.f6841h, c.this.f6848o);
            }
        });
        if (this.f6847n) {
            r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        this.R++;
        if (this.f6839f == null) {
            return;
        }
        this.f6839f.b();
        if (this.z != null) {
            this.z.a(this.E, com.bykv.vk.openvk.component.video.a.e.a.a(this.f6841h, this.B));
        }
        this.E = System.currentTimeMillis() - this.D;
        if (this.J) {
            this.f6839f.a(this.f6840g, (WeakReference<Context>) null, true);
        }
        if (!this.t) {
            this.t = true;
            a(this.B, this.B);
            long j2 = this.B;
            this.f6841h = j2;
            this.f6842i = j2;
            b(this.O);
        }
        if (!this.f6847n && this.f6851r) {
            e(this.f6839f, null);
        }
        this.f6846m = true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void b() {
        if (this.f6839f != null) {
            this.f6839f.a();
        }
        if (this.f6839f != null) {
            this.f6839f.r();
        }
        I();
    }

    public void h(boolean z) {
        if (this.f6839f != null) {
            this.f6839f.a();
        }
        if (this.f6839f != null && z) {
            this.f6839f.r();
        }
        I();
    }

    private void I() {
        l.b(this.f6834a, "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.f6845l));
        if (this.f6838e != null) {
            if (this.f6838e.g()) {
                if (this.f6845l) {
                    u();
                } else {
                    b(this.C);
                }
                l.b(this.f6834a, "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.f6845l));
            } else {
                this.f6838e.a(false, this.f6841h, this.f6848o);
            }
        }
        if (this.f6852s.get()) {
            A();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void c() {
        a(true, 3);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(boolean z, int i2) {
        if (this.f6847n) {
            c(1);
        }
        if (!this.t && this.f6852s.get()) {
            if (z) {
                o.a aVar = new o.a();
                aVar.a(e());
                aVar.c(h());
                aVar.b(f());
                aVar.c(i2);
                aVar.d(g());
                com.bytedance.sdk.openadsdk.b.d.a.a.a(this.f6839f, aVar, this.O);
                this.t = false;
            } else {
                B();
            }
        }
        d();
        if (this.A != null) {
            this.A.d();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void d() {
        if (this.f6838e != null) {
            this.f6838e.l();
            this.f6838e = null;
        }
        if (this.J) {
            if (!"embeded_ad".equals(this.G)) {
                this.f6839f.a(this.f6840g, (WeakReference<Context>) null, true);
            } else {
                this.f6839f.t();
            }
            this.f6835b.removeCallbacksAndMessages(null);
            this.f6844k.clear();
            if (this.f6847n) {
                F();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        if (r1 > 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        r2 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void J() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.J():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bykv.vk.openvk.component.video.api.renderview.b K() {
        if (this.f6843j.getResources().getConfiguration().orientation != 1 || this.f6839f == null) {
            return null;
        }
        return this.f6839f.m();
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
            h(false);
            if (this.f6839f != null) {
                this.f6839f.b(false, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2, long j3) {
        this.f6840g.c(j2);
        this.f6841h = j2;
        this.B = j3;
        this.f6839f.a(j2, j3);
        this.f6839f.a(com.bykv.vk.openvk.component.video.a.e.a.a(j2, j3));
        try {
            if (this.z != null) {
                this.z.a(j2, j3);
            }
        } catch (Throwable th) {
            l.c(this.f6834a, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.g.a au = this.f6840g.au();
        if (au == null || au.a() == null) {
            return;
        }
        au.a().a(j2, j3, this.A);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.a.a
    public void a(com.bykv.vk.openvk.component.video.api.d.b bVar, View view, boolean z) {
        f(!this.f6851r);
        if (!(this.f6843j instanceof Activity)) {
            l.b(this.f6834a, "context is not activity, not support this function.");
            return;
        }
        if (this.f6839f != null) {
            this.f6839f.b(this.x);
            this.f6839f.c(false);
        }
        a(1);
        c.b bVar2 = this.y != null ? this.y.get() : null;
        if (bVar2 != null) {
            bVar2.a(this.f6851r);
        }
    }

    private boolean b(int i2, int i3) {
        if (i3 == 0) {
            a();
            this.f6849p = true;
            if (this.f6839f != null) {
                this.f6839f.a(this.f6840g, (WeakReference<Context>) null, false);
            }
        }
        if (i3 != 4 && i3 != 0) {
            if (this.f6839f != null) {
                this.f6839f.a();
            }
            a();
            this.f6849p = true;
            this.f6850q = false;
            if (this.f6839f != null) {
                return this.f6839f.a(i2, this.f6840g.K(), this.I);
            }
        } else if (i3 == 4) {
            this.f6849p = false;
            if (this.f6839f != null) {
                this.f6839f.o();
            }
        }
        return true;
    }

    private void e(int i2) {
        if (this.U == i2) {
            return;
        }
        this.U = i2;
        if (i2 != 4 && i2 != 0) {
            this.f6850q = false;
        }
        if (!this.f6850q && !o() && this.H) {
            b(2, i2);
        }
        WeakReference<a> weakReference = this.L;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.L.get().a(this.U);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i2) {
        e(i2);
        if (i2 == 4) {
            this.f6849p = false;
        }
    }

    public void d(int i2) {
        e(i2);
        if (i2 == 4) {
            this.f6849p = false;
            b();
        }
    }

    public void r() {
        if (this.V || !this.u) {
            return;
        }
        Context applicationContext = com.bytedance.sdk.openadsdk.core.o.a().getApplicationContext();
        this.V = true;
        v.a(this.T, applicationContext);
    }

    public void F() {
        if (this.V && this.u) {
            this.V = false;
            v.a(this.T);
        }
    }

    public void a(a aVar) {
        this.L = new WeakReference<>(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(int i2, int i3) {
        l.b(this.f6834a, "OnError - Error code: " + i2 + " Extra code: " + i3);
        boolean z = i2 == -1010 || i2 == -1007 || i2 == -1004 || i2 == -110 || i2 == 100 || i2 == 200;
        if (i3 == 1 || i3 == 700 || i3 == 800) {
            return true;
        }
        return z;
    }

    public void G() {
        if (this.A != null) {
            this.A.a(13);
        }
    }
}
