package com.applovin.impl.privacy.a;

import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f extends e {
    public f(JSONObject jSONObject, n nVar) {
        super(jSONObject, nVar);
    }

    public String getTitle() {
        return cl("title");
    }

    public String getMessage() {
        return cl("message");
    }

    public List<g> Af() {
        g h2;
        JSONArray jSONArray = JsonUtils.getJSONArray(this.axU, "transitions", null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            if (jSONObject != null && (h2 = g.h(jSONObject, this.sdk)) != null) {
                arrayList.add(h2);
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.privacy.a.e
    public String toString() {
        return "ConsentFlowState{id=" + mQ() + "type=" + Ac() + "isInitialState=" + Ae() + "title=" + getTitle() + "message=" + getMessage() + "actions=" + Af() + "}";
    }
}
