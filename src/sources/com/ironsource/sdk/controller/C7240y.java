package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.environment.C6889c;
import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.data.C7248f;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.y */
/* loaded from: classes3.dex */
public class C7240y {

    /* renamed from: b */
    private static final String f18266b = "y";

    /* renamed from: c */
    private static final String f18267c = "getPermissions";

    /* renamed from: d */
    private static final String f18268d = "isPermissionGranted";

    /* renamed from: e */
    private static final String f18269e = "permissions";

    /* renamed from: f */
    private static final String f18270f = "permission";

    /* renamed from: g */
    private static final String f18271g = "status";

    /* renamed from: h */
    private static final String f18272h = "functionName";

    /* renamed from: i */
    private static final String f18273i = "functionParams";

    /* renamed from: j */
    private static final String f18274j = "success";

    /* renamed from: k */
    private static final String f18275k = "fail";

    /* renamed from: l */
    private static final String f18276l = "unhandledPermission";

    /* renamed from: a */
    private Context f18277a;

    /* renamed from: com.ironsource.sdk.controller.y$b */
    private static class b {

        /* renamed from: a */
        String f18278a;

        /* renamed from: b */
        JSONObject f18279b;

        /* renamed from: c */
        String f18280c;

        /* renamed from: d */
        String f18281d;

        private b() {
        }
    }

    public C7240y(Context context) {
        this.f18277a = context;
    }

    /* renamed from: a */
    private b m23457a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f18278a = jSONObject.optString("functionName");
        bVar.f18279b = jSONObject.optJSONObject("functionParams");
        bVar.f18280c = jSONObject.optString("success");
        bVar.f18281d = jSONObject.optString("fail");
        return bVar;
    }

    /* renamed from: a */
    void m23458a(String str, C7219f0.v.e0 e0Var) throws Exception {
        b m23457a = m23457a(str);
        if (f18267c.equals(m23457a.f18278a)) {
            m23459a(m23457a.f18279b, m23457a, e0Var);
            return;
        }
        if (f18268d.equals(m23457a.f18278a)) {
            m23460b(m23457a.f18279b, m23457a, e0Var);
            return;
        }
        Logger.m23808i(f18266b, "PermissionsJSAdapter unhandled API request " + str);
    }

    /* renamed from: a */
    public void m23459a(JSONObject jSONObject, b bVar, C7219f0.v.e0 e0Var) {
        C7248f c7248f = new C7248f();
        try {
            c7248f.m23535a(f18269e, C6889c.m20530a(this.f18277a, jSONObject.getJSONArray(f18269e)));
            e0Var.m23311a(true, bVar.f18280c, c7248f);
        } catch (Exception e2) {
            e2.printStackTrace();
            Logger.m23808i(f18266b, "PermissionsJSAdapter getPermissions JSON Exception when getting permissions parameter " + e2.getMessage());
            c7248f.m23538b("errMsg", e2.getMessage());
            e0Var.m23311a(false, bVar.f18281d, c7248f);
        }
    }

    /* renamed from: b */
    public void m23460b(JSONObject jSONObject, b bVar, C7219f0.v.e0 e0Var) {
        String str;
        boolean z;
        C7248f c7248f = new C7248f();
        try {
            String string = jSONObject.getString(f18270f);
            c7248f.m23538b(f18270f, string);
            if (C6889c.m20537d(this.f18277a, string)) {
                c7248f.m23538b("status", String.valueOf(C6889c.m20535c(this.f18277a, string)));
                str = bVar.f18280c;
                z = true;
            } else {
                c7248f.m23538b("status", f18276l);
                str = bVar.f18281d;
                z = false;
            }
            e0Var.m23311a(z, str, c7248f);
        } catch (Exception e2) {
            e2.printStackTrace();
            c7248f.m23538b("errMsg", e2.getMessage());
            e0Var.m23311a(false, bVar.f18281d, c7248f);
        }
    }
}
