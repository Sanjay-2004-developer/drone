package com.mbridge.msdk.video.signal.a;

import android.app.Activity;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.video.signal.c;

/* compiled from: DefaultJSCommon.java */
/* loaded from: classes4.dex */
public class c implements com.mbridge.msdk.video.signal.c {

    /* renamed from: i, reason: collision with root package name */
    protected String f16487i;

    /* renamed from: j, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.d.c f16488j;

    /* renamed from: k, reason: collision with root package name */
    protected com.mbridge.msdk.click.a f16489k;

    /* renamed from: a, reason: collision with root package name */
    protected boolean f16479a = false;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f16480b = false;

    /* renamed from: c, reason: collision with root package name */
    protected int f16481c = 0;

    /* renamed from: d, reason: collision with root package name */
    protected int f16482d = 0;

    /* renamed from: e, reason: collision with root package name */
    protected int f16483e = 0;

    /* renamed from: f, reason: collision with root package name */
    protected int f16484f = 0;

    /* renamed from: g, reason: collision with root package name */
    protected int f16485g = 1;

    /* renamed from: h, reason: collision with root package name */
    protected int f16486h = -1;

    /* renamed from: l, reason: collision with root package name */
    public c.a f16490l = new a();

    /* renamed from: m, reason: collision with root package name */
    protected int f16491m = 2;

    @Override // com.mbridge.msdk.video.signal.c
    public void f() {
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void a(int i2) {
        this.f16491m = i2;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void c(int i2) {
        this.f16481c = i2;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void b(int i2) {
        this.f16482d = i2;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void d(int i2) {
        this.f16483e = i2;
    }

    public final int j() {
        if (this.f16481c == 0 && this.f16480b) {
            this.f16481c = 1;
        }
        return this.f16481c;
    }

    public final int k() {
        if (this.f16482d == 0 && this.f16480b) {
            this.f16482d = 1;
        }
        return this.f16482d;
    }

    public final int l() {
        if (this.f16483e == 0 && this.f16480b) {
            this.f16483e = 1;
        }
        return this.f16483e;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void e(int i2) {
        this.f16484f = i2;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final int a() {
        return this.f16484f;
    }

    public final boolean m() {
        return this.f16480b;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void a(boolean z) {
        aa.a("DefaultJSCommon", "setIsShowingTransparent:" + z);
        this.f16480b = z;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final boolean b() {
        return this.f16479a;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void b(boolean z) {
        this.f16479a = z;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void a(String str) {
        aa.a("DefaultJSCommon", "setUnitId:" + str);
        this.f16487i = str;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void a(c.a aVar) {
        aa.a("DefaultJSCommon", "setTrackingListener:" + aVar);
        this.f16490l = aVar;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void a(com.mbridge.msdk.videocommon.d.c cVar) {
        aa.a("DefaultJSCommon", "setSetting:" + cVar);
        this.f16488j = cVar;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void e() {
        aa.a("DefaultJSCommon", "release");
        com.mbridge.msdk.click.a aVar = this.f16489k;
        if (aVar != null) {
            aVar.a(false);
            this.f16489k.a((NativeListener.NativeTrackingListener) null);
            this.f16489k.a();
        }
    }

    @Override // com.mbridge.msdk.video.signal.c
    public void a(int i2, String str) {
        aa.a("DefaultJSCommon", "statistics,type:" + i2 + ",json:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void f(int i2) {
        this.f16486h = i2;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final int g() {
        return this.f16486h;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public String g(int i2) {
        aa.a("DefaultJSCommon", "getSDKInfo");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final void h(int i2) {
        aa.a("DefaultJSCommon", "setAlertDialogRole " + i2);
        this.f16485g = i2;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public final int h() {
        aa.a("DefaultJSCommon", "getAlertDialogRole " + this.f16485g);
        return this.f16485g;
    }

    @Override // com.mbridge.msdk.video.signal.c
    public void a(Activity activity) {
        aa.a("DefaultJSCommon", "setActivity ");
    }

    @Override // com.mbridge.msdk.video.signal.c
    public String c() {
        aa.a("DefaultJSCommon", a.C0240a.f11074e);
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.d
    public void click(int i2, String str) {
        aa.a("DefaultJSCommon", "click:type" + i2 + ",pt:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.d
    public void handlerH5Exception(int i2, String str) {
        aa.a("DefaultJSCommon", "handlerH5Exception,code=" + i2 + ",msg:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.c
    public void d() {
        aa.a("DefaultJSCommon", "finish");
    }

    @Override // com.mbridge.msdk.video.signal.c
    public void b(String str) {
        aa.a("DefaultJSCommon", "setNotchArea");
    }

    @Override // com.mbridge.msdk.video.signal.c
    public String i() {
        aa.a("DefaultJSCommon", "getNotchArea");
        return null;
    }

    /* compiled from: DefaultJSCommon.java */
    public static class b implements c.a {

        /* renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.video.signal.c f16492a;

        /* renamed from: b, reason: collision with root package name */
        private c.a f16493b;

        public b(com.mbridge.msdk.video.signal.c cVar, c.a aVar) {
            this.f16492a = cVar;
            this.f16493b = aVar;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final boolean onInterceptDefaultLoadingDialog() {
            c.a aVar = this.f16493b;
            return aVar != null && aVar.onInterceptDefaultLoadingDialog();
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onShowLoading(Campaign campaign) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.onShowLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDismissLoading(Campaign campaign) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.onDismissLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.onStartRedirection(campaign, str);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.onFinishRedirection(campaign, str);
            }
            com.mbridge.msdk.video.signal.c cVar = this.f16492a;
            if (cVar != null) {
                cVar.d();
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.onRedirectionFailed(campaign, str);
            }
            com.mbridge.msdk.video.signal.c cVar = this.f16492a;
            if (cVar != null) {
                cVar.d();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadStart(Campaign campaign) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.onDownloadStart(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadFinish(Campaign campaign) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.onDownloadFinish(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadProgress(int i2) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.onDownloadProgress(i2);
            }
        }

        @Override // com.mbridge.msdk.video.signal.c.a
        public final void a() {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.mbridge.msdk.video.signal.c.a
        public final void a(boolean z) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.a(z);
            }
        }

        @Override // com.mbridge.msdk.video.signal.c.a
        public final void a(int i2, String str) {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.a(i2, str);
            }
        }

        @Override // com.mbridge.msdk.video.signal.c.a
        public final void b() {
            c.a aVar = this.f16493b;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    /* compiled from: DefaultJSCommon.java */
    public static class a implements c.a {
        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            aa.a("DefaultJSCommon", "onInterceptDefaultLoadingDialog");
            return false;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign campaign) {
            aa.a("DefaultJSCommon", "onShowLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign campaign) {
            aa.a("DefaultJSCommon", "onDismissLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            aa.a("DefaultJSCommon", "onStartRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            aa.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            aa.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign campaign) {
            aa.a("DefaultJSCommon", "onDownloadStart,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign campaign) {
            aa.a("DefaultJSCommon", "onDownloadFinish,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int i2) {
            aa.a("DefaultJSCommon", "onDownloadProgress,progress:" + i2);
        }

        @Override // com.mbridge.msdk.video.signal.c.a
        public void a() {
            aa.a("DefaultJSCommon", "onInitSuccess");
        }

        @Override // com.mbridge.msdk.video.signal.c.a
        public void a(boolean z) {
            aa.a("DefaultJSCommon", "onStartInstall");
        }

        @Override // com.mbridge.msdk.video.signal.c.a
        public void a(int i2, String str) {
            aa.a("DefaultJSCommon", "onH5Error,code:" + i2 + "，msg:" + str);
        }

        @Override // com.mbridge.msdk.video.signal.c.a
        public void b() {
            aa.a("DefaultJSCommon", "videoLocationReady");
        }
    }
}
