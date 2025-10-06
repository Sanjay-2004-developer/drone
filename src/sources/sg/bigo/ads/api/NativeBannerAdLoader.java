package sg.bigo.ads.api;

import sg.bigo.ads.api.AdLoader;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.controller.loader.AbstractAdLoader;
import sg.bigo.ads.p447ad.banner.C8947d;
import sg.bigo.ads.p447ad.p448a.C8932a;

/* loaded from: classes4.dex */
public class NativeBannerAdLoader extends AbstractAdLoader<InterfaceC8983Ad, NativeBannerAdRequest> {

    public static class Builder implements AdLoader.Builder<InterfaceC8983Ad, Builder, NativeBannerAdLoader> {
        private AdLoadListener<BannerAd> mBannerAdLoader;
        private String mExt;
        private AdLoadListener<NativeAd> mNativeAdLoader;

        /* JADX INFO: Access modifiers changed from: private */
        public AdLoadListener<InterfaceC8983Ad> createMixAdLoadListener() {
            return new AdLoadListener<InterfaceC8983Ad>() { // from class: sg.bigo.ads.api.NativeBannerAdLoader.Builder.1
                @Override // sg.bigo.ads.api.AdLoadListener
                public final void onAdLoaded(InterfaceC8983Ad interfaceC8983Ad) {
                    if ((interfaceC8983Ad instanceof NativeAd) && Builder.this.mNativeAdLoader != null) {
                        Builder.this.mNativeAdLoader.onAdLoaded((NativeAd) interfaceC8983Ad);
                    } else {
                        if (!(interfaceC8983Ad instanceof BannerAd) || Builder.this.mBannerAdLoader == null) {
                            return;
                        }
                        Builder.this.mBannerAdLoader.onAdLoaded((BannerAd) interfaceC8983Ad);
                    }
                }

                @Override // sg.bigo.ads.api.AdLoadListener
                public final void onError(AdError adError) {
                    if (Builder.this.mNativeAdLoader != null) {
                        Builder.this.mNativeAdLoader.onError(adError);
                    } else if (Builder.this.mBannerAdLoader != null) {
                        Builder.this.mBannerAdLoader.onError(adError);
                    }
                }
            };
        }

        @Override // sg.bigo.ads.api.AdLoader.Builder
        public NativeBannerAdLoader build() {
            return new NativeBannerAdLoader(this);
        }

        @Override // sg.bigo.ads.api.AdLoader.Builder
        @Deprecated
        public Builder withAdLoadListener(AdLoadListener<InterfaceC8983Ad> adLoadListener) {
            return this;
        }

        public Builder withBannerAdLoadListener(AdLoadListener<BannerAd> adLoadListener) {
            this.mBannerAdLoader = adLoadListener;
            return this;
        }

        @Override // sg.bigo.ads.api.AdLoader.Builder
        public Builder withExt(String str) {
            this.mExt = str;
            return this;
        }

        public Builder withNativeAdLoadListener(AdLoadListener<NativeAd> adLoadListener) {
            this.mNativeAdLoader = adLoadListener;
            return this;
        }
    }

    public NativeBannerAdLoader(Builder builder) {
        super(builder.createMixAdLoadListener(), builder.mExt);
    }

    @Override // sg.bigo.ads.controller.loader.AbstractAdLoader
    /* renamed from: a */
    public final InterfaceC8983Ad mo29966a(C9011g c9011g) {
        int mo30123u = c9011g.f26070a.mo30123u();
        return (mo30123u == 2 || c9011g.f26070a.mo30122t() == 3) ? new C8947d(c9011g) : mo30123u == 1 ? C8932a.m29476a(c9011g) : super.mo29966a(c9011g);
    }
}
