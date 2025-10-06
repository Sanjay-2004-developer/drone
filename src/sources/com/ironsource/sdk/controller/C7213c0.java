package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.environment.StringUtils;
import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.data.C7248f;
import com.ironsource.sdk.service.C7288d;
import com.ironsource.sdk.service.C7289e;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p426e.C8731b;

/* renamed from: com.ironsource.sdk.controller.c0 */
/* loaded from: classes3.dex */
public class C7213c0 {

    /* renamed from: f */
    private static final String f17815f = "c0";

    /* renamed from: g */
    private static final String f17816g = "updateToken";

    /* renamed from: h */
    private static final String f17817h = "getToken";

    /* renamed from: i */
    private static final String f17818i = "functionName";

    /* renamed from: j */
    private static final String f17819j = "functionParams";

    /* renamed from: k */
    private static final String f17820k = "success";

    /* renamed from: l */
    private static final String f17821l = "fail";

    /* renamed from: b */
    private C7289e f17823b;

    /* renamed from: d */
    private Context f17825d;

    /* renamed from: a */
    private final String f17822a = "oneToken";

    /* renamed from: c */
    private C7288d f17824c = new C7288d();

    /* renamed from: e */
    private C8731b f17826e = new C8731b();

    /* renamed from: com.ironsource.sdk.controller.c0$b */
    private static class b {

        /* renamed from: a */
        String f17827a;

        /* renamed from: b */
        JSONObject f17828b;

        /* renamed from: c */
        String f17829c;

        /* renamed from: d */
        String f17830d;

        private b() {
        }
    }

    public C7213c0(Context context, C7289e c7289e) {
        this.f17823b = c7289e;
        this.f17825d = context;
    }

    /* renamed from: a */
    private b m23113a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.f17827a = jSONObject.optString("functionName");
        bVar.f17828b = jSONObject.optJSONObject("functionParams");
        bVar.f17829c = jSONObject.optString("success");
        bVar.f17830d = jSONObject.optString("fail");
        return bVar;
    }

    /* renamed from: a */
    private JSONObject m23114a() throws JSONException {
        JSONObject m29249a = this.f17826e.m29249a();
        Iterator<String> keys = m29249a.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = m29249a.get(next);
            if (obj instanceof String) {
                m29249a.put(next, StringUtils.encodeURI((String) obj));
            }
        }
        return m29249a;
    }

    /* renamed from: a */
    private void m23115a(b bVar, C7219f0.v.e0 e0Var) {
        try {
            e0Var.m23313a(true, bVar.f17829c, SDKUtils.getControllerConfigAsJSONObject().optBoolean("oneToken") ? m23114a() : this.f17823b.m23793c(this.f17825d));
        } catch (Exception e2) {
            e0Var.m23312a(false, bVar.f17830d, e2.getMessage());
        }
    }

    /* renamed from: a */
    void m23116a(String str, C7219f0.v.e0 e0Var) throws Exception {
        b m23113a = m23113a(str);
        if (f17816g.equals(m23113a.f17827a)) {
            m23117a(m23113a.f17828b, m23113a, e0Var);
            return;
        }
        if (f17817h.equals(m23113a.f17827a)) {
            m23115a(m23113a, e0Var);
            return;
        }
        Logger.m23808i(f17815f, "unhandled API request " + str);
    }

    /* renamed from: a */
    public void m23117a(JSONObject jSONObject, b bVar, C7219f0.v.e0 e0Var) {
        C7248f c7248f = new C7248f();
        try {
            this.f17824c.m23774a(jSONObject);
            this.f17823b.m23788a(jSONObject);
            e0Var.m23311a(true, bVar.f17829c, c7248f);
        } catch (Exception e2) {
            e2.printStackTrace();
            Logger.m23808i(f17815f, "updateToken exception " + e2.getMessage());
            e0Var.m23311a(false, bVar.f17830d, c7248f);
        }
    }
}
