package com.mbridge.msdk.splash.d;

import android.R;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ao;
import com.mbridge.msdk.foundation.tools.o;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.ZoomOutTypeEnum;
import com.mbridge.msdk.splash.view.MBSplashPopView;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;

/* compiled from: SplashProvider.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    private static String f15680b = "SplashProvider";
    private boolean A;
    private CampaignEx B;
    private MBSplashPopView C;

    /* renamed from: c, reason: collision with root package name */
    private String f15682c;

    /* renamed from: d, reason: collision with root package name */
    private String f15683d;

    /* renamed from: e, reason: collision with root package name */
    private MBridgeIds f15684e;

    /* renamed from: g, reason: collision with root package name */
    private long f15686g;

    /* renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.splash.c.c f15687h;

    /* renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.splash.c.d f15688i;

    /* renamed from: j, reason: collision with root package name */
    private b f15689j;

    /* renamed from: k, reason: collision with root package name */
    private MBSplashShowListener f15690k;

    /* renamed from: l, reason: collision with root package name */
    private d f15691l;

    /* renamed from: m, reason: collision with root package name */
    private MBSplashView f15692m;

    /* renamed from: n, reason: collision with root package name */
    private MBSplashWebview f15693n;

    /* renamed from: o, reason: collision with root package name */
    private ViewGroup f15694o;

    /* renamed from: p, reason: collision with root package name */
    private View f15695p;

    /* renamed from: q, reason: collision with root package name */
    private h f15696q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f15697r;

    /* renamed from: s, reason: collision with root package name */
    private ViewGroup f15698s;
    private g t;
    private boolean u;

    /* renamed from: f, reason: collision with root package name */
    private int f15685f = 5;
    private int v = 1;
    private int w = w.l(com.mbridge.msdk.foundation.controller.b.d().g());
    private int x = w.m(com.mbridge.msdk.foundation.controller.b.d().g());
    private Object y = new Object();
    private Object z = new Object();

    /* renamed from: a, reason: collision with root package name */
    public boolean f15681a = false;
    private boolean D = false;

    public final void a(ViewGroup viewGroup) {
        this.f15698s = viewGroup;
    }

    public final boolean a() {
        return this.f15697r;
    }

    public final void a(boolean z) {
        this.f15697r = z;
    }

    public final void a(int i2) {
        this.v = i2;
    }

    public c(String str, String str2) {
        this.f15683d = str;
        this.f15682c = str2;
        this.f15684e = new MBridgeIds(str, str2);
        if (this.f15688i == null) {
            this.f15688i = new com.mbridge.msdk.splash.c.d(com.mbridge.msdk.foundation.controller.b.d().g(), this.f15683d, this.f15682c);
        }
        if (this.f15693n == null) {
            try {
                this.f15693n = new MBSplashWebview(com.mbridge.msdk.foundation.controller.b.d().g());
            } catch (Exception unused) {
            }
            MBSplashWebview mBSplashWebview = this.f15693n;
            if (mBSplashWebview != null) {
                mBSplashWebview.setWebViewClient(new com.mbridge.msdk.splash.view.a(this.f15682c, this.f15688i.a()));
            }
        }
        if (this.f15692m == null) {
            MBSplashView mBSplashView = new MBSplashView(com.mbridge.msdk.foundation.controller.b.d().g());
            this.f15692m = mBSplashView;
            mBSplashView.setSplashWebview(this.f15693n);
        }
        if (this.t == null) {
            this.t = new g();
        }
        this.t.a(com.mbridge.msdk.foundation.controller.b.d().g(), com.mbridge.msdk.foundation.controller.b.d().h(), com.mbridge.msdk.foundation.controller.b.d().j(), this.f15682c);
    }

    public final void a(long j2) {
        this.f15686g = j2;
    }

    public final long b() {
        return this.f15686g;
    }

    public final boolean c() {
        return this.u;
    }

    public final void a(MBSplashLoadListener mBSplashLoadListener) {
        if (this.f15689j == null) {
            this.f15689j = new b(this, this.f15684e);
        }
        this.f15689j.a(mBSplashLoadListener);
    }

    public final void a(MBSplashShowListener mBSplashShowListener) {
        this.f15690k = mBSplashShowListener;
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            b bVar = this.f15689j;
            if (bVar != null) {
                bVar.a("token is null or empty", 1);
                return;
            }
            return;
        }
        a(str, 1);
    }

    public final void b(String str) {
        a(str, 1);
    }

    public final void a(String str, Activity activity) {
        ViewGroup a2 = a(activity);
        if (a2 == null) {
            b bVar = this.f15689j;
            if (bVar != null) {
                bVar.a("activity is except,please check it", 1);
                return;
            }
            return;
        }
        a(str, a2);
    }

    public final void a(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            b bVar = this.f15689j;
            if (bVar != null) {
                bVar.a("token is null or empty", 1);
                return;
            }
            return;
        }
        b(str, viewGroup);
    }

    public final void b(String str, Activity activity) {
        ViewGroup a2 = a(activity);
        if (a2 == null) {
            b bVar = this.f15689j;
            if (bVar != null) {
                bVar.a("activity is except,please check it", 1);
                return;
            }
            return;
        }
        b(str, a2);
    }

    public final void b(String str, ViewGroup viewGroup) {
        this.f15694o = viewGroup;
        MBSplashView mBSplashView = this.f15692m;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        a(str, 2);
    }

    public final boolean c(String str) {
        return com.mbridge.msdk.splash.c.b.a(this.f15692m, this.f15683d, this.f15682c, str, this.u, this.f15685f, false, true) != null;
    }

    public final void b(boolean z) {
        this.u = z;
    }

    public final void b(int i2) {
        this.f15685f = i2;
    }

    public final int d() {
        return this.f15685f;
    }

    public final void a(int i2, int i3) {
        b(i3, i2);
    }

    public final String e() {
        if (!this.f15681a) {
            com.mbridge.msdk.splash.c.c cVar = this.f15687h;
            return cVar != null ? cVar.a() : "";
        }
        com.mbridge.msdk.splash.c.d dVar = this.f15688i;
        return dVar != null ? dVar.b() : "";
    }

    public final String f() {
        if (!this.f15681a) {
            com.mbridge.msdk.splash.c.c cVar = this.f15687h;
            return cVar != null ? cVar.b() : "";
        }
        com.mbridge.msdk.splash.c.d dVar = this.f15688i;
        return dVar != null ? dVar.c() : "";
    }

    public final void c(String str, Activity activity) {
        ViewGroup a2 = a(activity);
        if (a2 == null) {
            MBSplashShowListener mBSplashShowListener = this.f15690k;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f15684e, "activity is except,please check it");
                return;
            }
            return;
        }
        c(str, a2);
    }

    public final void c(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            MBSplashShowListener mBSplashShowListener = this.f15690k;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f15684e, "token is null or empty");
                return;
            }
            return;
        }
        d(str, viewGroup);
    }

    public final void d(String str, Activity activity) {
        ViewGroup a2 = a(activity);
        if (a2 == null) {
            MBSplashShowListener mBSplashShowListener = this.f15690k;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f15684e, "activity is except,please check it");
                return;
            }
            return;
        }
        d(str, a2);
    }

    public final void d(String str, ViewGroup viewGroup) {
        this.f15694o = viewGroup;
        MBSplashView mBSplashView = this.f15692m;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        CampaignEx a2 = com.mbridge.msdk.splash.c.b.a(this.f15692m, this.f15683d, this.f15682c, str, this.u, this.f15685f, true, false);
        if (a2 != null) {
            if (this.f15696q == null) {
                this.f15696q = f.a().c(com.mbridge.msdk.foundation.controller.b.d().h(), this.f15682c);
            }
            d dVar = new d(this, this.f15690k, a2);
            this.f15691l = dVar;
            if (this.w == 0 || this.x == 0) {
                dVar.a(this.f15684e, "width or height is 0  or width or height is too small");
                return;
            }
            int i2 = this.f15685f;
            if (i2 < 2 || i2 > 10) {
                dVar.a(this.f15684e, "countDownTime must in 2 - 10 ,but now is " + this.f15685f);
                return;
            }
            a(a2, this.f15696q.o(), false);
            return;
        }
        MBSplashShowListener mBSplashShowListener = this.f15690k;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowFailed(this.f15684e, "campaignEx is vali");
        }
    }

    final void a(CampaignEx campaignEx, int i2, boolean z) {
        if (campaignEx != null && z) {
            if (this.f15696q == null) {
                this.f15696q = f.a().c(com.mbridge.msdk.foundation.controller.b.d().h(), this.f15682c);
            }
            this.f15691l = new d(this, this.f15690k, campaignEx);
        }
        ViewGroup viewGroup = this.f15694o;
        if (viewGroup == null) {
            d dVar = this.f15691l;
            if (dVar != null) {
                dVar.a(this.f15684e, "container is null");
                return;
            }
            return;
        }
        if (this.f15688i == null) {
            this.f15688i = new com.mbridge.msdk.splash.c.d(viewGroup.getContext(), this.f15683d, this.f15682c);
        }
        this.B = campaignEx;
        b(campaignEx, i2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final CampaignEx campaignEx, final int i2, final boolean z) {
        if (!com.mbridge.msdk.splash.c.b.a(this.f15692m, campaignEx)) {
            if (i2 > 0) {
                this.f15688i.f15632a.postDelayed(new Runnable() { // from class: com.mbridge.msdk.splash.d.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.this.b(campaignEx, i2 - 1, z);
                    }
                }, 1L);
                return;
            }
            d dVar = this.f15691l;
            if (dVar != null) {
                dVar.a(this.f15684e, "campaignEx is not ready");
                return;
            }
            return;
        }
        d(true);
        ViewGroup.LayoutParams layoutParams = this.f15694o.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
        this.f15694o.setLayoutParams(layoutParams);
        this.f15694o.removeAllViews();
        this.f15688i.a(this.f15685f);
        this.f15688i.a(this.f15698s);
        this.f15688i.a(this.f15691l);
        aa.d(f15680b, "start show process");
        ViewGroup viewGroup = this.f15694o;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            ao.a(this.f15692m);
            this.f15694o.addView(this.f15692m);
        }
        this.f15688i.a(this.u);
        this.f15688i.a(campaignEx, this.f15692m);
    }

    private void a(String str, int i2) {
        boolean z;
        synchronized (this.y) {
            if (this.f15697r) {
                b bVar = this.f15689j;
                if (bVar != null) {
                    bVar.a("current unit is loading", i2);
                    this.f15697r = true;
                }
                return;
            }
            this.f15697r = true;
            int i3 = this.f15685f;
            if (i3 < 2 || i3 > 10) {
                b bVar2 = this.f15689j;
                if (bVar2 != null) {
                    bVar2.a("countDownTime must in 2 - 10 ,but now is " + this.f15685f, i2);
                    return;
                }
                return;
            }
            if (this.w == 0 || this.x == 0) {
                b bVar3 = this.f15689j;
                if (bVar3 != null) {
                    bVar3.a("width or height is 0  or width or height is too small", i2);
                    return;
                }
                return;
            }
            try {
                z = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.a(com.mbridge.msdk.foundation.controller.b.d().g());
            } catch (Exception unused) {
                z = false;
            }
            if (!z) {
                b bVar4 = this.f15689j;
                if (bVar4 != null) {
                    bVar4.a("WebView is not available", i2);
                    return;
                }
                return;
            }
            this.f15692m.clearResState();
            this.f15696q = f.a().c(com.mbridge.msdk.foundation.controller.b.d().h(), this.f15682c);
            if (this.f15687h == null) {
                this.f15687h = new com.mbridge.msdk.splash.c.c(this.f15683d, this.f15682c, this.f15686g * 1000);
            }
            b bVar5 = this.f15689j;
            if (bVar5 != null) {
                bVar5.a(str);
                this.f15687h.a(this.f15689j);
            }
            this.f15692m.resetLoadState();
            this.f15687h.a(this.f15685f);
            this.f15687h.a(this.f15692m);
            this.f15687h.a(this.f15696q);
            this.f15687h.a(this.w, this.x);
            this.f15687h.a(this.u);
            this.f15687h.b(this.v);
            this.f15687h.a(str, i2);
        }
    }

    public final void a(View view, RelativeLayout.LayoutParams layoutParams) {
        this.f15695p = view;
        if (view != null) {
            b(layoutParams.width, layoutParams.height);
            MBSplashView mBSplashView = this.f15692m;
            if (mBSplashView != null) {
                mBSplashView.setIconVg(view, layoutParams);
            }
        }
    }

    private void b(int i2, int i3) {
        int l2 = w.l(com.mbridge.msdk.foundation.controller.b.d().g());
        int m2 = w.m(com.mbridge.msdk.foundation.controller.b.d().g());
        int i4 = this.v;
        if (i4 == 1) {
            if (m2 >= i3 * 4) {
                this.x = m2 - i3;
                this.w = l2;
                return;
            } else {
                this.x = 0;
                this.w = 0;
                return;
            }
        }
        if (i4 == 2) {
            if (l2 >= i2 * 4) {
                this.w = l2 - i2;
                this.x = m2;
            } else {
                this.x = 0;
                this.w = 0;
            }
        }
    }

    public final void c(boolean z) {
        this.A = z;
    }

    public final ViewGroup a(ZoomOutTypeEnum zoomOutTypeEnum) {
        MBSplashPopView mBSplashPopView = new MBSplashPopView(com.mbridge.msdk.foundation.controller.b.d().g(), new MBSplashPopView.a(this.f15683d, this.f15682c, zoomOutTypeEnum.getIndex(), this.B), this.f15691l);
        this.C = mBSplashPopView;
        return mBSplashPopView;
    }

    public final void g() {
        this.D = true;
        MBSplashPopView mBSplashPopView = this.C;
        if (mBSplashPopView != null) {
            mBSplashPopView.startCountDown();
        }
    }

    public final void h() {
        this.D = false;
        MBSplashShowListener mBSplashShowListener = this.f15690k;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onZoomOutPlayFinish(new MBridgeIds(this.f15683d, this.f15682c));
        }
        MBSplashPopView mBSplashPopView = this.C;
        if (mBSplashPopView != null) {
            mBSplashPopView.release();
        }
    }

    public final void i() {
        com.mbridge.msdk.splash.c.d dVar = this.f15688i;
        if (dVar != null) {
            dVar.e();
        }
        MBSplashPopView mBSplashPopView = this.C;
        if (mBSplashPopView == null || !this.D) {
            return;
        }
        mBSplashPopView.reStartCountDown();
    }

    public final void d(final boolean z) {
        MBSplashWebview mBSplashWebview = this.f15693n;
        if (mBSplashWebview != null) {
            mBSplashWebview.setOnTouchListener(new View.OnTouchListener() { // from class: com.mbridge.msdk.splash.d.c.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return !z;
                }
            });
        }
        MBSplashView mBSplashView = this.f15692m;
        if (mBSplashView != null) {
            mBSplashView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mbridge.msdk.splash.d.c.3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return !z;
                }
            });
        }
    }

    private ViewGroup a(Activity activity) {
        Throwable th;
        ViewGroup viewGroup;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (activity == null) {
            aa.c(f15680b, "splash can't show because, activity is null or activity is finishing");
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

    public final void a(int i2, int i3, int i4, int i5) {
        try {
            MBSplashView mBSplashView = this.f15692m;
            if (mBSplashView != null) {
                mBSplashView.setNotchPadding(i2, i3, i4, i5);
            }
            if (this.f15693n != null) {
                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView) this.f15693n, "oncutoutfetched", Base64.encodeToString(o.a(-999, i2, i3, i4, i5).getBytes(), 0));
            }
        } catch (Throwable th) {
            aa.d(f15680b, th.getMessage());
        }
    }

    public final void j() {
        com.mbridge.msdk.splash.c.d dVar = this.f15688i;
        if (dVar != null) {
            dVar.f();
        }
        MBSplashPopView mBSplashPopView = this.C;
        if (mBSplashPopView == null || !this.D) {
            return;
        }
        mBSplashPopView.pauseCountDown();
    }

    public final void k() {
        this.B = null;
        if (this.f15690k != null) {
            this.f15690k = null;
        }
        if (this.f15689j != null) {
            this.f15689j = null;
        }
        if (this.f15691l != null) {
            this.f15691l = null;
        }
        com.mbridge.msdk.splash.c.c cVar = this.f15687h;
        if (cVar != null) {
            cVar.c();
        }
        com.mbridge.msdk.splash.c.d dVar = this.f15688i;
        if (dVar != null) {
            dVar.d();
        }
    }
}
