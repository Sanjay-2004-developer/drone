package com.applovin.impl.mediation.debugger.p083b.p084a;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.b.a.d */
/* loaded from: classes.dex */
public class C1595d {
    private final String aoz;

    /* renamed from: do */
    private final String f5597do;

    public C1595d(JSONObject jSONObject, C1760n c1760n) {
        this.f5597do = JsonUtils.getString(jSONObject, "id", "");
        this.aoz = JsonUtils.getString(jSONObject, "price", null);
    }

    /* renamed from: mQ */
    public String m7797mQ() {
        return this.f5597do;
    }

    /* renamed from: uQ */
    public String m7798uQ() {
        return this.aoz;
    }
}
