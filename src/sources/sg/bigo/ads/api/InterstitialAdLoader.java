package sg.bigo.ads.api;

import sg.bigo.ads.api.AdLoader;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.common.p468i.C9076a;
import sg.bigo.ads.controller.loader.AbstractAdLoader;
import sg.bigo.ads.p447ad.interstitial.AbstractC8967e;
import sg.bigo.ads.p447ad.interstitial.C8966d;

/* loaded from: classes4.dex */
public class InterstitialAdLoader extends AbstractAdLoader<InterstitialAd, InterstitialAdRequest> {

    public static class Builder implements AdLoader.Builder<InterstitialAd, Builder, InterstitialAdLoader> {
        private AdLoadListener<InterstitialAd> mAdLoadListener;
        private String mExt;

        @Override // sg.bigo.ads.api.AdLoader.Builder
        public InterstitialAdLoader build() {
            return new InterstitialAdLoader(this);
        }

        @Override // sg.bigo.ads.api.AdLoader.Builder
        public Builder withAdLoadListener(AdLoadListener<InterstitialAd> adLoadListener) {
            this.mAdLoadListener = adLoadListener;
            return this;
        }

        @Override // sg.bigo.ads.api.AdLoader.Builder
        public Builder withExt(String str) {
            this.mExt = str;
            return this;
        }
    }

    public InterstitialAdLoader(Builder builder) {
        super(builder.mAdLoadListener, builder.mExt);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [sg.bigo.ads.ad.interstitial.e, sg.bigo.ads.api.InterstitialAd] */
    @Override // sg.bigo.ads.controller.loader.AbstractAdLoader
    /* renamed from: a */
    public final /* synthetic */ InterstitialAd mo29966a(C9011g c9011g) {
        AbstractC8967e.a<?> aVar;
        if (c9011g.f26070a.mo30123u() != 3) {
            return (InterstitialAd) super.mo29966a(c9011g);
        }
        int mo30122t = c9011g.f26070a.mo30122t();
        if (mo30122t == 1 || mo30122t == 2) {
            if (C8966d.f25583a == null) {
                C8966d.f25583a = (AbstractC8967e.a) C9076a.m30513a("sg.bigo.ads.api.INAdCreator", AbstractC8967e.a.class);
            }
            if (C8966d.f25583a == null) {
                return null;
            }
            aVar = C8966d.f25583a;
        } else {
            if (mo30122t != 3) {
                return null;
            }
            if (C8966d.f25584b == null) {
                C8966d.f25584b = (AbstractC8967e.a) C9076a.m30513a("sg.bigo.ads.api.IBAdCreator", AbstractC8967e.a.class);
            }
            if (C8966d.f25584b == null) {
                return null;
            }
            aVar = C8966d.f25584b;
        }
        return aVar.getAdInstance(c9011g);
    }
}
