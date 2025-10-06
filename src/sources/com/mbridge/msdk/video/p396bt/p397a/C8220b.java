package com.mbridge.msdk.video.p396bt.p397a;

import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.p378a.C7856a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.video.p396bt.p397a.C8219a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HandlerH5MessageManager.java */
/* renamed from: com.mbridge.msdk.video.bt.a.b */
/* loaded from: classes4.dex */
public final class C8220b {

    /* renamed from: a */
    int f23093a;

    /* renamed from: b */
    int f23094b;

    /* renamed from: c */
    private String f23095c;

    private C8220b() {
        this.f23095c = "handlerNativeResult";
        this.f23093a = 0;
        this.f23094b = 1;
    }

    /* compiled from: HandlerH5MessageManager.java */
    /* renamed from: com.mbridge.msdk.video.bt.a.b$a */
    private static final class a {

        /* renamed from: a */
        private static C8220b f23096a = new C8220b();
    }

    /* renamed from: a */
    public static C8220b m27907a() {
        return a.f23096a;
    }

    /* renamed from: a */
    public final void m27909a(Object obj, JSONObject jSONObject) {
        C8219a unused;
        if (jSONObject != null) {
            try {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    String optString = jSONObject.optString("uniqueIdentifier");
                    String optString2 = jSONObject.optString("name");
                    if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                        JSONArray optJSONArray = jSONObject.optJSONArray("parameters");
                        JSONObject optJSONObject = jSONObject.optJSONObject("result");
                        int i2 = 0;
                        if (optJSONObject != null && !TextUtils.isEmpty(optJSONObject.toString())) {
                            i2 = optJSONObject.optInt("type", 0);
                        }
                        m27908a(this.f23093a, "receivedMessage", obj);
                        if (optString.equalsIgnoreCase("reporter")) {
                            C7856a.m27005a().m27008a(obj, optString2, optJSONArray, i2);
                            return;
                        } else {
                            if (optString.equalsIgnoreCase("MediaPlayer")) {
                                unused = C8219a.a.f23092a;
                                return;
                            }
                            return;
                        }
                    }
                    m27908a(this.f23094b, "module or method is null", obj);
                    return;
                }
            } catch (Exception e2) {
                C7712aa.m26192a("HandlerH5MessageManager", e2.getMessage());
                m27908a(this.f23094b, e2.getMessage(), obj);
                return;
            } catch (Throwable th) {
                C7712aa.m26192a("HandlerH5MessageManager", th.getMessage());
                m27908a(this.f23094b, th.getMessage(), obj);
                return;
            }
        }
        m27908a(this.f23094b, "params is null", obj);
    }

    /* renamed from: a */
    private void m27908a(int i2, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            jSONObject.put("message", str);
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e2) {
            C7712aa.m26192a("HandlerH5MessageManager", e2.getMessage());
        } catch (Throwable th) {
            C7712aa.m26192a("HandlerH5MessageManager", th.getMessage());
        }
    }
}
