package com.amazon.aps.ads.activity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.content.res.AppCompatResources;
import com.amazon.aps.ads.ApsAdView;
import com.amazon.aps.ads.ApsLog;
import com.amazon.aps.ads.C0729R;
import com.amazon.aps.ads.util.ApsAdExtensionsKt;
import com.amazon.aps.ads.util.ApsMraidCloseButtonListener;
import com.amazon.aps.ads.util.ApsMraidHandler;
import com.amazon.aps.shared.APSAnalytics;
import com.amazon.aps.shared.analytics.APSEventSeverity;
import com.amazon.aps.shared.analytics.APSEventType;
import com.amazon.device.ads.DTBAdMRAIDController;
import com.amazon.device.ads.DTBAdUtil;
import com.amazon.device.ads.DTBMRAIDCloseButtonListener;
import com.amazon.device.ads.DtbOmSdkSessionManager;
import com.iab.omid.library.amazon.adsession.FriendlyObstructionPurpose;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ApsInterstitialActivity.kt */
@Metadata(m29323d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010\u001bJ\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\u0012\u0010\u001e\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020\u0017H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0004\u0018\u00010\t8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, m29324d2 = {"Lcom/amazon/aps/ads/activity/ApsInterstitialActivity;", "Landroid/app/Activity;", "Lcom/amazon/aps/ads/util/ApsMraidCloseButtonListener;", "()V", "TAG", "", "apsAdView", "Lcom/amazon/aps/ads/ApsAdView;", "closeIndicatorRegion", "Landroid/widget/LinearLayout;", "getCloseIndicatorRegion", "()Landroid/widget/LinearLayout;", "setCloseIndicatorRegion", "(Landroid/widget/LinearLayout;)V", "imageParams", "Landroid/widget/LinearLayout$LayoutParams;", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "imageView$delegate", "Lkotlin/Lazy;", "attachWebView", "", "cleanAndFinishAdView", "getUseCustomClose", "", "()Ljava/lang/Boolean;", "handleApsAdView", "initActivity", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "prepareCloseButtonRegion", "useCustomButtonUpdated", "Companion", "DTBAndroidSDK_release"}, m29325k = 1, m29326mv = {1, 6, 0}, m29328xi = 48)
/* loaded from: classes.dex */
public class ApsInterstitialActivity extends Activity implements ApsMraidCloseButtonListener {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static ApsAdView adViewRef;
    private final String TAG = "ApsInterstitialActivity";
    private ApsAdView apsAdView;
    private LinearLayout closeIndicatorRegion;
    private final LinearLayout.LayoutParams imageParams;

    /* renamed from: imageView$delegate, reason: from kotlin metadata */
    private final Lazy imageView;

    public ApsInterstitialActivity() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DTBAdUtil.sizeToDevicePixels(24), DTBAdUtil.sizeToDevicePixels(24));
        layoutParams.setMargins(DTBAdUtil.sizeToDevicePixels(14), DTBAdUtil.sizeToDevicePixels(14), 0, 0);
        this.imageParams = layoutParams;
        this.imageView = LazyKt.lazy(new Function0<ImageView>() { // from class: com.amazon.aps.ads.activity.ApsInterstitialActivity$imageView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                ImageView imageView = new ImageView(ApsInterstitialActivity.this);
                imageView.setImageDrawable(AppCompatResources.getDrawable(ApsInterstitialActivity.this, C0729R.drawable.mraid_close));
                return imageView;
            }
        });
    }

    private final ImageView getImageView() {
        return (ImageView) this.imageView.getValue();
    }

    public final void setCloseIndicatorRegion(LinearLayout linearLayout) {
        this.closeIndicatorRegion = linearLayout;
    }

    public final LinearLayout getCloseIndicatorRegion() {
        return (LinearLayout) findViewById(C0729R.id.mraid_close_indicator);
    }

    private final void handleApsAdView(ApsAdView apsAdView) {
        try {
            ApsLog.m1096d(this.TAG, "Received the ApsAdView from the live data");
            if (apsAdView == null) {
                return;
            }
            this.apsAdView = apsAdView;
            adViewRef = null;
            attachWebView();
        } catch (RuntimeException e2) {
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Error rendering the ApsInterstitial activity ApsAdView", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            initActivity();
            ApsAdView apsAdView = adViewRef;
            if (apsAdView != null) {
                handleApsAdView(apsAdView);
            } else {
                APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Fail to create ApsInterstitialActivity as the ad view is null");
                finish();
            }
        } catch (RuntimeException e2) {
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Fail to create ApsInterstitialActivity", e2);
            finish();
        }
    }

    private final void attachWebView() {
        ApsLog.m1096d(this.TAG, "Attaching the ApsAdView");
        ApsAdView apsAdView = this.apsAdView;
        ApsAdView apsAdView2 = null;
        if (apsAdView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apsAdView");
            apsAdView = null;
        }
        ViewParent parent = apsAdView.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            ApsAdView apsAdView3 = this.apsAdView;
            if (apsAdView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apsAdView");
                apsAdView3 = null;
            }
            viewGroup.removeView(apsAdView3);
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C0729R.id.inter_container);
        if (relativeLayout != null) {
            ApsAdView apsAdView4 = this.apsAdView;
            if (apsAdView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apsAdView");
            } else {
                apsAdView2 = apsAdView4;
            }
            relativeLayout.addView(apsAdView2, -1, -1);
        }
        prepareCloseButtonRegion();
    }

    private final void prepareCloseButtonRegion() {
        LinearLayout closeIndicatorRegion = getCloseIndicatorRegion();
        if (closeIndicatorRegion == null) {
            return;
        }
        ApsAdView apsAdView = this.apsAdView;
        ApsAdView apsAdView2 = null;
        if (apsAdView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apsAdView");
            apsAdView = null;
        }
        DTBAdMRAIDController mraidHandler = apsAdView.getMraidHandler();
        if (mraidHandler != null) {
            mraidHandler.setCustomButtonListener(new DTBMRAIDCloseButtonListener() { // from class: com.amazon.aps.ads.activity.ApsInterstitialActivity$$ExternalSyntheticLambda0
                @Override // com.amazon.device.ads.DTBMRAIDCloseButtonListener
                public final void useCustomButtonUpdated() {
                    ApsInterstitialActivity.m31649prepareCloseButtonRegion$lambda8$lambda6$lambda4(ApsInterstitialActivity.this);
                }
            });
            ApsAdView apsAdView3 = this.apsAdView;
            if (apsAdView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apsAdView");
            } else {
                apsAdView2 = apsAdView3;
            }
            DtbOmSdkSessionManager omSdkManager = apsAdView2.getOmSdkManager();
            if (omSdkManager != null) {
                omSdkManager.addFriendlyObstruction(findViewById(C0729R.id.mraid_close_indicator), FriendlyObstructionPurpose.CLOSE_AD);
            }
        }
        closeIndicatorRegion.setVisibility(Intrinsics.areEqual((Object) getUseCustomClose(), (Object) true) ? 4 : 0);
        closeIndicatorRegion.bringToFront();
        closeIndicatorRegion.setBackgroundColor(0);
        closeIndicatorRegion.setOrientation(1);
        closeIndicatorRegion.addView(getImageView(), this.imageParams);
        closeIndicatorRegion.setOnTouchListener(new View.OnTouchListener() { // from class: com.amazon.aps.ads.activity.ApsInterstitialActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean m31650prepareCloseButtonRegion$lambda8$lambda7;
                m31650prepareCloseButtonRegion$lambda8$lambda7 = ApsInterstitialActivity.m31650prepareCloseButtonRegion$lambda8$lambda7(ApsInterstitialActivity.this, view, motionEvent);
                return m31650prepareCloseButtonRegion$lambda8$lambda7;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: prepareCloseButtonRegion$lambda-8$lambda-6$lambda-4, reason: not valid java name */
    public static final void m31649prepareCloseButtonRegion$lambda8$lambda6$lambda4(ApsInterstitialActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.useCustomButtonUpdated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: prepareCloseButtonRegion$lambda-8$lambda-7, reason: not valid java name */
    public static final boolean m31650prepareCloseButtonRegion$lambda8$lambda7(ApsInterstitialActivity this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 0) {
            return false;
        }
        this$0.cleanAndFinishAdView();
        return true;
    }

    private final Boolean getUseCustomClose() {
        DTBAdMRAIDController mraidHandler;
        try {
            ApsAdView apsAdView = this.apsAdView;
            if (apsAdView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apsAdView");
                apsAdView = null;
            }
            mraidHandler = apsAdView.getMraidHandler();
        } catch (Exception e2) {
            e2.printStackTrace();
            ApsAdExtensionsKt.m1102e(this, Intrinsics.stringPlus("Error in using the flag isUseCustomClose:", Unit.INSTANCE));
        }
        if (mraidHandler != null) {
            return Boolean.valueOf(mraidHandler.isUseCustomClose());
        }
        return false;
    }

    private final void initActivity() {
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            setContentView(C0729R.layout.aps_interstitial_activity);
            ApsLog.m1096d(this.TAG, "Init window completed");
        } catch (RuntimeException e2) {
            ApsLog.m1098e(this.TAG, Intrinsics.stringPlus("Error in calling the initActivity: ", e2));
        }
    }

    private final void cleanAndFinishAdView() {
        ApsAdView apsAdView = this.apsAdView;
        if (apsAdView != null) {
            if (apsAdView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apsAdView");
                apsAdView = null;
            }
            if (apsAdView.getMraidHandler() != null) {
                apsAdView.evaluateJavascript(ApsMraidHandler.INSTANCE.getMRAID_CLOSE(), null);
                apsAdView.cleanup();
            }
        }
        finish();
    }

    @Override // com.amazon.aps.ads.util.ApsMraidCloseButtonListener
    public void useCustomButtonUpdated() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.amazon.aps.ads.activity.ApsInterstitialActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ApsInterstitialActivity.m31651useCustomButtonUpdated$lambda12(ApsInterstitialActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: useCustomButtonUpdated$lambda-12, reason: not valid java name */
    public static final void m31651useCustomButtonUpdated$lambda12(ApsInterstitialActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.findViewById(C0729R.id.mraid_close_indicator).setVisibility(Intrinsics.areEqual((Object) this$0.getUseCustomClose(), (Object) true) ? 4 : 0);
    }

    /* compiled from: ApsInterstitialActivity.kt */
    @Metadata(m29323d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, m29324d2 = {"Lcom/amazon/aps/ads/activity/ApsInterstitialActivity$Companion;", "", "()V", "adViewRef", "Lcom/amazon/aps/ads/ApsAdView;", "getAdViewRef", "()Lcom/amazon/aps/ads/ApsAdView;", "setAdViewRef", "(Lcom/amazon/aps/ads/ApsAdView;)V", "DTBAndroidSDK_release"}, m29325k = 1, m29326mv = {1, 6, 0}, m29328xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ApsAdView getAdViewRef() {
            return ApsInterstitialActivity.adViewRef;
        }

        public final void setAdViewRef(ApsAdView apsAdView) {
            ApsInterstitialActivity.adViewRef = apsAdView;
        }
    }
}
