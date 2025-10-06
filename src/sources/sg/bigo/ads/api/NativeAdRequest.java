package sg.bigo.ads.api;

import java.util.Map;

/* loaded from: classes4.dex */
public class NativeAdRequest extends AbstractC9003b {

    public static class Builder extends AbstractC9004c<Builder, NativeAdRequest> {
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // sg.bigo.ads.api.AbstractC9004c
        public NativeAdRequest createAdRequest() {
            return new NativeAdRequest(this.mSlotId, this.mServerBidPayload);
        }
    }

    public NativeAdRequest(String str, String str2) {
        super(str, str2);
    }

    @Override // sg.bigo.ads.api.AbstractC9003b
    /* renamed from: c */
    public final int mo29969c() {
        return 1;
    }

    @Override // sg.bigo.ads.api.AbstractC9003b
    /* renamed from: d */
    public final Map<String, Object> mo29970d() {
        return null;
    }
}
