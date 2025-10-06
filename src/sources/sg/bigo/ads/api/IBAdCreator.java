package sg.bigo.ads.api;

import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.p447ad.interstitial.AbstractC8967e;
import sg.bigo.ads.p447ad.interstitial.C8970h;

/* loaded from: classes4.dex */
public class IBAdCreator implements AbstractC8967e.a<C8970h> {
    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e.a
    public C8970h getAdInstance(C9011g c9011g) {
        return new C8970h(c9011g);
    }
}
