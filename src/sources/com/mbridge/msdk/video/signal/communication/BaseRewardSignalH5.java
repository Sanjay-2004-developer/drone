package com.mbridge.msdk.video.signal.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.mbsignalcommon.communication.C7868b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BaseRewardSignalH5 implements IRewardCommunication {

    /* renamed from: a */
    protected IJSFactory f24017a;

    /* JADX WARN: Multi-variable type inference failed */
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        if (context instanceof IJSFactory) {
            this.f24017a = (IJSFactory) context;
        }
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        if (obj instanceof IJSFactory) {
            this.f24017a = (IJSFactory) obj;
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void getEndScreenInfo(Object obj, String str) {
        String str2;
        try {
            IJSFactory iJSFactory = this.f24017a;
            if (iJSFactory != null) {
                String mo28541a = iJSFactory.getIJSRewardVideoV1().mo28541a();
                if (!TextUtils.isEmpty(mo28541a)) {
                    str2 = Base64.encodeToString(mo28541a.getBytes(), 2);
                    C7712aa.m26192a("JS-Reward-Communication", "getEndScreenInfo success");
                } else {
                    str2 = "";
                    C7712aa.m26192a("JS-Reward-Communication", "getEndScreenInfo failed");
                }
                C7883g.m27078a().m27081a(obj, str2);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Communication", "getEndScreenInfo", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void install(Object obj, String str) {
        try {
            if (this.f24017a != null) {
                C7712aa.m26192a("JS-Reward-Communication", "install:" + str);
                if (this.f24017a.getJSContainerModule().endCardShowing()) {
                    this.f24017a.getJSCommon().click(3, str);
                } else {
                    this.f24017a.getJSCommon().click(1, str);
                }
            }
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Communication", "install", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void openURL(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        C7712aa.m26198d("JS-Reward-Communication", "openURL:" + str);
        Context m25238g = C7535b.m25216d().m25238g();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (m25238g == null) {
            try {
                if ((obj instanceof C7877a) && (windVaneWebView = ((C7877a) obj).f21918a) != null) {
                    m25238g = windVaneWebView.getContext();
                }
            } catch (Exception e2) {
                C7712aa.m26198d("JS-Reward-Communication", e2.getMessage());
            }
        }
        if (m25238g == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("url");
            int optInt = jSONObject.optInt("type");
            if (optInt == 1) {
                C7361b.m24532a(m25238g, optString);
            } else if (optInt == 2) {
                C7361b.m24534b(m25238g, optString);
            }
        } catch (JSONException e3) {
            C7712aa.m26198d("JS-Reward-Communication", e3.getMessage());
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Reward-Communication", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.f24017a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("state");
            C7712aa.m26192a("JS-Reward-Communication", "notifyCloseBtn,state:" + str);
            this.f24017a.getIJSRewardVideoV1().notifyCloseBtn(optInt);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Communication", "notifyCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.f24017a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("state");
            C7712aa.m26192a("JS-Reward-Communication", "toggleCloseBtn,state:" + str);
            this.f24017a.getIJSRewardVideoV1().toggleCloseBtn(optInt);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Communication", "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.f24017a == null || TextUtils.isEmpty(str)) {
                return;
            }
            C7883g.m27078a().m27081a(obj, m28574a(0));
            this.f24017a.getIJSRewardVideoV1().mo28542a(new JSONObject(str).optString("state"));
            C7712aa.m26192a("JS-Reward-Communication", "triggerCloseBtn,state:" + str);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Communication", "triggerCloseBtn", th);
            C7883g.m27078a().m27081a(obj, m28574a(-1));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void setOrientation(Object obj, String str) {
        try {
            if (this.f24017a == null || TextUtils.isEmpty(str)) {
                return;
            }
            String optString = new JSONObject(str).optString("state");
            C7712aa.m26192a("JS-Reward-Communication", "setOrientation,state:" + str);
            this.f24017a.getIJSRewardVideoV1().mo28543b(optString);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Communication", "setOrientation", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void handlerPlayableException(Object obj, String str) {
        try {
            if (this.f24017a == null || TextUtils.isEmpty(str)) {
                return;
            }
            String optString = new JSONObject(str).optString(NotificationCompat.CATEGORY_MESSAGE);
            C7712aa.m26192a("JS-Reward-Communication", "handlerPlayableException,msg:" + str);
            this.f24017a.getIJSRewardVideoV1().mo28544c(optString);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Communication", "setOrientation", th);
        }
    }

    /* renamed from: a */
    private String m28574a(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            String jSONObject2 = jSONObject.toString();
            return !TextUtils.isEmpty(jSONObject2) ? Base64.encodeToString(jSONObject2.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C7712aa.m26198d("JS-Reward-Communication", "code to string is error");
            return "";
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void cai(Object obj, String str) {
        C7712aa.m26192a("JS-Reward-Communication", "cai:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String optString = new JSONObject(str).optString("packageName");
            if (TextUtils.isEmpty(optString)) {
                C7868b.m27036a(obj, "packageName is empty");
            }
            int i2 = C7717af.m26282c(C7535b.m25216d().m25238g(), optString) ? 1 : 2;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", C7868b.f21881b);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", i2);
                jSONObject.put("data", jSONObject2);
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception e2) {
                C7868b.m27036a(obj, e2.getMessage());
                C7712aa.m26192a("JS-Reward-Communication", e2.getMessage());
            }
        } catch (JSONException e3) {
            C7868b.m27036a(obj, "exception: " + e3.getLocalizedMessage());
            C7712aa.m26196b("JS-Reward-Communication", "cai", e3);
        } catch (Throwable th) {
            C7868b.m27036a(obj, "exception: " + th.getLocalizedMessage());
            C7712aa.m26196b("JS-Reward-Communication", "cai", th);
        }
    }
}
