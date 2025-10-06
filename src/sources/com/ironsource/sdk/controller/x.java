package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.controller.f0;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class x {

    /* renamed from: c, reason: collision with root package name */
    private static final String f11673c = "x";

    /* renamed from: d, reason: collision with root package name */
    private static final String f11674d = "activate";

    /* renamed from: e, reason: collision with root package name */
    private static final String f11675e = "startSession";

    /* renamed from: f, reason: collision with root package name */
    private static final String f11676f = "finishSession";

    /* renamed from: g, reason: collision with root package name */
    private static final String f11677g = "impressionOccurred";

    /* renamed from: h, reason: collision with root package name */
    private static final String f11678h = "getOmidData";

    /* renamed from: i, reason: collision with root package name */
    private static final String f11679i = "omidFunction";

    /* renamed from: j, reason: collision with root package name */
    private static final String f11680j = "omidParams";

    /* renamed from: k, reason: collision with root package name */
    private static final String f11681k = "success";

    /* renamed from: l, reason: collision with root package name */
    private static final String f11682l = "fail";

    /* renamed from: m, reason: collision with root package name */
    private static final String f11683m = "%s | unsupported OMID API";

    /* renamed from: a, reason: collision with root package name */
    private final Context f11684a;

    /* renamed from: b, reason: collision with root package name */
    private final com.ironsource.sdk.analytics.omid.a f11685b = new com.ironsource.sdk.analytics.omid.a();

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        String f11686a;

        /* renamed from: b, reason: collision with root package name */
        JSONObject f11687b;

        /* renamed from: c, reason: collision with root package name */
        String f11688c;

        /* renamed from: d, reason: collision with root package name */
        String f11689d;

        private b() {
        }
    }

    public x(Context context) {
        this.f11684a = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f11686a = jSONObject.optString(f11679i);
        bVar.f11687b = jSONObject.optJSONObject(f11680j);
        bVar.f11688c = jSONObject.optString("success");
        bVar.f11689d = jSONObject.optString("fail");
        return bVar;
    }

    void a(String str, f0.v.e0 e0Var) throws Exception {
        char c2;
        b a2 = a(str);
        com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f();
        JSONObject jSONObject = a2.f11687b;
        if (jSONObject != null) {
            String optString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(optString)) {
                fVar.b("adViewId", optString);
            }
        }
        try {
            String str2 = a2.f11686a;
            switch (str2.hashCode()) {
                case -1655974669:
                    if (str2.equals(f11674d)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -984459207:
                    if (str2.equals(f11678h)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 70701699:
                    if (str2.equals(f11676f)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1208109646:
                    if (str2.equals(f11677g)) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1850541012:
                    if (str2.equals(f11675e)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            if (c2 != 0) {
                if (c2 == 1) {
                    this.f11685b.d(a2.f11687b);
                } else if (c2 == 2) {
                    this.f11685b.b(a2.f11687b);
                } else if (c2 == 3) {
                    this.f11685b.c(a2.f11687b);
                } else if (c2 != 4) {
                    throw new IllegalArgumentException(String.format(f11683m, a2.f11686a));
                }
                e0Var.a(true, a2.f11688c, fVar);
            }
            this.f11685b.a(this.f11684a);
            fVar = this.f11685b.a();
            e0Var.a(true, a2.f11688c, fVar);
        } catch (Exception e2) {
            fVar.b("errMsg", e2.getMessage());
            Logger.i(f11673c, "OMIDJSAdapter " + a2.f11686a + " Exception: " + e2.getMessage());
            e0Var.a(false, a2.f11689d, fVar);
        }
    }
}
