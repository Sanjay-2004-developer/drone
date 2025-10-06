package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.sdk.controller.f0;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class y {

    /* renamed from: b, reason: collision with root package name */
    private static final String f11690b = "y";

    /* renamed from: c, reason: collision with root package name */
    private static final String f11691c = "getPermissions";

    /* renamed from: d, reason: collision with root package name */
    private static final String f11692d = "isPermissionGranted";

    /* renamed from: e, reason: collision with root package name */
    private static final String f11693e = "permissions";

    /* renamed from: f, reason: collision with root package name */
    private static final String f11694f = "permission";

    /* renamed from: g, reason: collision with root package name */
    private static final String f11695g = "status";

    /* renamed from: h, reason: collision with root package name */
    private static final String f11696h = "functionName";

    /* renamed from: i, reason: collision with root package name */
    private static final String f11697i = "functionParams";

    /* renamed from: j, reason: collision with root package name */
    private static final String f11698j = "success";

    /* renamed from: k, reason: collision with root package name */
    private static final String f11699k = "fail";

    /* renamed from: l, reason: collision with root package name */
    private static final String f11700l = "unhandledPermission";

    /* renamed from: a, reason: collision with root package name */
    private Context f11701a;

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        String f11702a;

        /* renamed from: b, reason: collision with root package name */
        JSONObject f11703b;

        /* renamed from: c, reason: collision with root package name */
        String f11704c;

        /* renamed from: d, reason: collision with root package name */
        String f11705d;

        private b() {
        }
    }

    public y(Context context) {
        this.f11701a = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f11702a = jSONObject.optString("functionName");
        bVar.f11703b = jSONObject.optJSONObject("functionParams");
        bVar.f11704c = jSONObject.optString("success");
        bVar.f11705d = jSONObject.optString("fail");
        return bVar;
    }

    void a(String str, f0.v.e0 e0Var) throws Exception {
        b a2 = a(str);
        if (f11691c.equals(a2.f11702a)) {
            a(a2.f11703b, a2, e0Var);
            return;
        }
        if (f11692d.equals(a2.f11702a)) {
            b(a2.f11703b, a2, e0Var);
            return;
        }
        Logger.i(f11690b, "PermissionsJSAdapter unhandled API request " + str);
    }

    public void a(JSONObject jSONObject, b bVar, f0.v.e0 e0Var) {
        com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f();
        try {
            fVar.a(f11693e, com.ironsource.environment.c.a(this.f11701a, jSONObject.getJSONArray(f11693e)));
            e0Var.a(true, bVar.f11704c, fVar);
        } catch (Exception e2) {
            e2.printStackTrace();
            Logger.i(f11690b, "PermissionsJSAdapter getPermissions JSON Exception when getting permissions parameter " + e2.getMessage());
            fVar.b("errMsg", e2.getMessage());
            e0Var.a(false, bVar.f11705d, fVar);
        }
    }

    public void b(JSONObject jSONObject, b bVar, f0.v.e0 e0Var) {
        String str;
        boolean z;
        com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f();
        try {
            String string = jSONObject.getString(f11694f);
            fVar.b(f11694f, string);
            if (com.ironsource.environment.c.d(this.f11701a, string)) {
                fVar.b("status", String.valueOf(com.ironsource.environment.c.c(this.f11701a, string)));
                str = bVar.f11704c;
                z = true;
            } else {
                fVar.b("status", f11700l);
                str = bVar.f11705d;
                z = false;
            }
            e0Var.a(z, str, fVar);
        } catch (Exception e2) {
            e2.printStackTrace();
            fVar.b("errMsg", e2.getMessage());
            e0Var.a(false, bVar.f11705d, fVar);
        }
    }
}
