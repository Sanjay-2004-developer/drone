package com.applovin.impl.b;

import android.net.Uri;
import com.applovin.impl.b.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.x;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a extends com.applovin.impl.sdk.ad.e {
    private final String aGc;
    private final String aWI;
    private final j aWJ;
    private final n aWK;
    private final d aWL;
    private final com.applovin.impl.b.c aWM;
    private final com.applovin.impl.sdk.a.g aWN;
    private final Set<k> aWO;
    private final Set<k> aWP;
    private final long createdAtMillis;
    private final String title;

    public enum b {
        COMPANION_AD,
        VIDEO
    }

    public enum c {
        IMPRESSION,
        VIDEO_CLICK,
        COMPANION_CLICK,
        VIDEO,
        COMPANION,
        INDUSTRY_ICON_IMPRESSION,
        INDUSTRY_ICON_CLICK,
        ERROR
    }

    @Override // com.applovin.impl.sdk.ad.e
    public void FA() {
    }

    private a(C0059a c0059a) {
        super(c0059a.adObject, c0059a.fullResponse, c0059a.source, c0059a.sdk);
        this.title = c0059a.title;
        this.aWJ = c0059a.aWJ;
        this.aWI = c0059a.aWI;
        this.aWK = c0059a.aWK;
        this.aWL = c0059a.aWL;
        this.aWM = c0059a.aWM;
        this.aWO = c0059a.aWO;
        this.aWP = c0059a.aWP;
        this.aWN = new com.applovin.impl.sdk.a.g(this);
        Uri FI = FI();
        if (FI != null) {
            this.aGc = FI.toString();
        } else {
            this.aGc = "";
        }
        this.createdAtMillis = c0059a.createdAtMillis;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        return this.fullResponse;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        List<o> MG;
        n nVar = this.aWK;
        return (nVar == null || (MG = nVar.MG()) == null || MG.size() <= 0) ? false : true;
    }

    @Override // com.applovin.impl.sdk.ad.e
    public boolean FF() {
        return getBooleanFromAdObject("vast_is_streaming", false);
    }

    public void FH() {
        synchronized (this.adObjectLock) {
            this.adObject.remove("vast_is_streaming");
        }
    }

    @Override // com.applovin.impl.sdk.ad.e
    public String FD() {
        return this.aGc;
    }

    @Override // com.applovin.impl.sdk.ad.e, com.applovin.impl.sdk.a.a
    public boolean isOpenMeasurementEnabled() {
        return getBooleanFromAdObject("omsdk_enabled", true) && this.aWM != null;
    }

    public boolean LM() {
        return getBooleanFromAdObject("iopms", false);
    }

    public boolean LN() {
        return getBooleanFromAdObject("iopmsfsr", true);
    }

    @Override // com.applovin.impl.sdk.ad.e
    /* renamed from: LO, reason: merged with bridge method [inline-methods] */
    public com.applovin.impl.sdk.a.g getAdEventTracker() {
        return this.aWN;
    }

    public long LP() {
        return getLongFromAdObject("real_close_delay", 0L);
    }

    public b LQ() {
        if ("companion_ad".equalsIgnoreCase(getStringFromAdObject("vast_first_caching_operation", "companion_ad"))) {
            return b.COMPANION_AD;
        }
        return b.VIDEO;
    }

    public boolean LR() {
        return getBooleanFromAdObject("vast_immediate_ad_load", true);
    }

    @Override // com.applovin.impl.sdk.ad.e
    public Uri FI() {
        o LV = LV();
        if (LV != null) {
            return LV.FI();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.ad.e
    public Uri FK() {
        n nVar = this.aWK;
        if (nVar != null) {
            return nVar.Mn();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.ad.e
    public Uri FL() {
        return FK();
    }

    @Override // com.applovin.impl.sdk.ad.e
    public boolean Gq() {
        return getBooleanFromAdObject("video_clickable", false) && FK() != null;
    }

    @Override // com.applovin.impl.sdk.ad.e
    public List<com.applovin.impl.sdk.d.a> Hj() {
        List<com.applovin.impl.sdk.d.a> a2;
        synchronized (this.adObjectLock) {
            a2 = u.a("vimp_urls", this.adObject, getClCode(), null, LS(), Hl(), Gl(), this.sdk);
        }
        return a2;
    }

    private String LS() {
        String stringFromAdObject = getStringFromAdObject("vimp_url", null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    public j LT() {
        return this.aWJ;
    }

    public n LU() {
        return this.aWK;
    }

    public o LV() {
        Long K = com.applovin.impl.sdk.utils.i.K(this.sdk);
        return this.aWK.a(LW(), K != null ? K.longValue() : 0L);
    }

    private n.a LW() {
        n.a[] values = n.a.values();
        int intValue = ((Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aPw)).intValue();
        if (intValue >= 0 && intValue < values.length) {
            return values[intValue];
        }
        return n.a.UNSPECIFIED;
    }

    public d LX() {
        return this.aWL;
    }

    public g LY() {
        n nVar = this.aWK;
        if (nVar != null) {
            return nVar.LY();
        }
        return null;
    }

    public boolean LZ() {
        return LY() != null;
    }

    public boolean Ma() {
        return getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", false);
    }

    public void dO(String str) {
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html_template", str);
        }
    }

    public String Mb() {
        return getStringFromAdObject("html_template", "");
    }

    public Uri Mc() {
        String stringFromAdObject = getStringFromAdObject("html_template_url", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    public boolean Md() {
        return getBooleanFromAdObject("cache_companion_ad", true);
    }

    public boolean Me() {
        return getBooleanFromAdObject("cache_video", true);
    }

    public com.applovin.impl.b.c Mf() {
        return this.aWM;
    }

    public Set<k> a(c cVar, String str) {
        return a(cVar, new String[]{str});
    }

    public Set<k> a(c cVar, String[] strArr) {
        this.sdk.BN();
        if (x.Fn()) {
            this.sdk.BN().f("VastAd", "Retrieving trackers of type '" + cVar + "' and events '" + strArr + "'...");
        }
        if (cVar == c.IMPRESSION) {
            return this.aWO;
        }
        if (cVar == c.VIDEO_CLICK) {
            return Mg();
        }
        if (cVar == c.COMPANION_CLICK) {
            return Mh();
        }
        if (cVar == c.VIDEO) {
            return a(b.VIDEO, strArr);
        }
        if (cVar == c.COMPANION) {
            return a(b.COMPANION_AD, strArr);
        }
        if (cVar == c.INDUSTRY_ICON_CLICK) {
            return LY().Mp();
        }
        if (cVar == c.INDUSTRY_ICON_IMPRESSION) {
            return LY().Mx();
        }
        if (cVar == c.ERROR) {
            return this.aWP;
        }
        this.sdk.BN();
        if (x.Fn()) {
            this.sdk.BN().i("VastAd", "Failed to retrieve trackers of invalid type '" + cVar + "' and events '" + strArr + "'");
        }
        return Collections.emptySet();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    private Set<k> Mg() {
        n nVar = this.aWK;
        if (nVar != null) {
            return nVar.Mp();
        }
        return Collections.emptySet();
    }

    private Set<k> Mh() {
        d dVar = this.aWL;
        if (dVar != null) {
            return dVar.Mp();
        }
        return Collections.emptySet();
    }

    private Set<k> a(b bVar, String[] strArr) {
        Map<String, Set<k>> Mq;
        d dVar;
        n nVar;
        if (strArr != null && strArr.length > 0) {
            if (bVar == b.VIDEO && (nVar = this.aWK) != null) {
                Mq = nVar.Mq();
            } else {
                Mq = (bVar != b.COMPANION_AD || (dVar = this.aWL) == null) ? null : dVar.Mq();
            }
            HashSet hashSet = new HashSet();
            if (Mq != null && !Mq.isEmpty()) {
                for (String str : strArr) {
                    if (Mq.containsKey(str)) {
                        hashSet.addAll(Mq.get(str));
                    }
                }
            }
            return Collections.unmodifiableSet(hashSet);
        }
        return Collections.emptySet();
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public String toString() {
        return "VastAd{title='" + this.title + "', adDescription='" + this.aWI + "', systemInfo=" + this.aWJ + ", videoCreative=" + this.aWK + ", companionAd=" + this.aWL + ", adVerifications=" + this.aWM + ", impressionTrackers=" + this.aWO + ", errorTrackers=" + this.aWP + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a) || !super.equals(obj)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.title;
        if (str == null ? aVar.title != null : !str.equals(aVar.title)) {
            return false;
        }
        String str2 = this.aWI;
        if (str2 == null ? aVar.aWI != null : !str2.equals(aVar.aWI)) {
            return false;
        }
        j jVar = this.aWJ;
        if (jVar == null ? aVar.aWJ != null : !jVar.equals(aVar.aWJ)) {
            return false;
        }
        n nVar = this.aWK;
        if (nVar == null ? aVar.aWK != null : !nVar.equals(aVar.aWK)) {
            return false;
        }
        d dVar = this.aWL;
        if (dVar == null ? aVar.aWL != null : !dVar.equals(aVar.aWL)) {
            return false;
        }
        com.applovin.impl.b.c cVar = this.aWM;
        if (cVar == null ? aVar.aWM != null : !cVar.equals(aVar.aWM)) {
            return false;
        }
        Set<k> set = this.aWO;
        if (set == null ? aVar.aWO != null : !set.equals(aVar.aWO)) {
            return false;
        }
        Set<k> set2 = this.aWP;
        Set<k> set3 = aVar.aWP;
        return set2 != null ? set2.equals(set3) : set3 == null;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.aWI;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        j jVar = this.aWJ;
        int hashCode4 = (hashCode3 + (jVar != null ? jVar.hashCode() : 0)) * 31;
        n nVar = this.aWK;
        int hashCode5 = (hashCode4 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        d dVar = this.aWL;
        int hashCode6 = (hashCode5 + (dVar != null ? dVar.hashCode() : 0)) * 31;
        com.applovin.impl.b.c cVar = this.aWM;
        int hashCode7 = (hashCode6 + (cVar != null ? cVar.hashCode() : 0)) * 31;
        Set<k> set = this.aWO;
        int hashCode8 = (hashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        Set<k> set2 = this.aWP;
        return hashCode8 + (set2 != null ? set2.hashCode() : 0);
    }

    /* renamed from: com.applovin.impl.b.a$a, reason: collision with other inner class name */
    public static class C0059a {
        private String aWI;
        private j aWJ;
        private n aWK;
        private d aWL;
        private com.applovin.impl.b.c aWM;
        private Set<k> aWO;
        private Set<k> aWP;
        private JSONObject adObject;
        private long createdAtMillis;
        private JSONObject fullResponse;
        private com.applovin.impl.sdk.n sdk;
        private com.applovin.impl.sdk.ad.b source;
        private String title;

        public C0059a V(JSONObject jSONObject) {
            if (jSONObject == null) {
                throw new IllegalArgumentException("No ad object specified.");
            }
            this.adObject = jSONObject;
            return this;
        }

        public C0059a W(JSONObject jSONObject) {
            if (jSONObject == null) {
                throw new IllegalArgumentException("No full ad response specified.");
            }
            this.fullResponse = jSONObject;
            return this;
        }

        public C0059a a(com.applovin.impl.sdk.ad.b bVar) {
            this.source = bVar;
            return this;
        }

        public C0059a R(com.applovin.impl.sdk.n nVar) {
            if (nVar == null) {
                throw new IllegalArgumentException("No sdk specified.");
            }
            this.sdk = nVar;
            return this;
        }

        public C0059a dP(String str) {
            this.title = str;
            return this;
        }

        public C0059a dQ(String str) {
            this.aWI = str;
            return this;
        }

        public C0059a a(j jVar) {
            this.aWJ = jVar;
            return this;
        }

        public C0059a a(n nVar) {
            this.aWK = nVar;
            return this;
        }

        public C0059a a(d dVar) {
            this.aWL = dVar;
            return this;
        }

        public C0059a a(com.applovin.impl.b.c cVar) {
            this.aWM = cVar;
            return this;
        }

        public C0059a b(Set<k> set) {
            this.aWO = set;
            return this;
        }

        public C0059a c(Set<k> set) {
            this.aWP = set;
            return this;
        }

        public C0059a cc(long j2) {
            this.createdAtMillis = j2;
            return this;
        }

        public a Mi() {
            return new a(this);
        }
    }
}
