package com.bytedance.sdk.openadsdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1934b;
import com.bytedance.sdk.component.utils.C2528l;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class AdSlot {
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;

    /* renamed from: A */
    private Map<String, Object> f8783A;

    /* renamed from: a */
    private String f8784a;

    /* renamed from: b */
    private int f8785b;

    /* renamed from: c */
    private int f8786c;

    /* renamed from: d */
    private float f8787d;

    /* renamed from: e */
    private float f8788e;

    /* renamed from: f */
    private int f8789f;

    /* renamed from: g */
    private boolean f8790g;

    /* renamed from: h */
    private String f8791h;

    /* renamed from: i */
    private int f8792i;

    /* renamed from: j */
    private String f8793j;

    /* renamed from: k */
    private String f8794k;

    /* renamed from: l */
    private int f8795l;

    /* renamed from: m */
    private boolean f8796m;

    /* renamed from: n */
    private boolean f8797n;

    /* renamed from: o */
    private String f8798o;

    /* renamed from: p */
    private String f8799p;

    /* renamed from: q */
    private String f8800q;

    /* renamed from: r */
    private String f8801r;

    /* renamed from: s */
    private String f8802s;

    /* renamed from: t */
    private int f8803t;

    /* renamed from: u */
    private int f8804u;

    /* renamed from: v */
    private int f8805v;

    /* renamed from: w */
    private int f8806w;

    /* renamed from: x */
    private JSONArray f8807x;

    /* renamed from: y */
    private Bundle f8808y;

    /* renamed from: z */
    private String f8809z;

    public static int getPosition(int i2) {
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return (i2 == 3 || i2 == 4 || i2 == 7 || i2 == 8) ? 5 : 3;
        }
        return 4;
    }

    private AdSlot() {
        this.f8796m = true;
        this.f8797n = false;
        this.f8803t = 0;
        this.f8804u = 0;
        this.f8805v = 0;
    }

    public void setUserData(String str) {
        this.f8802s = str;
    }

    public String getUserData() {
        return this.f8802s;
    }

    public String getCodeId() {
        return this.f8784a;
    }

    public boolean isAutoPlay() {
        return this.f8796m;
    }

    public boolean isExpressAd() {
        return this.f8797n;
    }

    public String getBidAdm() {
        return this.f8798o;
    }

    public int getImgAcceptedWidth() {
        return this.f8785b;
    }

    public int getImgAcceptedHeight() {
        return this.f8786c;
    }

    public float getExpressViewAcceptedWidth() {
        return this.f8787d;
    }

    public float getExpressViewAcceptedHeight() {
        return this.f8788e;
    }

    public boolean isSupportDeepLink() {
        return this.f8790g;
    }

    public int getAdCount() {
        return this.f8789f;
    }

    public void setAdCount(int i2) {
        this.f8789f = i2;
    }

    @Deprecated
    public String getRewardName() {
        return this.f8791h;
    }

    @Deprecated
    public int getRewardAmount() {
        return this.f8792i;
    }

    public String getMediaExtra() {
        return this.f8793j;
    }

    public String getUserID() {
        return this.f8794k;
    }

    public int getNativeAdType() {
        return this.f8795l;
    }

    public void setNativeAdType(int i2) {
        this.f8795l = i2;
    }

    public String getAdId() {
        return this.f8799p;
    }

    public String getCreativeId() {
        return this.f8800q;
    }

    public String getExt() {
        return this.f8801r;
    }

    public int getIsRotateBanner() {
        return this.f8803t;
    }

    public void setIsRotateBanner(int i2) {
        this.f8803t = i2;
    }

    public int getRotateTime() {
        return this.f8804u;
    }

    public void setRotateTime(int i2) {
        this.f8804u = i2;
    }

    public int getRotateOrder() {
        return this.f8805v;
    }

    public void setRotateOrder(int i2) {
        this.f8805v = i2;
    }

    public void setDurationSlotType(int i2) {
        this.f8806w = i2;
    }

    public int getDurationSlotType() {
        return this.f8806w;
    }

    public Map<String, Object> getRequestExtraMap() {
        return this.f8783A;
    }

    public JSONArray getBiddingTokens() {
        return this.f8807x;
    }

    public void setBiddingTokens(JSONArray jSONArray) {
        this.f8807x = jSONArray;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.f8808y;
    }

    public String getLinkId() {
        return this.f8809z;
    }

    public String toString() {
        return super.toString();
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.f8784a);
            jSONObject.put("mAdCount", this.f8789f);
            jSONObject.put("mIsAutoPlay", this.f8796m);
            jSONObject.put("mImgAcceptedWidth", this.f8785b);
            jSONObject.put("mImgAcceptedHeight", this.f8786c);
            jSONObject.put("mExpressViewAcceptedWidth", this.f8787d);
            jSONObject.put("mExpressViewAcceptedHeight", this.f8788e);
            jSONObject.put("mSupportDeepLink", this.f8790g);
            jSONObject.put("mRewardName", this.f8791h);
            jSONObject.put("mRewardAmount", this.f8792i);
            jSONObject.put("mMediaExtra", this.f8793j);
            jSONObject.put("mUserID", this.f8794k);
            jSONObject.put("mNativeAdType", this.f8795l);
            jSONObject.put("mIsExpressAd", this.f8797n);
            jSONObject.put("mAdId", this.f8799p);
            jSONObject.put("mCreativeId", this.f8800q);
            jSONObject.put("mExt", this.f8801r);
            jSONObject.put("mBidAdm", this.f8798o);
            jSONObject.put("mUserData", this.f8802s);
            jSONObject.put("mDurationSlotType", this.f8806w);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static AdSlot getSlot(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            int optInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            int optInt2 = jSONObject.optInt("mImgAcceptedHeight", DtbConstants.DEFAULT_PLAYER_WIDTH);
            double optDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double optDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            builder.setCodeId(jSONObject.optString("mCodeId", null));
            builder.setAdCount(jSONObject.optInt("mAdCount", 1));
            builder.setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay"));
            builder.setImageAcceptedSize(optInt, optInt2);
            builder.setExpressViewAcceptedSize(Double.valueOf(optDouble).floatValue(), Double.valueOf(optDouble2).floatValue());
            builder.setSupportDeepLink(jSONObject.optBoolean("mSupportDeepLink", false));
            builder.setRewardName(jSONObject.optString("mRewardName", null));
            builder.setRewardAmount(jSONObject.optInt("mRewardAmount"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra", null));
            builder.setUserID(jSONObject.optString("mUserID", null));
            builder.setNativeAdType(jSONObject.optInt("mNativeAdType"));
            builder.isExpressAd(jSONObject.optBoolean("mIsExpressAd"));
            builder.withBid(jSONObject.optString("mBidAdm"));
            builder.setAdId(jSONObject.optString("mAdId"));
            builder.setCreativeId(jSONObject.optString("mCreativeId"));
            builder.setExt(jSONObject.optString("mExt"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra"));
        } catch (Exception unused) {
        }
        AdSlot build = builder.build();
        build.setDurationSlotType(jSONObject.optInt("mDurationSlotType"));
        return build;
    }

    public static class Builder {

        /* renamed from: a */
        private String f8810a;

        /* renamed from: h */
        private String f8817h;

        /* renamed from: j */
        private int f8819j;

        /* renamed from: k */
        private float f8820k;

        /* renamed from: l */
        private float f8821l;

        /* renamed from: m */
        private boolean f8822m;

        /* renamed from: n */
        private String f8823n;

        /* renamed from: o */
        private String f8824o;

        /* renamed from: p */
        private String f8825p;

        /* renamed from: q */
        private String f8826q;

        /* renamed from: r */
        private String f8827r;

        /* renamed from: u */
        private Bundle f8830u;

        /* renamed from: v */
        private String f8831v;

        /* renamed from: w */
        private int f8832w;

        /* renamed from: b */
        private int f8811b = 640;

        /* renamed from: c */
        private int f8812c = DtbConstants.DEFAULT_PLAYER_WIDTH;

        /* renamed from: d */
        private final boolean f8813d = true;

        /* renamed from: e */
        private int f8814e = 1;

        /* renamed from: f */
        private final String f8815f = "";

        /* renamed from: g */
        private final int f8816g = 0;

        /* renamed from: i */
        private String f8818i = "defaultUser";

        /* renamed from: s */
        private boolean f8828s = true;

        /* renamed from: t */
        private Map<String, Object> f8829t = null;

        @Deprecated
        public Builder setRewardAmount(int i2) {
            return this;
        }

        @Deprecated
        public Builder setRewardName(String str) {
            return this;
        }

        @Deprecated
        public Builder setSupportDeepLink(boolean z) {
            return this;
        }

        public Builder setAdId(String str) {
            this.f8824o = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.f8825p = str;
            return this;
        }

        public Builder setExt(String str) {
            this.f8826q = str;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.f8828s = z;
            return this;
        }

        public Builder setCodeId(String str) {
            this.f8810a = str;
            return this;
        }

        public Builder isExpressAd(boolean z) {
            this.f8822m = z;
            return this;
        }

        public Builder setImageAcceptedSize(int i2, int i3) {
            this.f8811b = i2;
            this.f8812c = i3;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f2, float f3) {
            this.f8820k = f2;
            this.f8821l = f3;
            return this;
        }

        public Builder setDurationSlotType(int i2) {
            this.f8832w = i2;
            return this;
        }

        public Builder setAdCount(int i2) {
            if (i2 <= 0) {
                C2528l.m13482c(TTAdConstant.TAG, "setAdCount: adCount must greater than 0 ");
                i2 = 1;
            }
            if (i2 > 20) {
                C2528l.m13482c(TTAdConstant.TAG, "setAdCount: adCount must less than or equal to 20 ");
                i2 = 20;
            }
            this.f8814e = i2;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.f8817h = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.f8818i = str;
            return this;
        }

        public Builder setNativeAdType(int i2) {
            this.f8819j = i2;
            return this;
        }

        public Builder withBid(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (C2528l.m13488d()) {
                C2528l.m13482c("bidding", "AdSlot -> bidAdm=" + C1934b.m10683a(str));
            }
            this.f8823n = str;
            return this;
        }

        public Builder setUserData(String str) {
            this.f8827r = str;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> map) {
            this.f8829t = map;
            return this;
        }

        public Builder setNetworkExtrasBundle(Bundle bundle) {
            this.f8830u = bundle;
            return this;
        }

        public Builder setLinkId(String str) {
            this.f8831v = str;
            return this;
        }

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.f8784a = this.f8810a;
            adSlot.f8789f = this.f8814e;
            adSlot.f8790g = true;
            adSlot.f8785b = this.f8811b;
            adSlot.f8786c = this.f8812c;
            float f2 = this.f8820k;
            if (f2 <= 0.0f) {
                adSlot.f8787d = this.f8811b;
                adSlot.f8788e = this.f8812c;
            } else {
                adSlot.f8787d = f2;
                adSlot.f8788e = this.f8821l;
            }
            adSlot.f8791h = "";
            adSlot.f8792i = 0;
            adSlot.f8793j = this.f8817h;
            adSlot.f8794k = this.f8818i;
            adSlot.f8795l = this.f8819j;
            adSlot.f8796m = this.f8828s;
            adSlot.f8797n = this.f8822m;
            adSlot.f8798o = this.f8823n;
            adSlot.f8799p = this.f8824o;
            adSlot.f8800q = this.f8825p;
            adSlot.f8801r = this.f8826q;
            adSlot.f8802s = this.f8827r;
            adSlot.f8783A = this.f8829t;
            Bundle bundle = this.f8830u;
            if (bundle == null) {
                bundle = new Bundle();
            }
            adSlot.f8808y = bundle;
            adSlot.f8809z = this.f8831v;
            adSlot.f8806w = this.f8832w;
            return adSlot;
        }
    }
}
