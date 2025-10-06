package com.mbridge.msdk.video.p396bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.webkit.WebView;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeBTLayout extends BTBaseView {

    /* renamed from: p */
    private WebView f23246p;

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void init(Context context) {
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void onDestory() {
    }

    public MBridgeBTLayout(Context context) {
        super(context);
    }

    public MBridgeBTLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setWebView(WebView webView) {
        this.f23246p = webView;
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (this.f23246p != null) {
            try {
                if (this.f23134b == null || !this.f23134b.isDynamicView()) {
                    JSONObject jSONObject = new JSONObject();
                    if (configuration.orientation == 2) {
                        jSONObject.put("orientation", "landscape");
                    } else {
                        jSONObject.put("orientation", "portrait");
                    }
                    jSONObject.put("instanceId", this.f23136d);
                    C7883g.m27078a().m27080a(this.f23246p, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void onBackPressed() {
        if (this.f23246p != null) {
            C8221c.m27912a().m27936a(this.f23246p, "onSystemBackPressed", this.f23136d);
        }
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.f23246p != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", f23131n);
                jSONObject2.put("id", getInstanceId());
                jSONObject2.put(C7198a.h.f17604k0, str);
                jSONObject2.put("data", jSONObject);
                C7883g.m27078a().m27080a(this.f23246p, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                C8221c.m27912a().m27936a(this.f23246p, "broadcast", getInstanceId());
            }
        }
    }

    public void notifyEvent(String str) {
        WebView webView = this.f23246p;
        if (webView != null) {
            m27979a(webView, str, this.f23136d);
        }
    }
}
