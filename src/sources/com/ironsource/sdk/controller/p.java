package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.sdk.controller.f0;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class p {

    /* renamed from: b, reason: collision with root package name */
    private static final String f11606b = "p";

    /* renamed from: c, reason: collision with root package name */
    private static final String f11607c = "getDeviceData";

    /* renamed from: d, reason: collision with root package name */
    private static final String f11608d = "deviceDataFunction";

    /* renamed from: e, reason: collision with root package name */
    private static final String f11609e = "deviceDataParams";

    /* renamed from: f, reason: collision with root package name */
    private static final String f11610f = "success";

    /* renamed from: g, reason: collision with root package name */
    private static final String f11611g = "fail";

    /* renamed from: a, reason: collision with root package name */
    private Context f11612a;

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        String f11613a;

        /* renamed from: b, reason: collision with root package name */
        JSONObject f11614b;

        /* renamed from: c, reason: collision with root package name */
        String f11615c;

        /* renamed from: d, reason: collision with root package name */
        String f11616d;

        private b() {
        }
    }

    public p(Context context) {
        this.f11612a = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f11613a = jSONObject.optString(f11608d);
        bVar.f11614b = jSONObject.optJSONObject(f11609e);
        bVar.f11615c = jSONObject.optString("success");
        bVar.f11616d = jSONObject.optString("fail");
        return bVar;
    }

    private com.ironsource.sdk.data.f a() {
        com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f();
        fVar.b(SDKUtils.encodeString("sdCardAvailable"), SDKUtils.encodeString(String.valueOf(com.ironsource.services.a.r())));
        fVar.b(SDKUtils.encodeString("totalDeviceRAM"), SDKUtils.encodeString(String.valueOf(com.ironsource.services.a.D(this.f11612a))));
        fVar.b(SDKUtils.encodeString("isCharging"), SDKUtils.encodeString(String.valueOf(com.ironsource.services.a.G(this.f11612a))));
        fVar.b(SDKUtils.encodeString("chargingType"), SDKUtils.encodeString(String.valueOf(com.ironsource.services.a.a(this.f11612a))));
        fVar.b(SDKUtils.encodeString("airplaneMode"), SDKUtils.encodeString(String.valueOf(com.ironsource.services.a.F(this.f11612a))));
        fVar.b(SDKUtils.encodeString("stayOnWhenPluggedIn"), SDKUtils.encodeString(String.valueOf(com.ironsource.services.a.K(this.f11612a))));
        return fVar;
    }

    void a(String str, f0.v.e0 e0Var) throws Exception {
        b a2 = a(str);
        if (f11607c.equals(a2.f11613a)) {
            e0Var.a(true, a2.f11615c, a());
            return;
        }
        Logger.i(f11606b, "unhandled API request " + str);
    }
}
