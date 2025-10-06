package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.apiImpl.p219c.InterfaceC2673b;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.C2762a;
import com.bytedance.sdk.openadsdk.component.C2765b;
import com.bytedance.sdk.openadsdk.component.C2767c;
import com.bytedance.sdk.openadsdk.component.C2775f;
import com.bytedance.sdk.openadsdk.component.p232d.C2771a;
import com.bytedance.sdk.openadsdk.component.p234f.C2777b;
import com.bytedance.sdk.openadsdk.component.p236h.C2780a;
import com.bytedance.sdk.openadsdk.component.view.C2847a;
import com.bytedance.sdk.openadsdk.core.C2855b;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2988r;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p246g.C2915d;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3122a;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3167b;
import com.bytedance.sdk.openadsdk.utils.C3168c;
import com.ironsource.mediationsdk.testSuite.adBridge.C7123b;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements HandlerC2540x.a {

    /* renamed from: g */
    private static InterfaceC2673b f8885g;

    /* renamed from: A */
    private FrameLayout f8886A;

    /* renamed from: B */
    private boolean f8887B;

    /* renamed from: C */
    private C2767c f8888C;

    /* renamed from: i */
    private C2777b f8898i;

    /* renamed from: j */
    private ValueAnimator f8899j;

    /* renamed from: k */
    private TTAdDislikeDialog f8900k;

    /* renamed from: l */
    private TTAdDislikeToast f8901l;

    /* renamed from: o */
    private C2729g f8904o;

    /* renamed from: p */
    private float f8905p;

    /* renamed from: q */
    private float f8906q;

    /* renamed from: r */
    private boolean f8907r;

    /* renamed from: s */
    private int f8908s;

    /* renamed from: t */
    private String f8909t;

    /* renamed from: u */
    private AbstractC2944q f8910u;

    /* renamed from: v */
    private IListenerManager f8911v;

    /* renamed from: w */
    private InterfaceC2673b f8912w;

    /* renamed from: y */
    private int f8914y;

    /* renamed from: z */
    private int f8915z;

    /* renamed from: a */
    protected final AtomicBoolean f8891a = new AtomicBoolean(false);

    /* renamed from: b */
    protected final HandlerC2540x f8892b = new HandlerC2540x(Looper.getMainLooper(), this);

    /* renamed from: c */
    final AtomicBoolean f8893c = new AtomicBoolean(false);

    /* renamed from: d */
    final AtomicBoolean f8894d = new AtomicBoolean(false);

    /* renamed from: h */
    private final C2780a f8897h = new C2780a();

    /* renamed from: e */
    protected boolean f8895e = false;

    /* renamed from: m */
    private final AtomicBoolean f8902m = new AtomicBoolean(false);

    /* renamed from: n */
    private C3163ab f8903n = C3163ab.m18266b();

    /* renamed from: x */
    private final AtomicBoolean f8913x = new AtomicBoolean(false);

    /* renamed from: f */
    long f8896f = 0;

    /* renamed from: D */
    private final C2762a f8889D = new C2762a() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.1
        @Override // com.bytedance.sdk.openadsdk.component.C2762a, com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
        /* renamed from: b */
        public void mo10670b(long j2, int i2) {
            C2528l.m13473a("TTAppOpenAdActivity", "open_ad", "onError() called with: totalPlayTime = [" + j2 + "], percent = [" + i2 + C7198a.i.f17669e);
            TTAppOpenAdActivity.this.m13717s();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a, com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
        /* renamed from: a */
        public void mo10667a() {
            C2528l.m13473a("TTAppOpenAdActivity", "open_ad", "onTimeOut");
            TTAppOpenAdActivity.this.m13717s();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a, com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.a
        /* renamed from: a */
        public void mo10669a(long j2, long j3) {
            TTAppOpenAdActivity.this.f8897h.m14698a(j2);
            if (!TTAppOpenAdActivity.this.f8895e && TTAppOpenAdActivity.this.f8888C != null && TTAppOpenAdActivity.this.f8888C.m14595e() != null && TTAppOpenAdActivity.this.f8888C.m14595e().m14706b()) {
                TTAppOpenAdActivity.this.f8888C.m14595e().m14708d();
            }
            TTAppOpenAdActivity.this.m13702l();
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a, com.bytedance.sdk.openadsdk.component.p234f.InterfaceC2776a
        /* renamed from: a */
        public void mo13734a(View view) {
            TTAppOpenAdActivity.this.m13719t();
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a, com.bytedance.sdk.openadsdk.component.p234f.InterfaceC2776a
        /* renamed from: b */
        public void mo13736b(View view) {
            TTAppOpenAdActivity.this.m13726a();
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a, com.bytedance.sdk.openadsdk.component.p234f.InterfaceC2776a
        /* renamed from: b */
        public void mo13735b() {
            C2528l.m13473a("TTAppOpenAdActivity", "open_ad", "onCountDownFinish() called");
            if (C3136b.m18071c()) {
                TTAppOpenAdActivity.this.m13683a("onAdTimeOver");
            } else if (TTAppOpenAdActivity.this.f8912w != null) {
                TTAppOpenAdActivity.this.f8912w.mo14031d();
            }
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a, com.bytedance.sdk.openadsdk.component.p234f.InterfaceC2776a
        /* renamed from: a */
        public void mo13733a(int i2, int i3, boolean z) {
            if (TTAppOpenAdActivity.this.f8888C != null) {
                TTAppOpenAdActivity.this.f8888C.mo14573a(i2, i3, z);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a
        /* renamed from: c */
        public void mo13737c() {
            TTAppOpenAdActivity.this.m13691f();
            TTAppOpenAdActivity.this.f8903n.m18269d();
            TTAppOpenAdActivity.this.m13711p();
            if (TTAppOpenAdActivity.this.f8907r) {
                TTAppOpenAdActivity.this.m13700k();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a
        /* renamed from: d */
        public void mo13738d() {
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a
        /* renamed from: e */
        public void mo13739e() {
            TTAppOpenAdActivity.this.m13715r();
        }

        @Override // com.bytedance.sdk.openadsdk.component.C2762a
        /* renamed from: f */
        public void mo13740f() {
            TTAppOpenAdActivity.this.m13695h();
        }
    };

    /* renamed from: E */
    private final Runnable f8890E = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.4
        @Override // java.lang.Runnable
        public void run() {
            if (TTAppOpenAdActivity.this.f8902m.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.f8910u != null && TTAppOpenAdActivity.this.f8910u.mo16320at() && TTAppOpenAdActivity.this.f8910u.mo16321au() != null && TTAppOpenAdActivity.this.f8910u.mo16321au().m15680a() != null) {
                TTAppOpenAdActivity.this.f8910u.mo16321au().m15680a().m15802a(0L);
            }
            TTAppOpenAdActivity.this.f8904o = new C2729g();
            TTAppOpenAdActivity.this.f8904o.m14374a(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.f8903n.m18269d();
            if (TTAppOpenAdActivity.this.f8899j != null && !TTAppOpenAdActivity.this.f8899j.isStarted()) {
                TTAppOpenAdActivity.this.f8899j.start();
            }
            TTAppOpenAdActivity.this.m13713q();
            View findViewById = TTAppOpenAdActivity.this.findViewById(R.id.content);
            JSONObject jSONObject = new JSONObject();
            if (findViewById != null) {
                try {
                    jSONObject.put("width", findViewById.getWidth());
                    jSONObject.put("height", findViewById.getHeight());
                    jSONObject.put("alpha", findViewById.getAlpha());
                } catch (JSONException e2) {
                    Log.e("TTAppOpenAdActivity", "run: ", e2);
                    TTAppOpenAdActivity.this.finish();
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("root_view", jSONObject.toString());
            jSONObject2.put("ad_root", TTAppOpenAdActivity.this.f8914y);
            jSONObject2.put("openad_creative_type", TTAppOpenAdActivity.this.f8907r ? "video_normal_ad" : "image_normal_ad");
            if (C2847a.m15411c() == null) {
                jSONObject2.put("appicon_acquirefail", "1");
            }
            if (TTAppOpenAdActivity.this.f8887B || TTAppOpenAdActivity.this.f8910u.mo16322av()) {
                jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.m13708o());
            }
            jSONObject2.put("is_icon_only", TTAppOpenAdActivity.this.f8910u.mo16351br() ? 1 : 0);
            C2703c.m14226a(TTAppOpenAdActivity.this.f8910u, "open_ad", jSONObject2);
            C3151e.m18173a(TTAppOpenAdActivity.this.findViewById(R.id.content), TTAppOpenAdActivity.this.f8910u, TTAppOpenAdActivity.this.m13708o());
            TTAppOpenAdActivity.this.f8902m.set(true);
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2985o.m16724a(getApplicationContext());
        if (!m13686b(bundle)) {
            finish();
            return;
        }
        if (!C2926l.m15963e()) {
            finish();
            return;
        }
        this.f8907r = AbstractC2944q.m16212c(this.f8910u);
        C2528l.m13473a("TTAppOpenAdActivity", "open_ad", "onCreate: isVideo is " + this.f8907r);
        if (this.f8907r) {
            this.f8897h.m14697a((float) this.f8910u.mo16236K().m10554f());
        } else {
            this.f8897h.m14697a(C2985o.m16727d().mo16917u(String.valueOf(this.f8908s)));
        }
        C2777b c2777b = new C2777b(this.f8897h);
        this.f8898i = c2777b;
        c2777b.m14665a(this.f8889D);
        m13692g();
        FrameLayout frameLayout = new FrameLayout(this);
        this.f8886A = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        try {
            setContentView(this.f8886A);
            this.f8886A.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        int mo16425x = TTAppOpenAdActivity.this.f8910u.mo16425x();
                        TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
                        tTAppOpenAdActivity.f8887B = tTAppOpenAdActivity.f8910u != null && TTAppOpenAdActivity.this.f8910u.mo16416u() == 2 && mo16425x == 3;
                        if (TTAppOpenAdActivity.this.f8887B) {
                            TTAppOpenAdActivity tTAppOpenAdActivity2 = TTAppOpenAdActivity.this;
                            TTAppOpenAdActivity tTAppOpenAdActivity3 = TTAppOpenAdActivity.this;
                            tTAppOpenAdActivity2.f8888C = new C2765b(tTAppOpenAdActivity3, tTAppOpenAdActivity3.f8910u, TTAppOpenAdActivity.this.f8886A, TTAppOpenAdActivity.this.f8889D, TTAppOpenAdActivity.this.f8915z, TTAppOpenAdActivity.this.f8907r, TTAppOpenAdActivity.this.f8897h);
                        } else {
                            TTAppOpenAdActivity tTAppOpenAdActivity4 = TTAppOpenAdActivity.this;
                            TTAppOpenAdActivity tTAppOpenAdActivity5 = TTAppOpenAdActivity.this;
                            tTAppOpenAdActivity4.f8888C = new C2767c(tTAppOpenAdActivity5, tTAppOpenAdActivity5.f8910u, TTAppOpenAdActivity.this.f8886A, TTAppOpenAdActivity.this.f8889D, TTAppOpenAdActivity.this.f8915z, TTAppOpenAdActivity.this.f8907r, TTAppOpenAdActivity.this.f8897h);
                            TTAppOpenAdActivity.this.f8888C.m14591a(TTAppOpenAdActivity.this.f8906q, TTAppOpenAdActivity.this.f8905p);
                        }
                        TTAppOpenAdActivity.this.f8888C.mo14574a((ViewGroup) TTAppOpenAdActivity.this.f8886A);
                        TTAppOpenAdActivity.this.f8888C.mo14572a();
                        TTAppOpenAdActivity.this.f8888C.mo14575b();
                    } catch (Throwable th) {
                        TTAppOpenAdActivity.this.finish();
                        C2528l.m13490e("TTAppOpenAdActivity", th.getMessage());
                    }
                }
            });
        } catch (Throwable unused) {
            C2703c.m14233b();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m13691f() {
        Log.d("TTAppOpenAdActivity", "startCountDownTimer() called");
        this.f8898i.m14667b(C2985o.m16727d().mo16915t(String.valueOf(this.f8908s)));
        this.f8898i.m14663a(this.f8897h.m14696a());
        this.f8899j = this.f8898i.m14666b();
        this.f8898i.m14664a(0);
    }

    /* renamed from: g */
    private void m13692g() {
        if (26 == Build.VERSION.SDK_INT) {
            if (getResources().getConfiguration().orientation == 1) {
                this.f8915z = 1;
            } else {
                this.f8915z = 2;
            }
        } else {
            this.f8915z = this.f8910u.mo16311ak();
        }
        m13695h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m13695h() {
        int min;
        int max;
        C2528l.m13473a("TTAppOpenAdActivity", "open_ad", "changeScreenOrientation: mOrientation=" + this.f8915z);
        if (Build.VERSION.SDK_INT != 26) {
            if (Build.VERSION.SDK_INT == 27) {
                try {
                    m13696i();
                } catch (Throwable th) {
                    C2528l.m13490e("TTAppOpenAdActivity", th.getMessage());
                    return;
                }
            } else {
                m13696i();
            }
        }
        Pair<Integer, Integer> m18395h = C3165ad.m18395h(getApplicationContext());
        if (this.f8915z == 2) {
            min = Math.max(((Integer) m18395h.first).intValue(), ((Integer) m18395h.second).intValue());
            max = Math.min(((Integer) m18395h.first).intValue(), ((Integer) m18395h.second).intValue());
        } else {
            min = Math.min(((Integer) m18395h.first).intValue(), ((Integer) m18395h.second).intValue());
            max = Math.max(((Integer) m18395h.first).intValue(), ((Integer) m18395h.second).intValue());
        }
        this.f8905p = max;
        this.f8906q = min;
        float m18347a = C3165ad.m18347a();
        if (C3165ad.m18385c((Activity) this)) {
            int i2 = this.f8915z;
            if (i2 == 1) {
                this.f8905p -= m18347a;
            } else if (i2 == 2) {
                this.f8906q -= m18347a;
            }
        }
        C2767c c2767c = this.f8888C;
        if (c2767c != null) {
            c2767c.m14591a(this.f8906q, this.f8905p);
        }
    }

    /* renamed from: i */
    private void m13696i() {
        if (this.f8915z == 2) {
            if (m13732e()) {
                setRequestedOrientation(8);
            } else {
                setRequestedOrientation(0);
            }
        } else {
            setRequestedOrientation(1);
        }
        if (this.f8915z == 2 || !C3165ad.m18385c((Activity) this)) {
            getWindow().addFlags(1024);
        }
    }

    /* renamed from: a */
    protected void m13726a() {
        if (isFinishing()) {
            return;
        }
        if (this.f8894d.get()) {
            m13704m();
            return;
        }
        if (this.f8900k == null) {
            m13698j();
        }
        this.f8900k.m14484a();
    }

    /* renamed from: j */
    private void m13698j() {
        if (this.f8900k == null) {
            TTAdDislikeDialog tTAdDislikeDialog = new TTAdDislikeDialog(this, this.f8910u);
            this.f8900k = tTAdDislikeDialog;
            tTAdDislikeDialog.setCallback(new TTAdDislikeDialog.InterfaceC2750a() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.3
                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                /* renamed from: c */
                public void mo13744c(View view) {
                }

                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                /* renamed from: a */
                public void mo13742a(View view) {
                    TTAppOpenAdActivity.this.f8893c.set(true);
                    TTAppOpenAdActivity.this.m13730c();
                }

                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                /* renamed from: b */
                public void mo13743b(View view) {
                    TTAppOpenAdActivity.this.f8893c.set(false);
                    TTAppOpenAdActivity.this.m13729b();
                }

                @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                /* renamed from: a */
                public void mo13741a(int i2, FilterWord filterWord) {
                    if (TTAppOpenAdActivity.this.f8894d.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTAppOpenAdActivity.this.f8894d.set(true);
                    TTAppOpenAdActivity.this.m13707n();
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        frameLayout.addView(this.f8900k);
        if (this.f8901l == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.f8901l = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m13700k() {
        if (!this.f8907r || this.f8910u.mo16351br()) {
            return;
        }
        this.f8892b.sendEmptyMessageDelayed(100, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m13702l() {
        if (!this.f8907r || this.f8910u.mo16351br()) {
            return;
        }
        this.f8892b.removeMessages(100);
    }

    /* renamed from: m */
    private void m13704m() {
        this.f8901l.m14495a(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m13707n() {
        this.f8901l.m14495a(TTAdDislikeToast.getDislikeSendTip());
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (C2985o.m16727d().mo16914s(String.valueOf(this.f8908s)) == 1) {
            if (this.f8897h.m14699b() >= C2985o.m16727d().mo16915t(String.valueOf(this.f8908s)) * 1000) {
                m13719t();
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (!this.f8887B) {
                this.f8903n.m18269d();
            }
            AbstractC2944q abstractC2944q = this.f8910u;
            if (abstractC2944q != null && abstractC2944q.mo16343bj() && !this.f8910u.mo16348bo()) {
                this.f8910u.mo16373f(true);
                AbstractC2944q abstractC2944q2 = this.f8910u;
                C2703c.m14218a(abstractC2944q2, "open_ad", abstractC2944q2.mo16344bk());
            }
        } else if (this.f8902m.get()) {
            if (this.f8903n.m18270e()) {
                C2703c.m14231a(String.valueOf(this.f8903n.m18268c()), this.f8910u, "open_ad", this.f8904o);
            }
            this.f8903n = C3163ab.m18266b();
        }
        C3151e.m18175a(this.f8910u, z ? 4 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        C2767c c2767c;
        super.onResume();
        this.f8895e = true;
        if (this.f8891a.getAndSet(true)) {
            if (this.f8913x.get()) {
                m13717s();
                if (this.f8907r && (c2767c = this.f8888C) != null && c2767c.m14595e() != null) {
                    this.f8888C.m14595e().m14702a(3);
                }
                finish();
                return;
            }
            m13729b();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f8895e = false;
        m13730c();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f8892b.removeCallbacksAndMessages(null);
        C3151e.m18174a(this.f8910u);
        if (this.f8907r) {
            C2771a.m14614a(this.f8910u, this.f8897h.m14699b(), this.f8897h.m14696a(), true);
        } else {
            C2771a.m14614a(this.f8910u, -1L, this.f8897h.m14696a(), false);
        }
        if (this.f8903n.m18270e() && this.f8902m.get()) {
            C2703c.m14231a(String.valueOf(this.f8903n.m18268c()), this.f8910u, "open_ad", this.f8904o);
            this.f8903n = C3163ab.m18266b();
        }
        C2767c c2767c = this.f8888C;
        if (c2767c != null) {
            c2767c.mo14576c();
        }
        if (C3136b.m18071c()) {
            m13683a("recycleRes");
        }
        ValueAnimator valueAnimator = this.f8899j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f8899j.removeAllUpdateListeners();
        }
        f8885g = null;
        this.f8912w = null;
        TTAdDislikeDialog tTAdDislikeDialog = this.f8900k;
        if (tTAdDislikeDialog != null) {
            tTAdDislikeDialog.setCallback(null);
        }
        if (C3004o.m16961aj().mo16924x(String.valueOf(this.f8908s)) == 1) {
            C2775f.m14628a(C2985o.m16723a()).m14642a(new AdSlot.Builder().setCodeId(String.valueOf(this.f8908s)).build());
        }
    }

    /* renamed from: b */
    void m13729b() {
        if (this.f8893c.get()) {
            return;
        }
        if (this.f8907r) {
            C2767c c2767c = this.f8888C;
            if (c2767c != null && c2767c.m14595e() != null && this.f8888C.m14595e().m14707c()) {
                this.f8888C.m14595e().m14709e();
            }
            m13700k();
        }
        if (this.f8899j != null) {
            this.f8899j.resume();
        }
    }

    /* renamed from: c */
    void m13730c() {
        if (this.f8907r) {
            C2767c c2767c = this.f8888C;
            if (c2767c != null && c2767c.m14595e() != null && this.f8888C.m14595e().m14706b()) {
                this.f8888C.m14595e().m14708d();
            }
            m13702l();
        }
        if (this.f8899j != null) {
            this.f8899j.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public int m13708o() {
        if (this.f8910u.mo16322av()) {
            return 5;
        }
        if (this.f8887B) {
            return this.f8888C.mo14577d();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m13711p() {
        if (this.f8902m.get()) {
            return;
        }
        try {
            getWindow().getDecorView().post(this.f8890E);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m13713q() {
        C2528l.m13473a("TTAppOpenAdActivity", "open_ad", "callbackAdShow() called");
        if (C3136b.m18071c()) {
            m13683a("onAdShow");
            return;
        }
        InterfaceC2673b interfaceC2673b = this.f8912w;
        if (interfaceC2673b != null) {
            interfaceC2673b.mo14028a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m13715r() {
        C2528l.m13473a("TTAppOpenAdActivity", "open_ad", "callbackAdClick() called");
        if (C3136b.m18071c()) {
            m13683a(C7123b.f16626f);
        } else {
            InterfaceC2673b interfaceC2673b = this.f8912w;
            if (interfaceC2673b != null) {
                interfaceC2673b.mo14029b();
            }
        }
        if (C3004o.m16961aj().mo16922w(String.valueOf(this.f8908s))) {
            this.f8913x.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m13717s() {
        if (C3136b.m18071c()) {
            m13683a("onAdSkip");
            return;
        }
        InterfaceC2673b interfaceC2673b = this.f8912w;
        if (interfaceC2673b != null) {
            interfaceC2673b.mo14030c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m13719t() {
        C2767c c2767c;
        C2528l.m13473a("TTAppOpenAdActivity", "open_ad", "onUserWantSkip() called");
        C2988r.m16781c(this.f8908s);
        m13717s();
        if (this.f8907r && (c2767c = this.f8888C) != null && c2767c.m14595e() != null) {
            this.f8888C.m14595e().m14702a(4);
        }
        C2771a.m14611a(this.f8910u, (int) this.f8897h.m14699b(), this.f8898i.m14668c(), this.f8897h.m14696a());
        AbstractC2944q abstractC2944q = this.f8910u;
        if (abstractC2944q != null && abstractC2944q.mo16320at() && this.f8910u.mo16321au() != null && this.f8910u.mo16321au().m15680a() != null) {
            C2915d m15680a = this.f8910u.mo16321au().m15680a();
            C2767c c2767c2 = this.f8888C;
            long m14711g = (c2767c2 == null || c2767c2.m14595e() == null) ? 0L : this.f8888C.m14595e().m14711g();
            m15680a.m15820f(m14711g);
            m15680a.m15818e(m14711g);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13683a(final String str) {
        C3162aa.m18259c(new AbstractRunnableC2513h("AppOpenAd_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTAppOpenAdActivity.this.m13731d().executeAppOpenAdCallback(TTAppOpenAdActivity.this.f8909t, str);
                } catch (Throwable th) {
                    C2528l.m13471a("TTAppOpenAdActivity", "open_ad", "executeAppOpenAdCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    /* renamed from: d */
    protected IListenerManager m13731d() {
        if (this.f8911v == null) {
            this.f8911v = AbstractBinderC3123a.asInterface(C3122a.m18038a().m18045a(7));
        }
        return this.f8911v;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3165ad.m18354a((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i2) {
                if (i2 == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C3165ad.m18354a((Activity) TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e2) {
                        C2528l.m13490e("TTAppOpenAdActivity", e2.getMessage());
                    }
                }
            }
        });
    }

    /* renamed from: b */
    private boolean m13686b(Bundle bundle) {
        if (C3136b.m18071c()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.f8910u = C2855b.m15447a(new JSONObject(stringExtra));
                    } catch (Exception e2) {
                        C2528l.m13471a("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e2);
                    }
                }
                this.f8909t = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
            }
        } else {
            this.f8910u = C2989s.m16792a().m16798b();
            this.f8912w = C2989s.m16792a().m16801e();
            C2989s.m16792a().m16802f();
        }
        m13727a(getIntent());
        m13728a(bundle);
        AbstractC2944q abstractC2944q = this.f8910u;
        if (abstractC2944q == null) {
            C2528l.m13473a("TTAppOpenAdActivity", "open_ad", "mMaterialMeta is null , no data to display ,the TTOpenAdActivity finished !!");
            finish();
            return false;
        }
        abstractC2944q.m16257a(this.f8896f);
        this.f8908s = this.f8910u.mo16300aZ();
        C3167b.m18408a(this.f8910u);
        return true;
    }

    /* renamed from: a */
    protected void m13727a(Intent intent) {
        if (intent != null) {
            this.f8914y = intent.getIntExtra(FullscreenAdService.DATA_KEY_AD_SOURCE, 0);
            this.f8896f = intent.getLongExtra("start_show_time", 0L);
        }
    }

    /* renamed from: a */
    protected void m13728a(Bundle bundle) {
        if (bundle != null) {
            if (this.f8912w == null) {
                this.f8912w = f8885g;
                f8885g = null;
            }
            try {
                String string = bundle.getString("material_meta");
                this.f8909t = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
                this.f8914y = bundle.getInt(FullscreenAdService.DATA_KEY_AD_SOURCE, 0);
                this.f8896f = bundle.getLong("start_show_time", 0L);
                this.f8910u = C2855b.m15447a(new JSONObject(string));
            } catch (Throwable th) {
                C2528l.m13490e("TTAppOpenAdActivity", th.getMessage());
            }
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            AbstractC2944q abstractC2944q = this.f8910u;
            bundle.putString("material_meta", abstractC2944q != null ? abstractC2944q.mo16315ao().toString() : null);
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, this.f8909t);
            bundle.putInt(FullscreenAdService.DATA_KEY_AD_SOURCE, this.f8914y);
            bundle.putLong("start_show_time", this.f8896f);
        } catch (Throwable th) {
            C2528l.m13490e("TTAppOpenAdActivity", th.getMessage());
        }
        f8885g = this.f8912w;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        C2767c c2767c;
        if (message.what == 100) {
            if (this.f8907r && (c2767c = this.f8888C) != null && c2767c.m14595e() != null) {
                this.f8888C.m14595e().m14702a(1);
            }
            m13717s();
            finish();
        }
    }

    /* renamed from: e */
    protected boolean m13732e() {
        try {
            return getIntent().getIntExtra("orientation_angle", 0) == 3;
        } catch (Exception e2) {
            C2528l.m13490e("TTAppOpenAdActivity", e2.getMessage());
            return false;
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C3168c.m18410a(this, this.f8910u);
    }
}
