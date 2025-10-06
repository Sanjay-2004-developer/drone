package com.unad.sdk.feed;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.unad.sdk.C8638R;

/* loaded from: classes4.dex */
public class TemplateView extends FrameLayout {

    /* renamed from: a */
    private int f24991a;

    /* renamed from: b */
    private NativeTemplateStyle f24992b;

    /* renamed from: c */
    private NativeAdView f24993c;

    /* renamed from: d */
    private TextView f24994d;

    /* renamed from: e */
    private TextView f24995e;

    /* renamed from: f */
    private RatingBar f24996f;

    /* renamed from: g */
    private TextView f24997g;

    /* renamed from: h */
    private ImageView f24998h;

    /* renamed from: i */
    private MediaView f24999i;

    /* renamed from: j */
    private Button f25000j;

    /* renamed from: k */
    private ConstraintLayout f25001k;

    public TemplateView(Context context) {
        super(context);
    }

    /* renamed from: a */
    private void m29217a() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        Button button;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        Button button2;
        Button button3;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        Button button4;
        TextView textView10;
        TextView textView11;
        TextView textView12;
        ColorDrawable mainBackgroundColor = this.f24992b.getMainBackgroundColor();
        if (mainBackgroundColor != null) {
            this.f25001k.setBackground(mainBackgroundColor);
            TextView textView13 = this.f24994d;
            if (textView13 != null) {
                textView13.setBackground(mainBackgroundColor);
            }
            TextView textView14 = this.f24995e;
            if (textView14 != null) {
                textView14.setBackground(mainBackgroundColor);
            }
            TextView textView15 = this.f24997g;
            if (textView15 != null) {
                textView15.setBackground(mainBackgroundColor);
            }
        }
        Typeface primaryTextTypeface = this.f24992b.getPrimaryTextTypeface();
        if (primaryTextTypeface != null && (textView12 = this.f24994d) != null) {
            textView12.setTypeface(primaryTextTypeface);
        }
        Typeface secondaryTextTypeface = this.f24992b.getSecondaryTextTypeface();
        if (secondaryTextTypeface != null && (textView11 = this.f24995e) != null) {
            textView11.setTypeface(secondaryTextTypeface);
        }
        Typeface tertiaryTextTypeface = this.f24992b.getTertiaryTextTypeface();
        if (tertiaryTextTypeface != null && (textView10 = this.f24997g) != null) {
            textView10.setTypeface(tertiaryTextTypeface);
        }
        Typeface callToActionTextTypeface = this.f24992b.getCallToActionTextTypeface();
        if (callToActionTextTypeface != null && (button4 = this.f25000j) != null) {
            button4.setTypeface(callToActionTextTypeface);
        }
        int primaryTextTypefaceColor = this.f24992b.getPrimaryTextTypefaceColor();
        if (primaryTextTypefaceColor > 0 && (textView9 = this.f24994d) != null) {
            textView9.setTextColor(primaryTextTypefaceColor);
        }
        int secondaryTextTypefaceColor = this.f24992b.getSecondaryTextTypefaceColor();
        if (secondaryTextTypefaceColor > 0 && (textView8 = this.f24995e) != null) {
            textView8.setTextColor(secondaryTextTypefaceColor);
        }
        int tertiaryTextTypefaceColor = this.f24992b.getTertiaryTextTypefaceColor();
        if (tertiaryTextTypefaceColor > 0 && (textView7 = this.f24997g) != null) {
            textView7.setTextColor(tertiaryTextTypefaceColor);
        }
        int callToActionTypefaceColor = this.f24992b.getCallToActionTypefaceColor();
        if (callToActionTypefaceColor > 0 && (button3 = this.f25000j) != null) {
            button3.setTextColor(callToActionTypefaceColor);
        }
        float callToActionTextSize = this.f24992b.getCallToActionTextSize();
        if (callToActionTextSize > 0.0f && (button2 = this.f25000j) != null) {
            button2.setTextSize(callToActionTextSize);
        }
        float primaryTextSize = this.f24992b.getPrimaryTextSize();
        if (primaryTextSize > 0.0f && (textView6 = this.f24994d) != null) {
            textView6.setTextSize(primaryTextSize);
        }
        float secondaryTextSize = this.f24992b.getSecondaryTextSize();
        if (secondaryTextSize > 0.0f && (textView5 = this.f24995e) != null) {
            textView5.setTextSize(secondaryTextSize);
        }
        float tertiaryTextSize = this.f24992b.getTertiaryTextSize();
        if (tertiaryTextSize > 0.0f && (textView4 = this.f24997g) != null) {
            textView4.setTextSize(tertiaryTextSize);
        }
        ColorDrawable callToActionBackgroundColor = this.f24992b.getCallToActionBackgroundColor();
        if (callToActionBackgroundColor != null && (button = this.f25000j) != null) {
            button.setBackground(callToActionBackgroundColor);
        }
        ColorDrawable primaryTextBackgroundColor = this.f24992b.getPrimaryTextBackgroundColor();
        if (primaryTextBackgroundColor != null && (textView3 = this.f24994d) != null) {
            textView3.setBackground(primaryTextBackgroundColor);
        }
        ColorDrawable secondaryTextBackgroundColor = this.f24992b.getSecondaryTextBackgroundColor();
        if (secondaryTextBackgroundColor != null && (textView2 = this.f24995e) != null) {
            textView2.setBackground(secondaryTextBackgroundColor);
        }
        ColorDrawable tertiaryTextBackgroundColor = this.f24992b.getTertiaryTextBackgroundColor();
        if (tertiaryTextBackgroundColor != null && (textView = this.f24997g) != null) {
            textView.setBackground(tertiaryTextBackgroundColor);
        }
        invalidate();
        requestLayout();
    }

    public NativeAdView getNativeAdView() {
        return this.f24993c;
    }

    public String getTemplateTypeName() {
        int i2 = this.f24991a;
        return i2 == C8638R.layout.unad_medium_template_view ? "medium_template" : i2 == C8638R.layout.unad_small_template_view ? "small_template" : "";
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f24993c = (NativeAdView) findViewById(C8638R.id.native_ad_view);
        this.f24994d = (TextView) findViewById(C8638R.id.primary);
        this.f24995e = (TextView) findViewById(C8638R.id.secondary);
        this.f24997g = (TextView) findViewById(C8638R.id.body);
        RatingBar ratingBar = (RatingBar) findViewById(C8638R.id.rating_bar);
        this.f24996f = ratingBar;
        ratingBar.setEnabled(false);
        this.f25000j = (Button) findViewById(C8638R.id.cta);
        this.f24998h = (ImageView) findViewById(C8638R.id.icon);
        this.f24999i = (MediaView) findViewById(C8638R.id.media_view);
        this.f25001k = (ConstraintLayout) findViewById(C8638R.id.background);
    }

    public void setNativeAd(NativeAd nativeAd) {
        String store = nativeAd.getStore();
        String advertiser = nativeAd.getAdvertiser();
        String headline = nativeAd.getHeadline();
        String body = nativeAd.getBody();
        String callToAction = nativeAd.getCallToAction();
        Double starRating = nativeAd.getStarRating();
        NativeAd.Image icon = nativeAd.getIcon();
        this.f24993c.setCallToActionView(this.f25000j);
        this.f24993c.setHeadlineView(this.f24994d);
        this.f24993c.setMediaView(this.f24999i);
        this.f24995e.setVisibility(0);
        if (m29219a(nativeAd)) {
            this.f24993c.setStoreView(this.f24995e);
        } else if (TextUtils.isEmpty(advertiser)) {
            store = "";
        } else {
            this.f24993c.setAdvertiserView(this.f24995e);
            store = advertiser;
        }
        this.f24994d.setText(headline);
        this.f25000j.setText(callToAction);
        if (starRating == null || starRating.doubleValue() <= 0.0d) {
            this.f24995e.setText(store);
            this.f24995e.setVisibility(0);
            this.f24996f.setVisibility(8);
        } else {
            this.f24995e.setVisibility(8);
            this.f24996f.setVisibility(0);
            this.f24996f.setRating(starRating.floatValue());
            this.f24993c.setStarRatingView(this.f24996f);
        }
        if (icon != null) {
            this.f24998h.setVisibility(0);
            this.f24998h.setImageDrawable(icon.getDrawable());
        } else {
            this.f24998h.setVisibility(8);
        }
        TextView textView = this.f24997g;
        if (textView != null) {
            textView.setText(body);
            this.f24993c.setBodyView(this.f24997g);
        }
        this.f24993c.setNativeAd(nativeAd);
    }

    public void setStyles(NativeTemplateStyle nativeTemplateStyle) {
        this.f24992b = nativeTemplateStyle;
        m29217a();
    }

    public TemplateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m29218a(context, attributeSet);
    }

    public TemplateView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m29218a(context, attributeSet);
    }

    public TemplateView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        m29218a(context, attributeSet);
    }

    /* renamed from: a */
    private boolean m29219a(NativeAd nativeAd) {
        return !TextUtils.isEmpty(nativeAd.getStore()) && TextUtils.isEmpty(nativeAd.getAdvertiser());
    }

    /* renamed from: a */
    private void m29218a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C8638R.styleable.TemplateView, 0, 0);
        try {
            this.f24991a = obtainStyledAttributes.getResourceId(C8638R.styleable.TemplateView_gnt_template_type, C8638R.layout.unad_medium_template_view);
            obtainStyledAttributes.recycle();
            ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(this.f24991a, this);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
