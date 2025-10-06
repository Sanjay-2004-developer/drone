package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.analytics.omid.C7195a;
import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.data.C7248f;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.x */
/* loaded from: classes3.dex */
public class C7239x {

    /* renamed from: c */
    private static final String f18249c = "x";

    /* renamed from: d */
    private static final String f18250d = "activate";

    /* renamed from: e */
    private static final String f18251e = "startSession";

    /* renamed from: f */
    private static final String f18252f = "finishSession";

    /* renamed from: g */
    private static final String f18253g = "impressionOccurred";

    /* renamed from: h */
    private static final String f18254h = "getOmidData";

    /* renamed from: i */
    private static final String f18255i = "omidFunction";

    /* renamed from: j */
    private static final String f18256j = "omidParams";

    /* renamed from: k */
    private static final String f18257k = "success";

    /* renamed from: l */
    private static final String f18258l = "fail";

    /* renamed from: m */
    private static final String f18259m = "%s | unsupported OMID API";

    /* renamed from: a */
    private final Context f18260a;

    /* renamed from: b */
    private final C7195a f18261b = new C7195a();

    /* renamed from: com.ironsource.sdk.controller.x$b */
    private static class b {

        /* renamed from: a */
        String f18262a;

        /* renamed from: b */
        JSONObject f18263b;

        /* renamed from: c */
        String f18264c;

        /* renamed from: d */
        String f18265d;

        private b() {
        }
    }

    public C7239x(Context context) {
        this.f18260a = context;
    }

    /* renamed from: a */
    private b m23455a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f18262a = jSONObject.optString(f18255i);
        bVar.f18263b = jSONObject.optJSONObject(f18256j);
        bVar.f18264c = jSONObject.optString("success");
        bVar.f18265d = jSONObject.optString("fail");
        return bVar;
    }

    /* renamed from: a */
    void m23456a(String str, C7219f0.v.e0 e0Var) throws Exception {
        char c2;
        b m23455a = m23455a(str);
        C7248f c7248f = new C7248f();
        JSONObject jSONObject = m23455a.f18263b;
        if (jSONObject != null) {
            String optString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(optString)) {
                c7248f.m23538b("adViewId", optString);
            }
        }
        try {
            String str2 = m23455a.f18262a;
            switch (str2.hashCode()) {
                case -1655974669:
                    if (str2.equals(f18250d)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -984459207:
                    if (str2.equals(f18254h)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 70701699:
                    if (str2.equals(f18252f)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1208109646:
                    if (str2.equals(f18253g)) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1850541012:
                    if (str2.equals(f18251e)) {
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
                    this.f18261b.m23044d(m23455a.f18263b);
                } else if (c2 == 2) {
                    this.f18261b.m23042b(m23455a.f18263b);
                } else if (c2 == 3) {
                    this.f18261b.m23043c(m23455a.f18263b);
                } else if (c2 != 4) {
                    throw new IllegalArgumentException(String.format(f18259m, m23455a.f18262a));
                }
                e0Var.m23311a(true, m23455a.f18264c, c7248f);
            }
            this.f18261b.m23040a(this.f18260a);
            c7248f = this.f18261b.m23039a();
            e0Var.m23311a(true, m23455a.f18264c, c7248f);
        } catch (Exception e2) {
            c7248f.m23538b("errMsg", e2.getMessage());
            Logger.m23808i(f18249c, "OMIDJSAdapter " + m23455a.f18262a + " Exception: " + e2.getMessage());
            e0Var.m23311a(false, m23455a.f18265d, c7248f);
        }
    }
}
