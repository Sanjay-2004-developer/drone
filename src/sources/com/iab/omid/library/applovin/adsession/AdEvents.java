package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.adsession.media.VastProperties;
import com.iab.omid.library.applovin.utils.C6577g;

/* loaded from: classes3.dex */
public final class AdEvents {
    private final C6548a adSession;

    private AdEvents(C6548a c6548a) {
        this.adSession = c6548a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C6548a c6548a = (C6548a) adSession;
        C6577g.m19377a(adSession, "AdSession is null");
        C6577g.m19385g(c6548a);
        C6577g.m19380b(c6548a);
        AdEvents adEvents = new AdEvents(c6548a);
        c6548a.getAdSessionStatePublisher().m19317a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C6577g.m19380b(this.adSession);
        C6577g.m19383e(this.adSession);
        if (!this.adSession.m19223f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m19223f()) {
            this.adSession.m19228k();
        }
    }

    public void loaded() {
        C6577g.m19376a(this.adSession);
        C6577g.m19383e(this.adSession);
        this.adSession.m19229l();
    }

    public void loaded(VastProperties vastProperties) {
        C6577g.m19377a(vastProperties, "VastProperties is null");
        C6577g.m19376a(this.adSession);
        C6577g.m19383e(this.adSession);
        this.adSession.m19219a(vastProperties.m19230a());
    }
}
