package com.applovin.impl.mediation.p077b;

import com.applovin.impl.mediation.C1639g;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.mediation.MaxAdFormat;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.b.b */
/* loaded from: classes.dex */
public class C1562b extends AbstractC1565e {
    public C1562b(int i2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, C1760n c1760n) {
        super(i2, map, jSONObject, jSONObject2, null, c1760n);
    }

    private C1562b(C1562b c1562b, C1639g c1639g) {
        super(c1562b.m7401ah(), c1562b.getLocalExtraParameters(), c1562b.m7491yz(), c1562b.m7490yy(), c1639g, c1562b.sdk);
    }

    @Override // com.applovin.impl.mediation.p077b.AbstractC1561a
    /* renamed from: k */
    public AbstractC1561a mo7405k(C1639g c1639g) {
        return new C1562b(this, c1639g);
    }

    public int getWidth() {
        int intFromAdObject = getIntFromAdObject("ad_view_width", -2);
        if (intFromAdObject != -2) {
            return intFromAdObject;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getWidth();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    public int getHeight() {
        int intFromAdObject = getIntFromAdObject("ad_view_height", -2);
        if (intFromAdObject != -2) {
            return intFromAdObject;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getHeight();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    /* renamed from: xR */
    public long m7430xR() {
        return getLongFromAdObject("viewability_imp_delay_ms", ((Long) this.sdk.m9165a(C1709b.aMs)).longValue());
    }

    /* renamed from: xS */
    public boolean m7431xS() {
        return m7432xT() >= 0;
    }

    /* renamed from: xT */
    public long m7432xT() {
        long longFromAdObject = getLongFromAdObject("ad_refresh_ms", -1L);
        return longFromAdObject >= 0 ? longFromAdObject : getLongFromFullResponse("ad_refresh_ms", ((Long) this.sdk.m9165a(C1708a.aJp)).longValue());
    }

    /* renamed from: xU */
    public boolean m7433xU() {
        return m7473b("proe", (Boolean) this.sdk.m9165a(C1708a.aJR)).booleanValue();
    }

    /* renamed from: xV */
    public long m7434xV() {
        return AbstractC1812u.m9960dF(getStringFromAdObject("bg_color", null));
    }
}
