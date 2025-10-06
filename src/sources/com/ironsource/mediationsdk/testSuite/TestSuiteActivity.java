package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.testSuite.adBridge.C7122a;
import com.ironsource.mediationsdk.testSuite.webView.C7131c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p437n.InterfaceC8848a;

@Metadata(m29323d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0014J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\u0006\u0010\u0012\u001a\u00020\u0011R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\u0019¨\u0006\u001d"}, m29324d2 = {"Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;", "Landroid/app/Activity;", "Ln/a;", "Lorg/json/JSONObject;", "b", "", "a", "Landroid/widget/RelativeLayout$LayoutParams;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "onBackPressed", "onDestroy", "onUIReady", "onClosed", "Landroid/widget/RelativeLayout;", "getContainer", "Landroid/widget/RelativeLayout;", "mContainer", "Lcom/ironsource/mediationsdk/testSuite/webView/c;", "Lcom/ironsource/mediationsdk/testSuite/webView/c;", "mWebViewWrapper", "Lcom/ironsource/mediationsdk/testSuite/adBridge/a;", "Lcom/ironsource/mediationsdk/testSuite/adBridge/a;", "mNativeBridge", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class TestSuiteActivity extends Activity implements InterfaceC8848a {

    /* renamed from: a, reason: from kotlin metadata */
    private RelativeLayout mContainer;

    /* renamed from: b, reason: from kotlin metadata */
    private C7131c mWebViewWrapper;

    /* renamed from: c, reason: from kotlin metadata */
    private C7122a mNativeBridge;

    /* renamed from: a */
    private final String m22413a() {
        Bundle extras;
        if (getIntent() == null || getIntent().getExtras() == null || (extras = getIntent().getExtras()) == null) {
            return null;
        }
        return extras.getString(C7125c.f16636b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22414a(TestSuiteActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    /* renamed from: b */
    private final JSONObject m22415b() {
        if (getIntent() != null && getIntent().getExtras() != null) {
            Bundle extras = getIntent().getExtras();
            String string = extras != null ? extras.getString(C7125c.f16635a) : null;
            if (!(string == null || string.length() == 0)) {
                return new JSONObject(string);
            }
        }
        return new JSONObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m22416b(TestSuiteActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C7131c c7131c = this$0.mWebViewWrapper;
        C7131c c7131c2 = null;
        if (c7131c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
            c7131c = null;
        }
        if (c7131c.getMAppWebView().getParent() == null) {
            RelativeLayout relativeLayout = this$0.mContainer;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContainer");
                relativeLayout = null;
            }
            C7131c c7131c3 = this$0.mWebViewWrapper;
            if (c7131c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
                c7131c3 = null;
            }
            relativeLayout.removeView(c7131c3.getMLoadingScreenWebView());
            RelativeLayout relativeLayout2 = this$0.mContainer;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContainer");
                relativeLayout2 = null;
            }
            C7131c c7131c4 = this$0.mWebViewWrapper;
            if (c7131c4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
                c7131c4 = null;
            }
            relativeLayout2.addView(c7131c4.getMAppWebView(), this$0.m22417c());
            C7131c c7131c5 = this$0.mWebViewWrapper;
            if (c7131c5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
            } else {
                c7131c2 = c7131c5;
            }
            c7131c2.m22495b();
        }
    }

    /* renamed from: c */
    private final RelativeLayout.LayoutParams m22417c() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    public final RelativeLayout getContainer() {
        RelativeLayout relativeLayout = this.mContainer;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContainer");
        return null;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // p437n.InterfaceC8848a
    public void onClosed() {
        runOnUiThread(new Runnable() { // from class: com.ironsource.mediationsdk.testSuite.TestSuiteActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TestSuiteActivity.m22414a(TestSuiteActivity.this);
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.mContainer = relativeLayout;
        setContentView(relativeLayout, m22417c());
        C7131c c7131c = new C7131c(this, this, m22415b(), m22413a());
        this.mWebViewWrapper = c7131c;
        C7122a c7122a = new C7122a(c7131c);
        this.mNativeBridge = c7122a;
        c7122a.m22437d();
        RelativeLayout relativeLayout2 = this.mContainer;
        C7131c c7131c2 = null;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            relativeLayout2 = null;
        }
        C7131c c7131c3 = this.mWebViewWrapper;
        if (c7131c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
        } else {
            c7131c2 = c7131c3;
        }
        relativeLayout2.addView(c7131c2.getMLoadingScreenWebView(), m22417c());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        C7122a c7122a = this.mNativeBridge;
        C7131c c7131c = null;
        if (c7122a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNativeBridge");
            c7122a = null;
        }
        c7122a.m22436a();
        RelativeLayout relativeLayout = this.mContainer;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            relativeLayout = null;
        }
        relativeLayout.removeAllViews();
        C7131c c7131c2 = this.mWebViewWrapper;
        if (c7131c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
        } else {
            c7131c = c7131c2;
        }
        c7131c.m22492a();
        super.onDestroy();
    }

    @Override // p437n.InterfaceC8848a
    public void onUIReady() {
        runOnUiThread(new Runnable() { // from class: com.ironsource.mediationsdk.testSuite.TestSuiteActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TestSuiteActivity.m22416b(TestSuiteActivity.this);
            }
        });
    }
}
