package com.applovin.impl.privacy.p098a;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.privacy.a.f */
/* loaded from: classes.dex */
public class C1651f extends C1650e {
    public C1651f(JSONObject jSONObject, C1760n c1760n) {
        super(jSONObject, c1760n);
    }

    public String getTitle() {
        return m8286cl("title");
    }

    public String getMessage() {
        return m8286cl("message");
    }

    /* renamed from: Af */
    public List<C1652g> m8288Af() {
        C1652g m8289h;
        JSONArray jSONArray = JsonUtils.getJSONArray(this.axU, "transitions", null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            if (jSONObject != null && (m8289h = C1652g.m8289h(jSONObject, this.sdk)) != null) {
                arrayList.add(m8289h);
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.privacy.p098a.C1650e
    public String toString() {
        return "ConsentFlowState{id=" + m8287mQ() + "type=" + m8282Ac() + "isInitialState=" + m8284Ae() + "title=" + getTitle() + "message=" + getMessage() + "actions=" + m8288Af() + "}";
    }
}
