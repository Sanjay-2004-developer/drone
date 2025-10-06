package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.data.C7248f;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.services.C7300a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.p */
/* loaded from: classes3.dex */
public class C7231p {

    /* renamed from: b */
    private static final String f18182b = "p";

    /* renamed from: c */
    private static final String f18183c = "getDeviceData";

    /* renamed from: d */
    private static final String f18184d = "deviceDataFunction";

    /* renamed from: e */
    private static final String f18185e = "deviceDataParams";

    /* renamed from: f */
    private static final String f18186f = "success";

    /* renamed from: g */
    private static final String f18187g = "fail";

    /* renamed from: a */
    private Context f18188a;

    /* renamed from: com.ironsource.sdk.controller.p$b */
    private static class b {

        /* renamed from: a */
        String f18189a;

        /* renamed from: b */
        JSONObject f18190b;

        /* renamed from: c */
        String f18191c;

        /* renamed from: d */
        String f18192d;

        private b() {
        }
    }

    public C7231p(Context context) {
        this.f18188a = context;
    }

    /* renamed from: a */
    private b m23423a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f18189a = jSONObject.optString(f18184d);
        bVar.f18190b = jSONObject.optJSONObject(f18185e);
        bVar.f18191c = jSONObject.optString("success");
        bVar.f18192d = jSONObject.optString("fail");
        return bVar;
    }

    /* renamed from: a */
    private C7248f m23424a() {
        C7248f c7248f = new C7248f();
        c7248f.m23538b(SDKUtils.encodeString("sdCardAvailable"), SDKUtils.encodeString(String.valueOf(C7300a.m23937r())));
        c7248f.m23538b(SDKUtils.encodeString("totalDeviceRAM"), SDKUtils.encodeString(String.valueOf(C7300a.m23880D(this.f18188a))));
        c7248f.m23538b(SDKUtils.encodeString("isCharging"), SDKUtils.encodeString(String.valueOf(C7300a.m23883G(this.f18188a))));
        c7248f.m23538b(SDKUtils.encodeString("chargingType"), SDKUtils.encodeString(String.valueOf(C7300a.m23893a(this.f18188a))));
        c7248f.m23538b(SDKUtils.encodeString("airplaneMode"), SDKUtils.encodeString(String.valueOf(C7300a.m23882F(this.f18188a))));
        c7248f.m23538b(SDKUtils.encodeString("stayOnWhenPluggedIn"), SDKUtils.encodeString(String.valueOf(C7300a.m23887K(this.f18188a))));
        return c7248f;
    }

    /* renamed from: a */
    void m23425a(String str, C7219f0.v.e0 e0Var) throws Exception {
        b m23423a = m23423a(str);
        if (f18183c.equals(m23423a.f18189a)) {
            e0Var.m23311a(true, m23423a.f18191c, m23424a());
            return;
        }
        Logger.m23808i(f18182b, "unhandled API request " + str);
    }
}
