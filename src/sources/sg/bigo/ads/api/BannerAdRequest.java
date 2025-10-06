package sg.bigo.ads.api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.api.core.C9008d;
import sg.bigo.ads.p447ad.banner.C8944a;

/* loaded from: classes4.dex */
public class BannerAdRequest extends AbstractC9003b<BannerAdRequest> {

    /* renamed from: h */
    private final List<AdSize> f26018h;

    public static class Builder extends AbstractC9004c<Builder, BannerAdRequest> {
        private List<AdSize> mAdSizes;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // sg.bigo.ads.api.AbstractC9004c
        public BannerAdRequest createAdRequest() {
            return new BannerAdRequest(this.mSlotId, this.mAdSizes, this.mServerBidPayload);
        }

        public Builder withAdSizes(AdSize... adSizeArr) {
            this.mAdSizes = Arrays.asList(adSizeArr);
            return this;
        }
    }

    BannerAdRequest(String str, List<AdSize> list, String str2) {
        super(str, str2);
        this.f26018h = new ArrayList();
        if (list != null) {
            for (AdSize adSize : list) {
                if (adSize != null) {
                    this.f26018h.add(adSize);
                }
            }
        }
    }

    @Override // sg.bigo.ads.api.AbstractC9003b
    /* renamed from: a */
    public final /* synthetic */ BannerAdRequest mo29967a() {
        BannerAdRequest bannerAdRequest = new BannerAdRequest(this.f26027a, new ArrayList(this.f26018h), this.f26028b);
        bannerAdRequest.m30038a(this.f26033g.f26034a);
        bannerAdRequest.f26029c = this.f26029c;
        return bannerAdRequest;
    }

    @Override // sg.bigo.ads.api.AbstractC9003b
    /* renamed from: b */
    public final C9008d mo29968b() {
        C9008d mo29968b = super.mo29968b();
        if (mo29968b != null) {
            return mo29968b;
        }
        if (this.f26018h.isEmpty()) {
            return new C9008d(1001, 10003, "Ad sizes cannot be empty.");
        }
        return null;
    }

    @Override // sg.bigo.ads.api.AbstractC9003b
    /* renamed from: c */
    public int mo29969c() {
        return 2;
    }

    @Override // sg.bigo.ads.api.AbstractC9003b
    /* renamed from: d */
    public final Map<String, Object> mo29970d() {
        HashMap hashMap = new HashMap();
        hashMap.put("ad_size", C8944a.m29600a(this.f26018h));
        return hashMap;
    }
}
