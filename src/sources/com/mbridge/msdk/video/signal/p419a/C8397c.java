package com.mbridge.msdk.video.signal.p419a;

import android.app.Activity;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.video.signal.InterfaceC8410c;
import com.mbridge.msdk.videocommon.p423d.C8521c;

/* compiled from: DefaultJSCommon.java */
/* renamed from: com.mbridge.msdk.video.signal.a.c */
/* loaded from: classes4.dex */
public class C8397c implements InterfaceC8410c {

    /* renamed from: i */
    protected String f23984i;

    /* renamed from: j */
    protected C8521c f23985j;

    /* renamed from: k */
    protected C7357a f23986k;

    /* renamed from: a */
    protected boolean f23976a = false;

    /* renamed from: b */
    protected boolean f23977b = false;

    /* renamed from: c */
    protected int f23978c = 0;

    /* renamed from: d */
    protected int f23979d = 0;

    /* renamed from: e */
    protected int f23980e = 0;

    /* renamed from: f */
    protected int f23981f = 0;

    /* renamed from: g */
    protected int f23982g = 1;

    /* renamed from: h */
    protected int f23983h = -1;

    /* renamed from: l */
    public InterfaceC8410c.a f23987l = new a();

    /* renamed from: m */
    protected int f23988m = 2;

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: f */
    public void mo28525f() {
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public final void mo28508a(int i2) {
        this.f23988m = i2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: c */
    public final void mo28520c(int i2) {
        this.f23978c = i2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: b */
    public final void mo28515b(int i2) {
        this.f23979d = i2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: d */
    public final void mo28522d(int i2) {
        this.f23980e = i2;
    }

    /* renamed from: j */
    public final int m28532j() {
        if (this.f23978c == 0 && this.f23977b) {
            this.f23978c = 1;
        }
        return this.f23978c;
    }

    /* renamed from: k */
    public final int m28533k() {
        if (this.f23979d == 0 && this.f23977b) {
            this.f23979d = 1;
        }
        return this.f23979d;
    }

    /* renamed from: l */
    public final int m28534l() {
        if (this.f23980e == 0 && this.f23977b) {
            this.f23980e = 1;
        }
        return this.f23980e;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: e */
    public final void mo28524e(int i2) {
        this.f23981f = i2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public final int mo28507a() {
        return this.f23981f;
    }

    /* renamed from: m */
    public final boolean m28535m() {
        return this.f23977b;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public final void mo28514a(boolean z) {
        C7712aa.m26192a("DefaultJSCommon", "setIsShowingTransparent:" + z);
        this.f23977b = z;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: b */
    public final boolean mo28518b() {
        return this.f23976a;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: b */
    public final void mo28517b(boolean z) {
        this.f23976a = z;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public final void mo28513a(String str) {
        C7712aa.m26192a("DefaultJSCommon", "setUnitId:" + str);
        this.f23984i = str;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public final void mo28511a(InterfaceC8410c.a aVar) {
        C7712aa.m26192a("DefaultJSCommon", "setTrackingListener:" + aVar);
        this.f23987l = aVar;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public final void mo28512a(C8521c c8521c) {
        C7712aa.m26192a("DefaultJSCommon", "setSetting:" + c8521c);
        this.f23985j = c8521c;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: e */
    public final void mo28523e() {
        C7712aa.m26192a("DefaultJSCommon", "release");
        C7357a c7357a = this.f23986k;
        if (c7357a != null) {
            c7357a.m24488a(false);
            this.f23986k.m24486a((NativeListener.NativeTrackingListener) null);
            this.f23986k.m24480a();
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public void mo28509a(int i2, String str) {
        C7712aa.m26192a("DefaultJSCommon", "statistics,type:" + i2 + ",json:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: f */
    public final void mo28526f(int i2) {
        this.f23983h = i2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: g */
    public final int mo28527g() {
        return this.f23983h;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: g */
    public String mo28528g(int i2) {
        C7712aa.m26192a("DefaultJSCommon", "getSDKInfo");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: h */
    public final void mo28530h(int i2) {
        C7712aa.m26192a("DefaultJSCommon", "setAlertDialogRole " + i2);
        this.f23982g = i2;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: h */
    public final int mo28529h() {
        C7712aa.m26192a("DefaultJSCommon", "getAlertDialogRole " + this.f23982g);
        return this.f23982g;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public void mo28510a(Activity activity) {
        C7712aa.m26192a("DefaultJSCommon", "setActivity ");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: c */
    public String mo28519c() {
        C7712aa.m26192a("DefaultJSCommon", C7198a.a.f17408e);
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8502d
    public void click(int i2, String str) {
        C7712aa.m26192a("DefaultJSCommon", "click:type" + i2 + ",pt:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8502d
    public void handlerH5Exception(int i2, String str) {
        C7712aa.m26192a("DefaultJSCommon", "handlerH5Exception,code=" + i2 + ",msg:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: d */
    public void mo28521d() {
        C7712aa.m26192a("DefaultJSCommon", "finish");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: b */
    public void mo28516b(String str) {
        C7712aa.m26192a("DefaultJSCommon", "setNotchArea");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: i */
    public String mo28531i() {
        C7712aa.m26192a("DefaultJSCommon", "getNotchArea");
        return null;
    }

    /* compiled from: DefaultJSCommon.java */
    /* renamed from: com.mbridge.msdk.video.signal.a.c$b */
    public static class b implements InterfaceC8410c.a {

        /* renamed from: a */
        private InterfaceC8410c f23989a;

        /* renamed from: b */
        private InterfaceC8410c.a f23990b;

        public b(InterfaceC8410c interfaceC8410c, InterfaceC8410c.a aVar) {
            this.f23989a = interfaceC8410c;
            this.f23990b = aVar;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final boolean onInterceptDefaultLoadingDialog() {
            InterfaceC8410c.a aVar = this.f23990b;
            return aVar != null && aVar.onInterceptDefaultLoadingDialog();
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onShowLoading(Campaign campaign) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.onShowLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDismissLoading(Campaign campaign) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.onDismissLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.onStartRedirection(campaign, str);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.onFinishRedirection(campaign, str);
            }
            InterfaceC8410c interfaceC8410c = this.f23989a;
            if (interfaceC8410c != null) {
                interfaceC8410c.mo28521d();
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.onRedirectionFailed(campaign, str);
            }
            InterfaceC8410c interfaceC8410c = this.f23989a;
            if (interfaceC8410c != null) {
                interfaceC8410c.mo28521d();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadStart(Campaign campaign) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.onDownloadStart(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadFinish(Campaign campaign) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.onDownloadFinish(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadProgress(int i2) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.onDownloadProgress(i2);
            }
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public final void mo28043a() {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.mo28043a();
            }
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public final void mo28045a(boolean z) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.mo28045a(z);
            }
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public final void mo28044a(int i2, String str) {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.mo28044a(i2, str);
            }
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: b */
        public final void mo28046b() {
            InterfaceC8410c.a aVar = this.f23990b;
            if (aVar != null) {
                aVar.mo28046b();
            }
        }
    }

    /* compiled from: DefaultJSCommon.java */
    /* renamed from: com.mbridge.msdk.video.signal.a.c$a */
    public static class a implements InterfaceC8410c.a {
        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            C7712aa.m26192a("DefaultJSCommon", "onInterceptDefaultLoadingDialog");
            return false;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign campaign) {
            C7712aa.m26192a("DefaultJSCommon", "onShowLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign campaign) {
            C7712aa.m26192a("DefaultJSCommon", "onDismissLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            C7712aa.m26192a("DefaultJSCommon", "onStartRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            C7712aa.m26192a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            C7712aa.m26192a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign campaign) {
            C7712aa.m26192a("DefaultJSCommon", "onDownloadStart,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign campaign) {
            C7712aa.m26192a("DefaultJSCommon", "onDownloadFinish,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int i2) {
            C7712aa.m26192a("DefaultJSCommon", "onDownloadProgress,progress:" + i2);
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public void mo28043a() {
            C7712aa.m26192a("DefaultJSCommon", "onInitSuccess");
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public void mo28045a(boolean z) {
            C7712aa.m26192a("DefaultJSCommon", "onStartInstall");
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: a */
        public void mo28044a(int i2, String str) {
            C7712aa.m26192a("DefaultJSCommon", "onH5Error,code:" + i2 + "，msg:" + str);
        }

        @Override // com.mbridge.msdk.video.signal.InterfaceC8410c.a
        /* renamed from: b */
        public void mo28046b() {
            C7712aa.m26192a("DefaultJSCommon", "videoLocationReady");
        }
    }
}
