package com.mbridge.msdk.advanced.view;

import android.content.Context;
import android.content.IntentFilter;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.advanced.common.NetWorkStateReceiver;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;

/* loaded from: classes3.dex */
public class MBNativeAdvancedWebview extends WindVaneWebView {

    /* renamed from: e */
    private static final String f18888e = "MBNativeAdvancedWebview";

    /* renamed from: f */
    private AdSession f18889f;

    /* renamed from: g */
    private NetWorkStateReceiver f18890g;

    public MBNativeAdvancedWebview(Context context) {
        super(context);
        setBackgroundColor(0);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        registerNetWorkReceiver();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unregisterNetWorkReceiver();
    }

    public void registerNetWorkReceiver() {
        try {
            if (this.f18890g == null) {
                this.f18890g = new NetWorkStateReceiver(this);
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            getContext().registerReceiver(this.f18890g, intentFilter);
        } catch (Throwable th) {
            C7712aa.m26192a(f18888e, th.getMessage());
        }
    }

    public void unregisterNetWorkReceiver() {
        try {
            NetWorkStateReceiver netWorkStateReceiver = this.f18890g;
            if (netWorkStateReceiver != null) {
                netWorkStateReceiver.m24134a();
                getContext().unregisterReceiver(this.f18890g);
            }
        } catch (Throwable th) {
            C7712aa.m26192a(f18888e, th.getMessage());
        }
    }

    public AdSession getAdSession() {
        return this.f18889f;
    }

    public void setAdSession(AdSession adSession) {
        this.f18889f = adSession;
    }

    public void finishAdSession() {
        try {
            AdSession adSession = this.f18889f;
            if (adSession != null) {
                adSession.finish();
                this.f18889f = null;
            }
        } catch (Exception e2) {
            C7712aa.m26192a("OMSDK", e2.getMessage());
        }
    }
}
