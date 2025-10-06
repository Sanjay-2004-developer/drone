package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.controller.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c implements com.ironsource.sdk.ISNAdView.b {

    /* renamed from: d, reason: collision with root package name */
    private static final String f11258d = "loadWithUrl";

    /* renamed from: e, reason: collision with root package name */
    private static final String f11259e = "sendMessage";

    /* renamed from: f, reason: collision with root package name */
    public static final String f11260f = "removeAdView";

    /* renamed from: g, reason: collision with root package name */
    public static final String f11261g = "webviewAction";

    /* renamed from: h, reason: collision with root package name */
    public static final String f11262h = "handleGetViewVisibility";

    /* renamed from: i, reason: collision with root package name */
    private static final String f11263i = "functionName";

    /* renamed from: j, reason: collision with root package name */
    private static final String f11264j = "functionParams";

    /* renamed from: k, reason: collision with root package name */
    private static final String f11265k = "success";

    /* renamed from: l, reason: collision with root package name */
    private static final String f11266l = "fail";

    /* renamed from: m, reason: collision with root package name */
    public static final String f11267m = "errMsg";

    /* renamed from: n, reason: collision with root package name */
    private static final String f11268n = "%s | unsupported AdViews API";

    /* renamed from: a, reason: collision with root package name */
    private h0 f11269a;

    /* renamed from: b, reason: collision with root package name */
    private com.ironsource.sdk.WPAD.e f11270b = com.ironsource.sdk.WPAD.e.a();

    /* renamed from: c, reason: collision with root package name */
    private Context f11271c;

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        String f11272a;

        /* renamed from: b, reason: collision with root package name */
        JSONObject f11273b;

        /* renamed from: c, reason: collision with root package name */
        String f11274c;

        /* renamed from: d, reason: collision with root package name */
        String f11275d;

        private b() {
        }
    }

    public c(Context context) {
        this.f11271c = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f11272a = jSONObject.optString("functionName");
        bVar.f11273b = jSONObject.optJSONObject("functionParams");
        bVar.f11274c = jSONObject.optString("success");
        bVar.f11275d = jSONObject.optString("fail");
        return bVar;
    }

    public void a(h0 h0Var) {
        this.f11269a = h0Var;
    }

    void a(String str, f0.v.e0 e0Var) throws Exception {
        char c2;
        b a2 = a(str);
        com.ironsource.sdk.data.f fVar = new com.ironsource.sdk.data.f();
        try {
            String str2 = a2.f11272a;
            switch (str2.hashCode()) {
                case -1384357108:
                    if (str2.equals(f11260f)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 691453791:
                    if (str2.equals("sendMessage")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 842351363:
                    if (str2.equals("loadWithUrl")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1182065477:
                    if (str2.equals("handleGetViewVisibility")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1491535759:
                    if (str2.equals(f11261g)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            if (c2 == 0) {
                this.f11270b.a(this, a2.f11273b, this.f11271c, a2.f11274c, a2.f11275d);
                return;
            }
            if (c2 == 1) {
                this.f11270b.d(a2.f11273b, a2.f11274c, a2.f11275d);
                return;
            }
            if (c2 == 2) {
                this.f11270b.c(a2.f11273b, a2.f11274c, a2.f11275d);
            } else if (c2 == 3) {
                this.f11270b.a(a2.f11273b, a2.f11274c, a2.f11275d);
            } else {
                if (c2 != 4) {
                    throw new IllegalArgumentException(String.format(f11268n, a2.f11272a));
                }
                this.f11270b.b(a2.f11273b, a2.f11274c, a2.f11275d);
            }
        } catch (Exception e2) {
            fVar.b("errMsg", e2.getMessage());
            String c3 = this.f11270b.c(a2.f11273b);
            if (!TextUtils.isEmpty(c3)) {
                fVar.b("adViewId", c3);
            }
            e0Var.a(false, a2.f11275d, fVar);
        }
    }

    @Override // com.ironsource.sdk.ISNAdView.b
    public void a(String str, String str2, String str3) {
        a(str, com.ironsource.sdk.utils.d.a(str2, str3));
    }

    @Override // com.ironsource.sdk.ISNAdView.b
    public void a(String str, JSONObject jSONObject) {
        if (this.f11269a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f11269a.a(str, jSONObject);
    }
}
