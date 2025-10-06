package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.work.WorkRequest;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.apiImpl.p220d.InterfaceC2674a;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2826b;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2987q;
import com.bytedance.sdk.openadsdk.core.C2988r;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.core.p246g.C2915d;
import com.bytedance.sdk.openadsdk.core.widget.DialogC3036a;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p225d.p226a.C2711a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2726o;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3183r;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes2.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {

    /* renamed from: n */
    private static String f9068n;

    /* renamed from: o */
    private static String f9069o;

    /* renamed from: p */
    private static String f9070p;

    /* renamed from: q */
    private static String f9071q;

    /* renamed from: r */
    private static String f9072r;

    /* renamed from: u */
    private static InterfaceC2674a f9073u;

    /* renamed from: k */
    protected int f9074k;

    /* renamed from: l */
    protected int f9075l;

    /* renamed from: m */
    protected InterfaceC2674a f9076m;

    /* renamed from: s */
    private String f9077s;

    /* renamed from: t */
    private String f9078t;

    /* renamed from: v */
    private final AtomicBoolean f9079v = new AtomicBoolean(false);

    /* renamed from: w */
    private int f9080w = -1;

    /* renamed from: x */
    private boolean f9081x;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: o */
    public boolean mo13768o() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        f9073u = this.f9076m;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (f9068n == null) {
                f9068n = C2535s.m13523a(this, "tt_reward_msg");
                f9069o = C2535s.m13523a(this, "tt_msgPlayable");
                f9070p = C2535s.m13523a(this, "tt_negtiveBtnBtnText");
                f9071q = C2535s.m13523a(this, "tt_postiveBtnText");
                f9072r = C2535s.m13523a(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            C2528l.m13490e("TTAD.RVA", th.getMessage());
        }
    }

    /* renamed from: a */
    protected void m13898a(String str) {
        m13891a(str, false, 0, "", 0, "");
    }

    protected void finalize() throws Throwable {
        super.finalize();
        f9073u = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13891a(final String str, final boolean z, final int i2, final String str2, final int i3, final String str3) {
        C3162aa.m18259c(new AbstractRunnableC2513h("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.m13749a(0).executeRewardVideoCallback(TTRewardVideoActivity.this.f8925b.f10096c, str, z, i2, str2, i3, str3);
                } catch (Throwable th) {
                    C2528l.m13471a("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: a */
    public void mo13752a(Bundle bundle) {
        if (!C3136b.m18071c()) {
            this.f9076m = C2989s.m16792a().m16799c();
        }
        if (this.f9076m != null || bundle == null) {
            return;
        }
        this.f9076m = f9073u;
        f9073u = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: a */
    protected void mo13750a() {
        this.f8925b.f10086R.m14842a(null, TTAdDislikeToast.getSkipText());
        this.f8925b.f10086R.m14852e(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: n */
    protected void mo13767n() {
        View m15381j = this.f8925b.f10088T.m15381j();
        if (m15381j != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
                /* JADX WARN: Removed duplicated region for block: B:16:0x00b8 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:17:0x00b9  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r4) {
                    /*
                        Method dump skipped, instructions count: 239
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.ViewOnClickListenerC26142.onClick(android.view.View):void");
                }
            };
            m15381j.setOnClickListener(onClickListener);
            m15381j.setTag(m15381j.getId(), onClickListener);
        }
        this.f8925b.f10086R.m14840a(new InterfaceC2826b() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2826b
            /* renamed from: a */
            public void mo13792a(View view) {
                if (TTRewardVideoActivity.this.f8925b.f10094a.mo16342bi()) {
                    if (TTRewardVideoActivity.this.f8925b.f10088T.m15382k() != null) {
                        TTRewardVideoActivity.this.f8925b.f10094a.mo16225E(2);
                        TTRewardVideoActivity.this.f8925b.f10088T.m15389r();
                        return;
                    }
                    return;
                }
                if (!TTRewardVideoActivity.this.f8925b.f10095b && TTRewardVideoActivity.this.f8925b.f10094a.mo16341bh() && !TTRewardVideoActivity.this.f8925b.f10094a.mo16320at()) {
                    TTRewardVideoActivity.this.f8925b.f10094a.mo16225E(13);
                    try {
                        TTRewardVideoActivity.this.f8925b.f10088T.m15389r();
                        return;
                    } catch (Exception unused) {
                    }
                }
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.m13892a(C2947t.m16469k(tTRewardVideoActivity.f8925b.f10094a), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2826b
            /* renamed from: b */
            public void mo13793b(View view) {
                if (TTRewardVideoActivity.this.f8926c != null && TTRewardVideoActivity.this.f8926c.mo15070d() != null) {
                    TTRewardVideoActivity.this.f8926c.mo15070d().mo15093a(TTRewardVideoActivity.this.f8925b.f10097d);
                }
                TTRewardVideoActivity.this.f8925b.f10097d = !TTRewardVideoActivity.this.f8925b.f10097d;
                C2528l.m13473a("TTAD.RVA", "rewarded_video", "will set is Mute " + TTRewardVideoActivity.this.f8925b.f10097d + " mLastVolume=" + TTRewardVideoActivity.this.f8925b.f10083O.m17745a());
                TTRewardVideoActivity.this.f8925b.f10075G.m14892b(TTRewardVideoActivity.this.f8925b.f10097d);
                if (!C2947t.m16470l(TTRewardVideoActivity.this.f8925b.f10094a) || TTRewardVideoActivity.this.f8925b.f10114u.get()) {
                    if (C2947t.m16460b(TTRewardVideoActivity.this.f8925b.f10094a)) {
                        TTRewardVideoActivity.this.f8925b.f10083O.m17748a(TTRewardVideoActivity.this.f8925b.f10097d, true);
                    }
                    TTRewardVideoActivity.this.f8925b.f10085Q.m14999d(TTRewardVideoActivity.this.f8925b.f10097d);
                    if (TTRewardVideoActivity.this.f8925b.f10094a == null || TTRewardVideoActivity.this.f8925b.f10094a.mo16321au() == null || TTRewardVideoActivity.this.f8925b.f10094a.mo16321au().m15680a() == null || TTRewardVideoActivity.this.f8925b.f10075G == null) {
                        return;
                    }
                    if (TTRewardVideoActivity.this.f8925b.f10097d) {
                        TTRewardVideoActivity.this.f8925b.f10094a.mo16321au().m15680a().m15824h(TTRewardVideoActivity.this.f8925b.f10075G.m14901g());
                    } else {
                        TTRewardVideoActivity.this.f8925b.f10094a.mo16321au().m15680a().m15826i(TTRewardVideoActivity.this.f8925b.f10075G.m14901g());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC2826b
            /* renamed from: c */
            public void mo13794c(View view) {
                TTRewardVideoActivity.this.f8925b.f10082N.m14728a(TTRewardVideoActivity.this.f8926c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13892a(final boolean z, boolean z2) {
        if (!z2 && this.f9081x && C2947t.m16461c(this.f8925b.f10094a)) {
            this.f8925b.f10085Q.m15003g();
            return;
        }
        if (!C2985o.m16727d().mo16892h(String.valueOf(this.f8925b.f10108o))) {
            if (!z2 && this.f8925b.f10114u.get() && C2947t.m16461c(this.f8925b.f10094a)) {
                this.f8925b.f10085Q.m15003g();
                return;
            } else if (z) {
                finish();
                return;
            } else {
                m13894t();
                return;
            }
        }
        if (this.f9079v.get()) {
            if (C2947t.m16461c(this.f8925b.f10094a)) {
                this.f8925b.f10085Q.m15003g();
                return;
            } else if (z) {
                finish();
                return;
            } else {
                m13894t();
                return;
            }
        }
        if (C2947t.m16461c(this.f8925b.f10094a) && this.f8925b.f10085Q.m15005i().getVisibility() == 0) {
            this.f8925b.f10085Q.m15003g();
            return;
        }
        this.f8925b.f10073E.set(true);
        this.f8925b.f10075G.m14909o();
        if (z) {
            this.f8925b.f10077I.m14802n();
        }
        final DialogC3036a dialogC3036a = new DialogC3036a(this);
        this.f8926c.f10355m = dialogC3036a;
        if (z) {
            this.f8926c.f10355m.m17441a(f9069o).m17442b(f9072r).m17443c(f9070p);
        } else {
            this.f8926c.f10355m.m17441a(f9068n).m17442b(f9071q).m17443c(f9070p);
        }
        this.f8926c.f10355m.m17440a(new DialogC3036a.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.DialogC3036a.a
            /* renamed from: a */
            public void mo13900a() {
                TTRewardVideoActivity.this.f8925b.f10075G.m14908n();
                if (z) {
                    TTRewardVideoActivity.this.f8925b.f10077I.m14771a(1000L);
                }
                dialogC3036a.dismiss();
                TTRewardVideoActivity.this.f8925b.f10073E.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.DialogC3036a.a
            /* renamed from: b */
            public void mo13901b() {
                dialogC3036a.dismiss();
                TTRewardVideoActivity.this.f9081x = true;
                TTRewardVideoActivity.this.f8925b.f10073E.set(false);
                TTRewardVideoActivity.this.f8925b.f10077I.m14793f(Integer.MAX_VALUE);
                if (!z) {
                    TTRewardVideoActivity.this.m13894t();
                } else if (C2947t.m16461c(TTRewardVideoActivity.this.f8925b.f10094a)) {
                    TTRewardVideoActivity.this.f8925b.f10085Q.m15003g();
                } else {
                    TTRewardVideoActivity.this.f8925b.f10080L.m14822f();
                    TTRewardVideoActivity.this.finish();
                }
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m13894t() {
        C2726o.a aVar = new C2726o.a();
        aVar.m14353a(this.f8925b.f10075G.m14901g());
        aVar.m14361c(this.f8925b.f10075G.m14913s());
        aVar.m14358b(this.f8925b.f10075G.m14905k());
        aVar.m14360c(3);
        aVar.m14363d(this.f8925b.f10075G.m14912r());
        C2711a.m14286a(this.f8925b.f10075G.m14894c(), aVar, this.f8925b.f10075G.m14878a());
        C2988r.m16781c(this.f8925b.f10108o);
        this.f8925b.f10075G.m14885a("skip");
        if (this.f8925b.f10095b) {
            m13753a(true, 4);
            if (C2942o.m16148a(this.f8925b.f10094a) && !this.f8925b.f10069A.get()) {
                finish();
            }
        } else {
            finish();
        }
        C2898a mo16321au = this.f8925b.f10094a.mo16321au();
        if (mo16321au != null) {
            C2915d m15680a = mo16321au.m15680a();
            long m14901g = this.f8925b.f10075G.m14901g();
            m15680a.m15820f(m14901g);
            m15680a.m15818e(m14901g);
        }
        C3151e.m18175a(this.f8925b.f10094a, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: a */
    protected void mo13751a(Intent intent) {
        super.mo13751a(intent);
        this.f9077s = intent.getStringExtra("media_extra");
        this.f9078t = intent.getStringExtra("user_id");
    }

    /* renamed from: a */
    public boolean mo13783a(long j2, boolean z) {
        C2729g c2729g = new C2729g();
        c2729g.m14374a(System.currentTimeMillis(), 1.0f);
        this.f8925b.f10075G.m14881a(this.f8925b.f10088T.m15376f(), c2729g);
        InterfaceC1930c.a aVar = new InterfaceC1930c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5

            /* renamed from: a */
            boolean f9094a;

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10668a(long j3, int i2) {
                if (this.f9094a) {
                    return;
                }
                this.f9094a = true;
                TTRewardVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                TTRewardVideoActivity.this.m13766m();
                TTRewardVideoActivity.this.m13899s();
                TTRewardVideoActivity.this.f8925b.f10072D.set(true);
                if (TTRewardVideoActivity.this.f8925b.f10094a.mo16340bg()) {
                    TTRewardVideoActivity.this.f8925b.f10094a.mo16225E(1);
                    TTRewardVideoActivity.this.f8925b.f10088T.m15389r();
                }
                if (TTRewardVideoActivity.this.f8925b.f10094a.mo16398o() == 21 && !TTRewardVideoActivity.this.f8925b.f10094a.mo16361c()) {
                    TTRewardVideoActivity.this.f8925b.f10094a.mo16333b(true);
                    TTRewardVideoActivity.this.f8925b.f10088T.m15389r();
                }
                TTRewardVideoActivity.this.f9075l = (int) (System.currentTimeMillis() / 1000);
                if (C2942o.m16152c(TTRewardVideoActivity.this.f8925b.f10094a) || C2942o.m16150b(TTRewardVideoActivity.this.f8925b.f10094a)) {
                    TTRewardVideoActivity.this.m13753a(false, 5);
                    return;
                }
                if (C2942o.m16148a(TTRewardVideoActivity.this.f8925b.f10094a) && !TTRewardVideoActivity.this.f8925b.f10069A.get()) {
                    TTRewardVideoActivity.this.f8925b.m14716a(true);
                    TTRewardVideoActivity.this.f8925b.f10086R.m14852e(true);
                } else if (TTRewardVideoActivity.this.f8925b.f10095b) {
                    TTRewardVideoActivity.this.m13753a(false, 5);
                } else {
                    TTRewardVideoActivity.this.finish();
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: b */
            public void mo10670b(long j3, int i2) {
                TTRewardVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                if (TTRewardVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTRewardVideoActivity.this.m13765l();
                    return;
                }
                TTRewardVideoActivity.this.f8925b.f10075G.m14907m();
                TTRewardVideoActivity.this.m13899s();
                if (TTRewardVideoActivity.this.f8925b.f10095b) {
                    TTRewardVideoActivity.this.m13754a(false, true, 3);
                } else {
                    TTRewardVideoActivity.this.finish();
                }
                TTRewardVideoActivity.this.f8925b.f10075G.m14879a(1 ^ (TTRewardVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0), 2);
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10667a() {
                TTRewardVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                TTRewardVideoActivity.this.m13766m();
                TTRewardVideoActivity.this.m13899s();
                if (TTRewardVideoActivity.this.f8925b.f10095b) {
                    TTRewardVideoActivity.this.m13754a(false, true, 6);
                } else {
                    TTRewardVideoActivity.this.finish();
                }
                TTRewardVideoActivity.this.f8925b.f10075G.m14879a(!TTRewardVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0, 1 ^ (TTRewardVideoActivity.this.f8925b.f10075G.m14920z() ? 1 : 0));
                TTRewardVideoActivity.this.f8925b.f10075G.m14907m();
            }

            @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
            /* renamed from: a */
            public void mo10669a(long j3, long j4) {
                if (!TTRewardVideoActivity.this.f8925b.f10098e && TTRewardVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTRewardVideoActivity.this.f8925b.f10075G.m14909o();
                }
                if (TTRewardVideoActivity.this.f8925b.f10114u.get()) {
                    return;
                }
                TTRewardVideoActivity.this.f8927d.removeMessages(IjkMediaCodecInfo.RANK_SECURE);
                if (j3 != TTRewardVideoActivity.this.f8925b.f10075G.m14902h()) {
                    TTRewardVideoActivity.this.m13766m();
                }
                TTRewardVideoActivity.this.f8925b.f10075G.m14880a(j3);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                long j5 = j3 / 1000;
                double d2 = j5;
                tTRewardVideoActivity.f8929f = (int) (tTRewardVideoActivity.f8925b.f10075G.m14874A() - d2);
                if (TTRewardVideoActivity.this.f8929f >= 0) {
                    TTRewardVideoActivity.this.f8925b.f10086R.m14842a(String.valueOf(TTRewardVideoActivity.this.f8929f), null);
                }
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                tTRewardVideoActivity2.f8929f = (int) (tTRewardVideoActivity2.f8925b.f10075G.m14874A() - d2);
                int i2 = (int) j5;
                int mo16895j = C2985o.m16727d().mo16895j(String.valueOf(TTRewardVideoActivity.this.f8925b.f10108o));
                boolean z2 = mo16895j >= 0;
                if ((TTRewardVideoActivity.this.f8925b.f10073E.get() || TTRewardVideoActivity.this.f8925b.f10115v.get()) && TTRewardVideoActivity.this.f8925b.f10075G.m14893b()) {
                    TTRewardVideoActivity.this.f8925b.f10075G.m14909o();
                }
                TTRewardVideoActivity.this.f8925b.f10088T.m15375e(i2);
                TTRewardVideoActivity.this.m13897a(j3, j4);
                if (TTRewardVideoActivity.this.f8929f > 0) {
                    TTRewardVideoActivity.this.f8925b.f10086R.m14850d(true);
                    if (z2 && i2 >= mo16895j) {
                        TTRewardVideoActivity.this.f8925b.m14716a(true);
                        TTRewardVideoActivity.this.f8925b.f10086R.m14842a(String.valueOf(TTRewardVideoActivity.this.f8929f), TTAdDislikeToast.getSkipText());
                        TTRewardVideoActivity.this.f8925b.f10086R.m14852e(true);
                        return;
                    }
                    TTRewardVideoActivity.this.f8925b.f10086R.m14842a(String.valueOf(TTRewardVideoActivity.this.f8929f), null);
                }
            }
        };
        this.f8925b.f10075G.m14882a(aVar);
        if (this.f8925b.f10088T.f10683o != null) {
            this.f8925b.f10088T.f10683o.m16189a(aVar);
        }
        boolean m14889a = this.f8925b.f10075G.m14889a(j2, z, null, this.f8926c);
        if (m14889a && !z) {
            this.f9074k = (int) (System.currentTimeMillis() / 1000);
        }
        return m14889a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    public void onRewardBarClick(View view) {
        if (C3136b.m18071c()) {
            m13898a("onAdVideoBarClick");
            return;
        }
        InterfaceC2674a interfaceC2674a = this.f9076m;
        if (interfaceC2674a != null) {
            interfaceC2674a.mo14034b();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: h */
    protected void mo13761h() {
        if (C3136b.m18071c()) {
            m13898a("onAdShow");
        } else {
            InterfaceC2674a interfaceC2674a = this.f9076m;
            if (interfaceC2674a != null) {
                interfaceC2674a.mo14032a();
            }
        }
        if (mo13769p()) {
            this.f8925b.f10078J.m15351j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3016c
    /* renamed from: i */
    public void mo13762i() {
        m13899s();
    }

    /* renamed from: s */
    protected void m13899s() {
        if (this.f9079v.get()) {
            return;
        }
        this.f9079v.set(true);
        boolean mo16906o = C2985o.m16727d().mo16906o(String.valueOf(this.f8925b.f10108o));
        C2528l.m13477b("TTAD.RVA", "verifyRewardVideo: dir=" + mo16906o);
        if (mo16906o) {
            if (C3136b.m18071c()) {
                m13891a("onRewardVerify", true, this.f8925b.f10094a.mo16413t(), this.f8925b.f10094a.mo16410s(), 0, "");
                return;
            } else {
                this.f8927d.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
                    @Override // java.lang.Runnable
                    public void run() {
                        if (TTRewardVideoActivity.this.f9076m != null) {
                            TTRewardVideoActivity.this.f9076m.mo14033a(true, TTRewardVideoActivity.this.f8925b.f10094a.mo16413t(), TTRewardVideoActivity.this.f8925b.f10094a.mo16410s(), 0, "");
                        }
                    }
                });
                return;
            }
        }
        C2985o.m16726c().mo16737a(m13895u(), new InterfaceC2986p.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.b
            /* renamed from: a */
            public void mo13902a(final int i2, final String str) {
                C2528l.m13477b("TTAD.RVA", "onError: " + i2 + ", " + str);
                if (C3136b.m18071c()) {
                    TTRewardVideoActivity.this.m13891a("onRewardVerify", false, 0, "", i2, str);
                } else {
                    TTRewardVideoActivity.this.f8927d.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TTRewardVideoActivity.this.f9076m != null) {
                                TTRewardVideoActivity.this.f9076m.mo14033a(false, 0, "", i2, str);
                            }
                        }
                    });
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2986p.b
            /* renamed from: a */
            public void mo13903a(final C2987q.b bVar) {
                C2528l.m13477b("TTAD.RVA", "onVerify: " + bVar.f11825b);
                final int m16501a = bVar.f11826c.m16501a();
                final String m16504b = bVar.f11826c.m16504b();
                if (C3136b.m18071c()) {
                    TTRewardVideoActivity.this.m13891a("onRewardVerify", bVar.f11825b, m16501a, m16504b, 0, "");
                } else {
                    TTRewardVideoActivity.this.f8927d.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TTRewardVideoActivity.this.f9076m != null) {
                                TTRewardVideoActivity.this.f9076m.mo14033a(bVar.f11825b, m16501a, m16504b, 0, "");
                            }
                        }
                    });
                }
            }
        });
    }

    /* renamed from: u */
    private JSONObject m13895u() {
        JSONObject jSONObject = new JSONObject();
        int m14914t = (int) this.f8925b.f10075G.m14914t();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.f8925b.f10094a.mo16410s());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.f8925b.f10094a.mo16413t());
            jSONObject.put("network", C2531o.m13509c(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int mo16230H = this.f8925b.f10094a.mo16230H();
            String str = "unKnow";
            if (mo16230H == 2) {
                str = C3164ac.m18289b();
            } else if (mo16230H == 1) {
                str = C3164ac.m18295c();
            }
            jSONObject.put("user_agent", str);
            jSONObject.put("extra", this.f8925b.f10094a.mo16292aR());
            jSONObject.put("media_extra", this.f9077s);
            jSONObject.put("video_duration", this.f8925b.f10094a.mo16236K().m10554f());
            jSONObject.put("play_start_ts", this.f9074k);
            jSONObject.put("play_end_ts", this.f9075l);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, m14914t);
            jSONObject.put("user_id", this.f9078t);
            jSONObject.put("trans_id", C3183r.m18451a().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            C2528l.m13483c("TTAD.RVA", "", th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: r */
    public void mo13791r() {
        if (C3136b.m18071c()) {
            m13898a("onAdVideoBarClick");
        } else {
            InterfaceC2674a interfaceC2674a = this.f9076m;
            if (interfaceC2674a != null) {
                interfaceC2674a.mo14034b();
            }
        }
        this.f8925b.f10094a.mo16345bl();
        this.f8925b.f10094a.mo16273a(true);
        if (AbstractC2944q.m16212c(this.f8925b.f10094a)) {
            C2703c.m14237b(this.f8925b.f10094a, this.f8925b.f10100g, this.f8925b.f10094a.mo16346bm());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: c */
    public void mo13790c(int i2) {
        if (i2 == 10000) {
            m13899s();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m13896v();
        if (C3136b.m18071c()) {
            m13898a("recycleRes");
        }
        this.f9076m = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void finish() {
        m13896v();
        super.finish();
    }

    /* renamed from: v */
    private void m13896v() {
        if (this.f8930g) {
            return;
        }
        this.f8930g = true;
        if (C3136b.m18071c()) {
            m13898a("onAdClose");
            return;
        }
        InterfaceC2674a interfaceC2674a = this.f9076m;
        if (interfaceC2674a != null) {
            interfaceC2674a.mo14035c();
        }
    }

    /* renamed from: a */
    protected void m13897a(long j2, long j3) {
        long j4 = j2 + (this.f8925b.f10101h * 1000);
        if (this.f9080w == -1) {
            this.f9080w = C2985o.m16727d().mo16927z(String.valueOf(this.f8925b.f10108o)).f11860f;
        }
        if (j3 <= 0) {
            return;
        }
        if (j3 >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS && j4 >= 27000) {
            C2528l.m13477b("TTAD.RVA", "try verify reward 1");
            m13899s();
        } else if ((j4 * 100) / j3 >= this.f9080w) {
            C2528l.m13477b("TTAD.RVA", "try verify reward 2");
            m13899s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        if (r8.f8925b.f10085Q.m15006j().m17596e() != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0034, code lost:
    
        if (((1.0d - (r8.f8929f / r8.f8925b.f10075G.m14874A())) * 100.0d) >= r0) goto L8;
     */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo13763j() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.settings.e r0 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()
            com.bytedance.sdk.openadsdk.component.reward.a.a r1 = r8.f8925b
            int r1 = r1.f10108o
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.a r0 = r0.mo16927z(r1)
            int r0 = r0.f11860f
            com.bytedance.sdk.openadsdk.component.reward.a.a r1 = r8.f8925b
            com.bytedance.sdk.openadsdk.core.model.q r1 = r1.f10094a
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.C2947t.m16470l(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3a
            com.bytedance.sdk.openadsdk.component.reward.a.a r1 = r8.f8925b
            com.bytedance.sdk.openadsdk.component.reward.a.l r1 = r1.f10075G
            double r4 = r1.m14874A()
            int r1 = r8.f8929f
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 < 0) goto L37
            goto L38
        L37:
            r2 = 0
        L38:
            r3 = r2
            goto L82
        L3a:
            com.bytedance.sdk.openadsdk.component.reward.a.a r1 = r8.f8925b
            com.bytedance.sdk.openadsdk.core.model.q r1 = r1.f10094a
            int r1 = r1.mo16317aq()
            com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r8.f8925b
            com.bytedance.sdk.openadsdk.component.reward.a.g r4 = r4.f10077I
            int r4 = r4.m14799k()
            float r4 = (float) r4
            float r1 = (float) r1
            float r4 = r4 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r4
            r4 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L5b
            r0 = 1
            goto L5c
        L5b:
            r0 = 0
        L5c:
            com.bytedance.sdk.openadsdk.core.settings.e r1 = com.bytedance.sdk.openadsdk.core.C2985o.m16727d()
            com.bytedance.sdk.openadsdk.component.reward.a.a r4 = r8.f8925b
            int r4 = r4.f10108o
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.mo16860a(r4)
            if (r1 != 0) goto L7f
            if (r0 == 0) goto L37
            com.bytedance.sdk.openadsdk.component.reward.a.a r0 = r8.f8925b
            com.bytedance.sdk.openadsdk.component.reward.a.m r0 = r0.f10085Q
            com.bytedance.sdk.openadsdk.core.x r0 = r0.m15006j()
            boolean r0 = r0.m17596e()
            if (r0 == 0) goto L37
            goto L38
        L7f:
            if (r1 != r2) goto L82
            r3 = r0
        L82:
            if (r3 == 0) goto L87
            r8.m13899s()
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.mo13763j():void");
    }
}
