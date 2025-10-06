package com.mbridge.msdk.advanced.p306b;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.mbridge.msdk.advanced.common.C7326b;
import com.mbridge.msdk.advanced.p305a.C7317a;
import com.mbridge.msdk.advanced.p305a.C7318b;
import com.mbridge.msdk.advanced.p305a.C7319c;
import com.mbridge.msdk.advanced.p309js.C7336a;
import com.mbridge.msdk.advanced.view.C7340a;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7725an;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.C7874a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7355g;
import com.mbridge.msdk.p312c.C7356h;
import org.json.JSONObject;

/* compiled from: NativeAdvancedProvider.java */
/* renamed from: com.mbridge.msdk.advanced.b.c */
/* loaded from: classes3.dex */
public final class C7322c {

    /* renamed from: b */
    private static String f18777b = "NativeAdvancedProvider";

    /* renamed from: B */
    private MBOutNativeAdvancedViewGroup f18779B;

    /* renamed from: C */
    private boolean f18780C;

    /* renamed from: D */
    private boolean f18781D;

    /* renamed from: E */
    private boolean f18782E;

    /* renamed from: c */
    private String f18786c;

    /* renamed from: d */
    private String f18787d;

    /* renamed from: e */
    private MBridgeIds f18788e;

    /* renamed from: f */
    private C7317a f18789f;

    /* renamed from: g */
    private C7318b f18790g;

    /* renamed from: h */
    private C7321b f18791h;

    /* renamed from: i */
    private NativeAdvancedAdListener f18792i;

    /* renamed from: j */
    private C7323d f18793j;

    /* renamed from: k */
    private MBNativeAdvancedView f18794k;

    /* renamed from: l */
    private MBNativeAdvancedWebview f18795l;

    /* renamed from: m */
    private C7340a f18796m;

    /* renamed from: n */
    private C7356h f18797n;

    /* renamed from: o */
    private boolean f18798o;

    /* renamed from: p */
    private C7355g f18799p;

    /* renamed from: z */
    private JSONObject f18809z;

    /* renamed from: a */
    public boolean f18785a = false;

    /* renamed from: q */
    private int f18800q = -1;

    /* renamed from: r */
    private boolean f18801r = false;

    /* renamed from: s */
    private int f18802s = 0;

    /* renamed from: t */
    private boolean f18803t = false;

    /* renamed from: u */
    private int f18804u = 0;

    /* renamed from: v */
    private boolean f18805v = false;

    /* renamed from: w */
    private int f18806w = 0;

    /* renamed from: x */
    private int f18807x = 0;

    /* renamed from: y */
    private Object f18808y = new Object();

    /* renamed from: A */
    private boolean f18778A = false;

    /* renamed from: F */
    private boolean f18783F = true;

    /* renamed from: G */
    private ViewTreeObserver.OnScrollChangedListener f18784G = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.mbridge.msdk.advanced.b.c.1
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            if (C7322c.this.f18783F) {
                C7322c.this.f18783F = false;
                if (C7322c.this.f18779B != null) {
                    C7322c.this.f18779B.postDelayed(new Runnable() { // from class: com.mbridge.msdk.advanced.b.c.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7322c.this.f18783F = true;
                        }
                    }, 1000L);
                }
                try {
                    C7322c.this.m24099h();
                } catch (Exception unused) {
                }
            }
        }
    };

    /* renamed from: a */
    public final boolean m24109a() {
        return this.f18798o;
    }

    /* renamed from: a */
    public final void m24108a(boolean z) {
        this.f18798o = z;
    }

    /* renamed from: b */
    public final MBOutNativeAdvancedViewGroup m24110b() {
        return this.f18779B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.content.Context] */
    public C7322c(String str, String str2, Activity activity) {
        C7340a c7340a;
        ViewGroup.LayoutParams layoutParams;
        this.f18787d = str;
        this.f18786c = str2;
        this.f18788e = new MBridgeIds(str, str2);
        if (this.f18790g == null) {
            C7318b c7318b = new C7318b(C7535b.m25216d().m25238g(), this.f18787d, this.f18786c);
            this.f18790g = c7318b;
            c7318b.m24055a(this);
        }
        if (this.f18795l == null) {
            try {
                this.f18795l = new MBNativeAdvancedWebview(C7535b.m25216d().m25238g());
            } catch (Exception unused) {
            }
            if (this.f18796m == null) {
                try {
                    this.f18796m = new C7340a(this.f18786c, this.f18790g.m24061c(), this);
                } catch (Exception unused2) {
                }
            }
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f18795l;
            if (mBNativeAdvancedWebview != null && (c7340a = this.f18796m) != null) {
                mBNativeAdvancedWebview.setWebViewClient(c7340a);
            }
        }
        if (this.f18794k == null) {
            MBNativeAdvancedView mBNativeAdvancedView = new MBNativeAdvancedView(activity == null ? C7535b.m25216d().m25238g() : activity);
            this.f18794k = mBNativeAdvancedView;
            mBNativeAdvancedView.setAdvancedNativeWebview(this.f18795l);
            MBNativeAdvancedWebview mBNativeAdvancedWebview2 = this.f18795l;
            if (mBNativeAdvancedWebview2 != null && mBNativeAdvancedWebview2.getParent() == null) {
                this.f18794k.addView(this.f18795l, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        if (this.f18779B == null) {
            this.f18779B = new MBOutNativeAdvancedViewGroup(C7535b.m25216d().m25238g());
            if (this.f18806w == 0 || this.f18807x == 0) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams = new ViewGroup.LayoutParams(this.f18806w, this.f18807x);
            }
            this.f18779B.setLayoutParams(layoutParams);
            this.f18779B.setProvider(this);
            this.f18779B.addView(this.f18794k);
            this.f18779B.getViewTreeObserver().addOnScrollChangedListener(this.f18784G);
        }
        if (this.f18799p == null) {
            this.f18799p = new C7355g();
        }
        this.f18799p.m24415a(C7535b.m25216d().m25238g(), C7535b.m25216d().m25239h(), C7535b.m25216d().m25241j(), this.f18786c);
    }

    /* renamed from: a */
    public final void m24107a(JSONObject jSONObject) {
        this.f18778A = true;
        m24094b(jSONObject);
    }

    /* renamed from: b */
    private void m24094b(JSONObject jSONObject) {
        if (this.f18778A) {
            this.f18809z = jSONObject;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f18795l;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            C7336a.m24167a(this.f18795l, "setStyleList", "", jSONObject);
        }
    }

    /* renamed from: f */
    private void m24096f(int i2) {
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f18795l;
        if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
            return;
        }
        try {
            if (this.f18795l != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("netstat", i2);
                C7883g.m27078a().m27080a((WebView) this.f18795l, "onNetstatChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable th) {
            C7712aa.m26192a(f18777b, th.getMessage());
        }
    }

    /* renamed from: c */
    public final int m24113c() {
        return this.f18800q;
    }

    /* renamed from: a */
    public final void m24105a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.f18792i = nativeAdvancedAdListener;
    }

    /* renamed from: a */
    public final void m24106a(String str) {
        if (TextUtils.isEmpty(str)) {
            NativeAdvancedAdListener nativeAdvancedAdListener = this.f18792i;
            if (nativeAdvancedAdListener != null) {
                nativeAdvancedAdListener.onLoadFailed(this.f18788e, "bid  token is null or empty");
                return;
            }
            return;
        }
        m24112b(str);
    }

    /* renamed from: b */
    public final void m24112b(String str) {
        C7321b c7321b = new C7321b(this, this.f18788e);
        this.f18791h = c7321b;
        c7321b.m24086a(this.f18792i);
        this.f18791h.m24087a(str);
        m24089a(str, 2);
    }

    /* renamed from: c */
    public final boolean m24115c(String str) {
        return (this.f18779B == null || C7319c.m24075a(this.f18794k, this.f18787d, this.f18786c, str, this.f18800q, false, true) == null) ? false : true;
    }

    /* renamed from: a */
    public final void m24102a(int i2) {
        this.f18801r = true;
        m24098g(i2);
    }

    /* renamed from: g */
    private void m24098g(int i2) {
        if (this.f18801r) {
            this.f18800q = i2;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f18795l;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            int i3 = this.f18800q;
            if (i3 == 1) {
                this.f18790g.m24059a(true);
                C7336a.m24167a(this.f18795l, "showCloseButton", "", null);
            } else if (i3 == 0) {
                this.f18790g.m24059a(false);
                C7336a.m24167a(this.f18795l, "hideCloseButton", "", null);
            }
        }
    }

    /* renamed from: b */
    public final void m24111b(int i2) {
        this.f18803t = true;
        m24100h(i2);
    }

    /* renamed from: h */
    private void m24100h(int i2) {
        if (this.f18803t) {
            this.f18802s = i2;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f18795l;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            C7336a.m24167a(this.f18795l, "setVolume", CampaignEx.JSON_NATIVE_VIDEO_MUTE, Integer.valueOf(i2));
        }
    }

    /* renamed from: c */
    public final void m24114c(int i2) {
        this.f18805v = true;
        m24101i(i2);
    }

    /* renamed from: i */
    private void m24101i(int i2) {
        if (this.f18805v) {
            this.f18804u = i2;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f18795l;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            C7336a.m24167a(this.f18795l, "setVideoPlayMode", "autoPlay", Integer.valueOf(i2));
        }
    }

    /* renamed from: a */
    private void m24088a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (this.f18797n == null) {
                this.f18797n = C7354f.m24384a().m24397d(C7535b.m25216d().m25239h(), this.f18786c);
            }
            C7323d c7323d = new C7323d(this, this.f18792i, campaignEx);
            this.f18793j = c7323d;
            if (this.f18806w == 0 || this.f18807x == 0) {
                c7323d.m24123a(this.f18788e, "width or height is 0  or width or height is too small");
            } else {
                m24104a(campaignEx, false);
            }
        }
    }

    /* renamed from: a */
    final void m24104a(CampaignEx campaignEx, boolean z) {
        m24097g();
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.f18779B;
        if (mBOutNativeAdvancedViewGroup == null || mBOutNativeAdvancedViewGroup.getParent() == null) {
            return;
        }
        if (campaignEx != null && z) {
            if (this.f18797n == null) {
                this.f18797n = C7354f.m24384a().m24397d(C7535b.m25216d().m25239h(), this.f18786c);
            }
            this.f18793j = new C7323d(this, this.f18792i, campaignEx);
        }
        if (this.f18790g == null) {
            C7318b c7318b = new C7318b(C7535b.m25216d().m25238g(), this.f18787d, this.f18786c);
            this.f18790g = c7318b;
            c7318b.m24055a(this);
        }
        m24093b(campaignEx);
    }

    /* renamed from: d */
    public final String m24116d() {
        if (this.f18785a) {
            C7318b c7318b = this.f18790g;
            return c7318b != null ? c7318b.m24054a() : "";
        }
        C7317a c7317a = this.f18789f;
        return c7317a != null ? c7317a.m24023a() : "";
    }

    /* renamed from: e */
    public final String m24119e() {
        if (this.f18785a) {
            C7318b c7318b = this.f18790g;
            return c7318b != null ? c7318b.m24060b() : "";
        }
        C7317a c7317a = this.f18789f;
        return c7317a != null ? c7317a.m24031b() : "";
    }

    /* renamed from: b */
    private void m24093b(CampaignEx campaignEx) {
        if (C7319c.m24080a(this.f18794k, campaignEx, this.f18787d, this.f18786c)) {
            this.f18790g.m24056a(this.f18793j);
            this.f18790g.m24058a(campaignEx, this.f18794k, true);
        }
    }

    /* renamed from: g */
    private void m24097g() {
        m24098g(this.f18800q);
        m24100h(this.f18802s);
        m24101i(this.f18804u);
        m24094b(this.f18809z);
        m24096f(C7748w.m26456r(C7535b.m25216d().m25238g()));
    }

    /* renamed from: a */
    private void m24089a(String str, int i2) {
        this.f18783F = true;
        synchronized (this.f18808y) {
            if (this.f18798o) {
                if (this.f18791h != null) {
                    this.f18791h.m24084a(new C7592e(16, "current unit is loading"), i2);
                    this.f18798o = true;
                }
                return;
            }
            this.f18798o = true;
            boolean z = false;
            if (this.f18806w == 0 || this.f18807x == 0) {
                if (this.f18791h != null) {
                    this.f18791h.m24084a(new C7592e(0, "width or height is 0  or width or height is too small"), i2);
                    return;
                }
                return;
            }
            if (this.f18794k == null) {
                if (this.f18791h != null) {
                    this.f18791h.m24084a(new C7592e(1, "view is not ready"), i2);
                    return;
                }
                return;
            }
            try {
                z = C7874a.m27063a(C7535b.m25216d().m25238g());
            } catch (Exception unused) {
            }
            if (!z) {
                if (this.f18791h != null) {
                    this.f18791h.m24084a(new C7592e(1, "WebView is not available"), i2);
                    return;
                }
                return;
            }
            this.f18794k.clearResStateAndRemoveClose();
            C7356h m24401f = C7354f.m24384a().m24401f(C7535b.m25216d().m25239h(), this.f18786c);
            this.f18797n = m24401f;
            if (m24401f == null) {
                this.f18797n = C7356h.m24419c(this.f18786c);
            }
            if (this.f18789f == null) {
                this.f18789f = new C7317a(this.f18787d, this.f18786c, 0L);
            }
            C7321b c7321b = this.f18791h;
            if (c7321b != null) {
                c7321b.m24087a(str);
                this.f18789f.m24027a(this.f18791h);
            }
            this.f18794k.resetLoadState();
            this.f18789f.m24028a(this.f18794k);
            this.f18789f.m24029a(this.f18797n);
            this.f18789f.m24026a(this.f18806w, this.f18807x);
            this.f18789f.m24025a(this.f18800q);
            this.f18789f.m24030a(str, i2);
        }
    }

    /* renamed from: d */
    public final String m24117d(String str) {
        C7317a c7317a = this.f18789f;
        return c7317a != null ? c7317a.m24024a(str) : "";
    }

    /* renamed from: d */
    public final void m24118d(int i2) {
        if (i2 == 1) {
            this.f18780C = true;
        } else if (i2 == 2) {
            this.f18781D = true;
        } else if (i2 == 3) {
            this.f18782E = true;
        }
        try {
            m24099h();
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public final void m24120e(int i2) {
        if (i2 == 1) {
            this.f18780C = false;
        } else if (i2 == 2) {
            this.f18781D = false;
        } else if (i2 == 3) {
            this.f18782E = false;
        }
        C7318b c7318b = this.f18790g;
        if (c7318b != null) {
            c7318b.m24064f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m24099h() {
        if (this.f18780C && this.f18781D && this.f18782E) {
            CampaignEx m24075a = C7319c.m24075a(this.f18794k, this.f18787d, this.f18786c, "", this.f18800q, true, true);
            if (m24075a != null) {
                m24075a.getImpReportType();
            }
            if (C7725an.m26334a(this.f18794k.getAdvancedNativeWebview(), 0) || this.f18779B.getAlpha() < 0.5f || this.f18779B.getVisibility() != 0) {
                return;
            }
            C7318b c7318b = this.f18790g;
            if (c7318b != null) {
                c7318b.m24063e();
            }
            m24088a(m24075a);
        }
    }

    /* renamed from: f */
    public final void m24121f() {
        if (this.f18792i != null) {
            this.f18792i = null;
        }
        if (this.f18791h != null) {
            this.f18791h = null;
        }
        if (this.f18793j != null) {
            this.f18793j = null;
        }
        C7317a c7317a = this.f18789f;
        if (c7317a != null) {
            c7317a.m24028a((MBNativeAdvancedView) null);
            this.f18789f.m24032c();
        }
        C7318b c7318b = this.f18790g;
        if (c7318b != null) {
            c7318b.m24062d();
        }
        MBNativeAdvancedView mBNativeAdvancedView = this.f18794k;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.destroy();
        }
        C7326b.m24138b(this.f18787d + this.f18786c + m24116d());
        C7340a c7340a = this.f18796m;
        if (c7340a != null) {
            c7340a.m24192a();
        }
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.f18779B;
        if (mBOutNativeAdvancedViewGroup != null) {
            mBOutNativeAdvancedViewGroup.getViewTreeObserver().removeOnScrollChangedListener(this.f18784G);
            this.f18779B.removeAllViews();
            this.f18779B = null;
        }
    }

    /* renamed from: a */
    public final void m24103a(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        this.f18807x = i2;
        this.f18806w = i3;
        this.f18779B.setLayoutParams(new ViewGroup.LayoutParams(i3, i2));
    }
}
