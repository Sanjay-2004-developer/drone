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

/* renamed from: com.adcolony.sdk.b */
/* loaded from: classes.dex */
class ActivityC0656b extends Activity {

    /* renamed from: a */
    C0659c f281a;

    /* renamed from: b */
    int f282b = -1;

    /* renamed from: c */
    int f283c;

    /* renamed from: d */
    boolean f284d;

    /* renamed from: e */
    boolean f285e;

    /* renamed from: f */
    boolean f286f;

    /* renamed from: g */
    boolean f287g;

    /* renamed from: h */
    boolean f288h;

    /* renamed from: i */
    boolean f289i;

    /* renamed from: com.adcolony.sdk.b$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            ActivityC0656b.this.mo142a(c0675h0);
        }
    }

    ActivityC0656b() {
    }

    /* renamed from: a */
    void m232a(boolean z) {
        Iterator<Map.Entry<Integer, TextureViewSurfaceTextureListenerC0655a1>> it = this.f281a.m302m().entrySet().iterator();
        while (it.hasNext() && !isFinishing()) {
            TextureViewSurfaceTextureListenerC0655a1 value = it.next().getValue();
            if (!value.m225f() && value.m221b().isPlaying()) {
                value.m226h();
            }
        }
        AdColonyInterstitial m659j = C0653a.m159b().m659j();
        if (m659j != null && m659j.m128i() && m659j.m123e().m793c() != null && z && this.f288h) {
            m659j.m123e().m790a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        }
    }

    /* renamed from: b */
    void m233b(boolean z) {
        Iterator<Map.Entry<Integer, TextureViewSurfaceTextureListenerC0655a1>> it = this.f281a.m302m().entrySet().iterator();
        while (it.hasNext()) {
            TextureViewSurfaceTextureListenerC0655a1 value = it.next().getValue();
            if (!value.m225f() && !value.m221b().isPlaying() && !C0653a.m159b().m664o().m868b()) {
                value.m227i();
            }
        }
        AdColonyInterstitial m659j = C0653a.m159b().m659j();
        if (m659j == null || !m659j.m128i() || m659j.m123e().m793c() == null) {
            return;
        }
        if (!(z && this.f288h) && this.f289i) {
            m659j.m123e().m790a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "id", this.f281a.m272a());
        new C0675h0("AdSession.on_back_button", this.f281a.m300k(), m323b).m541c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this instanceof AdColonyInterstitialActivity) {
            m230a();
        } else {
            ((AdColonyAdViewActivity) this).m81c();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!C0653a.m162d() || C0653a.m159b().m661l() == null) {
            finish();
            return;
        }
        C0680k m159b = C0653a.m159b();
        this.f286f = false;
        C0659c m661l = m159b.m661l();
        this.f281a = m661l;
        m661l.m286d(false);
        if (C0711z0.m1087g()) {
            this.f281a.m286d(true);
        }
        this.f281a.m272a();
        this.f283c = this.f281a.m300k();
        boolean multiWindowEnabled = m159b.m670u().getMultiWindowEnabled();
        this.f287g = multiWindowEnabled;
        if (multiWindowEnabled) {
            getWindow().addFlags(2048);
            getWindow().clearFlags(1024);
        } else {
            getWindow().addFlags(1024);
            getWindow().clearFlags(2048);
        }
        requestWindowFeature(1);
        getWindow().getDecorView().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        if (m159b.m670u().getKeepScreenOn()) {
            getWindow().addFlags(128);
        }
        ViewParent parent = this.f281a.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.f281a);
        }
        setContentView(this.f281a);
        this.f281a.m296i().add(C0653a.m153a("AdSession.finish_fullscreen_ad", (InterfaceC0679j0) new a(), true));
        this.f281a.m298j().add("AdSession.finish_fullscreen_ad");
        m231a(this.f282b);
        if (this.f281a.m304o()) {
            m230a();
            return;
        }
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "id", this.f281a.m272a());
        C0660c0.m327b(m323b, "screen_width", this.f281a.m284d());
        C0660c0.m327b(m323b, "screen_height", this.f281a.m278b());
        new C0675h0("AdSession.on_fullscreen_ad_started", this.f281a.m300k(), m323b).m541c();
        this.f281a.m288e(true);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!C0653a.m162d() || this.f281a == null || this.f284d) {
            return;
        }
        if ((Build.VERSION.SDK_INT < 24 || !C0711z0.m1087g()) && !this.f281a.m306q()) {
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m320a(m323b, "id", this.f281a.m272a());
            new C0675h0("AdSession.on_error", this.f281a.m300k(), m323b).m541c();
            this.f286f = true;
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        m232a(this.f285e);
        this.f285e = false;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        m230a();
        m233b(this.f285e);
        this.f285e = true;
        this.f289i = true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (z && this.f285e) {
            C0653a.m159b().m673x().m905b(true);
            m233b(this.f285e);
            this.f288h = true;
        } else {
            if (z || !this.f285e) {
                return;
            }
            C0653a.m159b().m673x().m903a(true);
            m232a(this.f285e);
            this.f288h = false;
        }
    }

    /* renamed from: a */
    void m230a() {
        C0680k m159b = C0653a.m159b();
        if (this.f281a == null) {
            this.f281a = m159b.m661l();
        }
        C0659c c0659c = this.f281a;
        if (c0659c == null) {
            return;
        }
        c0659c.m286d(false);
        if (C0711z0.m1087g()) {
            this.f281a.m286d(true);
        }
        Rect m851x = this.f287g ? m159b.m663n().m851x() : m159b.m663n().m850w();
        if (m851x.width() <= 0 || m851x.height() <= 0) {
            return;
        }
        C0670f1 m323b = C0660c0.m323b();
        C0670f1 m323b2 = C0660c0.m323b();
        float m846s = m159b.m663n().m846s();
        C0660c0.m327b(m323b2, "width", (int) (m851x.width() / m846s));
        C0660c0.m327b(m323b2, "height", (int) (m851x.height() / m846s));
        C0660c0.m327b(m323b2, "app_orientation", C0711z0.m1078d(C0711z0.m1085f()));
        C0660c0.m327b(m323b2, "x", 0);
        C0660c0.m327b(m323b2, "y", 0);
        C0660c0.m320a(m323b2, "ad_session_id", this.f281a.m272a());
        C0660c0.m327b(m323b, "screen_width", m851x.width());
        C0660c0.m327b(m323b, "screen_height", m851x.height());
        C0660c0.m320a(m323b, "ad_session_id", this.f281a.m272a());
        C0660c0.m327b(m323b, "id", this.f281a.m281c());
        this.f281a.setLayoutParams(new FrameLayout.LayoutParams(m851x.width(), m851x.height()));
        this.f281a.m280b(m851x.width());
        this.f281a.m273a(m851x.height());
        new C0675h0("MRAID.on_size_change", this.f281a.m300k(), m323b2).m541c();
        new C0675h0("AdContainer.on_orientation_change", this.f281a.m300k(), m323b).m541c();
    }

    /* renamed from: a */
    void mo142a(C0675h0 c0675h0) {
        int m333d = C0660c0.m333d(c0675h0.m537a(), "status");
        if ((m333d == 5 || m333d == 0 || m333d == 6 || m333d == 1) && !this.f284d) {
            C0680k m159b = C0653a.m159b();
            C0694r m664o = m159b.m664o();
            m159b.m650d(c0675h0);
            if (m664o.m866a() != null) {
                m664o.m866a().dismiss();
                m664o.m867a((AlertDialog) null);
            }
            if (!this.f286f) {
                finish();
            }
            this.f284d = true;
            ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            m159b.m653e(false);
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m320a(m323b, "id", this.f281a.m272a());
            new C0675h0("AdSession.on_close", this.f281a.m300k(), m323b).m541c();
            m159b.m642a((C0659c) null);
            m159b.m640a((AdColonyInterstitial) null);
            m159b.m637a((AdColonyAdView) null);
            C0653a.m159b().m647c().m412f().remove(this.f281a.m272a());
        }
    }

    /* renamed from: a */
    void m231a(int i2) {
        if (i2 == 0) {
            setRequestedOrientation(7);
        } else if (i2 != 1) {
            setRequestedOrientation(4);
        } else {
            setRequestedOrientation(6);
        }
        this.f282b = i2;
    }
}
