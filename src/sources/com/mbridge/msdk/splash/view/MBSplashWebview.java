package com.mbridge.msdk.splash.view;

import android.content.Context;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;

/* loaded from: classes3.dex */
public class MBSplashWebview extends WindVaneWebView {

    /* renamed from: e */
    private static final String f23044e = "MBSplashWebview";

    /* renamed from: f */
    private String f23045f;

    /* renamed from: g */
    private AdSession f23046g;

    public MBSplashWebview(Context context) {
        super(context);
        setBackgroundColor(0);
    }

    public String getRequestId() {
        return this.f23045f;
    }

    public void setRequestId(String str) {
        this.f23045f = str;
    }

    public AdSession getAdSession() {
        return this.f23046g;
    }

    public void setAdSession(AdSession adSession) {
        this.f23046g = adSession;
    }

    public void finishAdSession() {
        try {
            AdSession adSession = this.f23046g;
            if (adSession != null) {
                adSession.finish();
                this.f23046g = null;
                C7712aa.m26192a("OMSDK", "finish adSession");
            }
        } catch (Exception e2) {
            C7712aa.m26192a("OMSDK", e2.getMessage());
        }
    }
}
