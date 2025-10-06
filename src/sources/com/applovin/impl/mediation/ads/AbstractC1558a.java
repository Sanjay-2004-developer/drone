package com.applovin.impl.mediation.ads;

import android.app.Activity;
import com.amazon.aps.ads.ApsConstants;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1805n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.mediation.ads.a */
/* loaded from: classes.dex */
public abstract class AbstractC1558a {
    protected final MaxAdFormat adFormat;
    protected MaxAdListener adListener;
    protected MaxAdReviewListener adReviewListener;
    protected final String adUnitId;
    protected MaxAdExpirationListener expirationListener;
    protected final C1820x logger;
    protected MaxAdRequestListener requestListener;
    protected MaxAdRevenueListener revenueListener;
    protected final C1760n sdk;
    protected final String tag;
    protected final Map<String, Object> localExtraParameters = Collections.synchronizedMap(new HashMap());
    protected final Map<String, Object> extraParameters = Collections.synchronizedMap(new HashMap());

    /* renamed from: com.applovin.impl.mediation.ads.a$a */
    public interface a extends MaxAdListener, MaxAdRequestListener, MaxAdRevenueListener {
    }

    protected AbstractC1558a(String str, MaxAdFormat maxAdFormat, String str2, C1760n c1760n) {
        this.adUnitId = str;
        this.adFormat = maxAdFormat;
        this.sdk = c1760n;
        this.tag = str2;
        this.logger = c1760n.m9105BN();
    }

    public void setListener(MaxAdListener maxAdListener) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Setting listener: " + maxAdListener);
        }
        this.adListener = maxAdListener;
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Setting request listener: " + maxAdRequestListener);
        }
        this.requestListener = maxAdRequestListener;
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Setting revenue listener: " + maxAdRevenueListener);
        }
        this.revenueListener = maxAdRevenueListener;
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Setting expiration listener: " + maxAdExpirationListener);
        }
        this.expirationListener = maxAdExpirationListener;
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Setting Ad Review creative id listener: " + maxAdReviewListener);
        }
        this.adReviewListener = maxAdReviewListener;
    }

    public void setExtraParameter(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        if (AbstractC1812u.m9946b(C1760n.getApplicationContext(), this.sdk) && (ApsConstants.AMAZON_SUCCESS_RESPONSE.equals(str) || ApsConstants.AMAZON_ERROR_RESPONSE.equals(str))) {
            throw new IllegalArgumentException("`setExtraParameter()` is an incorrect method for passing `amazon_ad_response` or `amazon_ad_error`. Please use the following method: `setLocalExtraParameter()`. Also note that this exception occurs in development builds only.");
        }
        if (this.adFormat.isAdViewAd() && "ad_refresh_seconds".equals(str) && StringUtils.isValidString(str2)) {
            int parseInt = Integer.parseInt(str2);
            if (parseInt > TimeUnit.MINUTES.toSeconds(2L)) {
                C1820x.m10024H(this.tag, "Attempting to set extra parameter \"ad_refresh_seconds\" to over 2 minutes (" + parseInt + "s) - this will be ignored");
            }
        }
        this.extraParameters.put(str, str2);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        if (obj instanceof Activity) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Ignoring setting local extra parameter to Activity instance - please pass a WeakReference of it instead!");
            }
        } else {
            if (ApsConstants.AMAZON_SUCCESS_RESPONSE.equals(str) || ApsConstants.AMAZON_ERROR_RESPONSE.equals(str)) {
                setExtraParameter("is_amazon_integration", Boolean.toString(true));
            }
            this.localExtraParameters.put(str, obj);
        }
    }

    public String getAdUnitId() {
        return this.adUnitId;
    }

    /* renamed from: g */
    void m7389g(AbstractC1561a abstractC1561a) {
        C1805n c1805n = new C1805n();
        c1805n.m9808Lo().m9813dz("MAX Ad").m9817n(abstractC1561a).m9808Lo();
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, c1805n.toString());
        }
    }

    public void logApiCall(String str) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, str);
        }
    }

    public static void logApiCall(String str, String str2) {
        if (C1760n.aAC != null) {
            C1760n.aAC.m9105BN();
            if (C1820x.m10022Fn()) {
                C1760n.aAC.m9105BN().m10033f(str, str2);
            }
        }
    }

    protected void destroy() {
        this.localExtraParameters.clear();
        this.adListener = null;
        this.revenueListener = null;
        this.requestListener = null;
        this.expirationListener = null;
        this.adReviewListener = null;
    }
}
