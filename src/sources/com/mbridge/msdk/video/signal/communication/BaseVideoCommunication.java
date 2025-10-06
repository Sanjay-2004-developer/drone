package com.mbridge.msdk.video.signal.communication;

import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.entity.C7590c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.mbsignalcommon.communication.C7868b;
import com.mbridge.msdk.mbsignalcommon.p379b.C7857a;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.video.p396bt.p397a.C8220b;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;
import com.mbridge.msdk.video.signal.InterfaceC8410c;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.p419a.C8403i;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BaseVideoCommunication extends AbsFeedBackForH5 implements IVideoCommunication {

    /* renamed from: d */
    protected IJSFactory f24018d;

    /* renamed from: e */
    private FastKV f24019e = null;

    /* renamed from: a */
    private String m28575a(int i2) {
        switch (i2) {
            case 1:
                return "sdk_info";
            case 2:
                return MBridgeConstans.PROPERTIES_UNIT_ID;
            case 3:
                return "appSetting";
            case 4:
                return "unitSetting";
            case 5:
                return C7198a.h.f17559G;
            case 6:
                return "sdkSetting";
            default:
                return "";
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void reportData(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC7884h
    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        super.initialize(obj, windVaneWebView);
        if (obj instanceof IJSFactory) {
            this.f24018d = (IJSFactory) obj;
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void init(Object obj, String str) {
        C7712aa.m26195b("JS-Video-Brigde", C7198a.a.f17408e);
        try {
            IJSFactory iJSFactory = this.f24018d;
            int i2 = 1;
            if (iJSFactory != null) {
                String mo28519c = iJSFactory.getJSCommon().mo28519c();
                if (!TextUtils.isEmpty(mo28519c)) {
                    mo28519c = Base64.encodeToString(mo28519c.getBytes(), 2);
                }
                C7883g.m27078a().m27081a(obj, mo28519c);
                this.f24018d.getJSCommon().mo28517b(true);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("showTransparent");
                int optInt2 = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                int optInt3 = jSONObject.optInt("closeType");
                int optInt4 = jSONObject.optInt("orientationType");
                int optInt5 = jSONObject.optInt("webfront");
                int optInt6 = jSONObject.optInt("showAlertRole");
                this.f24018d.getJSCommon().mo28514a(optInt == 1);
                this.f24018d.getJSCommon().mo28515b(optInt2);
                this.f24018d.getJSCommon().mo28520c(optInt3);
                this.f24018d.getJSCommon().mo28522d(optInt4);
                this.f24018d.getJSCommon().mo28524e(optInt5);
                InterfaceC8410c jSCommon = this.f24018d.getJSCommon();
                if (optInt6 != 0) {
                    i2 = optInt6;
                }
                jSCommon.mo28530h(i2);
                return;
            }
            if (obj != null) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a.getObject() instanceof C8404j) {
                    C8404j c8404j = (C8404j) c7877a.f21918a.getObject();
                    String mo28519c2 = c8404j.mo28519c();
                    if (!TextUtils.isEmpty(str)) {
                        JSONObject jSONObject2 = new JSONObject(str);
                        int optInt7 = jSONObject2.optInt("showTransparent");
                        int optInt8 = jSONObject2.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                        int optInt9 = jSONObject2.optInt("closeType");
                        int optInt10 = jSONObject2.optInt("orientationType");
                        int optInt11 = jSONObject2.optInt("webfront");
                        int optInt12 = jSONObject2.optInt("showAlertRole");
                        c8404j.mo28514a(optInt7 == 1);
                        c8404j.mo28515b(optInt8);
                        c8404j.mo28520c(optInt9);
                        c8404j.mo28522d(optInt10);
                        c8404j.mo28524e(optInt11);
                        if (optInt12 != 0) {
                            i2 = optInt12;
                        }
                        c8404j.mo28530h(i2);
                        C7712aa.m26195b("JS-Video-Brigde", "init jsCommon.setIsShowingTransparent = " + optInt7);
                    }
                    C7883g.m27078a().m27081a(obj, Base64.encodeToString(mo28519c2.getBytes(), 2));
                }
            }
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "init error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void click(Object obj, String str) {
        String str2;
        int i2;
        C8404j c8404j;
        C7712aa.m26195b("JS-Video-Brigde", CampaignEx.JSON_NATIVE_VIDEO_CLICK);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                i2 = jSONObject.optInt("type");
                str2 = jSONObject.optString("pt");
            } catch (JSONException e2) {
                str2 = "";
                e2.printStackTrace();
                i2 = 1;
            }
            IJSFactory iJSFactory = this.f24018d;
            if (iJSFactory != null) {
                iJSFactory.getJSCommon().click(i2, str2);
                return;
            }
            if (obj != null) {
                C7877a c7877a = (C7877a) obj;
                if (!(c7877a.f21918a.getObject() instanceof C8404j) || (c8404j = (C8404j) c7877a.f21918a.getObject()) == null) {
                    return;
                }
                c8404j.click(i2, str2);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "click error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void statistics(Object obj, String str) {
        C7712aa.m26195b("JS-Video-Brigde", "statistics,params:" + str);
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.f24018d.getJSCommon().mo28509a(jSONObject.optInt("type"), jSONObject.optString("data"));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "statistics error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void triggerCloseBtn(Object obj, String str) {
        C7712aa.m26195b("JS-Video-Brigde", "triggerCloseBtn");
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str) || !new JSONObject(str).optString("state").equals(CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                return;
            }
            this.f24018d.getJSVideoModule().closeVideoOperate(1, -1);
            C7883g.m27078a().m27081a(obj, m28577b(0));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "triggerCloseBtn error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showVideoLocation(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("margin_top", 0);
            int optInt2 = jSONObject.optInt("margin_left", 0);
            int optInt3 = jSONObject.optInt("view_width", 0);
            int optInt4 = jSONObject.optInt("view_height", 0);
            int optInt5 = jSONObject.optInt("radius", 0);
            int optInt6 = jSONObject.optInt("border_top", 0);
            int optInt7 = jSONObject.optInt("border_left", 0);
            int optInt8 = jSONObject.optInt("border_width", 0);
            int optInt9 = jSONObject.optInt("border_height", 0);
            C7712aa.m26195b("JS-Video-Brigde", "showVideoLocation,margin_top:" + optInt + ",marginLeft:" + optInt2 + ",viewWidth:" + optInt3 + ",viewHeight:" + optInt4 + ",radius:" + optInt5 + ",borderTop: " + optInt6 + ",borderLeft: " + optInt7 + ",borderWidth: " + optInt8 + ",borderHeight: " + optInt9);
            this.f24018d.getJSVideoModule().showVideoLocation(optInt, optInt2, optInt3, optInt4, optInt5, optInt6, optInt7, optInt8, optInt9);
            this.f24018d.getJSCommon().mo28525f();
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "showVideoLocation error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void soundOperate(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
            int optInt2 = jSONObject.optInt("view_visible");
            String optString = jSONObject.optString("pt", "");
            C7712aa.m26195b("JS-Video-Brigde", "soundOperate,mute:" + optInt + ",viewVisible:" + optInt2 + ",pt:" + optString);
            if (TextUtils.isEmpty(optString)) {
                this.f24018d.getJSVideoModule().soundOperate(optInt, optInt2);
            } else {
                this.f24018d.getJSVideoModule().soundOperate(optInt, optInt2, optString);
            }
            C7883g.m27078a().m27081a(obj, m28577b(0));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "soundOperate error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void videoOperate(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("pause_or_resume");
            C7712aa.m26195b("JS-Video-Brigde", "videoOperate,pauseOrResume:" + optInt);
            this.f24018d.getJSVideoModule().videoOperate(optInt);
            C7883g.m27078a().m27081a(obj, m28577b(0));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "videoOperate error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void closeVideoOperte(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("close");
            int optInt2 = jSONObject.optInt("view_visible");
            C7712aa.m26195b("JS-Video-Brigde", "closeVideoOperte,close:" + optInt + ",viewVisible:" + optInt2);
            this.f24018d.getJSVideoModule().closeVideoOperate(optInt, optInt2);
            C7883g.m27078a().m27081a(obj, m28577b(0));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "closeOperte error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void progressOperate(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(NotificationCompat.CATEGORY_PROGRESS);
            int optInt2 = jSONObject.optInt("view_visible");
            C7712aa.m26195b("JS-Video-Brigde", "progressOperate,progress:" + optInt + ",viewVisible:" + optInt2);
            this.f24018d.getJSVideoModule().progressOperate(optInt, optInt2);
            C7883g.m27078a().m27081a(obj, m28577b(0));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "progressOperate error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void progressBarOperate(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f24018d.getJSVideoModule().progressBarOperate(new JSONObject(str).optInt("view_visible"));
            C7883g.m27078a().m27081a(obj, m28577b(0));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "progressOperate error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getCurrentProgress(Object obj, String str) {
        try {
            IJSFactory iJSFactory = this.f24018d;
            if (iJSFactory != null) {
                String currentProgress = iJSFactory.getJSVideoModule().getCurrentProgress();
                C7712aa.m26195b("JS-Video-Brigde", "getCurrentProgress:" + currentProgress);
                if (!TextUtils.isEmpty(currentProgress)) {
                    currentProgress = Base64.encodeToString(currentProgress.getBytes(), 2);
                }
                C7883g.m27078a().m27081a(obj, currentProgress);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "getCurrentProgress error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showVideoClickView(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("type");
            C7712aa.m26195b("JS-Video-Brigde", "showVideoClickView,type:" + optInt);
            this.f24018d.getJSContainerModule().showVideoClickView(optInt);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "showVideoClickView error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setScaleFitXY(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("fitxy");
            C7712aa.m26195b("JS-Video-Brigde", "setScaleFitXY,type:" + optInt);
            this.f24018d.getJSVideoModule().setScaleFitXY(optInt);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "showVideoClickView error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("state");
            C7712aa.m26195b("JS-Video-Brigde", "notifyCloseBtn,result:" + optInt);
            this.f24018d.getJSVideoModule().notifyCloseBtn(optInt);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "notifyCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void openURL(Object obj, String str) {
        C7712aa.m26198d("JS-Video-Brigde", "openURL:" + str);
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
            C7712aa.m26198d("JS-Video-Brigde", e2.getMessage());
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showAlertView(Object obj, String str) {
        C7712aa.m26195b("JS-Video-Brigde", "showAlertView");
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f24018d.getJSVideoModule().showIVRewardAlertView(str);
            C7883g.m27078a().m27082a(obj, "showAlertView", "");
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "showAlertView", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("state");
            C7712aa.m26195b("JS-Video-Brigde", "toggleCloseBtn,result:" + optInt);
            int i2 = 2;
            if (optInt != 1) {
                i2 = optInt == 2 ? 1 : 0;
            }
            this.f24018d.getJSVideoModule().closeVideoOperate(0, i2);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void handlerH5Exception(Object obj, String str) {
        try {
            if (this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            C7712aa.m26195b("JS-Video-Brigde", "handlerH5Exception,params:" + str);
            this.f24018d.getJSCommon().handlerH5Exception(jSONObject.optInt("code", -999), jSONObject.optString("message", "h5 error"));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "handlerH5Exception", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void isSystemResume(Object obj, String str) {
        try {
            if (this.f24018d != null) {
                C7712aa.m26195b("JS-Video-Brigde", "isSystemResume,params:" + str);
                C7883g.m27078a().m27081a(obj, m28577b(this.f24018d.getActivityProxy().mo28506h()));
            }
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "isSystemResume", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                C7877a c7877a = (C7877a) obj;
                int optInt = new JSONObject(str).optInt("isReady", 1);
                if (c7877a.f21918a.getObject() instanceof C8404j) {
                    ((C8404j) c7877a.f21918a.getObject()).m28568i(optInt);
                }
                if (c7877a.f21918a != null) {
                    WindVaneWebView windVaneWebView = c7877a.f21918a;
                    if (windVaneWebView.getWebViewListener() != null) {
                        windVaneWebView.getWebViewListener().mo24035a(windVaneWebView, optInt);
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26196b("JS-Video-Brigde", "readyStatus", th);
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playVideoFinishOperate(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str) || this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("type");
            C7712aa.m26195b("JS-Video-Brigde", "playVideoFinishOperate,type: " + optInt);
            this.f24018d.getJSCommon().mo28526f(optInt);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "playVideoFinishOperate error", th);
        }
    }

    /* renamed from: b */
    private String m28577b(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            String jSONObject2 = jSONObject.toString();
            return !TextUtils.isEmpty(jSONObject2) ? Base64.encodeToString(jSONObject2.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C7712aa.m26198d("JS-Video-Brigde", "code to string is error");
            return "";
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void reactDeveloper(Object obj, String str) {
        C7712aa.m26192a("JS-Video-Brigde", "reactDeveloper");
        try {
            if (this.f24018d != null && !TextUtils.isEmpty(str)) {
                this.f24018d.getJSBTModule().reactDeveloper(obj, str);
            } else {
                C7883g.m27078a().m27083b(obj, m28577b(1));
            }
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "reactDeveloper error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void reportUrls(Object obj, String str) {
        C7712aa.m26192a("JS-Video-Brigde", "reportUrls");
        try {
            if (!TextUtils.isEmpty(str)) {
                IJSFactory iJSFactory = this.f24018d;
                if (iJSFactory != null && iJSFactory.getJSBTModule() != null) {
                    if (this.f24018d.getJSBTModule() instanceof C8403i) {
                        this.f24018d.getJSBTModule().reportUrls(obj, str);
                    } else {
                        C8221c.m27912a().m27946b(obj, str);
                    }
                } else {
                    C8221c.m27912a().m27946b(obj, str);
                }
            } else {
                C7883g.m27078a().m27083b(obj, m28577b(1));
            }
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "reportUrls error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getFileInfo(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27931N(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "getFileInfo error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getSDKInfo(Object obj, String str) {
        C7712aa.m26195b("JS-Video-Brigde", "getSDKInfo");
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONObject(str).getJSONArray("type");
                JSONObject jSONObject = new JSONObject();
                int i2 = 0;
                if (this.f24018d != null) {
                    while (i2 < jSONArray.length()) {
                        int i3 = jSONArray.getInt(i2);
                        jSONObject.put(m28575a(i3), this.f24018d.getJSCommon().mo28528g(i3));
                        i2++;
                    }
                } else if (obj != null) {
                    while (i2 < jSONArray.length()) {
                        int i4 = jSONArray.getInt(i2);
                        C7877a c7877a = (C7877a) obj;
                        if (c7877a.f21918a.getObject() instanceof C8404j) {
                            jSONObject.put(m28575a(i4), ((C8404j) c7877a.f21918a.getObject()).mo28528g(i4));
                        }
                        i2++;
                    }
                }
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                return;
            }
            C7883g.m27078a().m27083b(obj, "params is null");
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "getSDKInfo error", th);
            C7883g.m27078a().m27083b(obj, "exception");
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void loadads(Object obj, String str) {
        String str2;
        String str3;
        int i2;
        int i3;
        C7712aa.m26195b("JS-Video-Brigde", "loadads");
        try {
            if (TextUtils.isEmpty(str)) {
                str2 = "";
                str3 = str2;
                i2 = 1;
                i3 = 1;
            } else {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString(MBridgeConstans.PLACEMENT_ID);
                String optString2 = jSONObject.optString("unitId");
                int optInt = jSONObject.optInt("type", 1);
                if (optInt > 2) {
                    optInt = 1;
                }
                i3 = jSONObject.optInt("adtype", 1);
                str3 = optString2;
                i2 = optInt;
                str2 = optString;
            }
            if (TextUtils.isEmpty(str3)) {
                C7883g.m27078a().m27081a(obj, m28577b(1));
                return;
            }
            if (obj != null) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a instanceof WindVaneWebView) {
                    WindVaneWebView windVaneWebView = c7877a.f21918a;
                    if (windVaneWebView.getWebViewListener() != null) {
                        ((C7857a) windVaneWebView.getWebViewListener()).mo27010a(windVaneWebView, str2, str3, i2, i3);
                    }
                }
            }
            C7883g.m27078a().m27081a(obj, m28577b(0));
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "loadads error", th);
            C7883g.m27078a().m27081a(obj, m28577b(1));
        }
    }

    /* renamed from: a */
    private void m28576a(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put("message", "params is null");
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Exception e2) {
            C7712aa.m26192a("JS-Video-Brigde", e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createWebview(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27947b(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "createWebview error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createView(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27938a(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "createView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createPlayerView(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27950c(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "createPlayerView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createSubPlayTemplateView(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27951d(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "createSubPlayTemplateView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void destroyComponent(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27954e(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "destroyComponent error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getComponentOptions(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27955f(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "getComponentOptions error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewRect(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27957g(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "setViewRect error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void removeFromSuperView(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27959h(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "removeFromSuperView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void appendSubView(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27960i(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "appendSubView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void appendViewTo(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27961j(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "appendViewTo error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyAppendSubView(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27962k(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "appendSubView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyAppendViewTo(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27963l(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "appendViewTo error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void bringViewToFront(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27964m(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "bringViewToFront error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void hideView(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27965n(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "hideView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showView(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27966o(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "showView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewBgColor(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27967p(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "setViewBgColor error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewAlpha(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27968q(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "setViewAlpha error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewScale(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27969r(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "setViewScale error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void insertViewAbove(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27939a(obj, new JSONObject(str), true);
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "insertViewAbove error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void insertViewBelow(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27948b(obj, new JSONObject(str), true);
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "insertViewBelow error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyInsertViewAbove(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27970s(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "insertViewAbove error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyInsertViewBelow(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27948b(obj, new JSONObject(str), false);
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "insertViewBelow error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewLoad(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27971t(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "webviewLoad error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewReload(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27972u(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "webviewReload error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewGoBack(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27973v(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "webviewGoBack error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewGoForward(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27974w(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "webviewGoForward error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerPlay(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27975x(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerPlay error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerPause(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27976y(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerPause error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerResume(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27977z(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerResume error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerStop(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27918A(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerStop error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerUpdateFrame(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27919B(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerUpdateFrame error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerMute(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27920C(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerMute error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerUnmute(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27921D(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerUnmute error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerGetMuteState(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27922E(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerGetMuteState error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerSetSource(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27923F(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerSetSource error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerSetRenderType(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27924G(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "playerSetRenderType error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void preloadSubPlayTemplateView(Object obj, String str) {
        m28576a(obj, str);
        try {
            if (this.f24018d != null) {
                C8221c.m27912a().m27925H(obj, new JSONObject(str));
            } else {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a instanceof WindVaneWebView) {
                    WindVaneWebView windVaneWebView = c7877a.f21918a;
                    if (windVaneWebView.getWebViewListener() != null) {
                        ((C7857a) windVaneWebView.getWebViewListener()).mo27012a(obj, str);
                        C7712aa.m26192a("JS-Video-Brigde", "preloadSubPlayTemplateView: RVWebViewListener");
                    } else {
                        C7712aa.m26192a("JS-Video-Brigde", "preloadSubPlayTemplateView: failed");
                    }
                }
            }
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "preloadSubPlayTemplateView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void closeAd(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27926I(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "closeAd error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void broadcast(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27927J(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "broadcast error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void closeWeb(Object obj, String str) {
        C7712aa.m26198d("JS-Video-Brigde", "type" + str);
        try {
            if (TextUtils.isEmpty(str) || this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("status");
            this.f24018d.getJSContainerModule().hideAlertWebview();
            this.f24018d.getJSVideoModule().hideAlertView(optInt);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "closeWeb", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void ivRewardAdsWithoutVideo(Object obj, String str) {
        C7712aa.m26198d("JS-Video-Brigde", "ivRewardAdsWithoutVideo ： params" + str);
        try {
            if (TextUtils.isEmpty(str) || this.f24018d == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f24018d.getJSContainerModule().ivRewardAdsWithoutVideo(str);
        } catch (Throwable th) {
            C7712aa.m26196b("JS-Video-Brigde", "ivRewardAdsWithoutVideo", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setSubPlayTemplateInfo(Object obj, String str) {
        C7712aa.m26198d("JS-Video-Brigde", "setSubPlayTemplateInfo : " + str);
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27928K(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "setSubPlayTemplateInfo error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewFireEvent(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27929L(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "setSubPlayTemplateInfo error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void increaseOfferFrequence(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27930M(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "increaseOfferFrequence error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void handleNativeObject(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8220b.m27907a().m27909a(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "handleNativeObject error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void loadingResourceStatus(Object obj, String str) {
        m28576a(obj, str);
        if (obj != null) {
            try {
                C7877a c7877a = (C7877a) obj;
                int optInt = new JSONObject(str).optInt("isReady", 1);
                if (c7877a.f21918a != null) {
                    WindVaneWebView windVaneWebView = c7877a.f21918a;
                    if (windVaneWebView.getWebViewListener() != null) {
                        windVaneWebView.getWebViewListener().mo26617c(windVaneWebView, optInt);
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26198d("JS-Video-Brigde", "loadingResourceStatus error " + th);
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createNativeEC(Object obj, String str) {
        m28576a(obj, str);
        try {
            C8221c.m27912a().m27932O(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "createNativeEC error " + th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ea A[ADDED_TO_REGION] */
    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCacheItem(java.lang.Object r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.communication.BaseVideoCommunication.setCacheItem(java.lang.Object, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d2 A[ADDED_TO_REGION] */
    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void removeCacheItem(java.lang.Object r11, java.lang.String r12) {
        /*
            r10 = this;
            com.mbridge.msdk.foundation.controller.C7536c.m25244a()
            com.mbridge.msdk.foundation.tools.FastKV r0 = r10.f24019e
            java.lang.String r1 = "MBridgeH5CacheSP"
            if (r0 != 0) goto L1e
            com.mbridge.msdk.foundation.tools.FastKV$Builder r0 = new com.mbridge.msdk.foundation.tools.FastKV$Builder     // Catch: java.lang.Exception -> L1b
            com.mbridge.msdk.foundation.same.b.c r2 = com.mbridge.msdk.foundation.same.p340b.EnumC7612c.MBRIDGE_700_CONFIG     // Catch: java.lang.Exception -> L1b
            java.lang.String r2 = com.mbridge.msdk.foundation.same.p340b.C7614e.m25687b(r2)     // Catch: java.lang.Exception -> L1b
            r0.<init>(r2, r1)     // Catch: java.lang.Exception -> L1b
            com.mbridge.msdk.foundation.tools.FastKV r0 = r0.build()     // Catch: java.lang.Exception -> L1b
            r10.f24019e = r0     // Catch: java.lang.Exception -> L1b
            goto L1e
        L1b:
            r0 = 0
            r10.f24019e = r0
        L1e:
            com.mbridge.msdk.foundation.tools.FastKV r0 = r10.f24019e
            java.lang.String r2 = "Delete Success"
            java.lang.String r3 = "key"
            java.lang.String r4 = "Delete Error, reason is : "
            r5 = 1
            java.lang.String r6 = "removeCacheItem error "
            java.lang.String r7 = "JS-Video-Brigde"
            r8 = 0
            java.lang.String r9 = ""
            if (r0 == 0) goto L6f
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Throwable -> L4e
            if (r0 != 0) goto L4c
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4e
            r0.<init>(r12)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r12 = r0.getString(r3)     // Catch: java.lang.Throwable -> L4e
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Throwable -> L4e
            if (r0 != 0) goto L4a
            com.mbridge.msdk.foundation.tools.FastKV r0 = r10.f24019e     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L4e
            r0.remove(r12)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L4e
        L4a:
            r12 = 1
            goto Lbd
        L4c:
            r2 = r9
            goto Lbc
        L4e:
            r12 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r7, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            java.lang.String r12 = r12.getMessage()
            r0.append(r12)
            java.lang.String r2 = r0.toString()
            goto Lbc
        L6f:
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()     // Catch: java.lang.Throwable -> L9c
            android.content.Context r0 = r0.m25238g()     // Catch: java.lang.Throwable -> L9c
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r8)     // Catch: java.lang.Throwable -> L9c
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Throwable -> L9c
            if (r1 != 0) goto L4c
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r12)     // Catch: java.lang.Throwable -> L9c
            java.lang.String r12 = r1.getString(r3)     // Catch: java.lang.Throwable -> L9c
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Throwable -> L9c
            if (r1 != 0) goto L4a
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L9c
            android.content.SharedPreferences$Editor r12 = r0.remove(r12)     // Catch: java.lang.Throwable -> L9c
            r12.apply()     // Catch: java.lang.Throwable -> L9c
            goto L4a
        L9c:
            r12 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r7, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            java.lang.String r12 = r12.getMessage()
            r0.append(r12)
            java.lang.String r2 = r0.toString()
        Lbc:
            r12 = 0
        Lbd:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lfc
            r0.<init>()     // Catch: java.lang.Throwable -> Lfc
            java.lang.String r1 = "code"
            if (r12 == 0) goto Lc7
            r5 = 0
        Lc7:
            r0.put(r1, r5)     // Catch: java.lang.Throwable -> Lfc
            java.lang.String r1 = "message"
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> Lfc
            r1 = 2
            if (r11 == 0) goto Le8
            if (r12 == 0) goto Le8
            com.mbridge.msdk.mbsignalcommon.windvane.g r12 = com.mbridge.msdk.mbsignalcommon.windvane.C7883g.m27078a()     // Catch: java.lang.Throwable -> Lfc
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lfc
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Throwable -> Lfc
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)     // Catch: java.lang.Throwable -> Lfc
            r12.m27081a(r11, r0)     // Catch: java.lang.Throwable -> Lfc
            goto Lff
        Le8:
            com.mbridge.msdk.mbsignalcommon.windvane.g r12 = com.mbridge.msdk.mbsignalcommon.windvane.C7883g.m27078a()     // Catch: java.lang.Throwable -> Lfc
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lfc
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Throwable -> Lfc
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)     // Catch: java.lang.Throwable -> Lfc
            r12.m27083b(r11, r0)     // Catch: java.lang.Throwable -> Lfc
            goto Lff
        Lfc:
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r7, r6)
        Lff:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.communication.BaseVideoCommunication.removeCacheItem(java.lang.Object, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f0 A[Catch: all -> 0x0110, TRY_ENTER, TryCatch #0 {all -> 0x0110, blocks: (B:15:0x00dd, B:18:0x00f0, B:20:0x00fb, B:25:0x00f4), top: B:14:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00fb A[Catch: all -> 0x0110, TRY_LEAVE, TryCatch #0 {all -> 0x0110, blocks: (B:15:0x00dd, B:18:0x00f0, B:20:0x00fb, B:25:0x00f4), top: B:14:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f4 A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:15:0x00dd, B:18:0x00f0, B:20:0x00fb, B:25:0x00f4), top: B:14:0x00dd }] */
    /* JADX WARN: Type inference failed for: r0v15, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v8, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v8, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getAllCache(java.lang.Object r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.communication.BaseVideoCommunication.getAllCache(java.lang.Object, java.lang.String):void");
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void clearAllCache(Object obj, String str) {
        C7536c.m25244a();
        if (this.f24019e == null) {
            try {
                this.f24019e = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "MBridgeH5CacheSP").build();
            } catch (Exception unused) {
                this.f24019e = null;
            }
        }
        FastKV fastKV = this.f24019e;
        if (fastKV != null) {
            try {
                try {
                    fastKV.clear();
                } catch (Throwable th) {
                    C7712aa.m26198d("JS-Video-Brigde", "getAllCache error " + th);
                    return;
                }
            } catch (Exception unused2) {
            }
            if (obj != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 0);
                jSONObject.put("message", "Success");
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                return;
            }
            return;
        }
        try {
            C7535b.m25216d().m25238g().getSharedPreferences("MBridgeH5CacheSP", 0).edit().clear().apply();
            if (obj != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 0);
                jSONObject2.put("message", "Success");
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable th2) {
            C7712aa.m26198d("JS-Video-Brigde", "getAllCache error " + th2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getCutout(Object obj, String str) {
        try {
            String mo28531i = this.f24018d.getJSCommon().mo28531i();
            C7712aa.m26198d("JS-Video-Brigde", mo28531i);
            if (obj != null && !TextUtils.isEmpty(mo28531i)) {
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(mo28531i.getBytes(), 2));
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put("message", "No notch data, plz try again later.");
                C7883g.m27078a().m27083b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "getCutout error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void cai(Object obj, String str) {
        C7712aa.m26192a("JS-Video-Brigde", "cai:" + str);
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
                C7712aa.m26192a("JS-Video-Brigde", e2.getMessage());
            }
        } catch (JSONException e3) {
            C7868b.m27036a(obj, "exception: " + e3.getLocalizedMessage());
            C7712aa.m26196b("JS-Video-Brigde", "cai", e3);
        } catch (Throwable th) {
            C7868b.m27036a(obj, "exception: " + th.getLocalizedMessage());
            C7712aa.m26196b("JS-Video-Brigde", "cai", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getAppSetting(Object obj, String str) {
        JSONObject jSONObject;
        try {
            String optString = new JSONObject(str).optString("appid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(optString)) {
                String m24396c = C7354f.m24384a().m24396c(optString);
                if (TextUtils.isEmpty(m24396c)) {
                    jSONObject = new JSONObject(C7354f.m24384a().m24392b().m24284aM());
                } else {
                    jSONObject = new JSONObject(m24396c);
                    jSONObject.put("isDefault", 0);
                }
                if (obj != null) {
                    jSONObject2.put("code", 0);
                    jSONObject2.put("message", "Success");
                    jSONObject2.put("data", jSONObject);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("message", "Get App Setting error, plz try again later.");
                }
            } else {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "Get App Setting error, because must give a appId.");
            }
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "getAppSetting error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getRewardSetting(Object obj, String str) {
        try {
            JSONObject m28755l = C8520b.m28756a().m28768b().m28755l();
            JSONObject jSONObject = new JSONObject();
            if (obj != null && m28755l != null) {
                jSONObject.put("code", 0);
                jSONObject.put("message", "Success");
                jSONObject.put("data", m28755l);
            } else {
                jSONObject.put("code", 1);
                jSONObject.put("message", "Get Reward Setting error, plz try again later.");
            }
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "getRewardSetting error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getRewardUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("appid", "");
            String optString2 = jSONObject.optString("unitid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                JSONObject m28783F = C8520b.m28756a().m28762a(optString, optString2).m28783F();
                if (obj != null && m28783F != null) {
                    jSONObject2.put("code", 0);
                    jSONObject2.put("message", "Success");
                    jSONObject2.put("data", m28783F);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("message", "Get Reward Unit Setting error, plz try again later.");
                }
            } else {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "Get reward unit Setting error, because must give appId and unitId.");
            }
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "getRewardUnitSetting error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("message", "Get Unit Setting error, RV/IV can not support this method.");
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "getUnitSetting error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getEncryptPrice(Object obj, String str) {
        String str2;
        try {
            String str3 = "not replaced";
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            int i2 = 1;
            if (TextUtils.isEmpty(str)) {
                str2 = "params is null";
            } else {
                JSONObject jSONObject3 = new JSONObject(str);
                String optString = jSONObject3.optString("unitid", "");
                String optString2 = jSONObject3.optString("requestId", "");
                if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
                    str2 = "params parsing exception";
                } else {
                    C7590c m25666c = C7608d.m25666c(optString, optString2);
                    if (m25666c != null && m25666c.m25440d() == 1) {
                        str3 = "success";
                        jSONObject2.put("encrypt_p", m25666c.m25435b());
                        jSONObject2.put(CampaignUnit.KEY_IRLFA, 1);
                        i2 = 0;
                    }
                    str2 = str3;
                }
            }
            jSONObject.put("code", i2);
            jSONObject.put("message", str2);
            jSONObject.put("data", jSONObject2);
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C7712aa.m26198d("JS-Video-Brigde", "getEncryptPrice error : " + th.getMessage());
        }
    }
}
