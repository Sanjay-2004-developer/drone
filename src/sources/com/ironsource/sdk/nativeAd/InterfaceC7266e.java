package com.ironsource.sdk.nativeAd;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.C7098p;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\u0006H&R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\f\"\u0004\b\u0007\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/e;", "", "Landroid/app/Activity;", "activity", "Lorg/json/JSONObject;", "loadParams", "", "a", "Lcom/ironsource/sdk/nativeAd/f;", "viewHolder", "destroy", "Lcom/ironsource/sdk/nativeAd/e$a;", "()Lcom/ironsource/sdk/nativeAd/e$a;", "(Lcom/ironsource/sdk/nativeAd/e$a;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/sdk/nativeAd/c;", "b", "()Lcom/ironsource/sdk/nativeAd/c;", C7098p.f16386p, "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.nativeAd.e */
/* loaded from: classes3.dex */
public interface InterfaceC7266e {

    @Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\t\u001a\u00020\u0004H&J\b\u0010\n\u001a\u00020\u0004H&¨\u0006\u000b"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/e$a;", "", "Lcom/ironsource/sdk/nativeAd/c;", C7098p.f16386p, "", "onNativeAdLoadSuccess", "", "reason", "onNativeAdLoadFailed", "onNativeAdClicked", "onNativeAdShown", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.e$a */
    public interface a {
        void onNativeAdClicked();

        void onNativeAdLoadFailed(String reason);

        void onNativeAdLoadSuccess(C7264c adData);

        void onNativeAdShown();
    }

    /* renamed from: a */
    a mo23588a();

    /* renamed from: a */
    void mo23589a(Activity activity, JSONObject loadParams);

    /* renamed from: a */
    void mo23590a(a aVar);

    /* renamed from: a */
    void mo23591a(C7267f viewHolder);

    /* renamed from: b */
    C7264c mo23592b();

    void destroy();
}
