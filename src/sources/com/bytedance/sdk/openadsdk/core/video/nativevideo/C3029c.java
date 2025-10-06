package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1925a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bykv.p106vk.openvk.component.video.api.renderview.InterfaceC1937b;
import com.bykv.p106vk.openvk.component.video.p107a.p120e.C1917a;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.component.utils.C2538v;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2984p;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.core.p246g.C2917f;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.EnumC2899a;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.p252a.AbstractC3009a;
import com.bytedance.sdk.openadsdk.core.video.p254c.C3017d;
import com.bytedance.sdk.openadsdk.layout.TTVideoDetailLayout;
import com.bytedance.sdk.openadsdk.layout.TTVideoPlayLayoutForLiveLayout;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p225d.p226a.C2711a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2726o;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: NativeVideoController.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.c */
/* loaded from: classes2.dex */
public class C3029c extends AbstractC3009a {

    /* renamed from: D */
    private long f12112D;

    /* renamed from: E */
    private long f12113E;

    /* renamed from: F */
    private final boolean f12114F;

    /* renamed from: G */
    private final String f12115G;

    /* renamed from: H */
    private final boolean f12116H;

    /* renamed from: I */
    private final boolean f12117I;

    /* renamed from: J */
    private boolean f12118J;

    /* renamed from: K */
    private WeakReference<InterfaceC1930c.d> f12119K;

    /* renamed from: L */
    private WeakReference<a> f12120L;

    /* renamed from: M */
    private int f12121M;

    /* renamed from: N */
    private int f12122N;

    /* renamed from: O */
    private C2729g f12123O;

    /* renamed from: P */
    private InterfaceC3028b f12124P;

    /* renamed from: Q */
    private final InterfaceC1919a.a f12125Q;

    /* renamed from: R */
    private int f12126R;

    /* renamed from: S */
    private final Runnable f12127S;

    /* renamed from: T */
    private final C2538v.a f12128T;

    /* renamed from: U */
    private int f12129U;

    /* renamed from: V */
    private boolean f12130V;

    /* compiled from: NativeVideoController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.c$a */
    public interface a {
        /* renamed from: a */
        void mo17218a(int i2);

        /* renamed from: f */
        void mo17221f();
    }

    /* renamed from: g */
    public void m17350g(boolean z) {
        this.f12118J = z;
    }

    /* renamed from: a */
    public void m17346a(final NativeVideoTsView.InterfaceC3025a interfaceC3025a) {
        if (!this.f11986n || this.f11978f == null) {
            return;
        }
        this.f11978f.m17389a(new NativeVideoTsView.InterfaceC3025a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.2
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.InterfaceC3025a
            /* renamed from: a */
            public void mo14078a(View view, int i2) {
                NativeVideoTsView.InterfaceC3025a interfaceC3025a2 = interfaceC3025a;
                if (interfaceC3025a2 != null) {
                    interfaceC3025a2.mo14078a(view, i2);
                }
            }
        });
    }

    /* renamed from: a */
    public void m17345a(PAGNativeAd pAGNativeAd) {
        if (!this.f11986n || this.f11978f == null) {
            return;
        }
        this.f11978f.m17388a(pAGNativeAd);
    }

    /* renamed from: a */
    public void m17344a(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return;
        }
        this.f12121M = i2;
        this.f12122N = i3;
        C2528l.m13477b(this.f11973a, "width=" + i2 + "height=" + i3);
    }

    /* renamed from: a */
    public void m17347a(InterfaceC3028b interfaceC3028b) {
        this.f12124P = interfaceC3028b;
    }

    /* renamed from: a */
    private void m17264a(Context context) {
        ViewGroup tTVideoDetailLayout;
        if (this.f11986n) {
            tTVideoDetailLayout = new TTVideoPlayLayoutForLiveLayout(context);
        } else {
            tTVideoDetailLayout = new TTVideoDetailLayout(context);
        }
        ViewGroup viewGroup = tTVideoDetailLayout;
        if (this.f11986n) {
            this.f11978f = new C3031e(context, viewGroup, true, 17, this.f11979g, this, m17028w());
        } else {
            this.f11978f = new C3030d(context, viewGroup, true, 17, this.f11979g, this, false);
        }
        this.f11978f.m17387a(this);
    }

    public C3029c(Context context, ViewGroup viewGroup, AbstractC2944q abstractC2944q, String str, boolean z, boolean z2, boolean z3, C2729g c2729g) {
        super(context, abstractC2944q, viewGroup);
        this.f12112D = 0L;
        this.f12113E = 0L;
        this.f12118J = true;
        this.f12121M = 0;
        this.f12122N = 0;
        this.f12125Q = new InterfaceC1919a.a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1
            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: b */
            public void mo10517b(InterfaceC1919a interfaceC1919a, int i2) {
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: c */
            public void mo10518c(InterfaceC1919a interfaceC1919a) {
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10508a(InterfaceC1919a interfaceC1919a) {
                C3029c.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C3029c.this.m17240H();
                        C3151e.m18175a(C3029c.this.f11979g, 5);
                        if (C3029c.this.f11966A != null) {
                            C3029c.this.f11966A.m15859a(9);
                        }
                    }
                });
                C3029c.this.m17021c(4);
                if (C3029c.this.f11979g.mo16321au() == null || C3029c.this.f11979g.mo16321au().m15680a() == null) {
                    return;
                }
                C3029c.this.f11979g.mo16321au().m15680a().m15816d(C3029c.this.f11980h);
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10512a(InterfaceC1919a interfaceC1919a, long j2) {
                C3029c.this.f11995w = false;
                C3029c.this.f11974b.removeCallbacks(C3029c.this.f12127S);
                C3029c.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3029c.this.f11978f != null) {
                            C3029c.this.f11978f.mo10633b();
                        }
                        if (!C3029c.this.f11986n || C3029c.this.f12120L == null || C3029c.this.f12120L.get() == null) {
                            return;
                        }
                        ((a) C3029c.this.f12120L.get()).mo17221f();
                    }
                });
                C3029c.this.m17010E();
                C3151e.m18175a(C3029c.this.f11979g, 0);
                if (C3029c.this.f11966A != null) {
                    C3029c.this.f11966A.m15868c();
                }
                C3029c c3029c = C3029c.this;
                c3029c.m17014a(c3029c.f12123O);
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: b */
            public void mo10516b(InterfaceC1919a interfaceC1919a) {
                C3029c.this.f11974b.removeCallbacks(C3029c.this.f12127S);
                C3029c.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3029c.this.f12119K != null && C3029c.this.f12119K.get() != null) {
                            ((InterfaceC1930c.d) C3029c.this.f12119K.get()).mo10678g_();
                        }
                        if (C3029c.this.f11978f != null) {
                            C3029c.this.f11978f.mo10633b();
                        }
                    }
                });
                if (!C3029c.this.f12114F) {
                    C3029c c3029c = C3029c.this;
                    c3029c.m17014a(c3029c.f12123O);
                }
                if (C3029c.this.f11966A != null) {
                    C3029c.this.f11966A.m15860a(C3029c.this.mo10657h(), C3029c.this.mo10663n());
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10514a(InterfaceC1919a interfaceC1919a, final C1925a c1925a) {
                C2528l.m13490e(C3029c.this.f11973a, "onError: " + c1925a.m10533a() + ", " + c1925a.m10535b() + ", " + c1925a.m10536c());
                C3029c.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        int m10533a = c1925a.m10533a();
                        int m10535b = c1925a.m10535b();
                        if (!C3029c.this.m17031z() || m10535b == -1004) {
                            if (C3029c.this.m17314c(m10533a, m10535b)) {
                                C2528l.m13490e(C3029c.this.f11973a, "Play video error，show result page、、、、、、、");
                                C3029c.this.f11978f.mo17363a(C3029c.this.f11979g, (WeakReference<Context>) null, false);
                                C3029c.this.mo10650c(true);
                                C3029c.this.mo10651d();
                            }
                            if (C3029c.this.f11978f != null) {
                                C3029c.this.f11978f.mo10633b();
                            }
                            if (C3029c.this.f11998z != null) {
                                C3029c.this.f11998z.mo10670b(C3029c.this.f12113E, C1917a.m10499a(C3029c.this.f11980h, C3029c.this.f11967B));
                            }
                            if (C3029c.this.f12119K == null || C3029c.this.f12119K.get() == null || C3029c.this.m17031z()) {
                                return;
                            }
                            ((InterfaceC1930c.d) C3029c.this.f12119K.get()).mo10677a(m10533a, m10535b);
                        }
                    }
                });
                C3029c.this.m17012a(c1925a);
                C2898a mo16321au = C3029c.this.f11979g.mo16321au();
                if (mo16321au != null && mo16321au.m15680a() != null) {
                    mo16321au.m15680a().m15804a(EnumC2899a.GENERAL_LINEAR_AD_ERROR);
                }
                C3151e.m18175a(C3029c.this.f11979g, 6);
                if (C3029c.this.f11966A != null) {
                    C3029c.this.f11966A.m15859a(14);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10515a(InterfaceC1919a interfaceC1919a, boolean z4) {
                C3029c.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3029c.this.f11978f != null) {
                            C3029c.this.f11978f.mo10633b();
                        }
                    }
                });
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10510a(InterfaceC1919a interfaceC1919a, int i2, int i3) {
                C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        C3029c.this.m17244J();
                    }
                });
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10511a(InterfaceC1919a interfaceC1919a, int i2, int i3, int i4) {
                C3029c.this.f11995w = true;
                C3029c.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C3029c.this.f11978f != null) {
                            C3029c.this.f11978f.m17403q();
                            C3029c.this.f11974b.postDelayed(C3029c.this.f12127S, 8000L);
                        }
                    }
                });
                C3151e.m18175a(C3029c.this.f11979g, 2);
                if (C3029c.this.f11966A != null) {
                    C3029c.this.f11966A.m15859a(4);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10509a(InterfaceC1919a interfaceC1919a, int i2) {
                C3029c.this.f11995w = false;
                C3029c.this.f11974b.removeCallbacks(C3029c.this.f12127S);
                C3029c.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        C3029c.this.f11978f.mo10633b();
                    }
                });
                C3151e.m18175a(C3029c.this.f11979g, 0);
                if (C3029c.this.f11966A != null) {
                    C3029c.this.f11966A.m15859a(5);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: a */
            public void mo10513a(InterfaceC1919a interfaceC1919a, final long j2, final long j3) {
                if (Math.abs(j2 - C3029c.this.f11980h) < 50) {
                    return;
                }
                C3029c c3029c = C3029c.this;
                c3029c.m17014a(c3029c.f12123O);
                C3029c.this.f11974b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        C3029c.this.m17263a(j2, j3);
                    }
                });
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: d */
            public void mo10519d(InterfaceC1919a interfaceC1919a) {
                C2898a mo16321au = C3029c.this.f11979g.mo16321au();
                if (mo16321au != null && mo16321au.m15680a() != null) {
                    mo16321au.m15680a().m15812b(C3029c.this.f11980h);
                }
                C3151e.m18175a(C3029c.this.f11979g, 3);
                if (C3029c.this.f11966A != null) {
                    C3029c.this.f11966A.m15859a(0);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a.a
            /* renamed from: e */
            public void mo10520e(InterfaceC1919a interfaceC1919a) {
                C2898a mo16321au = C3029c.this.f11979g.mo16321au();
                if (mo16321au != null && mo16321au.m15680a() != null) {
                    mo16321au.m15680a().m15814c(C3029c.this.f11980h);
                }
                if (C3029c.this.f11966A != null) {
                    C3029c.this.f11966A.m15859a(1);
                }
            }
        };
        this.f12126R = 0;
        this.f12127S = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.4
            @Override // java.lang.Runnable
            public void run() {
                if (C3029c.this.f11978f != null) {
                    C3029c.this.f11978f.mo17363a(C3029c.this.f11979g, (WeakReference<Context>) null, false);
                    C3029c.this.f11978f.mo10633b();
                    C3029c.this.mo10650c(true);
                    C2528l.m13490e(C3029c.this.f11973a, "Show result page after error.......showAdCard");
                }
            }
        };
        this.f12128T = new C2538v.a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.6
            @Override // com.bytedance.sdk.component.utils.C2538v.a
            /* renamed from: a */
            public void mo13560a(Context context2, Intent intent, boolean z4, final int i2) {
                C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C3029c.this.m17320f(i2);
                    }
                });
            }
        };
        this.f12130V = false;
        this.f12129U = C2531o.m13509c(context);
        mo10641a(z);
        this.f12115G = str;
        try {
            this.f12121M = viewGroup.getWidth();
            this.f12122N = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        m17264a(context);
        this.f12114F = true;
        this.f12116H = z2;
        this.f12117I = z3;
        if (c2729g != null) {
            this.f12123O = c2729g;
        }
    }

    /* renamed from: a */
    public C2917f m17343a(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.f11979g.mo16320at()) {
            return null;
        }
        if (this.f11966A == null) {
            this.f11966A = C2917f.m15839a();
        }
        this.f11966A.m15862a(view, this.f11979g.mo16321au().m15707n());
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    this.f11966A.m15861a((View) pair.first, pair.second == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) pair.second);
                }
            }
        }
        return this.f11966A;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p252a.AbstractC3009a, com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10639a(InterfaceC1930c.d dVar) {
        this.f12119K = new WeakReference<>(dVar);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public boolean mo10643a(C1927c c1927c) {
        if (this.f11977e != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty(c1927c.m10605m())) {
            C2528l.m13490e(this.f11973a, "[video] play video stop , because no video info");
            return false;
        }
        InterfaceC3028b interfaceC3028b = this.f12124P;
        if (interfaceC3028b != null) {
            interfaceC3028b.m17231a();
        }
        mo10650c(false);
        C2528l.m13477b(this.f11973a, "url is " + c1927c.m10605m());
        mo10646b(c1927c);
        m17008C();
        if (this.f11966A != null) {
            this.f11966A.m15865a(false, 0.0f);
        }
        if (!C2984p.m16708b(this.f12115G) || this.f11980h <= 0) {
            this.f11980h = c1927c.m10598g();
        }
        if (c1927c.m10598g() <= 0) {
            this.f11992t = false;
            this.f11991s.set(false);
        } else {
            this.f11980h = c1927c.m10598g();
            this.f11981i = Math.max(this.f11981i, this.f11980h);
        }
        if (this.f11978f != null) {
            this.f11978f.mo10629a();
            if (this.f12126R == 0) {
                this.f11978f.mo17374g();
            }
            this.f11978f.m17394c(c1927c.m10593e(), c1927c.m10596f());
            this.f11978f.m17395c(this.f11996x);
            this.f11978f.m17385a(c1927c.m10593e(), c1927c.m10596f());
        }
        if (this.f11977e == null) {
            this.f11977e = new C3017d();
            this.f11977e.mo10472a(this.f12125Q);
        }
        m17024s();
        this.f12113E = 0L;
        try {
            m17312c(c1927c);
            return true;
        } catch (Exception e2) {
            C2528l.m13490e(this.f11973a, "[video] invoke NativeVideoController#playVideo cause exception :" + e2);
            return false;
        }
    }

    /* renamed from: c */
    private void m17312c(C1927c c1927c) {
        C2528l.m13477b(this.f11973a, "[video] playVideo has invoke !");
        c1927c.m10588c(0);
        this.f11977e.m10473a(c1927c);
        this.f12112D = System.currentTimeMillis();
        this.f11978f.m17393c(8);
        this.f11978f.m17393c(0);
        m17016a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.c.3
            @Override // java.lang.Runnable
            public void run() {
                if (C3029c.this.f11977e == null) {
                    return;
                }
                C3029c.this.f12112D = System.currentTimeMillis();
                C3029c.this.f11978f.m17396d(0);
                C3029c.this.f11977e.m10475a(true, C3029c.this.f11980h, C3029c.this.f11987o);
            }
        });
        if (this.f11986n) {
            m17352r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public void m17240H() {
        this.f12126R++;
        if (this.f11978f == null) {
            return;
        }
        this.f11978f.mo10633b();
        if (this.f11998z != null) {
            this.f11998z.mo10668a(this.f12113E, C1917a.m10499a(this.f11980h, this.f11967B));
        }
        this.f12113E = System.currentTimeMillis() - this.f12112D;
        if (this.f12118J) {
            this.f11978f.mo17363a(this.f11979g, (WeakReference<Context>) null, true);
        }
        if (!this.f11992t) {
            this.f11992t = true;
            m17263a(this.f11967B, this.f11967B);
            long j2 = this.f11967B;
            this.f11980h = j2;
            this.f11981i = j2;
            m17019b(this.f12123O);
        }
        if (!this.f11986n && this.f11990r) {
            mo10627e(this.f11978f, null);
        }
        this.f11985m = true;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: b */
    public void mo10644b() {
        if (this.f11978f != null) {
            this.f11978f.mo10629a();
        }
        if (this.f11978f != null) {
            this.f11978f.m17404r();
        }
        m17242I();
    }

    /* renamed from: h */
    public void m17351h(boolean z) {
        if (this.f11978f != null) {
            this.f11978f.mo10629a();
        }
        if (this.f11978f != null && z) {
            this.f11978f.m17404r();
        }
        m17242I();
    }

    /* renamed from: I */
    private void m17242I() {
        C2528l.m13479b(this.f11973a, "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.f11984l));
        if (this.f11977e != null) {
            if (this.f11977e.mo10484g()) {
                if (this.f11984l) {
                    m17026u();
                } else {
                    m17020b(this.f11968C);
                }
                C2528l.m13479b(this.f11973a, "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.f11984l));
            } else {
                this.f11977e.m10475a(false, this.f11980h, this.f11987o);
            }
        }
        if (this.f11991s.get()) {
            m17006A();
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: c */
    public void mo10648c() {
        mo10642a(true, 3);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10642a(boolean z, int i2) {
        if (this.f11986n) {
            m17021c(1);
        }
        if (!this.f11992t && this.f11991s.get()) {
            if (z) {
                C2726o.a aVar = new C2726o.a();
                aVar.m14353a(mo10653e());
                aVar.m14361c(mo10657h());
                aVar.m14358b(mo10655f());
                aVar.m14360c(i2);
                aVar.m14363d(mo10656g());
                C2711a.m14286a(this.f11978f, aVar, this.f12123O);
                this.f11992t = false;
            } else {
                m17007B();
            }
        }
        mo10651d();
        if (this.f11966A != null) {
            this.f11966A.m15869d();
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: d */
    public void mo10651d() {
        if (this.f11977e != null) {
            this.f11977e.m10489l();
            this.f11977e = null;
        }
        if (this.f12118J) {
            if (!"embeded_ad".equals(this.f12115G)) {
                this.f11978f.mo17363a(this.f11979g, (WeakReference<Context>) null, true);
            } else {
                this.f11978f.m17406t();
            }
            this.f11974b.removeCallbacksAndMessages(null);
            this.f11983k.clear();
            if (this.f11986n) {
                m17341F();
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
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m17244J() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.video.nativevideo.C3029c.m17244J():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public InterfaceC1937b m17246K() {
        if (this.f11982j.getResources().getConfiguration().orientation != 1 || this.f11978f == null) {
            return null;
        }
        return this.f11978f.m17399m();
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
            m17351h(false);
            if (this.f11978f != null) {
                this.f11978f.m17392b(false, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17263a(long j2, long j3) {
        this.f11979g.mo16356c(j2);
        this.f11980h = j2;
        this.f11967B = j3;
        this.f11978f.mo17359a(j2, j3);
        this.f11978f.mo17357a(C1917a.m10499a(j2, j3));
        try {
            if (this.f11998z != null) {
                this.f11998z.mo10669a(j2, j3);
            }
        } catch (Throwable th) {
            C2528l.m13483c(this.f11973a, "onProgressUpdate error: ", th);
        }
        C2898a mo16321au = this.f11979g.mo16321au();
        if (mo16321au == null || mo16321au.m15680a() == null) {
            return;
        }
        mo16321au.m15680a().m15803a(j2, j3, this.f11966A);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p252a.AbstractC3009a
    /* renamed from: a */
    public void mo17013a(InterfaceC1929b interfaceC1929b, View view, boolean z) {
        m17023f(!this.f11990r);
        if (!(this.f11982j instanceof Activity)) {
            C2528l.m13477b(this.f11973a, "context is not activity, not support this function.");
            return;
        }
        if (this.f11978f != null) {
            this.f11978f.mo17367b(this.f11996x);
            this.f11978f.mo17370c(false);
        }
        m17011a(1);
        InterfaceC1930c.b bVar = this.f11997y != null ? this.f11997y.get() : null;
        if (bVar != null) {
            bVar.mo10671a(this.f11990r);
        }
    }

    /* renamed from: b */
    private boolean m17309b(int i2, int i3) {
        if (i3 == 0) {
            mo10635a();
            this.f11988p = true;
            if (this.f11978f != null) {
                this.f11978f.mo17363a(this.f11979g, (WeakReference<Context>) null, false);
            }
        }
        if (i3 != 4 && i3 != 0) {
            if (this.f11978f != null) {
                this.f11978f.mo10629a();
            }
            mo10635a();
            this.f11988p = true;
            this.f11989q = false;
            if (this.f11978f != null) {
                return this.f11978f.m17390a(i2, this.f11979g.mo16236K(), this.f12117I);
            }
        } else if (i3 == 4) {
            this.f11988p = false;
            if (this.f11978f != null) {
                this.f11978f.m17401o();
            }
        }
        return true;
    }

    /* renamed from: e */
    private void m17318e(int i2) {
        if (this.f12129U == i2) {
            return;
        }
        this.f12129U = i2;
        if (i2 != 4 && i2 != 0) {
            this.f11989q = false;
        }
        if (!this.f11989q && !mo10664o() && this.f12116H) {
            m17309b(2, i2);
        }
        WeakReference<a> weakReference = this.f12120L;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f12120L.get().mo17218a(this.f12129U);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m17320f(int i2) {
        m17318e(i2);
        if (i2 == 4) {
            this.f11988p = false;
        }
    }

    /* renamed from: d */
    public void m17349d(int i2) {
        m17318e(i2);
        if (i2 == 4) {
            this.f11988p = false;
            mo10644b();
        }
    }

    /* renamed from: r */
    public void m17352r() {
        if (this.f12130V || !this.f11993u) {
            return;
        }
        Context applicationContext = C2985o.m16723a().getApplicationContext();
        this.f12130V = true;
        C2538v.m13553a(this.f12128T, applicationContext);
    }

    /* renamed from: F */
    public void m17341F() {
        if (this.f12130V && this.f11993u) {
            this.f12130V = false;
            C2538v.m13552a(this.f12128T);
        }
    }

    /* renamed from: a */
    public void m17348a(a aVar) {
        this.f12120L = new WeakReference<>(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m17314c(int i2, int i3) {
        C2528l.m13477b(this.f11973a, "OnError - Error code: " + i2 + " Extra code: " + i3);
        boolean z = i2 == -1010 || i2 == -1007 || i2 == -1004 || i2 == -110 || i2 == 100 || i2 == 200;
        if (i3 == 1 || i3 == 700 || i3 == 800) {
            return true;
        }
        return z;
    }

    /* renamed from: G */
    public void m17342G() {
        if (this.f11966A != null) {
            this.f11966A.m15859a(13);
        }
    }
}
