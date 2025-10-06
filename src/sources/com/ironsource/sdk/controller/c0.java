package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.environment.StringUtils;
import com.ironsource.sdk.controller.f0;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c0 {

    /* renamed from: f, reason: collision with root package name */
    private static final String f11276f = "c0";

    /* renamed from: g, reason: collision with root package name */
    private static final String f11277g = "updateToken";

    /* renamed from: h, reason: collision with root package name */
    private static final String f11278h = "getToken";

    /* renamed from: i, reason: collision with root package name */
    private static final String f11279i = "functionName";

    /* renamed from: j, reason: collision with root package name */
    private static final String f11280j = "functionParams";

    /* renamed from: k, reason: collision with root package name */
    private static final String f11281k = "success";

    /* renamed from: l, reason: collision with root package name */
    private static final String f11282l = "fail";

    /* renamed from: b, reason: collision with root package name */
    private com.ironsource.sdk.service.e f11284b;

    /* renamed from: d, reason: collision with root package name */
    private Context f11286d;

    /* renamed from: a, reason: collision with root package name */
    private final String f11283a = "oneToken";

    /* renamed from: c, reason: collision with root package name */
    private com.ironsource.sdk.service.d f11285c = new com.ironsource.sdk.service.d();

    /* renamed from: e, reason: collision with root package name */
    private e.b f11287e = new e.b();

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        String f11288a;

        /* renamed from: b, reason: collision with root package name */
        JSONObject f11289b;

        /* renamed from: c, reason: collision with root package name */
        String f11290c;

        /* renamed from: d, reason: collision with root package name */
        String f11291d;

        private b() {
        }
    }

    public c0(Context context, com.ironsource.sdk.service.e eVar) {
        this.f11284b = eVar;
        this.f11286d = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f11288a = jSONObject.optString("functionName");
        bVar.f11289b = jSONObject.optJSONObject("functionParams");
        bVar.f11290c = jSONObject.optString("success");
        bVar.f11291d = jSONObject.optString("fail");
        return bVar;
    }

    private JSONObject a() throws JSONException {
        JSONObject a2 = this.f11287e.a();
        Iterator<String> keys = a2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = a2.get(next);
            if (obj instanceof String) {
                a2.put(next, StringUtils.encodeURI((String) obj));
            }
        }
        return a2;
    }

    private void a(b bVar, f0.v.e0 e0Var) {
        try {
            e0Var.a(true, bVar.f11290c, SDKUtils.getControllerConfigAsJSONObject().optBoolean("oneToken") ? a() : this.f11284b.c(this.f11286d));
        } catch (Exception e2) {
            e0Var.a(false, bVar.f11291d, e2.getMessage());
        }
    }

    void a(String str, f0.v.e0 e0Var) throws Exception {
        b a2 = a(str);
        if (f11277g.equals(a2.f11288a)) {
            a(a2.f11289b, a2, e0Var);
            return;
        }
        if (f11278h.equals(a2.f11288a)) {
            a(a2, e0Var);
            return;
        }
        Logger.i(f11276f, "unhandled API request " + str);
    }

    public void a(JSONObject jSONObject, b bVar, f0.v.e0 e0Var) {
        com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f();
        try {
            this.f11285c.a(jSONObject);
            this.f11284b.a(jSONObject);
            e0Var.a(true, bVar.f11290c, fVar);
        } catch (Exception e2) {
            e2.printStackTrace();
            Logger.i(f11276f, "updateToken exception " + e2.getMessage());
            e0Var.a(false, bVar.f11291d, fVar);
        }
    }
}
