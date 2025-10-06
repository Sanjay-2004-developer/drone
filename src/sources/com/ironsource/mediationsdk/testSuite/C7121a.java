package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.os.Handler;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.mbridge.msdk.p312c.C7354f;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u001b¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002J\u000e\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\t\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\fJ&\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014J\u000e\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\u0005\u001a\u00020\fR\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00020\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!¨\u0006&"}, m29324d2 = {"Lcom/ironsource/mediationsdk/testSuite/a;", "", "Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;", "activity", "Landroid/widget/RelativeLayout;", "a", "", "marginPercentageFromTop", "Landroid/widget/FrameLayout$LayoutParams;", "b", "Lcom/ironsource/mediationsdk/testSuite/d;", "loadAdConfig", "", "", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "e", "d", C7354f.f19060a, "", "description", "", "width", "height", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "mTestSuiteActivityWeakReference", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "Landroid/widget/RelativeLayout;", "mBannerContainer", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "mBannerLayout", "handler", "<init>", "(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Landroid/os/Handler;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.testSuite.a */
/* loaded from: classes3.dex */
public final class C7121a {

    /* renamed from: a, reason: from kotlin metadata */
    private final WeakReference<TestSuiteActivity> mTestSuiteActivityWeakReference;

    /* renamed from: b, reason: from kotlin metadata */
    private final Handler mHandler;

    /* renamed from: c, reason: from kotlin metadata */
    private RelativeLayout mBannerContainer;

    /* renamed from: d, reason: from kotlin metadata */
    private IronSourceBannerLayout mBannerLayout;

    public C7121a(TestSuiteActivity activity, Handler handler) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.mTestSuiteActivityWeakReference = new WeakReference<>(activity);
        this.mHandler = handler;
    }

    /* renamed from: a */
    private final RelativeLayout m22418a(TestSuiteActivity activity) {
        RelativeLayout relativeLayout = new RelativeLayout(activity);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        return relativeLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22419a(C7121a this$0) {
        RelativeLayout container;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RelativeLayout relativeLayout = this$0.mBannerContainer;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        TestSuiteActivity m22422b = this$0.m22422b();
        if (m22422b != null && (container = m22422b.getContainer()) != null) {
            container.removeView(this$0.mBannerContainer);
        }
        this$0.mBannerContainer = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22420a(C7121a this$0, TestSuiteActivity testSuiteActivity) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RelativeLayout relativeLayout = this$0.mBannerContainer;
        if (relativeLayout != null) {
            relativeLayout.addView(this$0.mBannerLayout);
        }
        testSuiteActivity.getContainer().addView(this$0.mBannerContainer);
    }

    /* renamed from: b */
    private final FrameLayout.LayoutParams m22421b(double marginPercentageFromTop) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (C7127e.f16655a.m22444a() * marginPercentageFromTop);
        return layoutParams;
    }

    /* renamed from: b */
    private final TestSuiteActivity m22422b() {
        return this.mTestSuiteActivityWeakReference.get();
    }

    /* renamed from: a */
    public final void m22423a() {
        IronSourceBannerLayout ironSourceBannerLayout = this.mBannerLayout;
        if (ironSourceBannerLayout != null) {
            C7127e.f16655a.m22455a(ironSourceBannerLayout);
        }
        this.mHandler.post(new Runnable() { // from class: com.ironsource.mediationsdk.testSuite.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C7121a.m22419a(C7121a.this);
            }
        });
        this.mBannerLayout = null;
    }

    /* renamed from: a */
    public final void m22424a(double marginPercentageFromTop) {
        if (this.mBannerContainer == null) {
            IronSourceBannerLayout ironSourceBannerLayout = this.mBannerLayout;
            if (ironSourceBannerLayout != null) {
                ironSourceBannerLayout.setLayoutParams(m22421b(marginPercentageFromTop));
            }
            final TestSuiteActivity m22422b = m22422b();
            if (m22422b != null) {
                this.mBannerContainer = m22418a(m22422b);
                this.mHandler.post(new Runnable() { // from class: com.ironsource.mediationsdk.testSuite.a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7121a.m22420a(C7121a.this, m22422b);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public final void m22425a(C7126d loadAdConfig) {
        Intrinsics.checkNotNullParameter(loadAdConfig, "loadAdConfig");
        C7127e c7127e = C7127e.f16655a;
        c7127e.m22454a(IronSource.AD_UNIT.INTERSTITIAL, loadAdConfig);
        c7127e.m22470g();
    }

    /* renamed from: a */
    public final void m22426a(C7126d loadAdConfig, String description, int width, int height) {
        Intrinsics.checkNotNullParameter(loadAdConfig, "loadAdConfig");
        Intrinsics.checkNotNullParameter(description, "description");
        m22423a();
        C7127e c7127e = C7127e.f16655a;
        c7127e.m22454a(IronSource.AD_UNIT.BANNER, loadAdConfig);
        TestSuiteActivity m22422b = m22422b();
        if (m22422b != null) {
            IronSourceBannerLayout m22446a = c7127e.m22446a(m22422b, c7127e.m22445a(description, width, height));
            this.mBannerLayout = m22446a;
            c7127e.m22463b(m22446a);
        }
    }

    /* renamed from: b */
    public final void m22427b(C7126d loadAdConfig) {
        Intrinsics.checkNotNullParameter(loadAdConfig, "loadAdConfig");
        C7127e c7127e = C7127e.f16655a;
        c7127e.m22454a(IronSource.AD_UNIT.REWARDED_VIDEO, loadAdConfig);
        c7127e.m22471h();
    }

    /* renamed from: c */
    public final boolean m22428c() {
        return C7127e.f16655a.m22468e();
    }

    /* renamed from: d */
    public final boolean m22429d() {
        return C7127e.f16655a.m22469f();
    }

    /* renamed from: e */
    public final void m22430e() {
        C7127e.f16655a.m22453a((Activity) this.mTestSuiteActivityWeakReference.get());
    }

    /* renamed from: f */
    public final void m22431f() {
        C7127e.f16655a.m22462b((Activity) this.mTestSuiteActivityWeakReference.get());
    }
}
