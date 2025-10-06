package sg.bigo.ads.api;

import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.p447ad.interstitial.AbstractC8967e;
import sg.bigo.ads.p447ad.interstitial.C8975m;

/* loaded from: classes4.dex */
public class INAdCreator implements AbstractC8967e.a<C8975m> {
    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e.a
    public C8975m getAdInstance(C9011g c9011g) {
        return new C8975m(c9011g);
    }
}
