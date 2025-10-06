package sg.bigo.ads.p447ad.p450b;

import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.RewardAdInteractionListener;
import sg.bigo.ads.api.RewardVideoAd;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.controller.p487f.AbstractC9194b;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.AbstractC8940b;
import sg.bigo.ads.p447ad.interstitial.C8975m;

/* renamed from: sg.bigo.ads.ad.b.c */
/* loaded from: classes4.dex */
public final class C8943c extends C8975m implements RewardVideoAd {

    /* renamed from: t */
    private RewardAdInteractionListener f25339t;

    public C8943c(C9011g c9011g) {
        super(c9011g);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.C8975m, sg.bigo.ads.p447ad.interstitial.AbstractC8967e
    /* renamed from: b */
    public final void mo29597b(AbstractC8940b.a<InterstitialAd> aVar) {
        if (mo29811r()) {
            super.mo29597b(aVar);
        } else {
            aVar.mo29498a(this, 1006, 1403, "Missing media video.");
        }
    }

    @Override // sg.bigo.ads.api.RewardVideoAd
    public final void setAdInteractionListener(RewardAdInteractionListener rewardAdInteractionListener) {
        super.setAdInteractionListener((AdInteractionListener) rewardAdInteractionListener);
        this.f25339t = rewardAdInteractionListener;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.C8975m, sg.bigo.ads.p447ad.interstitial.AbstractC8967e
    /* renamed from: t */
    public final Class<? extends AbstractC9194b<?>> mo29598t() {
        return C8942b.class;
    }

    /* renamed from: v */
    final void m29599v() {
        C9252a.m31163b(this.f25308b.f26070a);
        RewardAdInteractionListener rewardAdInteractionListener = this.f25339t;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdRewarded();
        }
    }
}
