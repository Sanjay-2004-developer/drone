package com.bytedance.sdk.openadsdk.activity;

import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import java.util.HashMap;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes2.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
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

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: a */
    public boolean mo13783a(long j2, boolean z) {
        C2729g c2729g;
        if (this.f8925b.f10078J != null && this.f8925b.f10078J.m15336a() != null) {
            c2729g = this.f8925b.f10078J.m15336a().getAdShowTime();
        } else {
            c2729g = new C2729g();
        }
        this.f8925b.f10075G.m14881a(this.f8925b.f10078J.m15342b(), c2729g);
        HashMap hashMap = new HashMap();
        if (this.f8925b.f10078J != null) {
            hashMap.put("dynamic_show_type", Integer.valueOf(this.f8925b.f10078J.m15350i()));
        }
        this.f8925b.f10075G.m14886a(hashMap);
        this.f8925b.f10075G.m14882a(new InterfaceC1930c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.1

            /* renamed from: a */
            boolean f9066a;

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10668a(long j3, int i2) {
                if (this.f9066a) {
                    return;
                }
                this.f9066a = true;
                TTRewardExpressVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                TTRewardExpressVideoActivity.this.m13766m();
                TTRewardExpressVideoActivity.this.f8925b.f10078J.m15343b(true);
                if (TTRewardExpressVideoActivity.this.f8925b.f10094a.mo16398o() == 21 && !TTRewardExpressVideoActivity.this.f8925b.f10094a.mo16361c()) {
                    TTRewardExpressVideoActivity.this.f8925b.f10094a.mo16333b(true);
                    TTRewardExpressVideoActivity.this.f8925b.f10088T.m15389r();
                }
                if (TTRewardExpressVideoActivity.this.f8925b.f10095b) {
                    TTRewardExpressVideoActivity.this.m13753a(false, 5);
                } else {
                    TTRewardExpressVideoActivity.this.finish();
                }
                TTRewardExpressVideoActivity.this.f9075l = (int) (System.currentTimeMillis() / 1000);
                TTRewardExpressVideoActivity.this.m13899s();
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: b */
            public void mo10670b(long j3, int i2) {
                TTRewardExpressVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                if (TTRewardExpressVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTRewardExpressVideoActivity.this.m13765l();
                    return;
                }
                TTRewardExpressVideoActivity.this.m13899s();
                TTRewardExpressVideoActivity.this.f8925b.f10075G.m14907m();
                if (TTRewardExpressVideoActivity.this.f8925b.f10095b) {
                    TTRewardExpressVideoActivity.this.m13753a(false, 3);
                } else {
                    TTRewardExpressVideoActivity.this.finish();
                }
                TTRewardExpressVideoActivity.this.f8925b.f10078J.m15341a(true);
                TTRewardExpressVideoActivity.this.f8925b.f10075G.m14879a(1 ^ (TTRewardExpressVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0), 2);
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10667a() {
                TTRewardExpressVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                TTRewardExpressVideoActivity.this.m13766m();
                TTRewardExpressVideoActivity.this.m13899s();
                if (TTRewardExpressVideoActivity.this.f8925b.f10095b) {
                    TTRewardExpressVideoActivity.this.m13753a(false, 6);
                } else {
                    TTRewardExpressVideoActivity.this.finish();
                }
                TTRewardExpressVideoActivity.this.f8925b.f10075G.m14879a(!TTRewardExpressVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0, !TTRewardExpressVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0);
                TTRewardExpressVideoActivity.this.f8925b.f10075G.m14907m();
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10669a(long j3, long j4) {
                if (!TTRewardExpressVideoActivity.this.f8925b.f10098e && TTRewardExpressVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTRewardExpressVideoActivity.this.f8925b.f10075G.m14909o();
                }
                if (TTRewardExpressVideoActivity.this.f8925b.f10114u.get()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                if (j3 != TTRewardExpressVideoActivity.this.f8925b.f10075G.m14902h()) {
                    TTRewardExpressVideoActivity.this.m13766m();
                }
                if (TTRewardExpressVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTRewardExpressVideoActivity.this.f8925b.f10075G.m14880a(j3);
                    int mo16895j = C2985o.m16727d().mo16895j(String.valueOf(TTRewardExpressVideoActivity.this.f8925b.f10108o));
                    boolean z2 = TTRewardExpressVideoActivity.this.f8925b.f10078J.m15349h() && mo16895j != -1 && mo16895j >= 0;
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                    long j5 = j3 / 1000;
                    tTRewardExpressVideoActivity.f8929f = (int) (tTRewardExpressVideoActivity.f8925b.f10075G.m14874A() - j5);
                    int i2 = (int) j5;
                    if ((TTRewardExpressVideoActivity.this.f8925b.f10073E.get() || TTRewardExpressVideoActivity.this.f8925b.f10115v.get()) && TTRewardExpressVideoActivity.this.f8925b.f10075G.m14893b()) {
                        TTRewardExpressVideoActivity.this.f8925b.f10075G.m14909o();
                    }
                    if (TTRewardExpressVideoActivity.this.f8929f >= 0) {
                        TTRewardExpressVideoActivity.this.f8925b.f10086R.m14842a(String.valueOf(TTRewardExpressVideoActivity.this.f8929f), null);
                    }
                    TTRewardExpressVideoActivity.this.f8925b.f10088T.m15375e(i2);
                    TTRewardExpressVideoActivity.this.m13897a(j3, j4);
                    if (TTRewardExpressVideoActivity.this.f8925b.f10078J != null && TTRewardExpressVideoActivity.this.f8925b.f10078J.m15336a() != null) {
                        TTRewardExpressVideoActivity.this.f8925b.f10078J.m15336a().mo12046a(String.valueOf(TTRewardExpressVideoActivity.this.f8929f), i2, 0, false);
                    }
                    if (TTRewardExpressVideoActivity.this.f8929f > 0) {
                        if (z2 && i2 >= mo16895j && TTRewardExpressVideoActivity.this.f8925b.f10094a.mo16398o() != 5) {
                            TTRewardExpressVideoActivity.this.f8925b.m14716a(true);
                            TTRewardExpressVideoActivity.this.f8925b.f10086R.m14842a(String.valueOf(TTRewardExpressVideoActivity.this.f8929f), TTAdDislikeToast.getSkipText());
                            TTRewardExpressVideoActivity.this.f8925b.f10086R.m14852e(true);
                            return;
                        }
                        TTRewardExpressVideoActivity.this.f8925b.f10086R.m14842a(String.valueOf(TTRewardExpressVideoActivity.this.f8929f), null);
                    }
                }
            }
        });
        boolean m14889a = this.f8925b.f10075G.m14889a(j2, z, hashMap, this.f8926c);
        if (m14889a && !z) {
            this.f9074k = (int) (System.currentTimeMillis() / 1000);
        }
        return m14889a;
    }
}
