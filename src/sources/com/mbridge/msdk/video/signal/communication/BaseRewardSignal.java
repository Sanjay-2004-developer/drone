package com.mbridge.msdk.video.signal.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.mbsignalcommon.communication.C7868b;
import com.mbridge.msdk.mbsignalcommon.p379b.C7857a;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BaseRewardSignal extends AbsFeedBackForH5 implements IRewardCommunication {

    /* renamed from: d */
    protected IRewardCommunication f24016d;

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC7884h
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        boolean z;
        super.initialize(context, windVaneWebView);
        try {
            z = Class.forName("com.mbridge.msdk.video.signal.factory.IJSFactory").isInstance(context);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            z = false;
        }
        try {
            if (z) {
                Class<?> cls = Class.forName("com.mbridge.msdk.video.signal.communication.BaseRewardSignalH5");
                this.f24016d = (IRewardCommunication) cls.newInstance();
                cls.getMethod("initialize", Context.class, WindVaneWebView.class).invoke(this.f24016d, context, windVaneWebView);
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof IRewardCommunication)) {
                this.f24016d = (IRewardCommunication) windVaneWebView.getObject();
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC7884h
    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        boolean z;
        super.initialize(obj, windVaneWebView);
        try {
            z = Class.forName("com.mbridge.msdk.video.signal.factory.IJSFactory").isInstance(obj);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            z = false;
        }
        try {
            if (z) {
                Class<?> cls = Class.forName("com.mbridge.msdk.video.signal.communication.BaseRewardSignalH5");
                this.f24016d = (IRewardCommunication) cls.newInstance();
                cls.getMethod("initialize", Object.class, WindVaneWebView.class).invoke(this.f24016d, obj, windVaneWebView);
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof IRewardCommunication)) {
                this.f24016d = (IRewardCommunication) windVaneWebView.getObject();
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void getEndScreenInfo(Object obj, String str) {
        try {
            IRewardCommunication iRewardCommunication = this.f24016d;
            if (iRewardCommunication != null) {
                iRewardCommunication.getEndScreenInfo(obj, str);
                C7712aa.m26198d("JS-Reward-Brigde", "getEndScreenInfo factory is true");
            } else {
                C7712aa.m26198d("JS-Reward-Brigde", "getEndScreenInfo factory is null");
                if (obj != null) {
                    C7877a c7877a = (C7877a) obj;
                    if (c7877a.f21918a instanceof WindVaneWebView) {
                        WindVaneWebView windVaneWebView = c7877a.f21918a;
                        if (windVaneWebView.getWebViewListener() != null) {
                            ((C7857a) windVaneWebView.getWebViewListener()).mo27011a(obj);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Brigde", "getEndScreenInfo", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void install(Object obj, String str) {
        try {
            IRewardCommunication iRewardCommunication = this.f24016d;
            if (iRewardCommunication != null) {
                iRewardCommunication.install(obj, str);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (obj != null) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a.getObject() instanceof C8404j) {
                    ((C8404j) c7877a.f21918a.getObject()).click(1, str);
                    C7712aa.m26198d("JS-Reward-Brigde", "JSCommon install jump success");
                }
            }
            C7712aa.m26198d("JS-Reward-Brigde", "JSCommon install failed");
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Brigde", "install", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.f24016d == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f24016d.notifyCloseBtn(obj, str);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Brigde", "notifyCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.f24016d == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f24016d.toggleCloseBtn(obj, str);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Brigde", "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.f24016d == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f24016d.triggerCloseBtn(obj, str);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Brigde", "triggerCloseBtn", th);
            C7883g.m27078a().m27081a(obj, m28573a(-1));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void setOrientation(Object obj, String str) {
        try {
            if (this.f24016d == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f24016d.setOrientation(obj, str);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Brigde", "setOrientation", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void handlerPlayableException(Object obj, String str) {
        try {
            if (this.f24016d == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f24016d.handlerPlayableException(obj, str);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Reward-Brigde", "handlerPlayableException", th);
        }
    }

    /* renamed from: a */
    private String m28573a(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            String jSONObject2 = jSONObject.toString();
            return !TextUtils.isEmpty(jSONObject2) ? Base64.encodeToString(jSONObject2.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C7712aa.m26198d("JS-Reward-Brigde", "code to string is error");
            return "";
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void openURL(Object obj, String str) {
        C7712aa.m26198d("JS-Reward-Brigde", "openURL:" + str);
        if (TextUtils.isEmpty(str)) {
            C7868b.m27036a(obj, "params is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("url");
            int optInt = jSONObject.optInt("type");
            if (optInt == 1) {
                C7361b.m24532a(this.f21942a, optString);
            } else if (optInt == 2) {
                C7361b.m24534b(this.f21942a, optString);
            }
        } catch (JSONException e2) {
            C7712aa.m26198d("JS-Reward-Brigde", e2.getMessage());
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Reward-Brigde", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IRewardCommunication
    public void cai(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            C7868b.m27036a(obj, "params is null");
            return;
        }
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
                C7712aa.m26192a("JS-Reward-Brigde", e2.getMessage());
            }
        } catch (JSONException e3) {
            C7868b.m27036a(obj, "exception: " + e3.getLocalizedMessage());
            C7712aa.m26196b("JS-Reward-Brigde", "cai", e3);
        } catch (Throwable th) {
            C7868b.m27036a(obj, "exception: " + th.getLocalizedMessage());
            C7712aa.m26196b("JS-Reward-Brigde", "cai", th);
        }
    }
}
