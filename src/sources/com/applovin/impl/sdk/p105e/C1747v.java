package com.applovin.impl.sdk.p105e;

import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.p075b.C1523c;
import com.applovin.impl.p075b.C1524d;
import com.applovin.impl.p075b.C1525e;
import com.applovin.impl.p075b.C1530j;
import com.applovin.impl.p075b.C1533m;
import com.applovin.impl.p075b.C1534n;
import com.applovin.impl.p075b.EnumC1526f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdType;
import java.util.HashSet;

/* renamed from: com.applovin.impl.sdk.e.v */
/* loaded from: classes.dex */
class C1747v extends AbstractRunnableC1729d {
    private final AppLovinAdLoadListener aTG;
    private final C1525e aUX;

    C1747v(C1525e c1525e, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        super("TaskRenderVastAd", c1760n);
        this.aTG = appLovinAdLoadListener;
        this.aUX = c1525e;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Rendering VAST ad...");
        }
        int size = this.aUX.m7189Ms().size();
        HashSet hashSet = new HashSet(size);
        HashSet hashSet2 = new HashSet(size);
        String str = "";
        C1530j c1530j = null;
        C1534n c1534n = null;
        C1524d c1524d = null;
        C1523c c1523c = null;
        String str2 = "";
        for (C1816y c1816y : this.aUX.m7189Ms()) {
            C1816y m9995dL = c1816y.m9995dL(C1533m.m7231d(c1816y) ? "Wrapper" : "InLine");
            if (m9995dL != null) {
                C1816y m9995dL2 = m9995dL.m9995dL("AdSystem");
                if (m9995dL2 != null) {
                    c1530j = C1530j.m7208a(m9995dL2, c1530j, this.sdk);
                }
                str = C1533m.m7219a(m9995dL, "AdTitle", str);
                str2 = C1533m.m7219a(m9995dL, "Description", str2);
                C1533m.m7224a(m9995dL.m9993dJ("Impression"), hashSet, this.aUX, this.sdk);
                C1816y m9994dK = m9995dL.m9994dK("ViewableImpression");
                if (m9994dK != null) {
                    C1533m.m7224a(m9994dK.m9993dJ("Viewable"), hashSet, this.aUX, this.sdk);
                }
                C1816y m9995dL3 = m9995dL.m9995dL("AdVerifications");
                if (m9995dL3 != null) {
                    c1523c = C1523c.m7179a(m9995dL3, c1523c, this.aUX, this.sdk);
                }
                C1533m.m7224a(m9995dL.m9993dJ("Error"), hashSet2, this.aUX, this.sdk);
                C1816y m9994dK2 = m9995dL.m9994dK("Creatives");
                if (m9994dK2 != null) {
                    for (C1816y c1816y2 : m9994dK2.m9992LL()) {
                        C1816y m9994dK3 = c1816y2.m9994dK("Linear");
                        if (m9994dK3 != null) {
                            c1534n = C1534n.m7233a(m9994dK3, c1534n, this.aUX, this.sdk);
                        } else {
                            C1816y m9995dL4 = c1816y2.m9995dL("CompanionAds");
                            if (m9995dL4 != null) {
                                C1816y m9995dL5 = m9995dL4.m9995dL("Companion");
                                if (m9995dL5 != null) {
                                    c1524d = C1524d.m7181a(m9995dL5, c1524d, this.aUX, this.sdk);
                                }
                            } else {
                                C1820x c1820x2 = this.logger;
                                if (C1820x.m10022Fn()) {
                                    this.logger.m10036i(this.tag, "Received and will skip rendering for an unidentified creative: " + c1816y2);
                                }
                            }
                        }
                    }
                }
            } else {
                C1820x c1820x3 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Did not find wrapper or inline response for node: " + c1816y);
                }
            }
        }
        C1521a m7161Mi = new C1521a.a().m7162R(this.sdk).m7163V(this.aUX.m7190Mt()).m7164W(this.aUX.m7186FR()).m7169a(this.aUX.getSource()).m7172cc(this.aUX.getCreatedAtMillis()).m7173dP(str).m7174dQ(str2).m7167a(c1530j).m7168a(c1534n).m7166a(c1524d).m7165a(c1523c).m7170b(hashSet).m7165a(c1523c).m7171c(hashSet2).m7161Mi();
        EnumC1526f m7217a = C1533m.m7217a(m7161Mi);
        if (m7217a == null) {
            C1820x c1820x4 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Finished rendering VAST ad: " + m7161Mi);
            }
            m7161Mi.getAdEventTracker().m8430IJ();
            C1733h c1733h = new C1733h(m7161Mi, this.sdk, this.aTG);
            C1742q.b bVar = C1742q.b.CACHING_OTHER;
            if (((Boolean) this.sdk.m9165a(C1709b.aLH)).booleanValue()) {
                if (m7161Mi.getType() == AppLovinAdType.REGULAR) {
                    bVar = C1742q.b.CACHING_INTERSTITIAL;
                } else if (m7161Mi.getType() == AppLovinAdType.INCENTIVIZED) {
                    bVar = C1742q.b.CACHING_INCENTIVIZED;
                } else if (m7161Mi.getType() == AppLovinAdType.NATIVE) {
                    bVar = C1742q.b.CACHING_NATIVE;
                }
            }
            this.sdk.m9106BO().m8929a(c1733h, bVar);
            return;
        }
        C1533m.m7222a(this.aUX, this.aTG, m7217a, -6, this.sdk);
    }
}
