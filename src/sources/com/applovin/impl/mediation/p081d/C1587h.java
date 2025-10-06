package com.applovin.impl.mediation.p081d;

import com.applovin.impl.mediation.p077b.C1563c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p102b.C1706c;
import com.applovin.impl.sdk.p105e.AbstractC1726ad;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.d.h */
/* loaded from: classes.dex */
public class C1587h extends AbstractC1726ad {
    private final C1563c aut;

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: zL */
    protected String mo7746zL() {
        return "2.0/mvr";
    }

    public C1587h(C1563c c1563c, C1760n c1760n) {
        super("TaskValidateMaxReward", c1760n);
        this.aut = c1563c;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: x */
    protected void mo7743x(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.aut.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.aut.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.aut.m7489yG());
        JsonUtils.putString(jSONObject, "ad_format", this.aut.getFormat().getLabel());
        String m7446ye = this.aut.m7446ye();
        if (!StringUtils.isValidString(m7446ye)) {
            m7446ye = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", m7446ye);
        String xs = this.aut.m7422xs();
        if (!StringUtils.isValidString(xs)) {
            xs = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", xs);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1726ad
    /* renamed from: b */
    protected void mo7748b(C1706c c1706c) {
        this.aut.m7436a(c1706c);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: gu */
    protected void mo7742gu(int i2) {
        super.mo7742gu(i2);
        this.aut.m7436a(C1706c.m8694dn((i2 < 400 || i2 >= 500) ? "network_timeout" : "rejected"));
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1726ad
    /* renamed from: zN */
    protected boolean mo7749zN() {
        return this.aut.m7447yf();
    }
}
