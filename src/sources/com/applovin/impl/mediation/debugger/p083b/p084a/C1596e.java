package com.applovin.impl.mediation.debugger.p083b.p084a;

import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.b.a.e */
/* loaded from: classes.dex */
public class C1596e {
    private final C1594c aoA;
    private final C1595d aoB;
    private final List<C1595d> aoC;

    public C1596e(JSONObject jSONObject, MaxAdFormat maxAdFormat, C1601b c1601b, C1760n c1760n) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "bidder_placement", (JSONObject) null);
        if (jSONObject2 != null) {
            this.aoB = new C1595d(jSONObject2, c1760n);
        } else {
            this.aoB = null;
        }
        this.aoA = new C1594c(JsonUtils.getString(jSONObject, "name", ""), JsonUtils.getString(jSONObject, "display_name", ""), jSONObject2 != null, c1601b);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "placements", new JSONArray());
        this.aoC = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            if (jSONObject3 != null) {
                this.aoC.add(new C1595d(jSONObject3, c1760n));
            }
        }
    }

    /* renamed from: uR */
    public C1594c m7799uR() {
        return this.aoA;
    }

    /* renamed from: uS */
    public C1595d m7800uS() {
        return this.aoB;
    }

    /* renamed from: uT */
    public boolean m7801uT() {
        return this.aoB != null;
    }

    /* renamed from: uU */
    public List<C1595d> m7802uU() {
        return this.aoC;
    }
}
