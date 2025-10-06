package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.ISNAdView.InterfaceC7181b;
import com.ironsource.sdk.WPAD.C7189e;
import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.data.C7248f;
import com.ironsource.sdk.utils.C7294d;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.c */
/* loaded from: classes3.dex */
public class C7212c implements InterfaceC7181b {

    /* renamed from: d */
    private static final String f17797d = "loadWithUrl";

    /* renamed from: e */
    private static final String f17798e = "sendMessage";

    /* renamed from: f */
    public static final String f17799f = "removeAdView";

    /* renamed from: g */
    public static final String f17800g = "webviewAction";

    /* renamed from: h */
    public static final String f17801h = "handleGetViewVisibility";

    /* renamed from: i */
    private static final String f17802i = "functionName";

    /* renamed from: j */
    private static final String f17803j = "functionParams";

    /* renamed from: k */
    private static final String f17804k = "success";

    /* renamed from: l */
    private static final String f17805l = "fail";

    /* renamed from: m */
    public static final String f17806m = "errMsg";

    /* renamed from: n */
    private static final String f17807n = "%s | unsupported AdViews API";

    /* renamed from: a */
    private InterfaceC7223h0 f17808a;

    /* renamed from: b */
    private C7189e f17809b = C7189e.m22964a();

    /* renamed from: c */
    private Context f17810c;

    /* renamed from: com.ironsource.sdk.controller.c$b */
    private static class b {

        /* renamed from: a */
        String f17811a;

        /* renamed from: b */
        JSONObject f17812b;

        /* renamed from: c */
        String f17813c;

        /* renamed from: d */
        String f17814d;

        private b() {
        }
    }

    public C7212c(Context context) {
        this.f17810c = context;
    }

    /* renamed from: a */
    private b m23110a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f17811a = jSONObject.optString("functionName");
        bVar.f17812b = jSONObject.optJSONObject("functionParams");
        bVar.f17813c = jSONObject.optString("success");
        bVar.f17814d = jSONObject.optString("fail");
        return bVar;
    }

    /* renamed from: a */
    public void m23111a(InterfaceC7223h0 interfaceC7223h0) {
        this.f17808a = interfaceC7223h0;
    }

    /* renamed from: a */
    void m23112a(String str, C7219f0.v.e0 e0Var) throws Exception {
        char c2;
        b m23110a = m23110a(str);
        C7248f c7248f = new C7248f();
        try {
            String str2 = m23110a.f17811a;
            switch (str2.hashCode()) {
                case -1384357108:
                    if (str2.equals(f17799f)) {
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
                    if (str2.equals(f17800g)) {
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
                this.f17809b.m22969a(this, m23110a.f17812b, this.f17810c, m23110a.f17813c, m23110a.f17814d);
                return;
            }
            if (c2 == 1) {
                this.f17809b.m22974d(m23110a.f17812b, m23110a.f17813c, m23110a.f17814d);
                return;
            }
            if (c2 == 2) {
                this.f17809b.m22973c(m23110a.f17812b, m23110a.f17813c, m23110a.f17814d);
            } else if (c2 == 3) {
                this.f17809b.m22970a(m23110a.f17812b, m23110a.f17813c, m23110a.f17814d);
            } else {
                if (c2 != 4) {
                    throw new IllegalArgumentException(String.format(f17807n, m23110a.f17811a));
                }
                this.f17809b.m22971b(m23110a.f17812b, m23110a.f17813c, m23110a.f17814d);
            }
        } catch (Exception e2) {
            c7248f.m23538b("errMsg", e2.getMessage());
            String m22972c = this.f17809b.m22972c(m23110a.f17812b);
            if (!TextUtils.isEmpty(m22972c)) {
                c7248f.m23538b("adViewId", m22972c);
            }
            e0Var.m23311a(false, m23110a.f17814d, c7248f);
        }
    }

    @Override // com.ironsource.sdk.ISNAdView.InterfaceC7181b
    /* renamed from: a */
    public void mo22898a(String str, String str2, String str3) {
        mo22899a(str, C7294d.m23867a(str2, str3));
    }

    @Override // com.ironsource.sdk.ISNAdView.InterfaceC7181b
    /* renamed from: a */
    public void mo22899a(String str, JSONObject jSONObject) {
        if (this.f17808a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f17808a.mo23298a(str, jSONObject);
    }
}
