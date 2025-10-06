package com.applovin.impl.adview;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.JsonUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.adview.u */
/* loaded from: classes.dex */
public class C1515u {
    private final int aid;
    private final int aie;
    private final int aif;
    private final int aig;
    private final boolean aih;
    private final int aii;
    private final int aij;
    private final int aik;
    private final float ail;
    private final float aim;

    public C1515u(JSONObject jSONObject, C1760n c1760n) {
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10034g("VideoButtonProperties", "Updating video button properties with JSON = " + JsonUtils.maybeConvertToIndentedString(jSONObject));
        }
        this.aid = JsonUtils.getInt(jSONObject, "width", 64);
        this.aie = JsonUtils.getInt(jSONObject, "height", 7);
        this.aif = JsonUtils.getInt(jSONObject, "margin", 20);
        this.aig = JsonUtils.getInt(jSONObject, "gravity", 85);
        this.aih = JsonUtils.getBoolean(jSONObject, "tap_to_fade", false).booleanValue();
        this.aii = JsonUtils.getInt(jSONObject, "tap_to_fade_duration_milliseconds", 500);
        this.aij = JsonUtils.getInt(jSONObject, "fade_in_duration_milliseconds", 500);
        this.aik = JsonUtils.getInt(jSONObject, "fade_out_duration_milliseconds", 500);
        this.ail = JsonUtils.getFloat(jSONObject, "fade_in_delay_seconds", 1.0f);
        this.aim = JsonUtils.getFloat(jSONObject, "fade_out_delay_seconds", 6.0f);
    }

    /* renamed from: rW */
    public int m7080rW() {
        return this.aid;
    }

    /* renamed from: rX */
    public int m7081rX() {
        return this.aie;
    }

    /* renamed from: rY */
    public int m7082rY() {
        return this.aif;
    }

    /* renamed from: rZ */
    public int m7083rZ() {
        return this.aig;
    }

    /* renamed from: sa */
    public boolean m7084sa() {
        return this.aih;
    }

    /* renamed from: sb */
    public long m7085sb() {
        return this.aii;
    }

    /* renamed from: sc */
    public long m7086sc() {
        return this.aij;
    }

    /* renamed from: sd */
    public long m7087sd() {
        return this.aik;
    }

    /* renamed from: se */
    public float m7088se() {
        return this.ail;
    }

    /* renamed from: sf */
    public float m7089sf() {
        return this.aim;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1515u c1515u = (C1515u) obj;
        return this.aid == c1515u.aid && this.aie == c1515u.aie && this.aif == c1515u.aif && this.aig == c1515u.aig && this.aih == c1515u.aih && this.aii == c1515u.aii && this.aij == c1515u.aij && this.aik == c1515u.aik && Float.compare(c1515u.ail, this.ail) == 0 && Float.compare(c1515u.aim, this.aim) == 0;
    }

    public int hashCode() {
        int i2 = ((((((((((((((this.aid * 31) + this.aie) * 31) + this.aif) * 31) + this.aig) * 31) + (this.aih ? 1 : 0)) * 31) + this.aii) * 31) + this.aij) * 31) + this.aik) * 31;
        float f2 = this.ail;
        int floatToIntBits = (i2 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.aim;
        return floatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }

    public String toString() {
        return "VideoButtonProperties{widthPercentOfScreen=" + this.aid + ", heightPercentOfScreen=" + this.aie + ", margin=" + this.aif + ", gravity=" + this.aig + ", tapToFade=" + this.aih + ", tapToFadeDurationMillis=" + this.aii + ", fadeInDurationMillis=" + this.aij + ", fadeOutDurationMillis=" + this.aik + ", fadeInDelay=" + this.ail + ", fadeOutDelay=" + this.aim + AbstractJsonLexerKt.END_OBJ;
    }
}
