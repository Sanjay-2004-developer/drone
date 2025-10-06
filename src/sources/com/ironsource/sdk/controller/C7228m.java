package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.m */
/* loaded from: classes3.dex */
final class C7228m {

    /* renamed from: c */
    private static final String f18169c = "com.ironsource.sdk.controller.m";

    /* renamed from: d */
    private static final String f18170d = "functionName";

    /* renamed from: e */
    private static final String f18171e = "params";

    /* renamed from: f */
    private static final String f18172f = "hash";

    /* renamed from: a */
    private final C7222h f18173a;

    /* renamed from: b */
    private final C7209a0 f18174b;

    C7228m(C7222h c7222h, C7209a0 c7209a0) {
        this.f18173a = c7222h;
        this.f18174b = c7209a0;
    }

    /* renamed from: a */
    private String m23407a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("functionName", SDKUtils.encodeString(str));
            jSONObject.put("params", SDKUtils.encodeString(str2));
            jSONObject.put(f18172f, SDKUtils.encodeString(str3));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    private void m23408a(Exception exc) {
        exc.printStackTrace();
        Logger.m23808i(f18169c, "messageHandler failed with exception " + exc.getMessage());
    }

    /* renamed from: a */
    private void m23409a(String str, String str2) throws Exception {
        this.f18173a.m23336a(str, str2);
    }

    /* renamed from: b */
    private void m23410b(String str, String str2, String str3) {
        this.f18173a.m23335a(m23407a(str, str2, str3));
    }

    @JavascriptInterface
    public void messageHandler(String str, String str2, String str3) {
        try {
            Logger.m23808i(f18169c, "messageHandler(" + str + " " + str3 + ")");
            if (this.f18174b.m23102a(str, str2, str3)) {
                m23409a(str, str2);
            } else {
                m23410b(str, str2, str3);
            }
        } catch (Exception e2) {
            m23408a(e2);
        }
    }
}
