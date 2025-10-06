package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
final class m {

    /* renamed from: c, reason: collision with root package name */
    private static final String f11593c = "com.ironsource.sdk.controller.m";

    /* renamed from: d, reason: collision with root package name */
    private static final String f11594d = "functionName";

    /* renamed from: e, reason: collision with root package name */
    private static final String f11595e = "params";

    /* renamed from: f, reason: collision with root package name */
    private static final String f11596f = "hash";

    /* renamed from: a, reason: collision with root package name */
    private final h f11597a;

    /* renamed from: b, reason: collision with root package name */
    private final a0 f11598b;

    m(h hVar, a0 a0Var) {
        this.f11597a = hVar;
        this.f11598b = a0Var;
    }

    private String a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("functionName", SDKUtils.encodeString(str));
            jSONObject.put("params", SDKUtils.encodeString(str2));
            jSONObject.put(f11596f, SDKUtils.encodeString(str3));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    private void a(Exception exc) {
        exc.printStackTrace();
        Logger.i(f11593c, "messageHandler failed with exception " + exc.getMessage());
    }

    private void a(String str, String str2) throws Exception {
        this.f11597a.a(str, str2);
    }

    private void b(String str, String str2, String str3) {
        this.f11597a.a(a(str, str2, str3));
    }

    @JavascriptInterface
    public void messageHandler(String str, String str2, String str3) {
        try {
            Logger.i(f11593c, "messageHandler(" + str + " " + str3 + ")");
            if (this.f11598b.a(str, str2, str3)) {
                a(str, str2);
            } else {
                b(str, str2, str3);
            }
        } catch (Exception e2) {
            a(e2);
        }
    }
}
