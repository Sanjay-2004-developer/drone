package com.applovin.impl.privacy.p099b;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinPrivacySettings;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.privacy.b.c */
/* loaded from: classes.dex */
public class C1658c {
    private final String aow;
    private final a ayE;
    private final Integer ayF;
    private final String ayG;
    private Boolean ayH;

    /* renamed from: com.applovin.impl.privacy.b.c$a */
    public enum a {
        TCF_VENDOR,
        ATP_NETWORK,
        OTHER;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: gv */
        public static a m8344gv(int i2) {
            if (i2 == 0) {
                return TCF_VENDOR;
            }
            if (i2 == 1) {
                return ATP_NETWORK;
            }
            return OTHER;
        }
    }

    /* renamed from: Av */
    public a m8338Av() {
        return this.ayE;
    }

    /* renamed from: Aw */
    public Integer m8339Aw() {
        return this.ayF;
    }

    /* renamed from: Ax */
    public String m8340Ax() {
        return this.ayG;
    }

    public String getDisplayName() {
        return this.aow;
    }

    /* renamed from: c */
    public void m8342c(Boolean bool) {
        this.ayH = bool;
    }

    /* renamed from: Ay */
    public Boolean m8341Ay() {
        return this.ayH;
    }

    public C1658c(JSONObject jSONObject, String str) {
        this.aow = str;
        this.ayE = a.m8344gv(JsonUtils.getInt(jSONObject, "type", a.OTHER.ordinal()));
        this.ayF = JsonUtils.getInteger(jSONObject, "id", null);
        this.ayG = JsonUtils.getString(jSONObject, "name", null);
    }

    /* renamed from: uI */
    public String m8343uI() {
        Boolean bool = this.ayH;
        return "\n" + this.aow + " - " + (bool != null ? bool.booleanValue() : AppLovinPrivacySettings.hasUserConsent(C1760n.getApplicationContext()));
    }
}
