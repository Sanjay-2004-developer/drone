package sg.bigo.ads.api;

import sg.bigo.ads.api.AdLoader;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.controller.loader.AbstractAdLoader;
import sg.bigo.ads.p447ad.banner.C8947d;

/* loaded from: classes4.dex */
public class BannerAdLoader extends AbstractAdLoader<BannerAd, BannerAdRequest> {

    public static class Builder implements AdLoader.Builder<BannerAd, Builder, BannerAdLoader> {
        private AdLoadListener<BannerAd> mBannerAdLoader;
        private String mExt;

        @Override // sg.bigo.ads.api.AdLoader.Builder
        public BannerAdLoader build() {
            return new BannerAdLoader(this);
        }

        @Override // sg.bigo.ads.api.AdLoader.Builder
        public Builder withAdLoadListener(AdLoadListener<BannerAd> adLoadListener) {
            this.mBannerAdLoader = adLoadListener;
            return this;
        }

        @Override // sg.bigo.ads.api.AdLoader.Builder
        public Builder withExt(String str) {
            this.mExt = str;
            return this;
        }
    }

    public BannerAdLoader(Builder builder) {
        super(builder.mBannerAdLoader, builder.mExt);
    }

    @Override // sg.bigo.ads.controller.loader.AbstractAdLoader
    /* renamed from: a */
    public final /* synthetic */ BannerAd mo29966a(C9011g c9011g) {
        return c9011g.f26070a.mo30123u() == 2 ? new C8947d(c9011g) : (BannerAd) super.mo29966a(c9011g);
    }
}
