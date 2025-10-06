package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AbsFeedBackForH5 extends AbstractC7884h {

    /* renamed from: e */
    private static int f21899e = 0;

    /* renamed from: f */
    private static int f21900f = 1;

    /* renamed from: d */
    private String f21901d = "AbsFeedBackForH5";

    public void feedbackOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                C7877a c7877a = (C7877a) obj;
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("view_visible", 1);
                C7532b.m25161a().m25169a(jSONObject.optString(C7198a.h.f17580W, ""), optInt == 1 ? 8 : 0, c7877a.f21918a);
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void feedbackLayoutOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("width", -1);
                int optInt2 = jSONObject.optInt("height", -1);
                int optInt3 = jSONObject.optInt(TtmlNode.LEFT, -1);
                int optInt4 = jSONObject.optInt("top", -1);
                double optDouble = jSONObject.optDouble("opacity", 1.0d);
                int optInt5 = jSONObject.optInt("radius", 20);
                String optString = jSONObject.optString("fontColor", "");
                String optString2 = jSONObject.optString("bgColor", "");
                C7532b.m25161a().m25167a(jSONObject.optString(C7198a.h.f17580W, ""), optInt, optInt2, optInt5, optInt3, optInt4, (float) optDouble, optString, optString2, (float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, -1.0d), jSONObject.optJSONArray("padding"));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void feedbackPopupOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("view_visible", 1);
                String optString = jSONObject.optString(C7198a.h.f17580W, "");
                final WindVaneWebView windVaneWebView = ((C7877a) obj).f21918a;
                C7532b.m25161a().m25170a(optString, optInt, new InterfaceC7530a() { // from class: com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5.1
                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                    /* renamed from: a */
                    public final void mo24072a() {
                        String str2;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (C7535b.m25216d().m25238g() != null) {
                                jSONObject2.put("status", 1);
                            }
                            str2 = jSONObject2.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b(AbsFeedBackForH5.this.f21901d, th.getMessage(), th);
                            str2 = "";
                        }
                        C7883g.m27078a().m27080a((WebView) windVaneWebView, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                    /* renamed from: b */
                    public final void mo24074b() {
                        String str2;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (C7535b.m25216d().m25238g() != null) {
                                jSONObject2.put("status", 2);
                            }
                            str2 = jSONObject2.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b(AbsFeedBackForH5.this.f21901d, th.getMessage(), th);
                            str2 = "";
                        }
                        C7883g.m27078a().m27080a((WebView) windVaneWebView, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                    /* renamed from: a */
                    public final void mo24073a(String str2) {
                        String str3;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (C7535b.m25216d().m25238g() != null) {
                                jSONObject2.put("status", 2);
                            }
                            str3 = jSONObject2.toString();
                        } catch (Throwable th) {
                            C7712aa.m26196b(AbsFeedBackForH5.this.f21901d, th.getMessage(), th);
                            str3 = "";
                        }
                        C7883g.m27078a().m27080a((WebView) windVaneWebView, "onFeedbackAlertStatusNotify", Base64.encodeToString(str3.getBytes(), 2));
                    }
                });
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void callbackSuccess(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f21899e);
            jSONObject.put("message", "");
            jSONObject.put("data", new JSONObject());
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            callbackExcep(obj, e2.getMessage());
            C7712aa.m26192a(this.f21901d, e2.getMessage());
        }
    }

    public void callbackExcep(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f21900f);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            C7712aa.m26192a(this.f21901d, e2.getMessage());
        }
    }

    public void callbackSuccessWithData(Object obj, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", f21899e);
            jSONObject2.put("message", "");
            jSONObject2.put("data", jSONObject);
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Exception e2) {
            callbackExcep(obj, e2.getMessage());
            C7712aa.m26192a(this.f21901d, e2.getMessage());
        }
    }
}
