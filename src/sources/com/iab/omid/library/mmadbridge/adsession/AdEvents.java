package com.iab.omid.library.mmadbridge.adsession;

import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.iab.omid.library.mmadbridge.utils.C6769g;

/* loaded from: classes3.dex */
public final class AdEvents {
    private final C6740a adSession;

    private AdEvents(C6740a c6740a) {
        this.adSession = c6740a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C6740a c6740a = (C6740a) adSession;
        C6769g.m20196a(adSession, "AdSession is null");
        C6769g.m20204g(c6740a);
        C6769g.m20199b(c6740a);
        AdEvents adEvents = new AdEvents(c6740a);
        c6740a.getAdSessionStatePublisher().m20136a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C6769g.m20199b(this.adSession);
        C6769g.m20202e(this.adSession);
        if (!this.adSession.m20041f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m20041f()) {
            this.adSession.m20046k();
        }
    }

    public void loaded() {
        C6769g.m20195a(this.adSession);
        C6769g.m20202e(this.adSession);
        this.adSession.m20047l();
    }

    public void loaded(VastProperties vastProperties) {
        C6769g.m20196a(vastProperties, "VastProperties is null");
        C6769g.m20195a(this.adSession);
        C6769g.m20202e(this.adSession);
        this.adSession.m20037a(vastProperties.m20048a());
    }
}
