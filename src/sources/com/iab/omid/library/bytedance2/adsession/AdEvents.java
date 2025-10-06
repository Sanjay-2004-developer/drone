package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import com.iab.omid.library.bytedance2.utils.C6677g;

/* loaded from: classes3.dex */
public final class AdEvents {
    private final C6648a adSession;

    private AdEvents(C6648a c6648a) {
        this.adSession = c6648a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C6648a c6648a = (C6648a) adSession;
        C6677g.m19726a(adSession, "AdSession is null");
        C6677g.m19734g(c6648a);
        C6677g.m19729b(c6648a);
        AdEvents adEvents = new AdEvents(c6648a);
        c6648a.getAdSessionStatePublisher().m19666a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C6677g.m19729b(this.adSession);
        C6677g.m19732e(this.adSession);
        if (!this.adSession.m19571f()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m19571f()) {
            this.adSession.m19576k();
        }
    }

    public void loaded() {
        C6677g.m19725a(this.adSession);
        C6677g.m19732e(this.adSession);
        this.adSession.m19577l();
    }

    public void loaded(VastProperties vastProperties) {
        C6677g.m19726a(vastProperties, "VastProperties is null");
        C6677g.m19725a(this.adSession);
        C6677g.m19732e(this.adSession);
        this.adSession.m19567a(vastProperties.m19578a());
    }
}
