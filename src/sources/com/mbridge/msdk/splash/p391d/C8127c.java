package com.mbridge.msdk.splash.p391d;

import android.R;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7726ao;
import com.mbridge.msdk.foundation.tools.C7740o;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.C7874a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.ZoomOutTypeEnum;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7355g;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.splash.p390c.C8121b;
import com.mbridge.msdk.splash.p390c.C8122c;
import com.mbridge.msdk.splash.p390c.C8123d;
import com.mbridge.msdk.splash.view.C8159a;
import com.mbridge.msdk.splash.view.MBSplashPopView;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;

/* compiled from: SplashProvider.java */
/* renamed from: com.mbridge.msdk.splash.d.c */
/* loaded from: classes3.dex */
public final class C8127c {

    /* renamed from: b */
    private static String f22853b = "SplashProvider";

    /* renamed from: A */
    private boolean f22854A;

    /* renamed from: B */
    private CampaignEx f22855B;

    /* renamed from: C */
    private MBSplashPopView f22856C;

    /* renamed from: c */
    private String f22859c;

    /* renamed from: d */
    private String f22860d;

    /* renamed from: e */
    private MBridgeIds f22861e;

    /* renamed from: g */
    private long f22863g;

    /* renamed from: h */
    private C8122c f22864h;

    /* renamed from: i */
    private C8123d f22865i;

    /* renamed from: j */
    private C8126b f22866j;

    /* renamed from: k */
    private MBSplashShowListener f22867k;

    /* renamed from: l */
    private C8128d f22868l;

    /* renamed from: m */
    private MBSplashView f22869m;

    /* renamed from: n */
    private MBSplashWebview f22870n;

    /* renamed from: o */
    private ViewGroup f22871o;

    /* renamed from: p */
    private View f22872p;

    /* renamed from: q */
    private C7356h f22873q;

    /* renamed from: r */
    private boolean f22874r;

    /* renamed from: s */
    private ViewGroup f22875s;

    /* renamed from: t */
    private C7355g f22876t;

    /* renamed from: u */
    private boolean f22877u;

    /* renamed from: f */
    private int f22862f = 5;

    /* renamed from: v */
    private int f22878v = 1;

    /* renamed from: w */
    private int f22879w = C7748w.m26444l(C7535b.m25216d().m25238g());

    /* renamed from: x */
    private int f22880x = C7748w.m26446m(C7535b.m25216d().m25238g());

    /* renamed from: y */
    private Object f22881y = new Object();

    /* renamed from: z */
    private Object f22882z = new Object();

    /* renamed from: a */
    public boolean f22858a = false;

    /* renamed from: D */
    private boolean f22857D = false;

    /* renamed from: a */
    public final void m27753a(ViewGroup viewGroup) {
        this.f22875s = viewGroup;
    }

    /* renamed from: a */
    public final boolean m27761a() {
        return this.f22874r;
    }

    /* renamed from: a */
    public final void m27760a(boolean z) {
        this.f22874r = z;
    }

    /* renamed from: a */
    public final void m27748a(int i2) {
        this.f22878v = i2;
    }

    public C8127c(String str, String str2) {
        this.f22860d = str;
        this.f22859c = str2;
        this.f22861e = new MBridgeIds(str, str2);
        if (this.f22865i == null) {
            this.f22865i = new C8123d(C7535b.m25216d().m25238g(), this.f22860d, this.f22859c);
        }
        if (this.f22870n == null) {
            try {
                this.f22870n = new MBSplashWebview(C7535b.m25216d().m25238g());
            } catch (Exception unused) {
            }
            MBSplashWebview mBSplashWebview = this.f22870n;
            if (mBSplashWebview != null) {
                mBSplashWebview.setWebViewClient(new C8159a(this.f22859c, this.f22865i.m27700a()));
            }
        }
        if (this.f22869m == null) {
            MBSplashView mBSplashView = new MBSplashView(C7535b.m25216d().m25238g());
            this.f22869m = mBSplashView;
            mBSplashView.setSplashWebview(this.f22870n);
        }
        if (this.f22876t == null) {
            this.f22876t = new C7355g();
        }
        this.f22876t.m24415a(C7535b.m25216d().m25238g(), C7535b.m25216d().m25239h(), C7535b.m25216d().m25241j(), this.f22859c);
    }

    /* renamed from: a */
    public final void m27751a(long j2) {
        this.f22863g = j2;
    }

    /* renamed from: b */
    public final long m27762b() {
        return this.f22863g;
    }

    /* renamed from: c */
    public final boolean m27771c() {
        return this.f22877u;
    }

    /* renamed from: a */
    public final void m27755a(MBSplashLoadListener mBSplashLoadListener) {
        if (this.f22866j == null) {
            this.f22866j = new C8126b(this, this.f22861e);
        }
        this.f22866j.m27739a(mBSplashLoadListener);
    }

    /* renamed from: a */
    public final void m27756a(MBSplashShowListener mBSplashShowListener) {
        this.f22867k = mBSplashShowListener;
    }

    /* renamed from: a */
    public final void m27757a(String str) {
        if (TextUtils.isEmpty(str)) {
            C8126b c8126b = this.f22866j;
            if (c8126b != null) {
                c8126b.m27741a("token is null or empty", 1);
                return;
            }
            return;
        }
        m27744a(str, 1);
    }

    /* renamed from: b */
    public final void m27764b(String str) {
        m27744a(str, 1);
    }

    /* renamed from: a */
    public final void m27758a(String str, Activity activity) {
        ViewGroup m27742a = m27742a(activity);
        if (m27742a == null) {
            C8126b c8126b = this.f22866j;
            if (c8126b != null) {
                c8126b.m27741a("activity is except,please check it", 1);
                return;
            }
            return;
        }
        m27759a(str, m27742a);
    }

    /* renamed from: a */
    public final void m27759a(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            C8126b c8126b = this.f22866j;
            if (c8126b != null) {
                c8126b.m27741a("token is null or empty", 1);
                return;
            }
            return;
        }
        m27766b(str, viewGroup);
    }

    /* renamed from: b */
    public final void m27765b(String str, Activity activity) {
        ViewGroup m27742a = m27742a(activity);
        if (m27742a == null) {
            C8126b c8126b = this.f22866j;
            if (c8126b != null) {
                c8126b.m27741a("activity is except,please check it", 1);
                return;
            }
            return;
        }
        m27766b(str, m27742a);
    }

    /* renamed from: b */
    public final void m27766b(String str, ViewGroup viewGroup) {
        this.f22871o = viewGroup;
        MBSplashView mBSplashView = this.f22869m;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        m27744a(str, 2);
    }

    /* renamed from: c */
    public final boolean m27772c(String str) {
        return C8121b.m27618a(this.f22869m, this.f22860d, this.f22859c, str, this.f22877u, this.f22862f, false, true) != null;
    }

    /* renamed from: b */
    public final void m27767b(boolean z) {
        this.f22877u = z;
    }

    /* renamed from: b */
    public final void m27763b(int i2) {
        this.f22862f = i2;
    }

    /* renamed from: d */
    public final int m27773d() {
        return this.f22862f;
    }

    /* renamed from: a */
    public final void m27749a(int i2, int i3) {
        m27745b(i3, i2);
    }

    /* renamed from: e */
    public final String m27777e() {
        if (!this.f22858a) {
            C8122c c8122c = this.f22864h;
            return c8122c != null ? c8122c.m27660a() : "";
        }
        C8123d c8123d = this.f22865i;
        return c8123d != null ? c8123d.m27707b() : "";
    }

    /* renamed from: f */
    public final String m27778f() {
        if (!this.f22858a) {
            C8122c c8122c = this.f22864h;
            return c8122c != null ? c8122c.m27668b() : "";
        }
        C8123d c8123d = this.f22865i;
        return c8123d != null ? c8123d.m27708c() : "";
    }

    /* renamed from: c */
    public final void m27768c(String str, Activity activity) {
        ViewGroup m27742a = m27742a(activity);
        if (m27742a == null) {
            MBSplashShowListener mBSplashShowListener = this.f22867k;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f22861e, "activity is except,please check it");
                return;
            }
            return;
        }
        m27769c(str, m27742a);
    }

    /* renamed from: c */
    public final void m27769c(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            MBSplashShowListener mBSplashShowListener = this.f22867k;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f22861e, "token is null or empty");
                return;
            }
            return;
        }
        m27775d(str, viewGroup);
    }

    /* renamed from: d */
    public final void m27774d(String str, Activity activity) {
        ViewGroup m27742a = m27742a(activity);
        if (m27742a == null) {
            MBSplashShowListener mBSplashShowListener = this.f22867k;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f22861e, "activity is except,please check it");
                return;
            }
            return;
        }
        m27775d(str, m27742a);
    }

    /* renamed from: d */
    public final void m27775d(String str, ViewGroup viewGroup) {
        this.f22871o = viewGroup;
        MBSplashView mBSplashView = this.f22869m;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        CampaignEx m27618a = C8121b.m27618a(this.f22869m, this.f22860d, this.f22859c, str, this.f22877u, this.f22862f, true, false);
        if (m27618a != null) {
            if (this.f22873q == null) {
                this.f22873q = C7354f.m24384a().m24395c(C7535b.m25216d().m25239h(), this.f22859c);
            }
            C8128d c8128d = new C8128d(this, this.f22867k, m27618a);
            this.f22868l = c8128d;
            if (this.f22879w == 0 || this.f22880x == 0) {
                c8128d.m27788a(this.f22861e, "width or height is 0  or width or height is too small");
                return;
            }
            int i2 = this.f22862f;
            if (i2 < 2 || i2 > 10) {
                c8128d.m27788a(this.f22861e, "countDownTime must in 2 - 10 ,but now is " + this.f22862f);
                return;
            }
            m27754a(m27618a, this.f22873q.m24442o(), false);
            return;
        }
        MBSplashShowListener mBSplashShowListener = this.f22867k;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowFailed(this.f22861e, "campaignEx is vali");
        }
    }

    /* renamed from: a */
    final void m27754a(CampaignEx campaignEx, int i2, boolean z) {
        if (campaignEx != null && z) {
            if (this.f22873q == null) {
                this.f22873q = C7354f.m24384a().m24395c(C7535b.m25216d().m25239h(), this.f22859c);
            }
            this.f22868l = new C8128d(this, this.f22867k, campaignEx);
        }
        ViewGroup viewGroup = this.f22871o;
        if (viewGroup == null) {
            C8128d c8128d = this.f22868l;
            if (c8128d != null) {
                c8128d.m27788a(this.f22861e, "container is null");
                return;
            }
            return;
        }
        if (this.f22865i == null) {
            this.f22865i = new C8123d(viewGroup.getContext(), this.f22860d, this.f22859c);
        }
        this.f22855B = campaignEx;
        m27746b(campaignEx, i2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m27746b(final CampaignEx campaignEx, final int i2, final boolean z) {
        if (!C8121b.m27625a(this.f22869m, campaignEx)) {
            if (i2 > 0) {
                this.f22865i.f22801a.postDelayed(new Runnable() { // from class: com.mbridge.msdk.splash.d.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8127c.this.m27746b(campaignEx, i2 - 1, z);
                    }
                }, 1L);
                return;
            }
            C8128d c8128d = this.f22868l;
            if (c8128d != null) {
                c8128d.m27788a(this.f22861e, "campaignEx is not ready");
                return;
            }
            return;
        }
        m27776d(true);
        ViewGroup.LayoutParams layoutParams = this.f22871o.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
        this.f22871o.setLayoutParams(layoutParams);
        this.f22871o.removeAllViews();
        this.f22865i.m27701a(this.f22862f);
        this.f22865i.m27702a(this.f22875s);
        this.f22865i.m27705a(this.f22868l);
        C7712aa.m26198d(f22853b, "start show process");
        ViewGroup viewGroup = this.f22871o;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            C7726ao.m26337a(this.f22869m);
            this.f22871o.addView(this.f22869m);
        }
        this.f22865i.m27706a(this.f22877u);
        this.f22865i.m27704a(campaignEx, this.f22869m);
    }

    /* renamed from: a */
    private void m27744a(String str, int i2) {
        boolean z;
        synchronized (this.f22881y) {
            if (this.f22874r) {
                C8126b c8126b = this.f22866j;
                if (c8126b != null) {
                    c8126b.m27741a("current unit is loading", i2);
                    this.f22874r = true;
                }
                return;
            }
            this.f22874r = true;
            int i3 = this.f22862f;
            if (i3 < 2 || i3 > 10) {
                C8126b c8126b2 = this.f22866j;
                if (c8126b2 != null) {
                    c8126b2.m27741a("countDownTime must in 2 - 10 ,but now is " + this.f22862f, i2);
                    return;
                }
                return;
            }
            if (this.f22879w == 0 || this.f22880x == 0) {
                C8126b c8126b3 = this.f22866j;
                if (c8126b3 != null) {
                    c8126b3.m27741a("width or height is 0  or width or height is too small", i2);
                    return;
                }
                return;
            }
            try {
                z = C7874a.m27063a(C7535b.m25216d().m25238g());
            } catch (Exception unused) {
                z = false;
            }
            if (!z) {
                C8126b c8126b4 = this.f22866j;
                if (c8126b4 != null) {
                    c8126b4.m27741a("WebView is not available", i2);
                    return;
                }
                return;
            }
            this.f22869m.clearResState();
            this.f22873q = C7354f.m24384a().m24395c(C7535b.m25216d().m25239h(), this.f22859c);
            if (this.f22864h == null) {
                this.f22864h = new C8122c(this.f22860d, this.f22859c, this.f22863g * 1000);
            }
            C8126b c8126b5 = this.f22866j;
            if (c8126b5 != null) {
                c8126b5.m27740a(str);
                this.f22864h.m27664a(this.f22866j);
            }
            this.f22869m.resetLoadState();
            this.f22864h.m27661a(this.f22862f);
            this.f22864h.m27665a(this.f22869m);
            this.f22864h.m27663a(this.f22873q);
            this.f22864h.m27662a(this.f22879w, this.f22880x);
            this.f22864h.m27667a(this.f22877u);
            this.f22864h.m27669b(this.f22878v);
            this.f22864h.m27666a(str, i2);
        }
    }

    /* renamed from: a */
    public final void m27752a(View view, RelativeLayout.LayoutParams layoutParams) {
        this.f22872p = view;
        if (view != null) {
            m27745b(layoutParams.width, layoutParams.height);
            MBSplashView mBSplashView = this.f22869m;
            if (mBSplashView != null) {
                mBSplashView.setIconVg(view, layoutParams);
            }
        }
    }

    /* renamed from: b */
    private void m27745b(int i2, int i3) {
        int m26444l = C7748w.m26444l(C7535b.m25216d().m25238g());
        int m26446m = C7748w.m26446m(C7535b.m25216d().m25238g());
        int i4 = this.f22878v;
        if (i4 == 1) {
            if (m26446m >= i3 * 4) {
                this.f22880x = m26446m - i3;
                this.f22879w = m26444l;
                return;
            } else {
                this.f22880x = 0;
                this.f22879w = 0;
                return;
            }
        }
        if (i4 == 2) {
            if (m26444l >= i2 * 4) {
                this.f22879w = m26444l - i2;
                this.f22880x = m26446m;
            } else {
                this.f22880x = 0;
                this.f22879w = 0;
            }
        }
    }

    /* renamed from: c */
    public final void m27770c(boolean z) {
        this.f22854A = z;
    }

    /* renamed from: a */
    public final ViewGroup m27747a(ZoomOutTypeEnum zoomOutTypeEnum) {
        MBSplashPopView mBSplashPopView = new MBSplashPopView(C7535b.m25216d().m25238g(), new MBSplashPopView.C8157a(this.f22860d, this.f22859c, zoomOutTypeEnum.getIndex(), this.f22855B), this.f22868l);
        this.f22856C = mBSplashPopView;
        return mBSplashPopView;
    }

    /* renamed from: g */
    public final void m27779g() {
        this.f22857D = true;
        MBSplashPopView mBSplashPopView = this.f22856C;
        if (mBSplashPopView != null) {
            mBSplashPopView.startCountDown();
        }
    }

    /* renamed from: h */
    public final void m27780h() {
        this.f22857D = false;
        MBSplashShowListener mBSplashShowListener = this.f22867k;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onZoomOutPlayFinish(new MBridgeIds(this.f22860d, this.f22859c));
        }
        MBSplashPopView mBSplashPopView = this.f22856C;
        if (mBSplashPopView != null) {
            mBSplashPopView.release();
        }
    }

    /* renamed from: i */
    public final void m27781i() {
        C8123d c8123d = this.f22865i;
        if (c8123d != null) {
            c8123d.m27710e();
        }
        MBSplashPopView mBSplashPopView = this.f22856C;
        if (mBSplashPopView == null || !this.f22857D) {
            return;
        }
        mBSplashPopView.reStartCountDown();
    }

    /* renamed from: d */
    public final void m27776d(final boolean z) {
        MBSplashWebview mBSplashWebview = this.f22870n;
        if (mBSplashWebview != null) {
            mBSplashWebview.setOnTouchListener(new View.OnTouchListener() { // from class: com.mbridge.msdk.splash.d.c.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return !z;
                }
            });
        }
        MBSplashView mBSplashView = this.f22869m;
        if (mBSplashView != null) {
            mBSplashView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mbridge.msdk.splash.d.c.3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return !z;
                }
            });
        }
    }

    /* renamed from: a */
    private ViewGroup m27742a(Activity activity) {
        Throwable th;
        ViewGroup viewGroup;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (activity == null) {
            C7712aa.m26197c(f22853b, "splash can't show because, activity is null or activity is finishing");
            return null;
        }
        try {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
        } catch (Throwable th2) {
            th = th2;
            viewGroup = null;
        }
        try {
            try {
                return (ViewGroup) viewGroup.getChildAt(0);
            } catch (Exception e2) {
                e2.printStackTrace();
                return viewGroup;
            }
        } catch (Throwable th3) {
            th = th3;
            th.printStackTrace();
            return viewGroup;
        }
    }

    /* renamed from: a */
    public final void m27750a(int i2, int i3, int i4, int i5) {
        try {
            MBSplashView mBSplashView = this.f22869m;
            if (mBSplashView != null) {
                mBSplashView.setNotchPadding(i2, i3, i4, i5);
            }
            if (this.f22870n != null) {
                C7883g.m27078a().m27080a((WebView) this.f22870n, "oncutoutfetched", Base64.encodeToString(C7740o.m26386a(-999, i2, i3, i4, i5).getBytes(), 0));
            }
        } catch (Throwable th) {
            C7712aa.m26198d(f22853b, th.getMessage());
        }
    }

    /* renamed from: j */
    public final void m27782j() {
        C8123d c8123d = this.f22865i;
        if (c8123d != null) {
            c8123d.m27711f();
        }
        MBSplashPopView mBSplashPopView = this.f22856C;
        if (mBSplashPopView == null || !this.f22857D) {
            return;
        }
        mBSplashPopView.pauseCountDown();
    }

    /* renamed from: k */
    public final void m27783k() {
        this.f22855B = null;
        if (this.f22867k != null) {
            this.f22867k = null;
        }
        if (this.f22866j != null) {
            this.f22866j = null;
        }
        if (this.f22868l != null) {
            this.f22868l = null;
        }
        C8122c c8122c = this.f22864h;
        if (c8122c != null) {
            c8122c.m27670c();
        }
        C8123d c8123d = this.f22865i;
        if (c8123d != null) {
            c8123d.m27709d();
        }
    }
}
