package com.applovin.impl.privacy.b;

import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinPrivacySettings;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c {
    private final String aow;
    private final a ayE;
    private final Integer ayF;
    private final String ayG;
    private Boolean ayH;

    public enum a {
        TCF_VENDOR,
        ATP_NETWORK,
        OTHER;

        /* JADX INFO: Access modifiers changed from: private */
        public static a gv(int i2) {
            if (i2 == 0) {
                return TCF_VENDOR;
            }
            if (i2 == 1) {
                return ATP_NETWORK;
            }
            return OTHER;
        }
    }

    public a Av() {
        return this.ayE;
    }

    public Integer Aw() {
        return this.ayF;
    }

    public String Ax() {
        return this.ayG;
    }

    public String getDisplayName() {
        return this.aow;
    }

    public void c(Boolean bool) {
        this.ayH = bool;
    }

    public Boolean Ay() {
        return this.ayH;
    }

    public c(JSONObject jSONObject, String str) {
        this.aow = str;
        this.ayE = a.gv(JsonUtils.getInt(jSONObject, "type", a.OTHER.ordinal()));
        this.ayF = JsonUtils.getInteger(jSONObject, "id", null);
        this.ayG = JsonUtils.getString(jSONObject, "name", null);
    }

    public String uI() {
        Boolean bool = this.ayH;
        return "\n" + this.aow + " - " + (bool != null ? bool.booleanValue() : AppLovinPrivacySettings.hasUserConsent(n.getApplicationContext()));
    }
}
