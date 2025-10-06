package com.bytedance.sdk.openadsdk.activity;

import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.component.reward.p238b.C2806h;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import java.util.HashMap;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes2.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: f */
    protected void mo13759f() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: p */
    public boolean mo13769p() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: q */
    public boolean mo13770q() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: a */
    public boolean mo13783a(long j2, boolean z) {
        C2729g c2729g;
        if (this.f8925b.f10078J != null && this.f8925b.f10078J.m15336a() != null) {
            c2729g = this.f8925b.f10078J.m15336a().getAdShowTime();
        } else {
            c2729g = new C2729g();
        }
        if (this.f8926c != null && (this.f8926c instanceof C2806h) && !this.f8925b.f10102i) {
            this.f8925b.f10075G.m14881a(((C2806h) this.f8926c).m15136C(), c2729g);
        } else {
            this.f8925b.f10075G.m14881a(this.f8925b.f10078J.m15342b(), c2729g);
        }
        HashMap hashMap = new HashMap();
        if (this.f8925b.f10078J != null) {
            hashMap.put("dynamic_show_type", Integer.valueOf(this.f8925b.f10078J.m15350i()));
        }
        this.f8925b.f10075G.m14886a(hashMap);
        this.f8925b.f10075G.m14882a(new InterfaceC1930c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.1

            /* renamed from: a */
            boolean f8944a;

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10668a(long j3, int i2) {
                if (this.f8944a) {
                    return;
                }
                this.f8944a = true;
                TTFullScreenExpressVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                TTFullScreenExpressVideoActivity.this.m13766m();
                TTFullScreenExpressVideoActivity.this.f8925b.f10078J.m15343b(true);
                if (TTFullScreenExpressVideoActivity.this.f8925b.f10094a.mo16398o() == 21 && !TTFullScreenExpressVideoActivity.this.f8925b.f10094a.mo16361c()) {
                    TTFullScreenExpressVideoActivity.this.f8925b.f10094a.mo16333b(true);
                    TTFullScreenExpressVideoActivity.this.f8925b.f10088T.m15389r();
                }
                if (TTFullScreenExpressVideoActivity.this.f8925b.f10095b) {
                    TTFullScreenExpressVideoActivity.this.m13753a(false, 5);
                    return;
                }
                if (AbstractC2944q.m16212c(TTFullScreenExpressVideoActivity.this.f8925b.f10094a)) {
                    TTFullScreenExpressVideoActivity.this.finish();
                    return;
                }
                if (TTFullScreenExpressVideoActivity.this.f8925b.f10078J == null || TTFullScreenExpressVideoActivity.this.f8925b.f10078J.m15336a() == null) {
                    return;
                }
                TTFullScreenExpressVideoActivity.this.f8925b.f10078J.m15336a().mo12046a("0", 0, 0, false);
                if (TTFullScreenExpressVideoActivity.this.f8925b.f10078J.m15349h()) {
                    TTFullScreenExpressVideoActivity.this.f8925b.f10086R.m14842a("0", "X");
                    TTFullScreenExpressVideoActivity.this.f8925b.f10086R.m14852e(true);
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: b */
            public void mo10670b(long j3, int i2) {
                TTFullScreenExpressVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                if (TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTFullScreenExpressVideoActivity.this.m13765l();
                    return;
                }
                TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14907m();
                C2528l.m13487d("TTAD.FSEVA", "fullscreen_interstitial_ad", "onError、、、、、、、、");
                TTFullScreenExpressVideoActivity.this.f8925b.f10078J.m15341a(true);
                if (TTFullScreenExpressVideoActivity.this.f8925b.f10095b) {
                    TTFullScreenExpressVideoActivity.this.m13753a(false, 3);
                    TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14879a(!TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0, 2);
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10667a() {
                TTFullScreenExpressVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                TTFullScreenExpressVideoActivity.this.m13766m();
                C2528l.m13473a("TTAD.FSEVA", "fullscreen_interstitial_ad", "onTimeOut、、、、、、、、");
                if (TTFullScreenExpressVideoActivity.this.f8925b.f10095b) {
                    TTFullScreenExpressVideoActivity.this.m13753a(false, 6);
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
                TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14879a(!TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0, !TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0);
                TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14907m();
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10669a(long j3, long j4) {
                if (!TTFullScreenExpressVideoActivity.this.f8925b.f10098e && TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14909o();
                }
                if (TTFullScreenExpressVideoActivity.this.f8925b.f10114u.get()) {
                    return;
                }
                TTFullScreenExpressVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                if (j3 != TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14902h()) {
                    TTFullScreenExpressVideoActivity.this.m13766m();
                }
                if (TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14880a(j3);
                    TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                    long j5 = j3 / 1000;
                    tTFullScreenExpressVideoActivity.f8929f = (int) (tTFullScreenExpressVideoActivity.f8925b.f10075G.m14874A() - j5);
                    int i2 = (int) j5;
                    if ((TTFullScreenExpressVideoActivity.this.f8925b.f10073E.get() || TTFullScreenExpressVideoActivity.this.f8925b.f10115v.get()) && TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14893b()) {
                        TTFullScreenExpressVideoActivity.this.f8925b.f10075G.m14909o();
                    }
                    if (TTFullScreenExpressVideoActivity.this.f8925b.f10078J != null && TTFullScreenExpressVideoActivity.this.f8925b.f10078J.m15336a() != null) {
                        TTFullScreenExpressVideoActivity.this.f8925b.f10078J.m15336a().mo12046a(String.valueOf(TTFullScreenExpressVideoActivity.this.f8929f), i2, 0, false);
                    }
                    if (TTFullScreenExpressVideoActivity.this.f8925b.f10078J.m15349h() || TTFullScreenExpressVideoActivity.this.f8925b.f10094a.mo16337bd()) {
                        TTFullScreenExpressVideoActivity.this.m13789b(i2);
                        if (TTFullScreenExpressVideoActivity.this.f8929f >= 0) {
                            TTFullScreenExpressVideoActivity.this.f8925b.f10086R.m14850d(true);
                            TTFullScreenExpressVideoActivity.this.f8925b.f10086R.m14842a(String.valueOf(TTFullScreenExpressVideoActivity.this.f8929f), null);
                        }
                    }
                }
            }
        });
        return this.f8925b.f10075G.m14889a(j2, z, hashMap, this.f8926c);
    }
}
