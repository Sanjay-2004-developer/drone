package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.aa */
/* loaded from: classes.dex */
public abstract class AbstractC1723aa extends AbstractRunnableC1729d {
    /* renamed from: KN */
    protected abstract int mo8805KN();

    /* renamed from: x */
    protected abstract void mo7743x(JSONObject jSONObject);

    /* renamed from: zL */
    protected abstract String mo7746zL();

    protected AbstractC1723aa(String str, C1760n c1760n) {
        super(str, c1760n);
    }

    /* renamed from: a */
    void m8807a(JSONObject jSONObject, final C1776b.d<JSONObject> dVar) {
        Map<String, String> m9675F = C1800i.m9675F(this.sdk);
        if (((Boolean) this.sdk.m9165a(C1709b.aQf)).booleanValue() || ((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue()) {
            JsonUtils.putAll(jSONObject, m9675F);
            m9675F = null;
        }
        AbstractC1748w<JSONObject> abstractC1748w = new AbstractC1748w<JSONObject>(C1777c.m9227D(this.sdk).mo9259cW(C1800i.m9690c(mo7746zL(), this.sdk)).mo9261cY(C1800i.m9691d(mo7746zL(), this.sdk)).mo9265k(m9675F).mo9250K(jSONObject).mo9260cX("POST").mo9257aU(((Boolean) this.sdk.m9165a(C1709b.aQo)).booleanValue()).mo9258ad(new JSONObject()).mo9262gE(mo8805KN()).mo9251a(C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPX)).intValue())).mo9249Ig(), this.sdk) { // from class: com.applovin.impl.sdk.e.aa.1
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7545d(JSONObject jSONObject2, int i2) {
                dVar.mo7545d(jSONObject2, i2);
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, JSONObject jSONObject2) {
                dVar.mo7542a(i2, str, jSONObject2);
            }
        };
        abstractC1748w.m8957e(C1709b.aLw);
        abstractC1748w.m8958f(C1709b.aLx);
        this.sdk.m9106BO().m8932b(abstractC1748w);
    }

    /* renamed from: KO */
    protected JSONObject m8806KO() {
        JSONObject jSONObject = new JSONObject();
        String m9128Bz = this.sdk.m9128Bz();
        if (((Boolean) this.sdk.m9165a(C1709b.aOu)).booleanValue() && StringUtils.isValidString(m9128Bz)) {
            JsonUtils.putString(jSONObject, "cuid", m9128Bz);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOw)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.sdk.m9093BA());
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOy)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.sdk.m9094BB());
        }
        mo7743x(jSONObject);
        return jSONObject;
    }

    /* renamed from: gu */
    protected void mo7742gu(int i2) {
        C1800i.m9688b(i2, this.sdk);
    }
}
