package com.mbridge.msdk.mbbid.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.mbbid.common.C7816b;
import com.mbridge.msdk.mbbid.common.p369a.C7815b;
import java.util.Map;

/* loaded from: classes3.dex */
public class BidManager {

    /* renamed from: a */
    private C7815b f21627a;

    /* renamed from: b */
    private BidListennning f21628b;

    /* renamed from: c */
    private boolean f21629c;

    public BidManager(String str, String str2) {
        this(str, str2, "0");
    }

    public BidManager(String str, String str2, String str3) {
        this.f21629c = false;
        this.f21627a = new C7815b(str, str2, str3);
    }

    public <T extends CommonBidRequestParams> BidManager(T t) {
        this(t == null ? "" : t.getmPlacementId(), t == null ? "" : t.getmUnitId(), t != null ? t.getmFloorPrice() : "");
        if (t instanceof BannerBidRequestParams) {
            BannerBidRequestParams bannerBidRequestParams = (BannerBidRequestParams) t;
            this.f21627a.m26811a(bannerBidRequestParams.getHeight());
            this.f21627a.m26815b(bannerBidRequestParams.getWidth());
            this.f21627a.m26814b(296);
            if (t instanceof SplashBidRequestParams) {
                SplashBidRequestParams splashBidRequestParams = (SplashBidRequestParams) t;
                this.f21627a.m26813a(splashBidRequestParams.m26828a());
                this.f21627a.m26810a(splashBidRequestParams.getOrientation());
                this.f21627a.m26814b(297);
                return;
            }
            return;
        }
        if (t instanceof AdvancedNativeBidRequestParams) {
            AdvancedNativeBidRequestParams advancedNativeBidRequestParams = (AdvancedNativeBidRequestParams) t;
            this.f21627a.m26811a(advancedNativeBidRequestParams.getHeight());
            this.f21627a.m26815b(advancedNativeBidRequestParams.getWidth());
            this.f21627a.m26814b(298);
        }
    }

    public void setRewardPlus(boolean z) {
        this.f21629c = z;
    }

    public void bid() {
        C7815b c7815b = this.f21627a;
        if (c7815b != null) {
            c7815b.m26816b(this.f21629c);
            return;
        }
        BidListennning bidListennning = this.f21628b;
        if (bidListennning != null) {
            bidListennning.onFailed("you need init the class :BidManager");
        }
    }

    public static String getBuyerUid(Context context) {
        return C7816b.m26819a(context, "");
    }

    public static String getBuyerUid(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return C7816b.m26819a(context, str);
    }

    public static String getBuyerUid(Context context, Map<String, String> map) {
        return C7816b.m26820a(context, map);
    }

    public void setBidListener(BidListennning bidListennning) {
        this.f21628b = bidListennning;
        C7815b c7815b = this.f21627a;
        if (c7815b != null) {
            c7815b.m26812a(bidListennning);
        }
    }
}
