package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.p;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class aa extends d {
    protected abstract int KN();

    protected abstract void x(JSONObject jSONObject);

    protected abstract String zL();

    protected aa(String str, com.applovin.impl.sdk.n nVar) {
        super(str, nVar);
    }

    void a(JSONObject jSONObject, final b.d<JSONObject> dVar) {
        Map<String, String> F = com.applovin.impl.sdk.utils.i.F(this.sdk);
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aQf)).booleanValue() || ((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aPY)).booleanValue()) {
            JsonUtils.putAll(jSONObject, F);
            F = null;
        }
        w<JSONObject> wVar = new w<JSONObject>(com.applovin.impl.sdk.network.c.D(this.sdk).cW(com.applovin.impl.sdk.utils.i.c(zL(), this.sdk)).cY(com.applovin.impl.sdk.utils.i.d(zL(), this.sdk)).k(F).K(jSONObject).cX("POST").aU(((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aQo)).booleanValue()).ad(new JSONObject()).gE(KN()).a(p.a.gW(((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aPX)).intValue())).Ig(), this.sdk) { // from class: com.applovin.impl.sdk.e.aa.1
            @Override // com.applovin.impl.sdk.e.w, com.applovin.impl.sdk.network.b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void d(JSONObject jSONObject2, int i2) {
                dVar.d(jSONObject2, i2);
            }

            @Override // com.applovin.impl.sdk.e.w, com.applovin.impl.sdk.network.b.d
            public void a(int i2, String str, JSONObject jSONObject2) {
                dVar.a(i2, str, jSONObject2);
            }
        };
        wVar.e(com.applovin.impl.sdk.c.b.aLw);
        wVar.f(com.applovin.impl.sdk.c.b.aLx);
        this.sdk.BO().b(wVar);
    }

    protected JSONObject KO() {
        JSONObject jSONObject = new JSONObject();
        String Bz = this.sdk.Bz();
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aOu)).booleanValue() && StringUtils.isValidString(Bz)) {
            JsonUtils.putString(jSONObject, "cuid", Bz);
        }
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aOw)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.sdk.BA());
        }
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aOy)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.sdk.BB());
        }
        x(jSONObject);
        return jSONObject;
    }

    protected void gu(int i2) {
        com.applovin.impl.sdk.utils.i.b(i2, this.sdk);
    }
}
