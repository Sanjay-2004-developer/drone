package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.p316b.C7362a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.mraid.C7870a;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MraidSignalCommunication extends AbsFeedBackForH5 {

    /* renamed from: d */
    private InterfaceC7871b f21884d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC7884h
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (context instanceof InterfaceC7871b) {
                this.f21884d = (InterfaceC7871b) context;
                return;
            }
            if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof InterfaceC7871b)) {
                this.f21884d = (InterfaceC7871b) windVaneWebView.getObject();
            }
            if (windVaneWebView.getMraidObject() == null || !(windVaneWebView.getMraidObject() instanceof InterfaceC7871b)) {
                return;
            }
            this.f21884d = (InterfaceC7871b) windVaneWebView.getMraidObject();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void open(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        if (obj instanceof C7877a) {
            C7877a c7877a = (C7877a) obj;
            windVaneWebView = c7877a.f21918a;
            C7870a.a.f21885a.m27045a(c7877a.f21918a, MRAIDPresenter.OPEN);
        } else {
            windVaneWebView = null;
        }
        try {
            String optString = new JSONObject(str).optString("url");
            C7712aa.m26198d("MraidSignalCommunication", "MRAID Open " + optString);
            if (this.f21884d == null || TextUtils.isEmpty(optString)) {
                return;
            }
            if (windVaneWebView == null || System.currentTimeMillis() - windVaneWebView.lastTouchTime <= C7362a.f19188c || !C7362a.m24538a(this.f21884d.getMraidCampaign(), windVaneWebView.getUrl(), C7362a.f19186a)) {
                this.f21884d.open(optString);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("MraidSignalCommunication", "MRAID Open", th);
        }
    }

    public void close(Object obj, String str) {
        if (obj instanceof C7877a) {
            C7870a.a.f21885a.m27045a(((C7877a) obj).f21918a, "close");
        }
        try {
            C7712aa.m26198d("MraidSignalCommunication", "MRAID close");
            InterfaceC7871b interfaceC7871b = this.f21884d;
            if (interfaceC7871b != null) {
                interfaceC7871b.close();
            }
        } catch (Throwable th) {
            C7712aa.m26196b("MraidSignalCommunication", "MRAID close", th);
        }
    }

    public void unload(Object obj, String str) {
        if (obj instanceof C7877a) {
            C7870a.a.f21885a.m27045a(((C7877a) obj).f21918a, "unload");
        }
        try {
            C7712aa.m26198d("MraidSignalCommunication", "MRAID unload");
            InterfaceC7871b interfaceC7871b = this.f21884d;
            if (interfaceC7871b != null) {
                interfaceC7871b.unload();
            }
        } catch (Throwable th) {
            C7712aa.m26196b("MraidSignalCommunication", "MRAID unload", th);
        }
    }

    public void useCustomClose(Object obj, String str) {
        if (obj instanceof C7877a) {
            C7870a.a.f21885a.m27045a(((C7877a) obj).f21918a, "useCustomClose");
        }
        try {
            String optString = new JSONObject(str).optString("shouldUseCustomClose");
            C7712aa.m26198d("MraidSignalCommunication", "MRAID useCustomClose " + optString);
            if (TextUtils.isEmpty(optString) || this.f21884d == null) {
                return;
            }
            this.f21884d.useCustomClose(optString.toLowerCase().equals(C7069a.f16126e));
        } catch (Throwable th) {
            C7712aa.m26196b("MraidSignalCommunication", "MRAID useCustomClose", th);
        }
    }

    public void expand(Object obj, String str) {
        if (obj instanceof C7877a) {
            C7870a.a.f21885a.m27045a(((C7877a) obj).f21918a, "expand");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("url");
            String optString2 = jSONObject.optString("shouldUseCustomClose");
            C7712aa.m26198d("MraidSignalCommunication", "MRAID expand " + optString + " " + optString2);
            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || this.f21884d == null) {
                return;
            }
            this.f21884d.expand(optString, optString2.toLowerCase().equals(C7069a.f16126e));
        } catch (Throwable th) {
            C7712aa.m26196b("MraidSignalCommunication", "MRAID expand", th);
        }
    }

    public void setOrientationProperties(Object obj, String str) {
        String str2;
        if (obj instanceof C7877a) {
            C7870a.a.f21885a.m27045a(((C7877a) obj).f21918a, MRAIDPresenter.SET_ORIENTATION_PROPERTIES);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("allowOrientationChange");
            String optString2 = jSONObject.optString("forceOrientation");
            C7712aa.m26198d("MraidSignalCommunication", "MRAID setOrientationProperties");
            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || this.f21884d == null) {
                return;
            }
            optString.toLowerCase().equals(C7069a.f16126e);
            String lowerCase = optString2.toLowerCase();
            int hashCode = lowerCase.hashCode();
            if (hashCode == 729267099) {
                str2 = "portrait";
            } else if (hashCode != 1430647483) {
                return;
            } else {
                str2 = "landscape";
            }
            lowerCase.equals(str2);
        } catch (Throwable th) {
            C7712aa.m26196b("MraidSignalCommunication", "MRAID setOrientationProperties", th);
        }
    }
}
