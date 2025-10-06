package sg.bigo.ads.api;

/* loaded from: classes4.dex */
public interface RewardVideoAd extends InterstitialAd {
    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    @Deprecated
    void setAdInteractionListener(AdInteractionListener adInteractionListener);

    void setAdInteractionListener(RewardAdInteractionListener rewardAdInteractionListener);
}
