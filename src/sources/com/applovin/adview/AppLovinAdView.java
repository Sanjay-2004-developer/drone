package com.applovin.adview;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.applovin.impl.adview.C1496b;
import com.applovin.impl.sdk.C1820x;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public class AppLovinAdView extends RelativeLayout {
    public static final String NAMESPACE = "http://schemas.applovin.com/android/1.0";

    /* renamed from: n */
    private C1496b f1536n;

    public AppLovinAdView(AppLovinAdSize appLovinAdSize, Context context) {
        this(appLovinAdSize, (String) null, context);
    }

    public AppLovinAdView(AppLovinAdSize appLovinAdSize, String str, Context context) {
        super(context);
        m2204a(appLovinAdSize, str, null, context, null);
    }

    public AppLovinAdView(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, Context context) {
        this(appLovinSdk, appLovinAdSize, null, context);
    }

    public AppLovinAdView(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, String str, Context context) {
        super(context.getApplicationContext());
        m2204a(appLovinAdSize, str, appLovinSdk, context, null);
    }

    public AppLovinAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppLovinAdView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m2204a(null, null, null, context, attributeSet);
    }

    public void loadNextAd() {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.loadNextAd();
        } else {
            C1820x.m10020E("AppLovinSdk", "Unable to load next ad: AppLovinAdView is not initialized.");
        }
    }

    public void setExtraInfo(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.setExtraInfo(str, obj);
        }
    }

    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.setAdLoadListener(appLovinAdLoadListener);
        }
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.setAdDisplayListener(appLovinAdDisplayListener);
        }
    }

    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.setAdClickListener(appLovinAdClickListener);
        }
    }

    public void setAdViewEventListener(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.setAdViewEventListener(appLovinAdViewEventListener);
        }
    }

    public void renderAd(AppLovinAd appLovinAd) {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.renderAd(appLovinAd);
        }
    }

    public AppLovinAdSize getSize() {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            return c1496b.getSize();
        }
        return null;
    }

    public String getZoneId() {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            return c1496b.getZoneId();
        }
        return null;
    }

    public void pause() {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.pause();
        }
    }

    public void resume() {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.resume();
        }
    }

    public void destroy() {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.destroy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.onAttachedToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        C1496b c1496b = this.f1536n;
        if (c1496b != null) {
            c1496b.onDetachedFromWindow();
        }
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    private void m2204a(AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, Context context, AttributeSet attributeSet) {
        if (!isInEditMode()) {
            C1496b c1496b = new C1496b();
            this.f1536n = c1496b;
            c1496b.m6963a(this, context, appLovinAdSize, str, appLovinSdk, attributeSet);
            return;
        }
        m2203a(attributeSet, context);
    }

    /* renamed from: a */
    private void m2203a(AttributeSet attributeSet, Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int applyDimension = (int) TypedValue.applyDimension(1, 50.0f, displayMetrics);
        TextView textView = new TextView(context);
        textView.setBackgroundColor(Color.rgb(220, 220, 220));
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setText("AppLovin Ad");
        textView.setGravity(17);
        addView(textView, i2, applyDimension);
    }

    public C1496b getController() {
        return this.f1536n;
    }

    @Override // android.view.View
    public String toString() {
        return "AppLovinAdView{zoneId='" + getZoneId() + "\", size=" + getSize() + AbstractJsonLexerKt.END_OBJ;
    }
}
