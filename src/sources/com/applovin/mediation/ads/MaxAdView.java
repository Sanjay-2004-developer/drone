package com.applovin.mediation.ads;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.mediation.ads.AbstractC1558a;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.sdk.utils.C1794c;
import com.applovin.impl.sdk.utils.C1813v;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.sdk.AppLovinSdk;

/* loaded from: classes.dex */
public class MaxAdView extends RelativeLayout {
    private MaxAdViewImpl aYs;
    private View aYt;
    private int aYu;

    public MaxAdView(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public MaxAdView(String str, AppLovinSdk appLovinSdk, Context context) {
        this(str, C1794c.m9622T(context), appLovinSdk, context);
    }

    public MaxAdView(String str, MaxAdFormat maxAdFormat, Context context) {
        this(str, maxAdFormat, AppLovinSdk.getInstance(context), context);
    }

    public MaxAdView(String str, MaxAdFormat maxAdFormat, AppLovinSdk appLovinSdk, Context context) {
        super(context.getApplicationContext());
        AbstractC1558a.logApiCall("MaxAdView", "MaxAdView(adUnitId=" + str + ", adFormat=" + maxAdFormat + ", sdk=" + appLovinSdk + ")");
        m10061a(str, maxAdFormat, 49, appLovinSdk, context);
    }

    public void setListener(MaxAdViewAdListener maxAdViewAdListener) {
        this.aYs.logApiCall("setListener(listener=" + maxAdViewAdListener + ")");
        this.aYs.setListener(maxAdViewAdListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.aYs.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.aYs.setRevenueListener(maxAdRevenueListener);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.aYs.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.aYs.setRequestListener(maxAdRequestListener);
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.aYs.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.aYs.setAdReviewListener(maxAdReviewListener);
    }

    public void loadAd() {
        this.aYs.logApiCall("loadAd()");
        this.aYs.loadAd();
    }

    public void startAutoRefresh() {
        this.aYs.logApiCall("startAutoRefresh()");
        this.aYs.startAutoRefresh();
    }

    public void stopAutoRefresh() {
        this.aYs.logApiCall("stopAutoRefresh()");
        this.aYs.stopAutoRefresh();
    }

    public void setPlacement(String str) {
        this.aYs.logApiCall("setPlacement(placement=" + str + ")");
        this.aYs.setPlacement(str);
    }

    public String getPlacement() {
        this.aYs.logApiCall("getPlacement()");
        return this.aYs.getPlacement();
    }

    public String getAdUnitId() {
        return this.aYs.getAdUnitId();
    }

    public MaxAdFormat getAdFormat() {
        return this.aYs.getAdFormat();
    }

    public void destroy() {
        this.aYs.logApiCall("destroy()");
        this.aYs.destroy();
    }

    public void setExtraParameter(String str, String str2) {
        this.aYs.logApiCall("setExtraParameter(key=" + str + ", value=" + str2 + ")");
        this.aYs.setExtraParameter(str, str2);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.aYs.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.aYs.setLocalExtraParameter(str, obj);
    }

    public void setCustomData(String str) {
        this.aYs.logApiCall("setCustomData(value=" + str + ")");
        this.aYs.setCustomData(str);
    }

    public MaxAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaxAdView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        MaxAdFormat m9622T;
        String m9624a = C1794c.m9624a(context, attributeSet, AppLovinAdView.NAMESPACE, "adUnitId");
        String m9624a2 = C1794c.m9624a(context, attributeSet, AppLovinAdView.NAMESPACE, "adFormat");
        if (StringUtils.isValidString(m9624a2)) {
            m9622T = MaxAdFormat.formatFromString(m9624a2);
        } else {
            m9622T = C1794c.m9622T(context);
        }
        MaxAdFormat maxAdFormat = m9622T;
        int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 49);
        if (m9624a == null) {
            throw new IllegalArgumentException("No ad unit ID specified");
        }
        if (TextUtils.isEmpty(m9624a)) {
            throw new IllegalArgumentException("Empty ad unit ID specified");
        }
        if (isInEditMode()) {
            m10062ao(context);
        } else {
            m10061a(m9624a, maxAdFormat, attributeIntValue, AppLovinSdk.getInstance(context), context);
        }
    }

    /* renamed from: a */
    private void m10061a(String str, MaxAdFormat maxAdFormat, int i2, AppLovinSdk appLovinSdk, Context context) {
        View view = new View(context.getApplicationContext());
        this.aYt = view;
        view.setBackgroundColor(0);
        addView(this.aYt);
        this.aYt.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.aYu = getVisibility();
        this.aYs = new MaxAdViewImpl(str.trim(), maxAdFormat, this, this.aYt, appLovinSdk.m10095a(), context);
        setGravity(i2);
        if (getBackground() instanceof ColorDrawable) {
            setBackgroundColor(((ColorDrawable) getBackground()).getColor());
        }
        super.setBackgroundColor(0);
    }

    /* renamed from: ao */
    private void m10062ao(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        TextView textView = new TextView(context);
        textView.setBackgroundColor(Color.rgb(220, 220, 220));
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setText("AppLovin MAX Ad");
        textView.setGravity(17);
        addView(textView, i2, i3);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        this.aYs.logApiCall("setBackgroundColor(color=" + i2 + ")");
        MaxAdViewImpl maxAdViewImpl = this.aYs;
        if (maxAdViewImpl != null) {
            maxAdViewImpl.setPublisherBackgroundColor(i2);
        }
        View view = this.aYt;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
    }

    @Override // android.view.View
    public void setAlpha(float f2) {
        this.aYs.logApiCall("setAlpha(alpha=" + f2 + ")");
        View view = this.aYt;
        if (view != null) {
            view.setAlpha(f2);
        }
    }

    @Override // android.view.View
    public String toString() {
        MaxAdViewImpl maxAdViewImpl = this.aYs;
        return maxAdViewImpl != null ? maxAdViewImpl.toString() : "MaxAdView";
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (isInEditMode()) {
            return;
        }
        this.aYs.logApiCall("onWindowVisibilityChanged(visibility=" + i2 + ")");
        if (this.aYs != null && C1813v.m9974T(this.aYu, i2)) {
            this.aYs.onWindowVisibilityChanged(i2);
        }
        this.aYu = i2;
    }
}
