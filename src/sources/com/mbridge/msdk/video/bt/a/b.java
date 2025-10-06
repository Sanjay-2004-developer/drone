package com.mbridge.msdk.video.bt.a;

import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.video.bt.a.a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HandlerH5MessageManager.java */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    int f15879a;

    /* renamed from: b, reason: collision with root package name */
    int f15880b;

    /* renamed from: c, reason: collision with root package name */
    private String f15881c;

    private b() {
        this.f15881c = "handlerNativeResult";
        this.f15879a = 0;
        this.f15880b = 1;
    }

    /* compiled from: HandlerH5MessageManager.java */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static b f15882a = new b();
    }

    public static b a() {
        return a.f15882a;
    }

    public final void a(Object obj, JSONObject jSONObject) {
        com.mbridge.msdk.video.bt.a.a unused;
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
                        a(this.f15879a, "receivedMessage", obj);
                        if (optString.equalsIgnoreCase("reporter")) {
                            com.mbridge.msdk.mbsignalcommon.a.a.a().a(obj, optString2, optJSONArray, i2);
                            return;
                        } else {
                            if (optString.equalsIgnoreCase("MediaPlayer")) {
                                unused = a.C0296a.f15878a;
                                return;
                            }
                            return;
                        }
                    }
                    a(this.f15880b, "module or method is null", obj);
                    return;
                }
            } catch (Exception e2) {
                aa.a("HandlerH5MessageManager", e2.getMessage());
                a(this.f15880b, e2.getMessage(), obj);
                return;
            } catch (Throwable th) {
                aa.a("HandlerH5MessageManager", th.getMessage());
                a(this.f15880b, th.getMessage(), obj);
                return;
            }
        }
        a(this.f15880b, "params is null", obj);
    }

    private void a(int i2, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            jSONObject.put("message", str);
            g.a().a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e2) {
            aa.a("HandlerH5MessageManager", e2.getMessage());
        } catch (Throwable th) {
            aa.a("HandlerH5MessageManager", th.getMessage());
        }
    }
}
