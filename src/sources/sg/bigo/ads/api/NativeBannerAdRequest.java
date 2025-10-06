package sg.bigo.ads.api;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes4.dex */
public class NativeBannerAdRequest extends BannerAdRequest {

    public static class Builder extends AbstractC9004c<Builder, NativeBannerAdRequest> {
        private List<AdSize> mAdSizes;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // sg.bigo.ads.api.AbstractC9004c
        public NativeBannerAdRequest createAdRequest() {
            return new NativeBannerAdRequest(this.mSlotId, this.mAdSizes);
        }

        public Builder withAdSizes(AdSize... adSizeArr) {
            this.mAdSizes = Arrays.asList(adSizeArr);
            return this;
        }
    }

    NativeBannerAdRequest(String str, List<AdSize> list) {
        super(str, list, null);
    }

    @Override // sg.bigo.ads.api.BannerAdRequest, sg.bigo.ads.api.AbstractC9003b
    /* renamed from: c */
    public final int mo29969c() {
        return 0;
    }
}
