package com.applovin.impl.sdk.p101ad;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.ad.d */
/* loaded from: classes.dex */
public final class C1693d {
    private static final Map<String, C1693d> aGq = new HashMap();
    private static final Object aGr = new Object();
    private JSONObject aGs;
    private AppLovinAdType aGt;
    private AppLovinAdSize agh;

    /* renamed from: do */
    private final String f5612do;

    /* renamed from: cQ */
    public static C1693d m8536cQ(String str) {
        return m8534a(null, null, str);
    }

    /* renamed from: a */
    public static C1693d m8533a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType) {
        return m8534a(appLovinAdSize, appLovinAdType, null);
    }

    /* renamed from: cR */
    public static C1693d m8537cR(String str) {
        return m8534a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED, str);
    }

    /* renamed from: a */
    public static C1693d m8534a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str) {
        return m8535a(appLovinAdSize, appLovinAdType, str, false, false);
    }

    /* renamed from: a */
    public static C1693d m8535a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str, boolean z, boolean z2) {
        C1693d c1693d = new C1693d(appLovinAdSize, appLovinAdType, str, z, z2);
        synchronized (aGr) {
            String str2 = c1693d.f5612do;
            Map<String, C1693d> map = aGq;
            if (map.containsKey(str2)) {
                c1693d = map.get(str2);
            } else {
                map.put(str2, c1693d);
            }
        }
        return c1693d;
    }

    private C1693d(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str, boolean z, boolean z2) {
        String lowerCase;
        if (TextUtils.isEmpty(str) && (appLovinAdType == null || appLovinAdSize == null)) {
            throw new IllegalArgumentException("No zone identifier or type or size specified");
        }
        this.agh = appLovinAdSize;
        this.aGt = appLovinAdType;
        if (StringUtils.isValidString(str)) {
            lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
        } else {
            lowerCase = (appLovinAdSize.getLabel() + "_" + appLovinAdType.getLabel()).toLowerCase(Locale.ENGLISH);
        }
        if (z) {
            lowerCase = lowerCase + "_bidding";
        }
        if (z2) {
            lowerCase = lowerCase + "_direct_sold";
        }
        this.f5612do = lowerCase;
    }

    /* renamed from: H */
    public static void m8532H(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("ad_size") && jSONObject.has("ad_type")) {
            synchronized (aGr) {
                C1693d c1693d = aGq.get(JsonUtils.getString(jSONObject, AdColonyAdapterUtils.KEY_ZONE_ID, ""));
                if (c1693d != null) {
                    c1693d.agh = AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", ""));
                    c1693d.aGt = AppLovinAdType.fromString(JsonUtils.getString(jSONObject, "ad_type", ""));
                }
            }
        }
    }

    /* renamed from: mQ */
    public String m8539mQ() {
        return this.f5612do;
    }

    public MaxAdFormat getFormat() {
        AppLovinAdSize size = getSize();
        if (size == AppLovinAdSize.BANNER) {
            return MaxAdFormat.BANNER;
        }
        if (size == AppLovinAdSize.LEADER) {
            return MaxAdFormat.LEADER;
        }
        if (size == AppLovinAdSize.MREC) {
            return MaxAdFormat.MREC;
        }
        if (size == AppLovinAdSize.CROSS_PROMO) {
            return MaxAdFormat.CROSS_PROMO;
        }
        if (size == AppLovinAdSize.INTERSTITIAL) {
            if (getType() == AppLovinAdType.REGULAR) {
                return MaxAdFormat.INTERSTITIAL;
            }
            if (getType() == AppLovinAdType.APP_OPEN) {
                return MaxAdFormat.APP_OPEN;
            }
            if (getType() == AppLovinAdType.INCENTIVIZED) {
                return MaxAdFormat.REWARDED;
            }
            if (getType() == AppLovinAdType.AUTO_INCENTIVIZED) {
                return MaxAdFormat.REWARDED_INTERSTITIAL;
            }
            return null;
        }
        if (size == AppLovinAdSize.NATIVE) {
            return MaxAdFormat.NATIVE;
        }
        return null;
    }

    public AppLovinAdSize getSize() {
        if (this.agh == null && JsonUtils.valueExists(this.aGs, "ad_size")) {
            this.agh = AppLovinAdSize.fromString(JsonUtils.getString(this.aGs, "ad_size", null));
        }
        return this.agh;
    }

    public AppLovinAdType getType() {
        if (this.aGt == null && JsonUtils.valueExists(this.aGs, "ad_type")) {
            this.aGt = AppLovinAdType.fromString(JsonUtils.getString(this.aGs, "ad_type", null));
        }
        return this.aGt;
    }

    /* renamed from: FS */
    public boolean m8538FS() {
        return m8524FT().contains(this);
    }

    /* renamed from: FT */
    public static Collection<C1693d> m8524FT() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(7);
        Collections.addAll(linkedHashSet, m8525FU(), m8526FV(), m8527FW(), m8528FX(), m8529FY(), m8530FZ(), m8531Ga());
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* renamed from: FU */
    public static C1693d m8525FU() {
        return m8533a(AppLovinAdSize.BANNER, AppLovinAdType.REGULAR);
    }

    /* renamed from: FV */
    public static C1693d m8526FV() {
        return m8533a(AppLovinAdSize.MREC, AppLovinAdType.REGULAR);
    }

    /* renamed from: FW */
    public static C1693d m8527FW() {
        return m8533a(AppLovinAdSize.LEADER, AppLovinAdType.REGULAR);
    }

    /* renamed from: FX */
    public static C1693d m8528FX() {
        return m8533a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.REGULAR);
    }

    /* renamed from: FY */
    public static C1693d m8529FY() {
        return m8533a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.APP_OPEN);
    }

    /* renamed from: FZ */
    public static C1693d m8530FZ() {
        return m8533a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED);
    }

    /* renamed from: Ga */
    public static C1693d m8531Ga() {
        return m8533a(AppLovinAdSize.NATIVE, AppLovinAdType.NATIVE);
    }

    public String toString() {
        return "AdZone{id=" + this.f5612do + ", zoneObject=" + this.aGs + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f5612do.equalsIgnoreCase(((C1693d) obj).f5612do);
    }

    public int hashCode() {
        return this.f5612do.hashCode();
    }
}
