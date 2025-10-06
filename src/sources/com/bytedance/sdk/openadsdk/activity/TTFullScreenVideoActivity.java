package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.apiImpl.p218b.InterfaceC2671b;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.p238b.C2806h;
import com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2826b;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2988r;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p225d.p226a.C2711a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2726o;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes2.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {

    /* renamed from: l */
    private static InterfaceC2671b f8946l;

    /* renamed from: k */
    private InterfaceC2671b f8947k;

    /* renamed from: m */
    private boolean f8948m;

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: c */
    public void mo13790c(int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: o */
    public boolean mo13768o() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        f8946l = this.f8947k;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f8925b == null || AbstractC2944q.m16212c(this.f8925b.f10094a)) {
            return;
        }
        C1926b mo16236K = this.f8925b.f10094a.mo16236K();
        if (mo16236K == null) {
            C1926b c1926b = new C1926b();
            c1926b.m10538a(10.0d);
            this.f8925b.f10094a.mo16258a(c1926b);
        } else if (mo16236K.m10554f() <= 0.0d) {
            mo16236K.m10538a(10.0d);
        }
    }

    /* renamed from: a */
    private void m13784a(final String str) {
        C3162aa.m18259c(new AbstractRunnableC2513h("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.m13749a(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.f8925b.f10096c, str);
                } catch (Throwable th) {
                    C2528l.m13471a("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: a */
    protected void mo13751a(Intent intent) {
        super.mo13751a(intent);
        this.f8925b.f10110q = intent.getBooleanExtra("is_verity_playable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: a */
    public void mo13752a(Bundle bundle) {
        if (!C3136b.m18071c()) {
            this.f8947k = C2989s.m16792a().m16800d();
        }
        if (this.f8947k != null || bundle == null) {
            return;
        }
        this.f8947k = f8946l;
        f8946l = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: n */
    protected void mo13767n() {
        View m15381j = this.f8925b.f10088T.m15381j();
        if (m15381j != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
                /* JADX WARN: Removed duplicated region for block: B:16:0x00b7 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:17:0x00b8  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r4) {
                    /*
                        r3 = this;
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.component.reward.a.m r4 = r4.f10085Q
                        boolean r4 = r4.m15019w()
                        if (r4 == 0) goto L3a
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        java.util.concurrent.atomic.AtomicBoolean r4 = r4.f10114u
                        boolean r4 = r4.get()
                        if (r4 == 0) goto L3a
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.component.reward.a.m r4 = r4.f10085Q
                        r4.m14977G()
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.component.reward.view.e r4 = r4.f10088T
                        r0 = 8
                        r4.m15377f(r0)
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.component.utils.x r4 = r4.f10092X
                        r0 = 600(0x258, float:8.41E-43)
                        r1 = 5000(0x1388, double:2.4703E-320)
                        r4.sendEmptyMessageDelayed(r0, r1)
                        return
                    L3a:
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.core.model.q r4 = r4.f10094a
                        boolean r4 = r4.mo16341bh()
                        if (r4 == 0) goto Lb4
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.core.model.q r4 = r4.f10094a
                        boolean r4 = r4.mo16320at()
                        if (r4 == 0) goto L6f
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.component.reward.a.e r4 = r4.f10087S
                        if (r4 == 0) goto Lb4
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.core.model.q r4 = r4.f10094a
                        r0 = 2
                        r4.mo16225E(r0)
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.component.reward.a.e r4 = r4.f10087S
                        boolean r4 = r4.m14746e()
                        goto Lb5
                    L6f:
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.core.model.q r4 = r4.f10094a
                        int r4 = r4.mo16338be()
                        if (r4 != 0) goto Lb4
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.component.reward.a.m r4 = r4.f10085Q
                        boolean r4 = r4.m15011o()
                        if (r4 != 0) goto Lb4
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.core.model.q r4 = r4.f10094a
                        r0 = 11
                        r4.mo16225E(r0)
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.component.reward.a.m r4 = r4.f10085Q
                        boolean r4 = r4.m15000d()
                        if (r4 == 0) goto La9
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.core.model.q r4 = r4.f10094a
                        r0 = 12
                        r4.mo16225E(r0)
                    La9:
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this     // Catch: java.lang.Exception -> Lb4
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b     // Catch: java.lang.Exception -> Lb4
                        com.bytedance.sdk.openadsdk.component.reward.view.e r4 = r4.f10088T     // Catch: java.lang.Exception -> Lb4
                        r4.m15389r()     // Catch: java.lang.Exception -> Lb4
                        r4 = 1
                        goto Lb5
                    Lb4:
                        r4 = 0
                    Lb5:
                        if (r4 == 0) goto Lb8
                        return
                    Lb8:
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.component.reward.a.m r4 = r4.f10085Q
                        r4.m15021y()
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r4.f8925b
                        com.bytedance.sdk.openadsdk.component.reward.a.h r4 = r4.f10080L
                        r4.m14822f()
                        com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity r4 = com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.this
                        r4.finish()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.ViewOnClickListenerC25762.onClick(android.view.View):void");
                }
            };
            m15381j.setOnClickListener(onClickListener);
            m15381j.setTag(m15381j.getId(), onClickListener);
        }
        this.f8925b.f10086R.m14840a(new InterfaceC2826b() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2826b
            /* renamed from: a */
            public void mo13792a(View view) {
                if (C2947t.m16461c(TTFullScreenVideoActivity.this.f8925b.f10094a) && (C2947t.m16469k(TTFullScreenVideoActivity.this.f8925b.f10094a) || TTFullScreenVideoActivity.this.f8925b.f10114u.get())) {
                    TTFullScreenVideoActivity.this.f8925b.f10085Q.m15003g();
                    return;
                }
                if (C2947t.m16469k(TTFullScreenVideoActivity.this.f8925b.f10094a) || (C2942o.m16148a(TTFullScreenVideoActivity.this.f8925b.f10094a) && !TTFullScreenVideoActivity.this.f8925b.f10069A.get())) {
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                if (TTFullScreenVideoActivity.this.f8925b.f10094a.mo16342bi()) {
                    if (TTFullScreenVideoActivity.this.f8925b.f10088T.m15382k() != null) {
                        TTFullScreenVideoActivity.this.f8925b.f10094a.mo16225E(2);
                        TTFullScreenVideoActivity.this.f8925b.f10088T.m15389r();
                        return;
                    }
                    return;
                }
                if (!TTFullScreenVideoActivity.this.f8925b.f10095b && TTFullScreenVideoActivity.this.f8925b.f10094a.mo16341bh() && !TTFullScreenVideoActivity.this.f8925b.f10094a.mo16320at()) {
                    TTFullScreenVideoActivity.this.f8925b.f10094a.mo16225E(13);
                    try {
                        TTFullScreenVideoActivity.this.f8925b.f10088T.m15389r();
                        return;
                    } catch (Exception unused) {
                    }
                }
                C2726o.a aVar = new C2726o.a();
                aVar.m14353a(TTFullScreenVideoActivity.this.f8925b.f10075G.m14901g());
                aVar.m14361c(TTFullScreenVideoActivity.this.f8925b.f10075G.m14913s());
                aVar.m14358b(TTFullScreenVideoActivity.this.f8925b.f10075G.m14905k());
                aVar.m14360c(3);
                aVar.m14363d(TTFullScreenVideoActivity.this.f8925b.f10075G.m14912r());
                C2711a.m14286a(TTFullScreenVideoActivity.this.f8925b.f10075G.m14894c(), aVar, TTFullScreenVideoActivity.this.f8925b.f10075G.m14878a());
                C2988r.m16781c(TTFullScreenVideoActivity.this.f8925b.f10108o);
                TTFullScreenVideoActivity.this.f8925b.f10075G.m14885a("skip");
                TTFullScreenVideoActivity.this.f8925b.f10086R.m14850d(false);
                if (TTFullScreenVideoActivity.this.f8925b.f10095b) {
                    TTFullScreenVideoActivity.this.m13753a(true, 4);
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
                if (TTFullScreenVideoActivity.this.f8925b.f10094a != null && TTFullScreenVideoActivity.this.f8925b.f10094a.mo16321au() != null && TTFullScreenVideoActivity.this.f8925b.f10075G != null) {
                    TTFullScreenVideoActivity.this.f8925b.f10094a.mo16321au().m15680a().m15820f(TTFullScreenVideoActivity.this.f8925b.f10075G.m14901g());
                    TTFullScreenVideoActivity.this.f8925b.f10094a.mo16321au().m15680a().m15818e(TTFullScreenVideoActivity.this.f8925b.f10075G.m14901g());
                }
                C3151e.m18175a(TTFullScreenVideoActivity.this.f8925b.f10094a, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2826b
            /* renamed from: b */
            public void mo13793b(View view) {
                TTFullScreenVideoActivity.this.f8925b.f10097d = !TTFullScreenVideoActivity.this.f8925b.f10097d;
                if (TTFullScreenVideoActivity.this.f8926c != null && TTFullScreenVideoActivity.this.f8926c.mo15070d() != null) {
                    TTFullScreenVideoActivity.this.f8926c.mo15070d().mo15093a(TTFullScreenVideoActivity.this.f8925b.f10097d);
                }
                TTFullScreenVideoActivity.this.f8925b.f10075G.m14892b(TTFullScreenVideoActivity.this.f8925b.f10097d);
                if (!C2947t.m16470l(TTFullScreenVideoActivity.this.f8925b.f10094a) || TTFullScreenVideoActivity.this.f8925b.f10114u.get()) {
                    if (C2947t.m16460b(TTFullScreenVideoActivity.this.f8925b.f10094a)) {
                        TTFullScreenVideoActivity.this.f8925b.f10083O.m17748a(TTFullScreenVideoActivity.this.f8925b.f10097d, true);
                    }
                    TTFullScreenVideoActivity.this.f8925b.f10085Q.m14999d(TTFullScreenVideoActivity.this.f8925b.f10097d);
                    if (TTFullScreenVideoActivity.this.f8925b.f10094a == null || TTFullScreenVideoActivity.this.f8925b.f10094a.mo16321au() == null || TTFullScreenVideoActivity.this.f8925b.f10094a.mo16321au().m15680a() == null || TTFullScreenVideoActivity.this.f8925b.f10075G == null) {
                        return;
                    }
                    if (TTFullScreenVideoActivity.this.f8925b.f10097d) {
                        TTFullScreenVideoActivity.this.f8925b.f10094a.mo16321au().m15680a().m15824h(TTFullScreenVideoActivity.this.f8925b.f10075G.m14901g());
                    } else {
                        TTFullScreenVideoActivity.this.f8925b.f10094a.mo16321au().m15680a().m15826i(TTFullScreenVideoActivity.this.f8925b.f10075G.m14901g());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2826b
            /* renamed from: c */
            public void mo13794c(View view) {
                TTFullScreenVideoActivity.this.f8925b.f10082N.m14728a(TTFullScreenVideoActivity.this.f8926c);
            }
        });
    }

    /* renamed from: a */
    public boolean mo13783a(long j2, boolean z) {
        C2729g c2729g = new C2729g();
        c2729g.m14374a(System.currentTimeMillis(), 1.0f);
        if (this.f8926c != null && (this.f8926c instanceof C2806h)) {
            this.f8925b.f10075G.m14881a(((C2806h) this.f8926c).m15136C(), c2729g);
        } else {
            this.f8925b.f10075G.m14881a(this.f8925b.f10088T.m15376f(), c2729g);
        }
        InterfaceC1930c.a aVar = new InterfaceC1930c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4

            /* renamed from: a */
            boolean f8953a;

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10668a(long j3, int i2) {
                if (this.f8953a) {
                    return;
                }
                this.f8953a = true;
                TTFullScreenVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                TTFullScreenVideoActivity.this.m13766m();
                TTFullScreenVideoActivity.this.f8925b.f10072D.set(true);
                if (TTFullScreenVideoActivity.this.f8925b.f10094a.mo16340bg()) {
                    TTFullScreenVideoActivity.this.f8925b.f10094a.mo16225E(1);
                    TTFullScreenVideoActivity.this.f8925b.f10088T.m15389r();
                }
                if (TTFullScreenVideoActivity.this.f8925b.f10094a.mo16398o() == 21 && !TTFullScreenVideoActivity.this.f8925b.f10094a.mo16361c()) {
                    TTFullScreenVideoActivity.this.f8925b.f10094a.mo16333b(true);
                    TTFullScreenVideoActivity.this.f8925b.f10088T.m15389r();
                }
                if (TTFullScreenVideoActivity.this.f8925b.f10095b) {
                    TTFullScreenVideoActivity.this.m13753a(false, 5);
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: b */
            public void mo10670b(long j3, int i2) {
                TTFullScreenVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                if (TTFullScreenVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTFullScreenVideoActivity.this.m13765l();
                    return;
                }
                TTFullScreenVideoActivity.this.f8925b.f10075G.m14907m();
                C2528l.m13487d("TTAD.FSVA", "fullscreen_interstitial_ad", "onError、、、、、、、、");
                if (TTFullScreenVideoActivity.this.f8925b.f10095b) {
                    TTFullScreenVideoActivity.this.m13754a(false, true, 3);
                    TTFullScreenVideoActivity.this.f8925b.f10075G.m14879a(!TTFullScreenVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0, 2);
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10667a() {
                TTFullScreenVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                TTFullScreenVideoActivity.this.m13766m();
                C2528l.m13473a("TTAD.FSVA", "fullscreen_interstitial_ad", "onTimeOut、、、、、、、、");
                if (TTFullScreenVideoActivity.this.f8925b.f10095b) {
                    TTFullScreenVideoActivity.this.m13754a(false, true, 6);
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
                TTFullScreenVideoActivity.this.f8925b.f10075G.m14879a(!TTFullScreenVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0, !TTFullScreenVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0);
                TTFullScreenVideoActivity.this.f8925b.f10075G.m14907m();
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10669a(long j3, long j4) {
                if (!TTFullScreenVideoActivity.this.f8925b.f10098e && TTFullScreenVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTFullScreenVideoActivity.this.f8925b.f10075G.m14909o();
                }
                if (TTFullScreenVideoActivity.this.f8925b.f10114u.get()) {
                    return;
                }
                TTFullScreenVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                if (j3 != TTFullScreenVideoActivity.this.f8925b.f10075G.m14902h()) {
                    TTFullScreenVideoActivity.this.m13766m();
                }
                TTFullScreenVideoActivity.this.f8925b.f10075G.m14880a(j3);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                long j5 = j3 / 1000;
                tTFullScreenVideoActivity.f8929f = (int) (tTFullScreenVideoActivity.f8925b.f10075G.m14874A() - j5);
                int i2 = (int) j5;
                if ((TTFullScreenVideoActivity.this.f8925b.f10073E.get() || TTFullScreenVideoActivity.this.f8925b.f10115v.get()) && TTFullScreenVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTFullScreenVideoActivity.this.f8925b.f10075G.m14909o();
                }
                TTFullScreenVideoActivity.this.m13789b(i2);
                if (TTFullScreenVideoActivity.this.f8929f >= 0) {
                    TTFullScreenVideoActivity.this.f8925b.f10086R.m14842a(String.valueOf(TTFullScreenVideoActivity.this.f8929f), null);
                }
            }
        };
        this.f8925b.f10075G.m14882a(aVar);
        if (this.f8925b.f10088T.f10683o != null) {
            this.f8925b.f10088T.f10683o.m16189a(aVar);
        }
        return this.f8925b.f10075G.m14889a(j2, z, null, this.f8926c);
    }

    /* renamed from: b */
    protected void m13789b(int i2) {
        int mo16909q = C2985o.m16727d().mo16909q(String.valueOf(this.f8925b.f10108o));
        if (mo16909q < 0) {
            mo16909q = 5;
        }
        if (!C2985o.m16727d().mo16888f(String.valueOf(this.f8925b.f10108o)) || (!AbstractC2944q.m16212c(this.f8925b.f10094a) && !this.f8925b.f10095b)) {
            if (i2 >= mo16909q) {
                if (!this.f8925b.f10109p) {
                    this.f8925b.m14716a(true);
                }
                mo13750a();
                return;
            }
            return;
        }
        if (!this.f8925b.f10109p) {
            this.f8925b.m14716a(true);
        }
        if (i2 <= mo16909q) {
            m13787d(mo16909q - i2);
            this.f8925b.f10086R.m14852e(false);
        } else {
            mo13750a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: a */
    protected void mo13750a() {
        if (!AbstractC2944q.m16212c(this.f8925b.f10094a) && !this.f8925b.f10095b) {
            this.f8925b.f10086R.m14842a(null, "X");
        } else {
            this.f8925b.f10086R.m14842a(null, TTAdDislikeToast.getSkipText());
        }
        this.f8925b.f10086R.m14852e(true);
    }

    /* renamed from: d */
    private void m13787d(int i2) {
        this.f8925b.f10086R.m14842a(null, new SpannableStringBuilder(String.format(C2535s.m13523a(C2985o.m16723a(), "tt_skip_ad_time_text"), Integer.valueOf(i2))));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    public void onRewardBarClick(View view) {
        if (this.f8925b.f10094a.mo16312al() != 100.0f) {
            this.f8948m = true;
        }
        if (C3136b.m18071c()) {
            m13784a("onAdVideoBarClick");
            return;
        }
        InterfaceC2671b interfaceC2671b = this.f8947k;
        if (interfaceC2671b != null) {
            interfaceC2671b.mo14024b();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: h */
    protected void mo13761h() {
        if (C3136b.m18071c()) {
            m13784a("onAdShow");
        } else {
            InterfaceC2671b interfaceC2671b = this.f8947k;
            if (interfaceC2671b != null) {
                interfaceC2671b.mo14023a();
            }
        }
        if (mo13769p()) {
            this.f8925b.f10078J.m15351j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: r */
    public void mo13791r() {
        if (C3136b.m18071c()) {
            m13784a("onAdVideoBarClick");
        } else {
            InterfaceC2671b interfaceC2671b = this.f8947k;
            if (interfaceC2671b != null) {
                interfaceC2671b.mo14024b();
            }
        }
        this.f8925b.f10094a.mo16345bl();
        this.f8925b.f10094a.mo16273a(true);
        if (AbstractC2944q.m16212c(this.f8925b.f10094a)) {
            C2703c.m14237b(this.f8925b.f10094a, this.f8925b.f10100g, this.f8925b.f10094a.mo16346bm());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void finish() {
        if (this.f8925b != null) {
            this.f8925b.f10077I.m14781b(this.f8925b.f10110q);
        }
        try {
            m13788s();
        } catch (Exception unused) {
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m13788s();
        if (C3136b.m18071c()) {
            m13784a("recycleRes");
        }
        this.f8947k = null;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        f8946l = null;
    }

    /* renamed from: s */
    private void m13788s() {
        if (this.f8930g) {
            return;
        }
        this.f8930g = true;
        if (C3136b.m18071c()) {
            m13784a("onAdClose");
            return;
        }
        InterfaceC2671b interfaceC2671b = this.f8947k;
        if (interfaceC2671b != null) {
            interfaceC2671b.mo14025c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.f8925b == null || !m13786b(this.f8925b.f10094a) || m13785a(this.f8925b.f10094a)) {
            return;
        }
        if (this.f8948m) {
            this.f8948m = false;
            finish();
        } else if (this.f8925b.f10085Q.m14975E()) {
            finish();
        }
    }

    /* renamed from: a */
    private boolean m13785a(AbstractC2944q abstractC2944q) {
        return abstractC2944q == null || abstractC2944q.mo16312al() == 100.0f;
    }

    /* renamed from: b */
    private boolean m13786b(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return false;
        }
        return C2985o.m16727d().mo16912r(String.valueOf(this.f8925b.f10108o));
    }
}
