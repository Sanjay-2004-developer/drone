package com.iab.omid.library.adcolony.adsession;

import com.iab.omid.library.adcolony.adsession.media.VastProperties;
import com.iab.omid.library.adcolony.p290d.C6482e;

/* loaded from: classes3.dex */
public final class AdEvents {
    private final C6465a adSession;

    private AdEvents(C6465a c6465a) {
        this.adSession = c6465a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C6465a c6465a = (C6465a) adSession;
        C6482e.m18883a(adSession, "AdSession is null");
        C6482e.m18888d(c6465a);
        C6482e.m18886b(c6465a);
        AdEvents adEvents = new AdEvents(c6465a);
        c6465a.getAdSessionStatePublisher().m18901a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C6482e.m18886b(this.adSession);
        C6482e.m18890f(this.adSession);
        if (!this.adSession.m18784f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m18784f()) {
            this.adSession.m18781c();
        }
    }

    public void loaded() {
        C6482e.m18887c(this.adSession);
        C6482e.m18890f(this.adSession);
        this.adSession.m18782d();
    }

    public void loaded(VastProperties vastProperties) {
        C6482e.m18883a(vastProperties, "VastProperties is null");
        C6482e.m18887c(this.adSession);
        C6482e.m18890f(this.adSession);
        this.adSession.m18779a(vastProperties.m18789a());
    }
}
