package com.iab.omid.library.ironsrc.adsession;

import com.iab.omid.library.ironsrc.adsession.media.VastProperties;
import com.iab.omid.library.ironsrc.utils.C6723g;

/* loaded from: classes3.dex */
public final class AdEvents {
    private final C6694a adSession;

    private AdEvents(C6694a c6694a) {
        this.adSession = c6694a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C6694a c6694a = (C6694a) adSession;
        C6723g.m19961a(adSession, "AdSession is null");
        C6723g.m19969g(c6694a);
        C6723g.m19964b(c6694a);
        AdEvents adEvents = new AdEvents(c6694a);
        c6694a.getAdSessionStatePublisher().m19901a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C6723g.m19964b(this.adSession);
        C6723g.m19967e(this.adSession);
        if (!this.adSession.m19806f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m19806f()) {
            this.adSession.m19811k();
        }
    }

    public void loaded() {
        C6723g.m19960a(this.adSession);
        C6723g.m19967e(this.adSession);
        this.adSession.m19812l();
    }

    public void loaded(VastProperties vastProperties) {
        C6723g.m19961a(vastProperties, "VastProperties is null");
        C6723g.m19960a(this.adSession);
        C6723g.m19967e(this.adSession);
        this.adSession.m19802a(vastProperties.m19813a());
    }
}
