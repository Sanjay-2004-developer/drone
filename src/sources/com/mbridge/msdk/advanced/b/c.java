package com.mbridge.msdk.advanced.b;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.an;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import org.json.JSONObject;

/* compiled from: NativeAdvancedProvider.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    private static String f12140b = "NativeAdvancedProvider";
    private MBOutNativeAdvancedViewGroup B;
    private boolean C;
    private boolean D;
    private boolean E;

    /* renamed from: c, reason: collision with root package name */
    private String f12142c;

    /* renamed from: d, reason: collision with root package name */
    private String f12143d;

    /* renamed from: e, reason: collision with root package name */
    private MBridgeIds f12144e;

    /* renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.advanced.a.a f12145f;

    /* renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.advanced.a.b f12146g;

    /* renamed from: h, reason: collision with root package name */
    private b f12147h;

    /* renamed from: i, reason: collision with root package name */
    private NativeAdvancedAdListener f12148i;

    /* renamed from: j, reason: collision with root package name */
    private d f12149j;

    /* renamed from: k, reason: collision with root package name */
    private MBNativeAdvancedView f12150k;

    /* renamed from: l, reason: collision with root package name */
    private MBNativeAdvancedWebview f12151l;

    /* renamed from: m, reason: collision with root package name */
    private com.mbridge.msdk.advanced.view.a f12152m;

    /* renamed from: n, reason: collision with root package name */
    private h f12153n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f12154o;

    /* renamed from: p, reason: collision with root package name */
    private g f12155p;
    private JSONObject z;

    /* renamed from: a, reason: collision with root package name */
    public boolean f12141a = false;

    /* renamed from: q, reason: collision with root package name */
    private int f12156q = -1;

    /* renamed from: r, reason: collision with root package name */
    private boolean f12157r = false;

    /* renamed from: s, reason: collision with root package name */
    private int f12158s = 0;
    private boolean t = false;
    private int u = 0;
    private boolean v = false;
    private int w = 0;
    private int x = 0;
    private Object y = new Object();
    private boolean A = false;
    private boolean F = true;
    private ViewTreeObserver.OnScrollChangedListener G = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.mbridge.msdk.advanced.b.c.1
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            if (c.this.F) {
                c.this.F = false;
                if (c.this.B != null) {
                    c.this.B.postDelayed(new Runnable() { // from class: com.mbridge.msdk.advanced.b.c.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            c.this.F = true;
                        }
                    }, 1000L);
                }
                try {
                    c.this.h();
                } catch (Exception unused) {
                }
            }
        }
    };

    public final boolean a() {
        return this.f12154o;
    }

    public final void a(boolean z) {
        this.f12154o = z;
    }

    public final MBOutNativeAdvancedViewGroup b() {
        return this.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.content.Context] */
    public c(String str, String str2, Activity activity) {
        com.mbridge.msdk.advanced.view.a aVar;
        ViewGroup.LayoutParams layoutParams;
        this.f12143d = str;
        this.f12142c = str2;
        this.f12144e = new MBridgeIds(str, str2);
        if (this.f12146g == null) {
            com.mbridge.msdk.advanced.a.b bVar = new com.mbridge.msdk.advanced.a.b(com.mbridge.msdk.foundation.controller.b.d().g(), this.f12143d, this.f12142c);
            this.f12146g = bVar;
            bVar.a(this);
        }
        if (this.f12151l == null) {
            try {
                this.f12151l = new MBNativeAdvancedWebview(com.mbridge.msdk.foundation.controller.b.d().g());
            } catch (Exception unused) {
            }
            if (this.f12152m == null) {
                try {
                    this.f12152m = new com.mbridge.msdk.advanced.view.a(this.f12142c, this.f12146g.c(), this);
                } catch (Exception unused2) {
                }
            }
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f12151l;
            if (mBNativeAdvancedWebview != null && (aVar = this.f12152m) != null) {
                mBNativeAdvancedWebview.setWebViewClient(aVar);
            }
        }
        if (this.f12150k == null) {
            MBNativeAdvancedView mBNativeAdvancedView = new MBNativeAdvancedView(activity == null ? com.mbridge.msdk.foundation.controller.b.d().g() : activity);
            this.f12150k = mBNativeAdvancedView;
            mBNativeAdvancedView.setAdvancedNativeWebview(this.f12151l);
            MBNativeAdvancedWebview mBNativeAdvancedWebview2 = this.f12151l;
            if (mBNativeAdvancedWebview2 != null && mBNativeAdvancedWebview2.getParent() == null) {
                this.f12150k.addView(this.f12151l, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        if (this.B == null) {
            this.B = new MBOutNativeAdvancedViewGroup(com.mbridge.msdk.foundation.controller.b.d().g());
            if (this.w == 0 || this.x == 0) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams = new ViewGroup.LayoutParams(this.w, this.x);
            }
            this.B.setLayoutParams(layoutParams);
            this.B.setProvider(this);
            this.B.addView(this.f12150k);
            this.B.getViewTreeObserver().addOnScrollChangedListener(this.G);
        }
        if (this.f12155p == null) {
            this.f12155p = new g();
        }
        this.f12155p.a(com.mbridge.msdk.foundation.controller.b.d().g(), com.mbridge.msdk.foundation.controller.b.d().h(), com.mbridge.msdk.foundation.controller.b.d().j(), this.f12142c);
    }

    public final void a(JSONObject jSONObject) {
        this.A = true;
        b(jSONObject);
    }

    private void b(JSONObject jSONObject) {
        if (this.A) {
            this.z = jSONObject;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f12151l;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.advanced.js.a.a(this.f12151l, "setStyleList", "", jSONObject);
        }
    }

    private void f(int i2) {
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f12151l;
        if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
            return;
        }
        try {
            if (this.f12151l != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("netstat", i2);
                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView) this.f12151l, "onNetstatChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable th) {
            aa.a(f12140b, th.getMessage());
        }
    }

    public final int c() {
        return this.f12156q;
    }

    public final void a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.f12148i = nativeAdvancedAdListener;
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            NativeAdvancedAdListener nativeAdvancedAdListener = this.f12148i;
            if (nativeAdvancedAdListener != null) {
                nativeAdvancedAdListener.onLoadFailed(this.f12144e, "bid  token is null or empty");
                return;
            }
            return;
        }
        b(str);
    }

    public final void b(String str) {
        b bVar = new b(this, this.f12144e);
        this.f12147h = bVar;
        bVar.a(this.f12148i);
        this.f12147h.a(str);
        a(str, 2);
    }

    public final boolean c(String str) {
        return (this.B == null || com.mbridge.msdk.advanced.a.c.a(this.f12150k, this.f12143d, this.f12142c, str, this.f12156q, false, true) == null) ? false : true;
    }

    public final void a(int i2) {
        this.f12157r = true;
        g(i2);
    }

    private void g(int i2) {
        if (this.f12157r) {
            this.f12156q = i2;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f12151l;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            int i3 = this.f12156q;
            if (i3 == 1) {
                this.f12146g.a(true);
                com.mbridge.msdk.advanced.js.a.a(this.f12151l, "showCloseButton", "", null);
            } else if (i3 == 0) {
                this.f12146g.a(false);
                com.mbridge.msdk.advanced.js.a.a(this.f12151l, "hideCloseButton", "", null);
            }
        }
    }

    public final void b(int i2) {
        this.t = true;
        h(i2);
    }

    private void h(int i2) {
        if (this.t) {
            this.f12158s = i2;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f12151l;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.advanced.js.a.a(this.f12151l, "setVolume", CampaignEx.JSON_NATIVE_VIDEO_MUTE, Integer.valueOf(i2));
        }
    }

    public final void c(int i2) {
        this.v = true;
        i(i2);
    }

    private void i(int i2) {
        if (this.v) {
            this.u = i2;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f12151l;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.advanced.js.a.a(this.f12151l, "setVideoPlayMode", "autoPlay", Integer.valueOf(i2));
        }
    }

    private void a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (this.f12153n == null) {
                this.f12153n = f.a().d(com.mbridge.msdk.foundation.controller.b.d().h(), this.f12142c);
            }
            d dVar = new d(this, this.f12148i, campaignEx);
            this.f12149j = dVar;
            if (this.w == 0 || this.x == 0) {
                dVar.a(this.f12144e, "width or height is 0  or width or height is too small");
            } else {
                a(campaignEx, false);
            }
        }
    }

    final void a(CampaignEx campaignEx, boolean z) {
        g();
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.B;
        if (mBOutNativeAdvancedViewGroup == null || mBOutNativeAdvancedViewGroup.getParent() == null) {
            return;
        }
        if (campaignEx != null && z) {
            if (this.f12153n == null) {
                this.f12153n = f.a().d(com.mbridge.msdk.foundation.controller.b.d().h(), this.f12142c);
            }
            this.f12149j = new d(this, this.f12148i, campaignEx);
        }
        if (this.f12146g == null) {
            com.mbridge.msdk.advanced.a.b bVar = new com.mbridge.msdk.advanced.a.b(com.mbridge.msdk.foundation.controller.b.d().g(), this.f12143d, this.f12142c);
            this.f12146g = bVar;
            bVar.a(this);
        }
        b(campaignEx);
    }

    public final String d() {
        if (this.f12141a) {
            com.mbridge.msdk.advanced.a.b bVar = this.f12146g;
            return bVar != null ? bVar.a() : "";
        }
        com.mbridge.msdk.advanced.a.a aVar = this.f12145f;
        return aVar != null ? aVar.a() : "";
    }

    public final String e() {
        if (this.f12141a) {
            com.mbridge.msdk.advanced.a.b bVar = this.f12146g;
            return bVar != null ? bVar.b() : "";
        }
        com.mbridge.msdk.advanced.a.a aVar = this.f12145f;
        return aVar != null ? aVar.b() : "";
    }

    private void b(CampaignEx campaignEx) {
        if (com.mbridge.msdk.advanced.a.c.a(this.f12150k, campaignEx, this.f12143d, this.f12142c)) {
            this.f12146g.a(this.f12149j);
            this.f12146g.a(campaignEx, this.f12150k, true);
        }
    }

    private void g() {
        g(this.f12156q);
        h(this.f12158s);
        i(this.u);
        b(this.z);
        f(w.r(com.mbridge.msdk.foundation.controller.b.d().g()));
    }

    private void a(String str, int i2) {
        this.F = true;
        synchronized (this.y) {
            if (this.f12154o) {
                if (this.f12147h != null) {
                    this.f12147h.a(new e(16, "current unit is loading"), i2);
                    this.f12154o = true;
                }
                return;
            }
            this.f12154o = true;
            boolean z = false;
            if (this.w == 0 || this.x == 0) {
                if (this.f12147h != null) {
                    this.f12147h.a(new e(0, "width or height is 0  or width or height is too small"), i2);
                    return;
                }
                return;
            }
            if (this.f12150k == null) {
                if (this.f12147h != null) {
                    this.f12147h.a(new e(1, "view is not ready"), i2);
                    return;
                }
                return;
            }
            try {
                z = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.a(com.mbridge.msdk.foundation.controller.b.d().g());
            } catch (Exception unused) {
            }
            if (!z) {
                if (this.f12147h != null) {
                    this.f12147h.a(new e(1, "WebView is not available"), i2);
                    return;
                }
                return;
            }
            this.f12150k.clearResStateAndRemoveClose();
            h f2 = f.a().f(com.mbridge.msdk.foundation.controller.b.d().h(), this.f12142c);
            this.f12153n = f2;
            if (f2 == null) {
                this.f12153n = h.c(this.f12142c);
            }
            if (this.f12145f == null) {
                this.f12145f = new com.mbridge.msdk.advanced.a.a(this.f12143d, this.f12142c, 0L);
            }
            b bVar = this.f12147h;
            if (bVar != null) {
                bVar.a(str);
                this.f12145f.a(this.f12147h);
            }
            this.f12150k.resetLoadState();
            this.f12145f.a(this.f12150k);
            this.f12145f.a(this.f12153n);
            this.f12145f.a(this.w, this.x);
            this.f12145f.a(this.f12156q);
            this.f12145f.a(str, i2);
        }
    }

    public final String d(String str) {
        com.mbridge.msdk.advanced.a.a aVar = this.f12145f;
        return aVar != null ? aVar.a(str) : "";
    }

    public final void d(int i2) {
        if (i2 == 1) {
            this.C = true;
        } else if (i2 == 2) {
            this.D = true;
        } else if (i2 == 3) {
            this.E = true;
        }
        try {
            h();
        } catch (Exception unused) {
        }
    }

    public final void e(int i2) {
        if (i2 == 1) {
            this.C = false;
        } else if (i2 == 2) {
            this.D = false;
        } else if (i2 == 3) {
            this.E = false;
        }
        com.mbridge.msdk.advanced.a.b bVar = this.f12146g;
        if (bVar != null) {
            bVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.C && this.D && this.E) {
            CampaignEx a2 = com.mbridge.msdk.advanced.a.c.a(this.f12150k, this.f12143d, this.f12142c, "", this.f12156q, true, true);
            if (a2 != null) {
                a2.getImpReportType();
            }
            if (an.a(this.f12150k.getAdvancedNativeWebview(), 0) || this.B.getAlpha() < 0.5f || this.B.getVisibility() != 0) {
                return;
            }
            com.mbridge.msdk.advanced.a.b bVar = this.f12146g;
            if (bVar != null) {
                bVar.e();
            }
            a(a2);
        }
    }

    public final void f() {
        if (this.f12148i != null) {
            this.f12148i = null;
        }
        if (this.f12147h != null) {
            this.f12147h = null;
        }
        if (this.f12149j != null) {
            this.f12149j = null;
        }
        com.mbridge.msdk.advanced.a.a aVar = this.f12145f;
        if (aVar != null) {
            aVar.a((MBNativeAdvancedView) null);
            this.f12145f.c();
        }
        com.mbridge.msdk.advanced.a.b bVar = this.f12146g;
        if (bVar != null) {
            bVar.d();
        }
        MBNativeAdvancedView mBNativeAdvancedView = this.f12150k;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.destroy();
        }
        com.mbridge.msdk.advanced.common.b.b(this.f12143d + this.f12142c + d());
        com.mbridge.msdk.advanced.view.a aVar2 = this.f12152m;
        if (aVar2 != null) {
            aVar2.a();
        }
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.B;
        if (mBOutNativeAdvancedViewGroup != null) {
            mBOutNativeAdvancedViewGroup.getViewTreeObserver().removeOnScrollChangedListener(this.G);
            this.B.removeAllViews();
            this.B = null;
        }
    }

    public final void a(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        this.x = i2;
        this.w = i3;
        this.B.setLayoutParams(new ViewGroup.LayoutParams(i3, i2));
    }
}
