package com.mbridge.msdk.advanced.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NetWorkStateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static final String f18815a = "NetWorkStateReceiver";

    /* renamed from: b */
    private WebView f18816b;

    /* renamed from: c */
    private int f18817c;

    public NetWorkStateReceiver(WebView webView) {
        this.f18816b = webView;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                m24133a(this.f18816b, 0);
                return;
            }
            if (C7604a.f20479c) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    m24133a(this.f18816b, 0);
                    return;
                }
                if (activeNetworkInfo.getState() != NetworkInfo.State.CONNECTING && activeNetworkInfo.getState() != NetworkInfo.State.DISCONNECTING) {
                    if (activeNetworkInfo.getType() == 1) {
                        m24133a(this.f18816b, 9);
                        return;
                    }
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager == null) {
                        m24133a(this.f18816b, 0);
                        return;
                    }
                    int networkType = telephonyManager.getNetworkType();
                    this.f18817c = networkType;
                    int m26424c = C7748w.m26424c(networkType);
                    this.f18817c = m26424c;
                    m24133a(this.f18816b, m26424c);
                    return;
                }
                return;
            }
            m24133a(this.f18816b, 0);
        } catch (Throwable th) {
            C7712aa.m26192a(f18815a, th.getMessage());
        }
    }

    /* renamed from: a */
    public final void m24134a() {
        this.f18816b = null;
    }

    /* renamed from: a */
    private void m24133a(WebView webView, int i2) {
        if (webView != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("netstat", i2);
                C7883g.m27078a().m27080a(webView, "onNetstatChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Throwable th) {
                C7712aa.m26192a(f18815a, th.getMessage());
            }
        }
    }
}
