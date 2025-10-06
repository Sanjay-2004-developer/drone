package com.applovin.impl.mediation.debugger.p083b.p084a;

import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.ironsource.mediationsdk.C7043g;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.b.a.b */
/* loaded from: classes.dex */
public class C1593b {
    private final String aor;
    private final C1597f aos;
    private final List<C1596e> aot;
    private final List<C1596e> aou;
    private boolean aov = false;
    private final String name;

    C1593b(JSONObject jSONObject, Map<String, C1601b> map, MaxAdFormat maxAdFormat, C1760n c1760n) {
        this.name = JsonUtils.getString(jSONObject, "name", "");
        this.aor = JsonUtils.getString(jSONObject, "experiment", null);
        this.aos = m7788d(jSONObject);
        this.aot = m7787a("bidders", jSONObject, map, maxAdFormat, c1760n);
        this.aou = m7787a(C7043g.f15805g, jSONObject, map, maxAdFormat, c1760n);
    }

    public String getName() {
        return this.name;
    }

    /* renamed from: uJ */
    public String m7789uJ() {
        return this.aor;
    }

    /* renamed from: uK */
    public C1597f m7790uK() {
        return this.aos;
    }

    /* renamed from: uL */
    public List<C1596e> m7791uL() {
        return this.aot;
    }

    /* renamed from: uM */
    public List<C1596e> m7792uM() {
        return this.aou;
    }

    /* renamed from: uN */
    public boolean m7793uN() {
        return this.aov;
    }

    /* renamed from: d */
    private C1597f m7788d(JSONObject jSONObject) {
        return new C1597f(JsonUtils.getJSONObject(jSONObject, "targeting"));
    }

    /* renamed from: a */
    private List<C1596e> m7787a(String str, JSONObject jSONObject, Map<String, C1601b> map, MaxAdFormat maxAdFormat, C1760n c1760n) {
        C1601b c1601b;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, str, new JSONArray());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            if (jSONObject2 != null && (c1601b = map.get(JsonUtils.getString(jSONObject2, "adapter_class", ""))) != null) {
                if (c1601b.m7827uN()) {
                    this.aov = true;
                }
                arrayList.add(new C1596e(jSONObject2, maxAdFormat, c1601b, c1760n));
            }
        }
        return arrayList;
    }
}
