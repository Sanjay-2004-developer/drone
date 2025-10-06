package com.applovin.impl.mediation.p077b;

import com.applovin.impl.mediation.C1639g;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.mediation.MaxAdFormat;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.b.e */
/* loaded from: classes.dex */
public abstract class AbstractC1565e extends AbstractC1561a {
    protected AbstractC1565e(int i2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, C1639g c1639g, C1760n c1760n) {
        super(i2, map, jSONObject, jSONObject2, c1639g, c1760n);
    }

    /* renamed from: yq */
    public int m7460yq() {
        C1709b<Integer> c1709b;
        MaxAdFormat format = getFormat();
        if (format == MaxAdFormat.BANNER) {
            c1709b = C1709b.aMt;
        } else if (format == MaxAdFormat.MREC) {
            c1709b = C1709b.aMv;
        } else if (format == MaxAdFormat.LEADER) {
            c1709b = C1709b.aMx;
        } else {
            c1709b = format == MaxAdFormat.NATIVE ? C1709b.aMz : null;
        }
        if (c1709b != null) {
            return getIntFromAdObject("viewability_min_width", ((Integer) this.sdk.m9165a(c1709b)).intValue());
        }
        return 0;
    }

    /* renamed from: yr */
    public int m7461yr() {
        C1709b<Integer> c1709b;
        MaxAdFormat format = getFormat();
        if (format == MaxAdFormat.BANNER) {
            c1709b = C1709b.aMu;
        } else if (format == MaxAdFormat.MREC) {
            c1709b = C1709b.aMw;
        } else if (format == MaxAdFormat.LEADER) {
            c1709b = C1709b.aMy;
        } else {
            c1709b = format == MaxAdFormat.NATIVE ? C1709b.aMA : null;
        }
        if (c1709b != null) {
            return getIntFromAdObject("viewability_min_height", ((Integer) this.sdk.m9165a(c1709b)).intValue());
        }
        return 0;
    }

    /* renamed from: ys */
    public float m7462ys() {
        return getFloatFromAdObject("viewability_min_alpha", ((Float) this.sdk.m9165a(C1708a.aMB)).floatValue() / 100.0f);
    }

    /* renamed from: yt */
    public int m7463yt() {
        return getIntFromAdObject("viewability_min_pixels", -1);
    }

    /* renamed from: yu */
    public float m7464yu() {
        return getFloatFromAdObject("viewability_min_percentage_dp", -1.0f);
    }

    /* renamed from: yv */
    public float m7465yv() {
        return getFloatFromAdObject("viewability_min_percentage_pixels", -1.0f);
    }

    /* renamed from: yw */
    public boolean m7466yw() {
        return m7463yt() >= 0 || m7464yu() >= 0.0f || m7465yv() >= 0.0f;
    }

    /* renamed from: yx */
    public long m7467yx() {
        return getLongFromAdObject("viewability_timer_min_visible_ms", ((Long) this.sdk.m9165a(C1708a.aMC)).longValue());
    }
}
