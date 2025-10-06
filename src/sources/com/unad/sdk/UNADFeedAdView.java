package com.unad.sdk;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.unad.sdk.feed.NativeTemplateStyle;
import com.unad.sdk.feed.TemplateView;
import java.util.Arrays;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;

/* loaded from: classes4.dex */
public class UNADFeedAdView extends FrameLayout {

    /* renamed from: a */
    private Context f24852a;

    /* renamed from: b */
    private String f24853b;

    /* renamed from: c */
    private View f24854c;

    /* renamed from: d */
    private NativeAd f24855d;

    /* renamed from: e */
    LayoutInflater f24856e;

    /* renamed from: f */
    private FrameLayout f24857f;

    /* renamed from: g */
    private boolean f24858g;

    /* renamed from: h */
    private sg.bigo.ads.api.NativeAd f24859h;

    /* renamed from: com.unad.sdk.UNADFeedAdView$a */
    class C8655a extends VideoController.VideoLifecycleCallbacks {
        C8655a(UNADFeedAdView uNADFeedAdView) {
        }

        @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
        public void onVideoEnd() {
            super.onVideoEnd();
        }
    }

    public UNADFeedAdView(Context context, View view) {
        super(context);
        this.f24856e = null;
        this.f24857f = null;
        this.f24852a = context;
        this.f24854c = view;
        m29139a(context);
    }

    /* renamed from: a */
    private void m29139a(Context context) {
        this.f24852a = context;
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f24856e = layoutInflater;
        FrameLayout frameLayout = (FrameLayout) layoutInflater.inflate(C8638R.layout.unad_feed_view, (ViewGroup) this, true);
        this.f24857f = frameLayout;
        frameLayout.removeAllViews();
    }

    public void destroy() {
        NativeAd nativeAd = this.f24855d;
        if (nativeAd != null) {
            nativeAd.destroy();
        }
        sg.bigo.ads.api.NativeAd nativeAd2 = this.f24859h;
        if (nativeAd2 != null) {
            nativeAd2.destroy();
        }
    }

    public NativeAd getAdmobNative() {
        return this.f24855d;
    }

    public void render(NativeAdView nativeAdView) {
        if (!this.f24858g || this.f24855d == null || nativeAdView == null) {
            return;
        }
        this.f24857f.removeAllViews();
        this.f24857f.addView(nativeAdView);
    }

    protected void setGoogleNativeAd(NativeAd nativeAd) {
        this.f24855d = nativeAd;
    }

    protected void setView(View view) {
        this.f24857f.removeAllViews();
        this.f24857f.addView(view);
    }

    public void render() {
        try {
            if (!this.f24858g || this.f24855d == null) {
                if (this.f24855d != null) {
                    NativeTemplateStyle build = new NativeTemplateStyle.Builder().withMainBackgroundColor(new ColorDrawable(getResources().getColor(C8638R.color.gnt_white))).build();
                    if (!"imageLeft".equals(this.f24853b) && !"imageRight".equals(this.f24853b)) {
                        NativeAdView nativeAdView = (NativeAdView) LayoutInflater.from(this.f24852a).inflate(C8638R.layout.unad_native_ad_unified, (ViewGroup) null);
                        m29140a(this.f24855d, nativeAdView);
                        this.f24857f.removeAllViews();
                        this.f24857f.addView(nativeAdView);
                        return;
                    }
                    TemplateView templateView = (TemplateView) LayoutInflater.from(this.f24852a).inflate(C8638R.layout.unad_feed_model_small, (ViewGroup) null);
                    templateView.setStyles(build);
                    this.f24857f.removeAllViews();
                    this.f24857f.addView(templateView);
                    templateView.setNativeAd(this.f24855d);
                    return;
                }
                sg.bigo.ads.api.NativeAd nativeAd = this.f24859h;
                if (nativeAd != null) {
                    View m29138a = m29138a(nativeAd, LayoutInflater.from(this.f24852a));
                    this.f24857f.removeAllViews();
                    this.f24857f.addView(m29138a);
                } else if (this.f24854c != null) {
                    this.f24857f.removeAllViews();
                    this.f24857f.addView(this.f24854c);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private View m29138a(sg.bigo.ads.api.NativeAd nativeAd, LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(C8638R.layout.unad_feed_bigo_view, (ViewGroup) null);
        FrameLayout frameLayout = (FrameLayout) inflate.findViewById(C8638R.id.native_ad_view);
        MediaView mediaView = (MediaView) inflate.findViewById(C8638R.id.native_media_view);
        ImageView imageView = (ImageView) inflate.findViewById(C8638R.id.native_icon_view);
        AdOptionsView adOptionsView = (AdOptionsView) inflate.findViewById(C8638R.id.native_option_view);
        TextView textView = (TextView) inflate.findViewById(C8638R.id.native_title);
        textView.setTag(2);
        textView.setText(nativeAd.getTitle());
        TextView textView2 = (TextView) inflate.findViewById(C8638R.id.native_description);
        textView2.setTag(6);
        textView2.setText(nativeAd.getDescription());
        Button button = (Button) inflate.findViewById(C8638R.id.native_cta);
        button.setTag(7);
        button.setText(nativeAd.getCallToAction());
        TextView textView3 = (TextView) inflate.findViewById(C8638R.id.native_warning);
        textView3.setTag(8);
        textView3.setText(nativeAd.getWarning());
        nativeAd.registerViewForInteraction(frameLayout, mediaView, imageView, adOptionsView, Arrays.asList(textView, textView2, button));
        if (nativeAd.getCreativeType() == NativeAd.CreativeType.VIDEO) {
            nativeAd.getVideoController();
        }
        return inflate;
    }

    public UNADFeedAdView(Context context, sg.bigo.ads.api.NativeAd nativeAd, String str) {
        super(context);
        this.f24856e = null;
        this.f24857f = null;
        this.f24859h = nativeAd;
        this.f24852a = context;
        this.f24853b = str;
        m29139a(context);
    }

    /* renamed from: a */
    private void m29140a(com.google.android.gms.ads.nativead.NativeAd nativeAd, NativeAdView nativeAdView) {
        nativeAdView.setMediaView((com.google.android.gms.ads.nativead.MediaView) nativeAdView.findViewById(C8638R.id.ad_media));
        nativeAdView.setHeadlineView(nativeAdView.findViewById(C8638R.id.ad_headline));
        nativeAdView.setBodyView(nativeAdView.findViewById(C8638R.id.ad_body));
        nativeAdView.setCallToActionView(nativeAdView.findViewById(C8638R.id.ad_call_to_action));
        nativeAdView.setIconView(nativeAdView.findViewById(C8638R.id.ad_app_icon));
        nativeAdView.setPriceView(nativeAdView.findViewById(C8638R.id.ad_price));
        nativeAdView.setStarRatingView(nativeAdView.findViewById(C8638R.id.ad_stars));
        nativeAdView.setStoreView(nativeAdView.findViewById(C8638R.id.ad_store));
        nativeAdView.setAdvertiserView(nativeAdView.findViewById(C8638R.id.ad_advertiser));
        ((TextView) nativeAdView.getHeadlineView()).setText(nativeAd.getHeadline());
        nativeAdView.getMediaView().setMediaContent(nativeAd.getMediaContent());
        if (nativeAd.getBody() == null) {
            nativeAdView.getBodyView().setVisibility(4);
        } else {
            nativeAdView.getBodyView().setVisibility(0);
            ((TextView) nativeAdView.getBodyView()).setText(nativeAd.getBody());
        }
        if (nativeAd.getCallToAction() == null) {
            nativeAdView.getCallToActionView().setVisibility(4);
        } else {
            nativeAdView.getCallToActionView().setVisibility(0);
            ((Button) nativeAdView.getCallToActionView()).setText(nativeAd.getCallToAction());
        }
        if (nativeAd.getIcon() == null) {
            nativeAdView.getIconView().setVisibility(8);
        } else {
            ((ImageView) nativeAdView.getIconView()).setImageDrawable(nativeAd.getIcon().getDrawable());
            nativeAdView.getIconView().setVisibility(0);
        }
        if (nativeAd.getPrice() == null) {
            nativeAdView.getPriceView().setVisibility(4);
        } else {
            nativeAdView.getPriceView().setVisibility(0);
            ((TextView) nativeAdView.getPriceView()).setText(nativeAd.getPrice());
        }
        if (nativeAd.getStore() == null) {
            nativeAdView.getStoreView().setVisibility(4);
        } else {
            nativeAdView.getStoreView().setVisibility(0);
            ((TextView) nativeAdView.getStoreView()).setText(nativeAd.getStore());
        }
        if (nativeAd.getStarRating() == null) {
            nativeAdView.getStarRatingView().setVisibility(4);
        } else {
            ((RatingBar) nativeAdView.getStarRatingView()).setRating(nativeAd.getStarRating().floatValue());
            nativeAdView.getStarRatingView().setVisibility(0);
        }
        if (nativeAd.getAdvertiser() == null) {
            nativeAdView.getAdvertiserView().setVisibility(4);
        } else {
            ((TextView) nativeAdView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
            nativeAdView.getAdvertiserView().setVisibility(0);
        }
        nativeAdView.setNativeAd(nativeAd);
        VideoController videoController = nativeAd.getMediaContent().getVideoController();
        if (videoController.hasVideoContent()) {
            videoController.setVideoLifecycleCallbacks(new C8655a(this));
        }
    }

    public UNADFeedAdView(Context context, com.google.android.gms.ads.nativead.NativeAd nativeAd, String str, boolean z) {
        super(context);
        this.f24856e = null;
        this.f24857f = null;
        this.f24855d = nativeAd;
        this.f24852a = context;
        this.f24853b = str;
        this.f24858g = z;
        m29139a(context);
    }
}
