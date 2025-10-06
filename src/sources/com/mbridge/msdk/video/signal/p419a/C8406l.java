package com.mbridge.msdk.video.signal.p419a;

import android.util.Base64;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import org.json.JSONObject;

/* compiled from: JSNotifyProxy.java */
/* renamed from: com.mbridge.msdk.video.signal.a.l */
/* loaded from: classes4.dex */
public final class C8406l extends C8399e {

    /* renamed from: a */
    private WebView f24012a;

    public C8406l(WebView webView) {
        this.f24012a = webView;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8399e, com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public final void mo28536a(int i2) {
        super.mo28536a(i2);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i2);
            C7883g.m27078a().m27080a(this.f24012a, "onVideoStatusNotify", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8399e, com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public final void mo28538a(int i2, String str) {
        super.mo28538a(i2, str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i2);
            jSONObject.put("pt", str);
            C7883g.m27078a().m27080a(this.f24012a, "onJSClick", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8399e, com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public final void mo28539a(MBridgeVideoView.C8373a c8373a) {
        super.mo28539a(c8373a);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, m28571a(c8373a.f23899a, c8373a.f23900b));
            jSONObject.put("time", String.valueOf(c8373a.f23899a));
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, String.valueOf(c8373a.f23900b));
            C7883g.m27078a().m27080a(this.f24012a, "onVideoProgressNotify", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private String m28571a(int i2, int i3) {
        if (i3 != 0) {
            try {
                return C7717af.m26242a(Double.valueOf(i2 / i3)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i3 + "";
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8399e, com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public final void mo28540a(Object obj) {
        super.mo28540a(obj);
        C7883g.m27078a().m27080a(this.f24012a, "webviewshow", (obj == null || !(obj instanceof String)) ? "" : Base64.encodeToString(obj.toString().getBytes(), 2));
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8399e, com.mbridge.msdk.video.signal.InterfaceC8504f
    /* renamed from: a */
    public final void mo28537a(int i2, int i3, int i4, int i5) {
        super.mo28537a(i2, i3, i4, i5);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String str = "landscape";
            if (i2 != 2 ? i3 != 2 : i3 == 1) {
                str = "portrait";
            }
            jSONObject2.put("orientation", str);
            jSONObject2.put("screen_width", i4);
            jSONObject2.put("screen_height", i5);
            jSONObject.put("data", jSONObject2);
            C7883g.m27078a().m27080a(this.f24012a, "showDataInfo", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }
}
