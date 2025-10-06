package com.adcolony.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
class b extends Activity {

    /* renamed from: a, reason: collision with root package name */
    c f204a;

    /* renamed from: b, reason: collision with root package name */
    int f205b = -1;

    /* renamed from: c, reason: collision with root package name */
    int f206c;

    /* renamed from: d, reason: collision with root package name */
    boolean f207d;

    /* renamed from: e, reason: collision with root package name */
    boolean f208e;

    /* renamed from: f, reason: collision with root package name */
    boolean f209f;

    /* renamed from: g, reason: collision with root package name */
    boolean f210g;

    /* renamed from: h, reason: collision with root package name */
    boolean f211h;

    /* renamed from: i, reason: collision with root package name */
    boolean f212i;

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            b.this.a(h0Var);
        }
    }

    b() {
    }

    void a(boolean z) {
        Iterator<Map.Entry<Integer, a1>> it = this.f204a.m().entrySet().iterator();
        while (it.hasNext() && !isFinishing()) {
            a1 value = it.next().getValue();
            if (!value.f() && value.b().isPlaying()) {
                value.h();
            }
        }
        AdColonyInterstitial j2 = com.adcolony.sdk.a.b().j();
        if (j2 != null && j2.i() && j2.e().c() != null && z && this.f211h) {
            j2.e().a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        }
    }

    void b(boolean z) {
        Iterator<Map.Entry<Integer, a1>> it = this.f204a.m().entrySet().iterator();
        while (it.hasNext()) {
            a1 value = it.next().getValue();
            if (!value.f() && !value.b().isPlaying() && !com.adcolony.sdk.a.b().o().b()) {
                value.i();
            }
        }
        AdColonyInterstitial j2 = com.adcolony.sdk.a.b().j();
        if (j2 == null || !j2.i() || j2.e().c() == null) {
            return;
        }
        if (!(z && this.f211h) && this.f212i) {
            j2.e().a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        f1 b2 = c0.b();
        c0.a(b2, "id", this.f204a.a());
        new h0("AdSession.on_back_button", this.f204a.k(), b2).c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this instanceof AdColonyInterstitialActivity) {
            a();
        } else {
            ((AdColonyAdViewActivity) this).c();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!com.adcolony.sdk.a.d() || com.adcolony.sdk.a.b().l() == null) {
            finish();
            return;
        }
        k b2 = com.adcolony.sdk.a.b();
        this.f209f = false;
        c l2 = b2.l();
        this.f204a = l2;
        l2.d(false);
        if (z0.g()) {
            this.f204a.d(true);
        }
        this.f204a.a();
        this.f206c = this.f204a.k();
        boolean multiWindowEnabled = b2.u().getMultiWindowEnabled();
        this.f210g = multiWindowEnabled;
        if (multiWindowEnabled) {
            getWindow().addFlags(2048);
            getWindow().clearFlags(1024);
        } else {
            getWindow().addFlags(1024);
            getWindow().clearFlags(2048);
        }
        requestWindowFeature(1);
        getWindow().getDecorView().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        if (b2.u().getKeepScreenOn()) {
            getWindow().addFlags(128);
        }
        ViewParent parent = this.f204a.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.f204a);
        }
        setContentView(this.f204a);
        this.f204a.i().add(com.adcolony.sdk.a.a("AdSession.finish_fullscreen_ad", (j0) new a(), true));
        this.f204a.j().add("AdSession.finish_fullscreen_ad");
        a(this.f205b);
        if (this.f204a.o()) {
            a();
            return;
        }
        f1 b3 = c0.b();
        c0.a(b3, "id", this.f204a.a());
        c0.b(b3, "screen_width", this.f204a.d());
        c0.b(b3, "screen_height", this.f204a.b());
        new h0("AdSession.on_fullscreen_ad_started", this.f204a.k(), b3).c();
        this.f204a.e(true);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!com.adcolony.sdk.a.d() || this.f204a == null || this.f207d) {
            return;
        }
        if ((Build.VERSION.SDK_INT < 24 || !z0.g()) && !this.f204a.q()) {
            f1 b2 = c0.b();
            c0.a(b2, "id", this.f204a.a());
            new h0("AdSession.on_error", this.f204a.k(), b2).c();
            this.f209f = true;
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        a(this.f208e);
        this.f208e = false;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        a();
        b(this.f208e);
        this.f208e = true;
        this.f212i = true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (z && this.f208e) {
            com.adcolony.sdk.a.b().x().b(true);
            b(this.f208e);
            this.f211h = true;
        } else {
            if (z || !this.f208e) {
                return;
            }
            com.adcolony.sdk.a.b().x().a(true);
            a(this.f208e);
            this.f211h = false;
        }
    }

    void a() {
        k b2 = com.adcolony.sdk.a.b();
        if (this.f204a == null) {
            this.f204a = b2.l();
        }
        c cVar = this.f204a;
        if (cVar == null) {
            return;
        }
        cVar.d(false);
        if (z0.g()) {
            this.f204a.d(true);
        }
        Rect x = this.f210g ? b2.n().x() : b2.n().w();
        if (x.width() <= 0 || x.height() <= 0) {
            return;
        }
        f1 b3 = c0.b();
        f1 b4 = c0.b();
        float s2 = b2.n().s();
        c0.b(b4, "width", (int) (x.width() / s2));
        c0.b(b4, "height", (int) (x.height() / s2));
        c0.b(b4, "app_orientation", z0.d(z0.f()));
        c0.b(b4, "x", 0);
        c0.b(b4, "y", 0);
        c0.a(b4, "ad_session_id", this.f204a.a());
        c0.b(b3, "screen_width", x.width());
        c0.b(b3, "screen_height", x.height());
        c0.a(b3, "ad_session_id", this.f204a.a());
        c0.b(b3, "id", this.f204a.c());
        this.f204a.setLayoutParams(new FrameLayout.LayoutParams(x.width(), x.height()));
        this.f204a.b(x.width());
        this.f204a.a(x.height());
        new h0("MRAID.on_size_change", this.f204a.k(), b4).c();
        new h0("AdContainer.on_orientation_change", this.f204a.k(), b3).c();
    }

    void a(h0 h0Var) {
        int d2 = c0.d(h0Var.a(), "status");
        if ((d2 == 5 || d2 == 0 || d2 == 6 || d2 == 1) && !this.f207d) {
            k b2 = com.adcolony.sdk.a.b();
            r o2 = b2.o();
            b2.d(h0Var);
            if (o2.a() != null) {
                o2.a().dismiss();
                o2.a((AlertDialog) null);
            }
            if (!this.f209f) {
                finish();
            }
            this.f207d = true;
            ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            b2.e(false);
            f1 b3 = c0.b();
            c0.a(b3, "id", this.f204a.a());
            new h0("AdSession.on_close", this.f204a.k(), b3).c();
            b2.a((c) null);
            b2.a((AdColonyInterstitial) null);
            b2.a((AdColonyAdView) null);
            com.adcolony.sdk.a.b().c().f().remove(this.f204a.a());
        }
    }

    void a(int i2) {
        if (i2 == 0) {
            setRequestedOrientation(7);
        } else if (i2 != 1) {
            setRequestedOrientation(4);
        } else {
            setRequestedOrientation(6);
        }
        this.f205b = i2;
    }
}
