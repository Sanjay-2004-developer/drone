package com.applovin.impl.p075b;

import android.net.Uri;
import com.applovin.impl.p075b.C1534n;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p100a.C1685g;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1714a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.b.a */
/* loaded from: classes.dex */
public class C1521a extends AbstractC1694e {
    private final String aGc;
    private final String aWI;
    private final C1530j aWJ;
    private final C1534n aWK;
    private final C1524d aWL;
    private final C1523c aWM;
    private final C1685g aWN;
    private final Set<C1531k> aWO;
    private final Set<C1531k> aWP;
    private final long createdAtMillis;
    private final String title;

    /* renamed from: com.applovin.impl.b.a$b */
    public enum b {
        COMPANION_AD,
        VIDEO
    }

    /* renamed from: com.applovin.impl.b.a$c */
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

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FA */
    public void mo7118FA() {
    }

    private C1521a(a aVar) {
        super(aVar.adObject, aVar.fullResponse, aVar.source, aVar.sdk);
        this.title = aVar.title;
        this.aWJ = aVar.aWJ;
        this.aWI = aVar.aWI;
        this.aWK = aVar.aWK;
        this.aWL = aVar.aWL;
        this.aWM = aVar.aWM;
        this.aWO = aVar.aWO;
        this.aWP = aVar.aWP;
        this.aWN = new C1685g(this);
        Uri mo7122FI = mo7122FI();
        if (mo7122FI != null) {
            this.aGc = mo7122FI.toString();
        } else {
            this.aGc = "";
        }
        this.createdAtMillis = aVar.createdAtMillis;
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        return this.fullResponse;
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        List<C1535o> m7237MG;
        C1534n c1534n = this.aWK;
        return (c1534n == null || (m7237MG = c1534n.m7237MG()) == null || m7237MG.size() <= 0) ? false : true;
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FF */
    public boolean mo7120FF() {
        return getBooleanFromAdObject("vast_is_streaming", false);
    }

    /* renamed from: FH */
    public void m7121FH() {
        synchronized (this.adObjectLock) {
            this.adObject.remove("vast_is_streaming");
        }
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FD */
    public String mo7119FD() {
        return this.aGc;
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e, com.applovin.impl.sdk.p100a.InterfaceC1679a
    public boolean isOpenMeasurementEnabled() {
        return getBooleanFromAdObject("omsdk_enabled", true) && this.aWM != null;
    }

    /* renamed from: LM */
    public boolean m7127LM() {
        return getBooleanFromAdObject("iopms", false);
    }

    /* renamed from: LN */
    public boolean m7128LN() {
        return getBooleanFromAdObject("iopmsfsr", true);
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: LO, reason: merged with bridge method [inline-methods] */
    public C1685g getAdEventTracker() {
        return this.aWN;
    }

    /* renamed from: LP */
    public long m7130LP() {
        return getLongFromAdObject("real_close_delay", 0L);
    }

    /* renamed from: LQ */
    public b m7131LQ() {
        if ("companion_ad".equalsIgnoreCase(getStringFromAdObject("vast_first_caching_operation", "companion_ad"))) {
            return b.COMPANION_AD;
        }
        return b.VIDEO;
    }

    /* renamed from: LR */
    public boolean m7132LR() {
        return getBooleanFromAdObject("vast_immediate_ad_load", true);
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FI */
    public Uri mo7122FI() {
        C1535o m7135LV = m7135LV();
        if (m7135LV != null) {
            return m7135LV.m7247FI();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FK */
    public Uri mo7123FK() {
        C1534n c1534n = this.aWK;
        if (c1534n != null) {
            return c1534n.m7239Mn();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FL */
    public Uri mo7124FL() {
        return mo7123FK();
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: Gq */
    public boolean mo7125Gq() {
        return getBooleanFromAdObject("video_clickable", false) && mo7123FK() != null;
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: Hj */
    public List<C1714a> mo7126Hj() {
        List<C1714a> m9909a;
        synchronized (this.adObjectLock) {
            m9909a = AbstractC1812u.m9909a("vimp_urls", this.adObject, getClCode(), null, m7113LS(), m8606Hl(), m8582Gl(), this.sdk);
        }
        return m9909a;
    }

    /* renamed from: LS */
    private String m7113LS() {
        String stringFromAdObject = getStringFromAdObject("vimp_url", null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    /* renamed from: LT */
    public C1530j m7133LT() {
        return this.aWJ;
    }

    /* renamed from: LU */
    public C1534n m7134LU() {
        return this.aWK;
    }

    /* renamed from: LV */
    public C1535o m7135LV() {
        Long m9680K = C1800i.m9680K(this.sdk);
        return this.aWK.m7242a(m7114LW(), m9680K != null ? m9680K.longValue() : 0L);
    }

    /* renamed from: LW */
    private C1534n.a m7114LW() {
        C1534n.a[] values = C1534n.a.values();
        int intValue = ((Integer) this.sdk.m9165a(C1709b.aPw)).intValue();
        if (intValue >= 0 && intValue < values.length) {
            return values[intValue];
        }
        return C1534n.a.UNSPECIFIED;
    }

    /* renamed from: LX */
    public C1524d m7136LX() {
        return this.aWL;
    }

    /* renamed from: LY */
    public C1527g m7137LY() {
        C1534n c1534n = this.aWK;
        if (c1534n != null) {
            return c1534n.m7236LY();
        }
        return null;
    }

    /* renamed from: LZ */
    public boolean m7138LZ() {
        return m7137LY() != null;
    }

    /* renamed from: Ma */
    public boolean m7139Ma() {
        return getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", false);
    }

    /* renamed from: dO */
    public void m7147dO(String str) {
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html_template", str);
        }
    }

    /* renamed from: Mb */
    public String m7140Mb() {
        return getStringFromAdObject("html_template", "");
    }

    /* renamed from: Mc */
    public Uri m7141Mc() {
        String stringFromAdObject = getStringFromAdObject("html_template_url", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* renamed from: Md */
    public boolean m7142Md() {
        return getBooleanFromAdObject("cache_companion_ad", true);
    }

    /* renamed from: Me */
    public boolean m7143Me() {
        return getBooleanFromAdObject("cache_video", true);
    }

    /* renamed from: Mf */
    public C1523c m7144Mf() {
        return this.aWM;
    }

    /* renamed from: a */
    public Set<C1531k> m7145a(c cVar, String str) {
        return m7146a(cVar, new String[]{str});
    }

    /* renamed from: a */
    public Set<C1531k> m7146a(c cVar, String[] strArr) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("VastAd", "Retrieving trackers of type '" + cVar + "' and events '" + strArr + "'...");
        }
        if (cVar == c.IMPRESSION) {
            return this.aWO;
        }
        if (cVar == c.VIDEO_CLICK) {
            return m7115Mg();
        }
        if (cVar == c.COMPANION_CLICK) {
            return m7116Mh();
        }
        if (cVar == c.VIDEO) {
            return m7117a(b.VIDEO, strArr);
        }
        if (cVar == c.COMPANION) {
            return m7117a(b.COMPANION_AD, strArr);
        }
        if (cVar == c.INDUSTRY_ICON_CLICK) {
            return m7137LY().m7194Mp();
        }
        if (cVar == c.INDUSTRY_ICON_IMPRESSION) {
            return m7137LY().m7197Mx();
        }
        if (cVar == c.ERROR) {
            return this.aWP;
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10036i("VastAd", "Failed to retrieve trackers of invalid type '" + cVar + "' and events '" + strArr + "'");
        }
        return Collections.emptySet();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    /* renamed from: Mg */
    private Set<C1531k> m7115Mg() {
        C1534n c1534n = this.aWK;
        if (c1534n != null) {
            return c1534n.m7240Mp();
        }
        return Collections.emptySet();
    }

    /* renamed from: Mh */
    private Set<C1531k> m7116Mh() {
        C1524d c1524d = this.aWL;
        if (c1524d != null) {
            return c1524d.m7184Mp();
        }
        return Collections.emptySet();
    }

    /* renamed from: a */
    private Set<C1531k> m7117a(b bVar, String[] strArr) {
        Map<String, Set<C1531k>> m7185Mq;
        C1524d c1524d;
        C1534n c1534n;
        if (strArr != null && strArr.length > 0) {
            if (bVar == b.VIDEO && (c1534n = this.aWK) != null) {
                m7185Mq = c1534n.m7241Mq();
            } else {
                m7185Mq = (bVar != b.COMPANION_AD || (c1524d = this.aWL) == null) ? null : c1524d.m7185Mq();
            }
            HashSet hashSet = new HashSet();
            if (m7185Mq != null && !m7185Mq.isEmpty()) {
                for (String str : strArr) {
                    if (m7185Mq.containsKey(str)) {
                        hashSet.addAll(m7185Mq.get(str));
                    }
                }
            }
            return Collections.unmodifiableSet(hashSet);
        }
        return Collections.emptySet();
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public String toString() {
        return "VastAd{title='" + this.title + "', adDescription='" + this.aWI + "', systemInfo=" + this.aWJ + ", videoCreative=" + this.aWK + ", companionAd=" + this.aWL + ", adVerifications=" + this.aWM + ", impressionTrackers=" + this.aWO + ", errorTrackers=" + this.aWP + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1521a) || !super.equals(obj)) {
            return false;
        }
        C1521a c1521a = (C1521a) obj;
        String str = this.title;
        if (str == null ? c1521a.title != null : !str.equals(c1521a.title)) {
            return false;
        }
        String str2 = this.aWI;
        if (str2 == null ? c1521a.aWI != null : !str2.equals(c1521a.aWI)) {
            return false;
        }
        C1530j c1530j = this.aWJ;
        if (c1530j == null ? c1521a.aWJ != null : !c1530j.equals(c1521a.aWJ)) {
            return false;
        }
        C1534n c1534n = this.aWK;
        if (c1534n == null ? c1521a.aWK != null : !c1534n.equals(c1521a.aWK)) {
            return false;
        }
        C1524d c1524d = this.aWL;
        if (c1524d == null ? c1521a.aWL != null : !c1524d.equals(c1521a.aWL)) {
            return false;
        }
        C1523c c1523c = this.aWM;
        if (c1523c == null ? c1521a.aWM != null : !c1523c.equals(c1521a.aWM)) {
            return false;
        }
        Set<C1531k> set = this.aWO;
        if (set == null ? c1521a.aWO != null : !set.equals(c1521a.aWO)) {
            return false;
        }
        Set<C1531k> set2 = this.aWP;
        Set<C1531k> set3 = c1521a.aWP;
        return set2 != null ? set2.equals(set3) : set3 == null;
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.aWI;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        C1530j c1530j = this.aWJ;
        int hashCode4 = (hashCode3 + (c1530j != null ? c1530j.hashCode() : 0)) * 31;
        C1534n c1534n = this.aWK;
        int hashCode5 = (hashCode4 + (c1534n != null ? c1534n.hashCode() : 0)) * 31;
        C1524d c1524d = this.aWL;
        int hashCode6 = (hashCode5 + (c1524d != null ? c1524d.hashCode() : 0)) * 31;
        C1523c c1523c = this.aWM;
        int hashCode7 = (hashCode6 + (c1523c != null ? c1523c.hashCode() : 0)) * 31;
        Set<C1531k> set = this.aWO;
        int hashCode8 = (hashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        Set<C1531k> set2 = this.aWP;
        return hashCode8 + (set2 != null ? set2.hashCode() : 0);
    }

    /* renamed from: com.applovin.impl.b.a$a */
    public static class a {
        private String aWI;
        private C1530j aWJ;
        private C1534n aWK;
        private C1524d aWL;
        private C1523c aWM;
        private Set<C1531k> aWO;
        private Set<C1531k> aWP;
        private JSONObject adObject;
        private long createdAtMillis;
        private JSONObject fullResponse;
        private C1760n sdk;
        private EnumC1691b source;
        private String title;

        /* renamed from: V */
        public a m7163V(JSONObject jSONObject) {
            if (jSONObject == null) {
                throw new IllegalArgumentException("No ad object specified.");
            }
            this.adObject = jSONObject;
            return this;
        }

        /* renamed from: W */
        public a m7164W(JSONObject jSONObject) {
            if (jSONObject == null) {
                throw new IllegalArgumentException("No full ad response specified.");
            }
            this.fullResponse = jSONObject;
            return this;
        }

        /* renamed from: a */
        public a m7169a(EnumC1691b enumC1691b) {
            this.source = enumC1691b;
            return this;
        }

        /* renamed from: R */
        public a m7162R(C1760n c1760n) {
            if (c1760n == null) {
                throw new IllegalArgumentException("No sdk specified.");
            }
            this.sdk = c1760n;
            return this;
        }

        /* renamed from: dP */
        public a m7173dP(String str) {
            this.title = str;
            return this;
        }

        /* renamed from: dQ */
        public a m7174dQ(String str) {
            this.aWI = str;
            return this;
        }

        /* renamed from: a */
        public a m7167a(C1530j c1530j) {
            this.aWJ = c1530j;
            return this;
        }

        /* renamed from: a */
        public a m7168a(C1534n c1534n) {
            this.aWK = c1534n;
            return this;
        }

        /* renamed from: a */
        public a m7166a(C1524d c1524d) {
            this.aWL = c1524d;
            return this;
        }

        /* renamed from: a */
        public a m7165a(C1523c c1523c) {
            this.aWM = c1523c;
            return this;
        }

        /* renamed from: b */
        public a m7170b(Set<C1531k> set) {
            this.aWO = set;
            return this;
        }

        /* renamed from: c */
        public a m7171c(Set<C1531k> set) {
            this.aWP = set;
            return this;
        }

        /* renamed from: cc */
        public a m7172cc(long j2) {
            this.createdAtMillis = j2;
            return this;
        }

        /* renamed from: Mi */
        public C1521a m7161Mi() {
            return new C1521a(this);
        }
    }
}
