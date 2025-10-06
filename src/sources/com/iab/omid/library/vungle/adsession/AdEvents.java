package com.iab.omid.library.vungle.adsession;

import com.iab.omid.library.vungle.adsession.media.VastProperties;
import com.iab.omid.library.vungle.utils.C6815g;

/* loaded from: classes3.dex */
public final class AdEvents {
    private final C6786a adSession;

    private AdEvents(C6786a c6786a) {
        this.adSession = c6786a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C6786a c6786a = (C6786a) adSession;
        C6815g.m20431a(adSession, "AdSession is null");
        C6815g.m20439g(c6786a);
        C6815g.m20434b(c6786a);
        AdEvents adEvents = new AdEvents(c6786a);
        c6786a.getAdSessionStatePublisher().m20371a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C6815g.m20434b(this.adSession);
        C6815g.m20437e(this.adSession);
        if (!this.adSession.m20276f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m20276f()) {
            this.adSession.m20281k();
        }
    }

    public void loaded() {
        C6815g.m20430a(this.adSession);
        C6815g.m20437e(this.adSession);
        this.adSession.m20282l();
    }

    public void loaded(VastProperties vastProperties) {
        C6815g.m20431a(vastProperties, "VastProperties is null");
        C6815g.m20430a(this.adSession);
        C6815g.m20437e(this.adSession);
        this.adSession.m20272a(vastProperties.m20283a());
    }
}
