package com.mbridge.msdk.out;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.splash.p391d.C8127c;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBSplashHandler implements BaseExtraInterfaceForHandler {
    private static final String TAG = "MBSplashHandler";
    private static boolean canSkip = true;
    private static int defCountDownS = 5;
    private static int logoSizeH = 0;
    private static int logoSizeW = 0;
    private static int orientation = 1;
    private C8127c splashProvider;
    private String unitId;

    public MBSplashHandler(String str, String str2) {
        this(str, str2, canSkip, defCountDownS);
    }

    public MBSplashHandler(String str, String str2, boolean z, int i2) {
        this(str, str2, z, i2, orientation, logoSizeH, logoSizeW);
    }

    public MBSplashHandler(String str, String str2, boolean z, int i2, int i3, int i4, int i5) {
        String m26295g = C7717af.m26295g(str2);
        if (!TextUtils.isEmpty(m26295g)) {
            C7717af.m26261a(str2, m26295g);
        }
        this.unitId = str2;
        C8127c c8127c = new C8127c(str, str2);
        this.splashProvider = c8127c;
        c8127c.m27767b(z);
        this.splashProvider.m27763b(i2);
        this.splashProvider.m27748a(i3);
        this.splashProvider.m27749a(i4, i5);
    }

    public String getRequestId() {
        C8127c c8127c = this.splashProvider;
        return c8127c != null ? c8127c.m27777e() : "";
    }

    public String getCreativeIdWithUnitId() {
        C8127c c8127c = this.splashProvider;
        return c8127c != null ? c8127c.m27778f() : "";
    }

    public void setLoadTimeOut(long j2) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27751a(j2);
        }
    }

    public void setSplashLoadListener(MBSplashLoadListener mBSplashLoadListener) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27755a(mBSplashLoadListener);
        }
    }

    public void setSplashShowListener(MBSplashShowListener mBSplashShowListener) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27756a(mBSplashShowListener);
        }
    }

    public void preLoad() {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27764b("");
        }
    }

    public void preLoadByToken(String str) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27757a(str);
        }
    }

    public void loadAndShow(ViewGroup viewGroup) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27766b("", viewGroup);
        }
    }

    public void loadAndShowByToken(String str, ViewGroup viewGroup) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27759a(str, viewGroup);
        }
    }

    public void loadAndShow(Activity activity) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27765b("", activity);
        }
    }

    public void loadAndShowByToken(String str, Activity activity) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27758a(str, activity);
        }
    }

    public boolean isReady() {
        return isReady("");
    }

    public boolean isReady(String str) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            return c8127c.m27772c(str);
        }
        return false;
    }

    public void show(ViewGroup viewGroup) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27775d("", viewGroup);
        }
    }

    public void show(ViewGroup viewGroup, String str) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27769c(str, viewGroup);
        }
    }

    public void show(Activity activity) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27774d("", activity);
        }
    }

    public void show(Activity activity, String str) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27768c(str, activity);
        }
    }

    public void setLogoView(View view, int i2, int i3) {
        if (this.splashProvider != null) {
            this.splashProvider.m27752a(view, new RelativeLayout.LayoutParams(i2, i3));
        }
    }

    public void setOrientation(int i2) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27748a(i2);
        }
    }

    public void setDevCloseView(ViewGroup viewGroup) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27753a(viewGroup);
        }
    }

    public void setSupportZoomOut(boolean z) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27770c(z);
        }
    }

    public ViewGroup createZoomOutByType(ZoomOutTypeEnum zoomOutTypeEnum) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            return c8127c.m27747a(zoomOutTypeEnum);
        }
        return null;
    }

    public void zoomOutAttacked() {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27779g();
        }
    }

    public void zoomOutPlayFinish() {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27780h();
        }
    }

    public void setNotchScreenParameter(int i2, int i3, int i4, int i5) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27750a(i2, i4, i3, i5);
        }
    }

    public void onResume() {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27781i();
        }
    }

    public void onPause() {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27782j();
        }
    }

    public void onDestroy() {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27783k();
        }
    }

    public void allowClickSplash(boolean z) {
        C8127c c8127c = this.splashProvider;
        if (c8127c != null) {
            c8127c.m27776d(z);
        }
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C7535b.m25216d().m25224a(this.unitId, jSONObject);
    }
}
