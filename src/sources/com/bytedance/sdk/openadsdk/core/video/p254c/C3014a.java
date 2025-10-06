package com.bytedance.sdk.openadsdk.core.video.p254c;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1925a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b;
import com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b;
import com.bykv.p106vk.openvk.component.video.p107a.p120e.C1917a;
import com.bytedance.sdk.component.adexpress.p165c.C2167b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.core.p246g.C2917f;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e;
import com.bytedance.sdk.openadsdk.core.video.p252a.AbstractC3009a;
import com.bytedance.sdk.openadsdk.core.video.p254c.C3017d;
import com.bytedance.sdk.openadsdk.layout.TTVideoPlayLayoutForLiveLayout;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;

/* compiled from: BaseVideoController.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.c.a */
/* loaded from: classes2.dex */
public class C3014a extends AbstractC3009a {

    /* renamed from: D */
    protected long f12027D;

    /* renamed from: E */
    protected boolean f12028E;

    /* renamed from: F */
    C2917f f12029F;

    /* renamed from: G */
    final C3017d.b f12030G;

    /* renamed from: H */
    private final C2729g f12031H;

    /* renamed from: I */
    private long f12032I;

    /* renamed from: J */
    private long f12033J;

    /* renamed from: K */
    private boolean f12034K;

    /* renamed from: L */
    private final int f12035L;

    /* renamed from: M */
    private final Runnable f12036M;

    /* renamed from: r */
    protected void mo14701r() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p252a.AbstractC3009a
    /* renamed from: x */
    public boolean mo17029x() {
        return true;
    }

    /* renamed from: F */
    public void m17166F() {
        this.f12030G.mo10510a((InterfaceC1919a) null, 0, 0);
    }

    /* renamed from: g */
    protected void m17170g(boolean z) {
        try {
            C2528l.m13482c(this.f11973a, "landingPageChangeVideoSize start......." + this.f11979g.mo16222D());
            if (!m17085O() || z) {
                C2528l.m13482c(this.f11973a, "landingPageChangeVideoSize start check condition complete ... go ..");
                float d2 = this.f11977e.mo10481d();
                float e2 = this.f11977e.mo10482e();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) d2, (int) e2);
                layoutParams.addRule(13);
                if (m17168H() != null) {
                    if (m17168H() instanceof TextureView) {
                        ((TextureView) m17168H()).setLayoutParams(layoutParams);
                    } else if (m17168H() instanceof SurfaceView) {
                        ((SurfaceView) m17168H()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.f11996x.getLayoutParams();
                    if (this.f11996x.getHeight() > 0) {
                        float min = Math.min(this.f11996x.getWidth() / d2, this.f11996x.getHeight() / e2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (d2 * min);
                            layoutParams.height = (int) (e2 * min);
                            if (m17168H() instanceof TextureView) {
                                ((TextureView) m17168H()).setLayoutParams(layoutParams);
                            } else if (m17168H() instanceof SurfaceView) {
                                ((SurfaceView) m17168H()).setLayoutParams(layoutParams);
                            }
                            if (this.f11994v.f12004e == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.f11996x.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
                C2528l.m13477b(this.f11973a, "changeVideoSize .... complete ... end !!!");
            }
        } catch (Throwable th) {
            C2528l.m13483c(this.f11973a, "changeSize error", th);
        }
    }

    public C3014a(Context context, ViewGroup viewGroup, AbstractC2944q abstractC2944q, C2729g c2729g) {
        super(context, abstractC2944q, viewGroup);
        this.f12032I = 0L;
        this.f12033J = 0L;
        this.f12034K = false;
        this.f12027D = 0L;
        this.f12028E = false;
        this.f12030G = new C3017d.b() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1

            /* renamed from: b */
            private boolean f12038b = true;

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: b */
            public void mo10517b(InterfaceC1919a interfaceC1919a, int i2) {
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10508a(InterfaceC1919a interfaceC1919a) {
                C2528l.m13482c(C3014a.this.f11973a, "onCompletion: ");
                C3014a.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C3014a.this.m17079L();
                    }
                });
                C2898a mo16321au = C3014a.this.f11979g.mo16321au();
                if (mo16321au != null && mo16321au.m15680a() != null) {
                    long e2 = C3014a.this.mo10653e();
                    mo16321au.m15680a().m15816d(e2);
                    mo16321au.m15680a().m15818e(e2);
                }
                C3151e.m18175a(C3014a.this.f11979g, 5);
                if (C3014a.this.f12029F != null) {
                    C3014a.this.f12029F.m15859a(9);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10512a(InterfaceC1919a interfaceC1919a, long j2) {
                C2528l.m13482c(C3014a.this.f11973a, "onRenderStart: ");
                C3014a.this.f11995w = false;
                C3014a.this.f11974b.removeCallbacks(C3014a.this.f12036M);
                C3014a.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3014a.this.f11978f != null) {
                            C3014a.this.f11978f.mo10633b();
                        }
                    }
                });
                if (!C3014a.this.f11991s.get()) {
                    C3014a.this.f12027D = j2;
                    C3014a c3014a = C3014a.this;
                    c3014a.m17014a(c3014a.f12031H);
                    C3014a.this.m17010E();
                }
                if (C3014a.this.f12029F != null) {
                    C3014a.this.f12029F.m15868c();
                }
                C3151e.m18175a(C3014a.this.f11979g, 0);
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: b */
            public void mo10516b(InterfaceC1919a interfaceC1919a) {
                C2528l.m13482c(C3014a.this.f11973a, "onPrepared: ");
                C3014a.this.f11974b.removeCallbacks(C3014a.this.f12036M);
                C3014a.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3014a.this.f11978f != null) {
                            C3014a.this.f11978f.mo10633b();
                        }
                    }
                });
                if (C3014a.this.f12029F != null) {
                    C3014a.this.f12029F.m15860a(C3014a.this.mo10657h(), C3014a.this.mo10663n());
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10514a(InterfaceC1919a interfaceC1919a, C1925a c1925a) {
                C2528l.m13490e(C3014a.this.f11973a, "onError: " + c1925a.m10533a() + "," + c1925a.m10535b() + "," + c1925a.m10536c());
                C3014a.this.f11974b.removeCallbacks(C3014a.this.f12036M);
                C3014a.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3014a.this.f11978f != null) {
                            C3014a.this.f11978f.mo10633b();
                        }
                        if (C3014a.this.f11998z != null) {
                            C3014a.this.f11998z.mo10670b(C3014a.this.f12033J, C1917a.m10499a(C3014a.this.f11980h, C3014a.this.f11967B));
                        }
                    }
                });
                C3014a.this.m17012a(c1925a);
                C3151e.m18175a(C3014a.this.f11979g, 6);
                if (C3014a.this.f12029F != null) {
                    C3014a.this.f12029F.m15859a(14);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10515a(InterfaceC1919a interfaceC1919a, boolean z) {
                C2528l.m13482c(C3014a.this.f11973a, "onSeekCompletion: " + z);
                C3014a.this.f11974b.removeCallbacks(C3014a.this.f12036M);
                C3014a.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3014a.this.f11978f != null) {
                            C3014a.this.f11978f.mo10633b();
                        }
                    }
                });
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: c */
            public void mo10518c(InterfaceC1919a interfaceC1919a) {
                C2528l.m13482c(C3014a.this.f11973a, "IVideoPlayerCallback onRelease: ");
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10510a(InterfaceC1919a interfaceC1919a, int i2, int i3) {
                C2528l.m13482c(C3014a.this.f11973a, "IVideoPlayerCallback onVideoSizeChanged: " + i2 + "x" + i3);
                C3014a.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3014a.this.m17080M()) {
                            if (!C2942o.m16150b(C3014a.this.f11979g) && C3014a.this.f11994v.f12004e != 4) {
                                if (C3014a.this.f11979g.mo16216A() != 3) {
                                    if (C3014a.this.f11979g.mo16216A() == 0) {
                                        C3014a.this.m17089Q();
                                        return;
                                    } else {
                                        C3014a.this.m17087P();
                                        return;
                                    }
                                }
                                C3014a.this.m17170g(true);
                                return;
                            }
                            C3014a.this.m17170g(true);
                            return;
                        }
                        C3014a.this.m17083N();
                    }
                });
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10511a(InterfaceC1919a interfaceC1919a, int i2, int i3, int i4) {
                C2528l.m13482c(C3014a.this.f11973a, "IVideoPlayerCallback onBufferStart: " + i2 + ", " + i3 + ", " + i4);
                C3014a.this.f11995w = true;
                C3014a.this.m17077K();
                C3014a.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3014a.this.f11978f != null) {
                            C3014a.this.f11978f.m17403q();
                        }
                    }
                });
                C3151e.m18175a(C3014a.this.f11979g, 3);
                if (C3014a.this.f12029F != null) {
                    C3014a.this.f12029F.m15859a(4);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10509a(InterfaceC1919a interfaceC1919a, int i2) {
                C2528l.m13482c(C3014a.this.f11973a, "IVideoPlayerCallback onBufferEnd: " + i2);
                C3014a.this.f11995w = false;
                C3014a.this.f11974b.removeCallbacks(C3014a.this.f12036M);
                C3014a.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3014a.this.f11978f != null) {
                            C3014a.this.f11978f.mo10633b();
                        }
                    }
                });
                C3151e.m18175a(C3014a.this.f11979g, 0);
                if (C3014a.this.f12029F != null) {
                    C3014a.this.f12029F.m15859a(5);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10513a(InterfaceC1919a interfaceC1919a, long j2, long j3) {
                if (Math.abs(j2 - C3014a.this.f11980h) < 50) {
                    return;
                }
                C3014a c3014a = C3014a.this;
                c3014a.m17014a(c3014a.f12031H);
                C3014a.this.m17102a(j2, j3);
                C2898a mo16321au = C3014a.this.f11979g.mo16321au();
                if (mo16321au != null && mo16321au.m15680a() != null) {
                    mo16321au.m15680a().m15803a(j2, j3, C3014a.this.f12029F);
                }
                if (!this.f12038b || j3 - j2 >= 500) {
                    return;
                }
                this.f12038b = false;
                mo10508a(interfaceC1919a);
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: d */
            public void mo10519d(InterfaceC1919a interfaceC1919a) {
                C2898a mo16321au = C3014a.this.f11979g.mo16321au();
                if (mo16321au != null && mo16321au.m15680a() != null) {
                    mo16321au.m15680a().m15812b(C3014a.this.f11980h);
                }
                C3151e.m18175a(C3014a.this.f11979g, 3);
                if (C3014a.this.f12029F != null) {
                    C3014a.this.f12029F.m15859a(0);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: e */
            public void mo10520e(InterfaceC1919a interfaceC1919a) {
                C3151e.m18175a(C3014a.this.f11979g, 0);
                if (C3014a.this.f12029F != null) {
                    C3014a.this.f12029F.m15859a(1);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.p254c.C3017d.b
            /* renamed from: a */
            public void mo17171a(int i2, int i3) {
                C3014a c3014a = C3014a.this;
                c3014a.m17019b(c3014a.f12031H);
                C3014a.this.f11994v.f6172d = C3014a.this.f11977e.m17177t();
                C3014a.this.m17008C();
                C3014a.this.f11991s.set(false);
                C3014a c3014a2 = C3014a.this;
                c3014a2.m17014a(c3014a2.f12031H);
            }
        };
        this.f12036M = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (C3014a.this.f11998z != null) {
                    C3014a.this.mo14701r();
                    C3014a.this.f11998z.mo10667a();
                }
            }
        };
        this.f12031H = c2729g;
        this.f12035L = abstractC2944q.mo16300aZ();
        if (abstractC2944q.mo16320at() && abstractC2944q.mo16321au() != null && this.f11996x != null) {
            if (this.f12029F == null) {
                this.f12029F = C2917f.m15839a();
            }
            this.f12029F.m15862a(this.f11996x, abstractC2944q.mo16321au().m15707n());
        }
        this.f11978f = new C3031e(context.getApplicationContext(), new TTVideoPlayLayoutForLiveLayout(context), true, 17, this.f11979g, this);
        this.f11978f.m17387a(this);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public boolean mo10643a(C1927c c1927c) {
        int mo16909q;
        View view;
        if (this.f11977e != null) {
            C2528l.m13490e(this.f11973a, "playVideoUrl: already invoked");
            return false;
        }
        C2528l.m13477b(this.f11973a, "video local url " + c1927c.m10605m());
        if (TextUtils.isEmpty(c1927c.m10605m())) {
            C2528l.m13490e(this.f11973a, "No video info");
            return false;
        }
        mo10646b(c1927c);
        c1927c.m10588c(1);
        this.f12028E = !c1927c.m10605m().startsWith("http");
        if (this.f12029F != null) {
            if (this.f11994v.f12004e == 1) {
                mo16909q = C2985o.m16727d().mo16895j(String.valueOf(this.f12035L));
            } else {
                mo16909q = C2985o.m16727d().mo16909q(String.valueOf(this.f12035L));
            }
            if (this.f11996x != null && (view = (View) this.f11996x.getParent()) != null) {
                try {
                    View findViewById = view.findViewById(C3174i.f13200l);
                    View findViewById2 = view.findViewById(520093757);
                    View findViewById3 = view.findViewById(C3174i.f13183bs);
                    this.f12029F.m15861a(findViewById, FriendlyObstructionPurpose.OTHER);
                    this.f12029F.m15861a(findViewById3, FriendlyObstructionPurpose.OTHER);
                    this.f12029F.m15861a(findViewById2, FriendlyObstructionPurpose.OTHER);
                } catch (Throwable unused) {
                }
            }
            this.f12029F.m15865a(mo16909q > 0, mo16909q / 1000.0f);
        }
        m17008C();
        if (c1927c.m10598g() > 0) {
            this.f11980h = c1927c.m10598g();
            this.f11981i = Math.max(this.f11981i, this.f11980h);
        }
        if (this.f11978f != null) {
            this.f11978f.mo10629a();
            this.f11978f.mo17374g();
            this.f11978f.m17394c(c1927c.m10593e(), c1927c.m10596f());
            this.f11978f.m17395c(this.f11996x);
        }
        this.f11977e = new C3017d();
        this.f11977e.mo10472a(this.f12030G);
        m17024s();
        this.f12033J = 0L;
        m17075J();
        return true;
    }

    /* renamed from: J */
    private void m17075J() {
        this.f11977e.m17176c(m17009D());
        this.f11977e.m10473a(this.f11994v);
        this.f12032I = System.currentTimeMillis();
        this.f11978f.m17393c(8);
        this.f11978f.m17393c(0);
        m17016a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (C3014a.this.f11977e == null) {
                    return;
                }
                C3014a.this.f12032I = System.currentTimeMillis();
                C3014a.this.f11978f.m17396d(0);
                C3014a.this.f11977e.m10475a(true, C3014a.this.f11980h, C3014a.this.f11987o);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m17077K() {
        int mo16847O;
        int i2 = this.f11994v.f12004e;
        if (i2 == 2 || i2 == 1) {
            mo16847O = C2985o.m16727d().mo16847O() * 1000;
        } else {
            mo16847O = i2 == 4 ? C2985o.m16727d().mo16893i(String.valueOf(this.f12035L)) : 5000;
        }
        this.f11974b.removeCallbacks(this.f12036M);
        this.f11974b.postDelayed(this.f12036M, mo16847O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m17079L() {
        if (this.f11978f == null) {
            return;
        }
        this.f11974b.removeCallbacks(this.f12036M);
        this.f11978f.mo10633b();
        this.f12033J = System.currentTimeMillis() - this.f12032I;
        if (!this.f12034K) {
            this.f12034K = true;
            m17102a(this.f11967B, this.f11967B);
            long j2 = this.f11967B;
            this.f11980h = j2;
            this.f11981i = j2;
            m17019b(this.f12031H);
        }
        if (this.f11998z != null) {
            this.f11998z.mo10668a(this.f12033J, C1917a.m10499a(this.f11980h, this.f11967B));
        }
        this.f11985m = true;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: b */
    public void mo10644b() {
        if (this.f11978f != null) {
            this.f11978f.mo10629a();
            this.f11978f.m17401o();
            this.f11978f.m17404r();
        }
        C2528l.m13479b(this.f11973a, "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.f11984l));
        if (this.f11977e != null) {
            if (this.f11977e.mo10484g()) {
                if (this.f11984l) {
                    if (C2922h.m15909v()) {
                        this.f11977e.m10477b(3);
                        this.f11977e.m10475a(false, this.f11977e.mo10494q(), this.f11987o);
                    } else {
                        m17026u();
                    }
                } else {
                    m17020b(this.f11968C);
                }
                C2528l.m13479b(this.f11973a, "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.f11984l));
            } else {
                this.f11977e.m10475a(false, this.f11980h, this.f11987o);
            }
        }
        if (this.f12034K || !this.f11991s.get()) {
            return;
        }
        m17006A();
        C2898a mo16321au = this.f11979g.mo16321au();
        if (mo16321au == null || mo16321au.m15680a() == null) {
            return;
        }
        mo16321au.m15680a().m15814c(mo10653e());
    }

    /* renamed from: G */
    public void m17167G() {
        if (this.f12034K || !this.f11991s.get()) {
            return;
        }
        m17006A();
        C2898a mo16321au = this.f11979g.mo16321au();
        if (mo16321au == null || mo16321au.m15680a() == null) {
            return;
        }
        mo16321au.m15680a().m15814c(mo10653e());
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: c */
    public void mo10648c() {
        if (this.f11977e == null) {
            return;
        }
        this.f11977e.m10489l();
        this.f11977e = null;
        if (this.f11978f != null) {
            this.f11978f.mo17376i();
        }
        this.f11974b.removeCallbacks(this.f12036M);
        this.f11974b.removeCallbacksAndMessages(null);
        C2917f c2917f = this.f12029F;
        if (c2917f != null) {
            c2917f.m15869d();
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10642a(boolean z, int i2) {
        mo10648c();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: d */
    public void mo10651d() {
        mo10648c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public boolean m17080M() {
        return this.f11979g.mo16312al() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m17083N() {
        try {
            if (m17168H() != null && this.f11977e != null && this.f11996x != null) {
                int width = this.f11996x.getWidth();
                int height = this.f11996x.getHeight();
                float d2 = this.f11977e.mo10481d();
                float e2 = this.f11977e.mo10482e();
                float f2 = width;
                float f3 = height;
                if (d2 / (f2 * 1.0f) <= e2 / (1.0f * f3)) {
                    f2 = (f3 / e2) * d2;
                } else {
                    f3 = (f2 / d2) * e2;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f2, (int) f3);
                layoutParams.addRule(13);
                if (m17168H() instanceof TextureView) {
                    ((TextureView) m17168H()).setLayoutParams(layoutParams);
                } else if (m17168H() instanceof SurfaceView) {
                    ((SurfaceView) m17168H()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            C2528l.m13483c(this.f11973a, "changeVideoSizeSupportInteraction error", th);
        }
    }

    /* renamed from: O */
    private boolean m17085O() {
        return m17168H() == null || this.f11977e == null || this.f11979g.mo16232I() != null || this.f11979g.mo16218B() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m17087P() {
        boolean z;
        try {
            C2528l.m13482c(this.f11973a, "changeVideoSize start.......slot=" + this.f11979g.mo16222D());
            if (m17085O()) {
                return;
            }
            C2528l.m13482c(this.f11973a, "changeVideoSize start check condition complete ... go ..");
            int[] m18380b = C3165ad.m18380b(C2985o.m16723a());
            boolean z2 = this.f11979g.mo16311ak() == 1;
            float f2 = m18380b[0];
            float f3 = m18380b[1];
            float d2 = this.f11977e.mo10481d();
            float e2 = this.f11977e.mo10482e();
            if (z2) {
                if (d2 > e2) {
                    C2528l.m13477b(this.f11973a, "Separate adaptation for landscape to portrait .....");
                    m17101a(f2, f3, d2, e2, true);
                    return;
                }
            } else if (d2 < e2) {
                C2528l.m13477b(this.f11973a, "Separate adaptation for portrait to landscape.....");
                m17101a(f2, f3, d2, e2, false);
                return;
            }
            float f4 = d2 / e2;
            float f5 = f2 / f3;
            C2528l.m13477b(this.f11973a, "screenHeight=" + f3 + ",screenWidth=" + f2);
            C2528l.m13477b(this.f11973a, "videoHeight=" + e2 + ",videoWidth=" + d2);
            C2528l.m13477b(this.f11973a, "video w/h,videoScale=" + f4 + ",screen  w/h .screenScale=" + f5 + ",VERTICAL_SCALE(9:16)=0.5625,HORIZONTAL_SCALE(16:9) =1.7777778");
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
            C2528l.m13482c(this.f11973a, "Width and height after adaptation：videoHeight=" + e2 + ",videoWidth=" + d2);
            if (z) {
                f2 = d2;
                f3 = e2;
            } else {
                C2528l.m13482c(this.f11973a, " Screen w/h == Video w/h and in other cases，use screen width and height，videoHeight=" + f3 + "，videoWidth=" + f2);
            }
            int i2 = (int) f2;
            int i3 = (int) f3;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i3);
            layoutParams.addRule(13);
            if (m17168H() != null) {
                if (m17168H() instanceof TextureView) {
                    ((TextureView) m17168H()).setLayoutParams(layoutParams);
                } else if (m17168H() instanceof SurfaceView) {
                    ((SurfaceView) m17168H()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.f11996x.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i3;
                    layoutParams2.width = i2;
                    this.f11996x.setLayoutParams(layoutParams2);
                }
            }
            C2528l.m13477b(this.f11973a, "changeVideoSize .... complete ... end !!!");
        } catch (Throwable th) {
            C2528l.m13483c(this.f11973a, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m17089Q() {
        try {
            if (m17168H() != null && this.f11977e != null) {
                boolean z = this.f11979g.mo16311ak() == 1;
                int[] m18380b = C3165ad.m18380b(C2985o.m16723a());
                m17101a(m18380b[0], m18380b[1], this.f11977e.mo10481d(), this.f11977e.mo10482e(), z);
                C2528l.m13477b(this.f11973a, "changeSize=end");
            }
        } catch (Throwable th) {
            C2528l.m13472a(this.f11973a, "changeSize error", th);
        }
    }

    /* renamed from: a */
    private void m17101a(float f2, float f3, float f4, float f5, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        try {
            C2528l.m13477b(this.f11973a, "sWh=" + f2 + "x" + f3 + ", vWH=" + f4 + "x" + f5 + ", " + z);
            if (f4 <= 0.0f || f5 <= 0.0f) {
                f4 = this.f11979g.mo16236K().m10545c();
                f5 = this.f11979g.mo16236K().m10542b();
            }
            if (f5 > 0.0f && f4 > 0.0f) {
                if (z) {
                    if (f4 < f5) {
                        return;
                    }
                    C2528l.m13477b(this.f11973a, "Vertical screen mode use video width compute scale value");
                    layoutParams = new RelativeLayout.LayoutParams((int) f2, (int) ((f5 * f2) / f4));
                } else {
                    if (f4 > f5) {
                        return;
                    }
                    C2528l.m13477b(this.f11973a, "Landscape screen mode use video height compute scale value");
                    layoutParams = new RelativeLayout.LayoutParams((int) ((f4 * f3) / f5), (int) f3);
                }
                layoutParams.addRule(13);
                if (m17168H() != null) {
                    if (m17168H() instanceof TextureView) {
                        ((TextureView) m17168H()).setLayoutParams(layoutParams);
                    } else if (m17168H() instanceof SurfaceView) {
                        ((SurfaceView) m17168H()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.f11996x.getLayoutParams();
                    if (!C2167b.m11554a(C2985o.m16723a()) || this.f11996x.getHeight() <= 0 || layoutParams2 == null) {
                        return;
                    }
                    layoutParams2.width = layoutParams.width;
                    layoutParams2.height = layoutParams.height;
                    this.f11996x.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            C2528l.m13472a(this.f11973a, "changeSize error", th);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a
    /* renamed from: a */
    public void mo10619a(InterfaceC1929b interfaceC1929b, View view) {
        if (this.f11977e == null) {
            return;
        }
        if (this.f11977e.mo10483f()) {
            mo10635a();
            this.f11978f.m17392b(true, false);
            this.f11978f.mo17373f();
        } else {
            if (!this.f11977e.mo10484g()) {
                if (this.f11978f != null) {
                    this.f11978f.m17395c(this.f11996x);
                }
                m17022d(this.f11980h);
                if (this.f11978f != null) {
                    this.f11978f.m17392b(false, false);
                    return;
                }
                return;
            }
            mo10644b();
            if (this.f11978f != null) {
                this.f11978f.m17392b(false, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17102a(final long j2, final long j3) {
        this.f11979g.mo16356c(j2);
        this.f11980h = j2;
        this.f11967B = j3;
        final int m10499a = C1917a.m10499a(j2, j3);
        this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.a.4
            @Override // java.lang.Runnable
            public void run() {
                C3014a.this.f11978f.mo17359a(j2, j3);
                C3014a.this.f11978f.mo17357a(m10499a);
                try {
                    if (C3014a.this.f11998z != null) {
                        C3014a.this.f11998z.mo10669a(j2, j3);
                    }
                } catch (Throwable th) {
                    C2528l.m13483c(C3014a.this.f11973a, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    /* renamed from: H */
    public InterfaceC1937b m17168H() {
        if (this.f11978f != null) {
            return this.f11978f.m17399m();
        }
        return null;
    }

    /* renamed from: I */
    public void m17169I() {
        C2917f c2917f = this.f12029F;
        if (c2917f != null) {
            c2917f.m15859a(2);
        }
    }
}
