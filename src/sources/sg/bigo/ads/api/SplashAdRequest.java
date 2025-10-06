package sg.bigo.ads.api;

import java.util.Map;

/* loaded from: classes4.dex */
public class SplashAdRequest extends AbstractC9003b {

    /* renamed from: h */
    public final int f26020h;

    /* renamed from: i */
    public final String f26021i;

    public static class Builder extends AbstractC9004c<Builder, SplashAdRequest> {
        private int mAppLogoResId;
        private String mAppName;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // sg.bigo.ads.api.AbstractC9004c
        public SplashAdRequest createAdRequest() {
            return new SplashAdRequest(this.mSlotId, this.mAppLogoResId, this.mAppName, this.mServerBidPayload);
        }

        public Builder withAppLogo(int i2) {
            this.mAppLogoResId = i2;
            return this;
        }

        public Builder withAppName(String str) {
            this.mAppName = str;
            return this;
        }
    }

    public SplashAdRequest(String str, int i2, String str2, String str3) {
        super(str, str3);
        this.f26020h = i2;
        this.f26021i = str2;
    }

    @Override // sg.bigo.ads.api.AbstractC9003b
    /* renamed from: c */
    public final int mo29969c() {
        return 12;
    }

    @Override // sg.bigo.ads.api.AbstractC9003b
    /* renamed from: d */
    public final Map<String, Object> mo29970d() {
        return null;
    }
}
