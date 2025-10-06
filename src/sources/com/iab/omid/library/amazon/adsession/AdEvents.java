package com.iab.omid.library.amazon.adsession;

import com.iab.omid.library.amazon.adsession.media.VastProperties;
import com.iab.omid.library.amazon.utils.C6531g;

/* loaded from: classes3.dex */
public final class AdEvents {
    private final C6502a adSession;

    private AdEvents(C6502a c6502a) {
        this.adSession = c6502a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C6502a c6502a = (C6502a) adSession;
        C6531g.m19143a(adSession, "AdSession is null");
        C6531g.m19151g(c6502a);
        C6531g.m19146b(c6502a);
        AdEvents adEvents = new AdEvents(c6502a);
        c6502a.getAdSessionStatePublisher().m19083a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C6531g.m19146b(this.adSession);
        C6531g.m19149e(this.adSession);
        if (!this.adSession.m18988f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m18988f()) {
            this.adSession.m18993k();
        }
    }

    public void loaded() {
        C6531g.m19142a(this.adSession);
        C6531g.m19149e(this.adSession);
        this.adSession.m18994l();
    }

    public void loaded(VastProperties vastProperties) {
        C6531g.m19143a(vastProperties, "VastProperties is null");
        C6531g.m19142a(this.adSession);
        C6531g.m19149e(this.adSession);
        this.adSession.m18984a(vastProperties.m18995a());
    }
}
