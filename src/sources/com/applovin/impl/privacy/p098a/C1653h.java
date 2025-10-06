package com.applovin.impl.privacy.p098a;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.privacy.a.h */
/* loaded from: classes.dex */
public class C1653h extends C1650e {
    private Map<String, String> ayl;

    /* renamed from: Aj */
    public Map<String, String> m8293Aj() {
        return this.ayl;
    }

    public C1653h(JSONObject jSONObject, C1760n c1760n) {
        super(jSONObject, c1760n);
    }

    public String getName() {
        return JsonUtils.getString(this.axU, "name", null);
    }

    @Override // com.applovin.impl.privacy.p098a.C1650e
    public String toString() {
        return "ConsentFlowState{id=" + m8287mQ() + "type=" + m8282Ac() + "isInitialState=" + m8284Ae() + "name=" + getName() + "}";
    }
}
