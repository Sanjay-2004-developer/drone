package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2785b;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2789f;
import com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b;
import com.bytedance.sdk.openadsdk.component.reward.p238b.C2803e;
import com.bytedance.sdk.openadsdk.component.reward.p238b.C2804f;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3016c;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3122a;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.AbstractBinderC3123a;
import com.bytedance.sdk.openadsdk.p221b.C2699b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3086e;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3167b;
import com.bytedance.sdk.openadsdk.utils.C3168c;
import com.bytedance.sdk.openadsdk.utils.C3185t;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements HandlerC2540x.a, InterfaceC3015b, InterfaceC3016c {

    /* renamed from: a */
    public final String f8924a;

    /* renamed from: b */
    C2784a f8925b;

    /* renamed from: c */
    protected AbstractC2800b f8926c;

    /* renamed from: d */
    final HandlerC2540x f8927d;

    /* renamed from: e */
    protected IListenerManager f8928e;

    /* renamed from: f */
    int f8929f;

    /* renamed from: g */
    boolean f8930g;

    /* renamed from: h */
    int f8931h;

    /* renamed from: i */
    public boolean f8932i;

    /* renamed from: j */
    protected InterfaceC3086e f8933j;

    /* renamed from: k */
    private boolean f8934k;

    /* renamed from: l */
    private int f8935l;

    /* renamed from: m */
    private final AtomicBoolean f8936m;

    /* renamed from: a */
    protected abstract void mo13750a();

    /* renamed from: a */
    protected void mo13751a(Intent intent) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: a */
    public void mo13752a(Bundle bundle) {
    }

    /* renamed from: h */
    protected abstract void mo13761h();

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3016c
    /* renamed from: i */
    public void mo13762i() {
    }

    /* renamed from: j */
    public void mo13763j() {
    }

    /* renamed from: n */
    protected abstract void mo13767n();

    /* renamed from: o */
    public abstract boolean mo13768o();

    /* renamed from: p */
    public boolean mo13769p() {
        return false;
    }

    /* renamed from: q */
    public boolean mo13770q() {
        return false;
    }

    public TTBaseVideoActivity() {
        this.f8924a = mo13768o() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.f8927d = new HandlerC2540x(Looper.getMainLooper(), this);
        this.f8934k = false;
        this.f8935l = 0;
        this.f8931h = 1;
        this.f8932i = true;
        this.f8936m = new AtomicBoolean(false);
        this.f8933j = new InterfaceC3086e() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3086e
            /* renamed from: a */
            public void mo13771a() {
                TTBaseVideoActivity.this.mo13763j();
            }
        };
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2985o.m16724a(getApplicationContext());
        if (!C2926l.m15963e()) {
            finish();
            return;
        }
        AbstractC2944q m14717a = C2785b.m14717a(getIntent(), bundle, this);
        if (m14717a == null) {
            finish();
            return;
        }
        C3167b.m18408a(m14717a);
        this.f8931h = m14717a.mo16311ak();
        m13745a(m14717a, bundle);
        try {
            m13746s();
            m13747t();
        } catch (Throwable th) {
            C2528l.m13483c("TTAD.BVA", "onCreate: ", th);
            this.f8932i = false;
            C2703c.m14233b();
            finish();
        }
    }

    /* renamed from: a */
    private void m13745a(AbstractC2944q abstractC2944q, Bundle bundle) {
        C2784a c2784a = new C2784a(this, this.f8927d, abstractC2944q);
        this.f8925b = c2784a;
        C2785b.m14721a(c2784a, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            mo13751a(intent);
            abstractC2944q.m16257a(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.f8925b.f10109p) {
            mo13750a();
        }
        AbstractC2800b m15105a = C2804f.m15105a(this.f8925b);
        this.f8926c = m15105a;
        this.f8925b.f10093Y = m15105a;
        C2528l.m13477b("TTAD.BVA", "init: mAdType = " + this.f8926c);
    }

    /* renamed from: s */
    private void m13746s() {
        setContentView(this.f8925b.f10089U);
        this.f8925b.f10089U.m15325a(this.f8926c);
        this.f8926c.mo15052a(this, this.f8927d);
        this.f8926c.m15078l();
    }

    /* renamed from: t */
    private void m13747t() {
        this.f8926c.m15068a(this.f8933j);
        this.f8929f = (int) this.f8925b.f10075G.m14874A();
        mo13767n();
        mo13759f();
        if (this.f8925b.f10094a.mo16321au() == null || this.f8925b.f10094a.mo16321au().m15680a() == null) {
            return;
        }
        this.f8925b.f10094a.mo16321au().m15680a().m15802a(0L);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C2784a c2784a = this.f8925b;
        if (c2784a != null && c2784a.f10080L != null) {
            this.f8925b.f10080L.m14817b(z);
            this.f8925b.f10080L.m14819c(z);
        }
        C2784a c2784a2 = this.f8925b;
        if (c2784a2 == null || !(c2784a2.f10093Y instanceof C2803e)) {
            return;
        }
        ((C2803e) this.f8925b.f10093Y).m15104b(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3016c
    /* renamed from: b */
    public void mo13755b() {
        if (!this.f8925b.f10118y.getAndSet(true) || C2947t.m16469k(this.f8925b.f10094a)) {
            this.f8925b.f10080L.m14813a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3016c
    /* renamed from: c */
    public void mo13756c() {
        AbstractC2800b abstractC2800b = this.f8926c;
        if (abstractC2800b == null) {
            return;
        }
        abstractC2800b.mo15080n();
    }

    /* renamed from: a */
    public void m13753a(boolean z, int i2) {
        m13754a(z, false, i2);
    }

    /* renamed from: a */
    public void m13754a(boolean z, boolean z2, int i2) {
        AbstractC2800b abstractC2800b = this.f8926c;
        if (abstractC2800b == null) {
            return;
        }
        abstractC2800b.m15069a(z, z2, false, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3016c
    /* renamed from: d */
    public void mo13757d() {
        this.f8925b.f10075G.m14875B();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3016c
    /* renamed from: e */
    public View mo13758e() {
        return this.f8925b.f10075G.m14876C();
    }

    /* renamed from: f */
    protected void mo13759f() {
        if (C2947t.m16469k(this.f8925b.f10094a)) {
            m13753a(false, C2699b.a.f9503c);
            return;
        }
        AbstractC2800b abstractC2800b = this.f8926c;
        if (abstractC2800b != null) {
            abstractC2800b.mo15066a(this.f8925b.f10088T.m15376f());
            this.f8926c.mo15092z();
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C2784a c2784a = this.f8925b;
        if (c2784a == null) {
            return;
        }
        c2784a.f10085Q.m14974D();
        C3168c.m18410a(this, this.f8925b.f10094a);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        AbstractC2800b abstractC2800b;
        C2528l.m13477b("TTAD.BVA", "onResume: ");
        super.onResume();
        if (this.f8925b == null || (abstractC2800b = this.f8926c) == null) {
            return;
        }
        abstractC2800b.mo15084r();
        this.f8925b.f10098e = true;
        this.f8925b.f10079K.m14835b(this.f8927d);
        if (m13748u()) {
            this.f8925b.f10086R.m14843a(this.f8925b.f10094a.mo16314an());
        }
        this.f8925b.f10088T.m15386o();
        this.f8925b.f10085Q.m15015s();
        this.f8925b.f10077I.m14800l();
        if (this.f8926c.mo15055b()) {
            this.f8925b.f10075G.m14883a(this.f8926c);
            this.f8925b.f10075G.m14888a(false, this, this.f8935l != 0);
        }
        this.f8935l++;
        m13764k();
        if (this.f8925b.f10078J != null) {
            this.f8925b.f10078J.m15348g();
        }
        this.f8925b.f10079K.m14831a(this.f8927d);
        this.f8926c.mo15085s();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        AbstractC2800b abstractC2800b = this.f8926c;
        if (abstractC2800b == null) {
            return;
        }
        abstractC2800b.mo15086t();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        AbstractC2800b abstractC2800b = this.f8926c;
        if (abstractC2800b == null) {
            return;
        }
        abstractC2800b.mo15087u();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C2784a c2784a = this.f8925b;
        if (c2784a == null || this.f8926c == null) {
            return;
        }
        if (c2784a.f10111r > 0 && this.f8925b.f10117x.get()) {
            C2703c.m14231a(String.valueOf(SystemClock.elapsedRealtime() - this.f8925b.f10111r), this.f8925b.f10094a, this.f8924a, this.f8925b.f10075G.m14878a());
            this.f8925b.f10111r = 0L;
        }
        this.f8925b.f10082N.m14729b();
        this.f8927d.removeCallbacksAndMessages(null);
        this.f8926c.m15088v();
        C3151e.m18174a(this.f8925b.f10094a);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        C2784a c2784a = this.f8925b;
        if (c2784a == null) {
            super.onSaveInstanceState(bundle);
        } else {
            C2785b.m14722a(c2784a, bundle);
            super.onSaveInstanceState(bundle);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC2800b abstractC2800b;
        if (this.f8925b == null || (abstractC2800b = this.f8926c) == null) {
            super.onBackPressed();
        } else {
            abstractC2800b.m15089w();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2784a c2784a = this.f8925b;
        if (c2784a == null) {
            return;
        }
        c2784a.f10079K.m14830a();
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        AbstractC2800b abstractC2800b = this.f8926c;
        if (abstractC2800b == null) {
            return;
        }
        abstractC2800b.m15065a(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b
    /* renamed from: g */
    public final void mo13760g() {
        if (this.f8936m.compareAndSet(false, true)) {
            mo13761h();
        }
    }

    /* renamed from: a */
    protected IListenerManager m13749a(int i2) {
        if (this.f8928e == null) {
            this.f8928e = AbstractBinderC3123a.asInterface(C3122a.m18038a().m18045a(i2));
        }
        return this.f8928e;
    }

    /* renamed from: k */
    protected void m13764k() {
        if (mo13769p() && !this.f8934k) {
            this.f8934k = true;
            getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    C2789f c2789f = TTBaseVideoActivity.this.f8925b.f10081M;
                    float[] m14833a = TTBaseVideoActivity.this.f8925b.f10079K.m14833a(TTBaseVideoActivity.this.f8931h);
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    c2789f.m14748a(m14833a, tTBaseVideoActivity, tTBaseVideoActivity.f8926c);
                }
            });
        }
    }

    /* renamed from: l */
    protected void m13765l() {
        Message message = new Message();
        message.what = 400;
        if (mo13768o()) {
            mo13790c(10000);
        }
        this.f8927d.sendMessageDelayed(message, 2000L);
    }

    /* renamed from: m */
    protected void m13766m() {
        this.f8927d.removeMessages(400);
    }

    /* renamed from: u */
    private boolean m13748u() {
        if (this.f8925b.f10114u.get() && this.f8925b.f10112s) {
            return false;
        }
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.f8925b.f10114u.get();
        }
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (this.f8925b == null) {
            return;
        }
        if (C3185t.m18462e()) {
            C3165ad.m18375b((Activity) this);
        }
        if (!C2947t.m16460b(this.f8925b.f10094a) || this.f8925b.f10114u.get()) {
            return;
        }
        ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
    }
}
