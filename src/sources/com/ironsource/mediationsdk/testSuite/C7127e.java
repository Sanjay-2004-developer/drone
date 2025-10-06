package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.content.Context;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.C6889c;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.C6986b0;
import com.ironsource.mediationsdk.C6996d;
import com.ironsource.mediationsdk.C7044g0;
import com.ironsource.mediationsdk.C7049h0;
import com.ironsource.mediationsdk.C7100q;
import com.ironsource.mediationsdk.C7163y0;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.events.C7038i;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.C7109d;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.services.C7300a;
import com.mbridge.msdk.p312c.C7354f;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b0\u00101J\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0005J\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\u000bJ\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0014J\u0016\u0010\u0006\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0006\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0012J\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dJ\u0016\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u001f\u001a\u00020\u0012J\u0006\u0010 \u001a\u00020\u000eJ\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!J\u0006\u0010#\u001a\u00020\u0012J\u0006\u0010$\u001a\u00020\u000eJ\u0010\u0010\t\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!J \u0010\u0006\u001a\u00020(2\b\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0019J\u0016\u0010\u0006\u001a\u00020*2\u0006\u0010\"\u001a\u00020!2\u0006\u0010)\u001a\u00020(J\u0010\u0010\t\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010*J\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010*J\u000e\u0010\t\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0002J\u0016\u0010\u0006\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0002¨\u00062"}, m29324d2 = {"Lcom/ironsource/mediationsdk/testSuite/e;", "", "", C7125c.f16637c, "sdkVersion", "Lorg/json/JSONObject;", "a", "Landroid/content/Context;", "context", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Ljava/util/concurrent/ConcurrentHashMap;", "", "d", "", "isDemandOnlyMode", "Lcom/ironsource/mediationsdk/sdk/LevelPlayInterstitialListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "Lcom/ironsource/mediationsdk/sdk/LevelPlayRewardedVideoBaseListener;", "Lcom/ironsource/mediationsdk/sdk/LevelPlayBannerListener;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "Lcom/ironsource/mediationsdk/testSuite/d;", "loadAdConfig", "", "i", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "networkSettings", "g", "e", "Landroid/app/Activity;", "activity", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, C7354f.f19060a, "description", "width", "height", "Lcom/ironsource/mediationsdk/ISBannerSize;", "size", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "banner", "message", "eventId", "data", C7198a.h.f17580W, "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.testSuite.e */
/* loaded from: classes3.dex */
public final class C7127e {

    /* renamed from: a */
    public static final C7127e f16655a = new C7127e();

    private C7127e() {
    }

    /* renamed from: a */
    private final JSONObject m22443a(String adapterVersion, String sdkVersion) {
        return new JSONObject(MapsKt.mapOf(TuplesKt.m29331to(C7125c.f16637c, adapterVersion), TuplesKt.m29331to("sdkVersion", sdkVersion)));
    }

    /* renamed from: a */
    public final int m22444a() {
        return C7300a.m23932p();
    }

    /* renamed from: a */
    public final ISBannerSize m22445a(String description, int width, int height) {
        return new ISBannerSize(description, width, height);
    }

    /* renamed from: a */
    public final IronSourceBannerLayout m22446a(Activity activity, ISBannerSize size) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(size, "size");
        IronSourceBannerLayout m21649b = C7044g0.m21602o().m21649b(activity, size);
        Intrinsics.checkNotNullExpressionValue(m21649b, "getInstance().createBanner(activity, size)");
        return m21649b;
    }

    /* renamed from: a */
    public final String m22447a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C6889c.m20529a(context, m22465c(context));
    }

    /* renamed from: a */
    public final String m22448a(NetworkSettings networkSettings) {
        Intrinsics.checkNotNullParameter(networkSettings, "networkSettings");
        String providerDefaultInstance = networkSettings.getProviderDefaultInstance();
        return providerDefaultInstance == null ? new String() : providerDefaultInstance;
    }

    /* renamed from: a */
    public final String m22449a(Placement placement) {
        String placementName;
        return (placement == null || (placementName = placement.getPlacementName()) == null) ? new String() : placementName;
    }

    /* renamed from: a */
    public final String m22450a(String key) {
        List split$default;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (StringsKt.contains$default((CharSequence) key, (CharSequence) "-", false, 2, (Object) null)) {
                String str = (String) CollectionsKt.last(StringsKt.split$default((CharSequence) key, new String[]{"-"}, false, 0, 6, (Object) null));
                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "_", false, 2, (Object) null)) {
                    return str;
                }
                split$default = StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
            } else {
                if (!StringsKt.contains$default((CharSequence) key, (CharSequence) "_", false, 2, (Object) null)) {
                    return key;
                }
                split$default = StringsKt.split$default((CharSequence) key, new String[]{"_"}, false, 0, 6, (Object) null);
            }
            return (String) CollectionsKt.first(split$default);
        } catch (Exception e2) {
            IronLog.INTERNAL.error(e2.getMessage());
            return key;
        }
    }

    /* renamed from: a */
    public final JSONObject m22451a(boolean isDemandOnlyMode) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(isDemandOnlyMode);
        Intrinsics.checkNotNullExpressionValue(mediationAdditionalData, "getMediationAdditionalData(isDemandOnlyMode)");
        return mediationAdditionalData;
    }

    /* renamed from: a */
    public final void m22452a(int eventId, JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C7038i.m21482i().mo20696a(new C6924b(eventId, data));
    }

    /* renamed from: a */
    public final void m22453a(Activity activity) {
        if (activity != null) {
            IronSource.showInterstitial(activity);
        } else {
            IronSource.showInterstitial();
        }
    }

    /* renamed from: a */
    public final void m22454a(IronSource.AD_UNIT adUnit, C7126d loadAdConfig) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(loadAdConfig, "loadAdConfig");
        C7044g0.m21602o().m21628a(adUnit, loadAdConfig);
    }

    /* renamed from: a */
    public final void m22455a(IronSourceBannerLayout banner) {
        IronSource.destroyBanner(banner);
    }

    /* renamed from: a */
    public final void m22456a(LevelPlayBannerListener listener) {
        C7100q.m22220a().m22249b(listener);
    }

    /* renamed from: a */
    public final void m22457a(LevelPlayInterstitialListener listener) {
        C6986b0.m21137a().m21172b(listener);
    }

    /* renamed from: a */
    public final void m22458a(LevelPlayRewardedVideoBaseListener listener) {
        C7163y0.m22792a().m22831b(listener);
    }

    /* renamed from: a */
    public final boolean m22459a(NetworkSettings networkSettings, IronSource.AD_UNIT adUnit) {
        Intrinsics.checkNotNullParameter(networkSettings, "networkSettings");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        return networkSettings.isBidder(adUnit);
    }

    /* renamed from: b */
    public final String m22460b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C6889c.m20533b(context, m22465c(context));
    }

    /* renamed from: b */
    public final JSONObject m22461b() {
        JSONObject m22364b = C7109d.m22360a().m22364b();
        Intrinsics.checkNotNullExpressionValue(m22364b, "getProperties().toJSON()");
        return m22364b;
    }

    /* renamed from: b */
    public final void m22462b(Activity activity) {
        if (activity != null) {
            IronSource.showRewardedVideo(activity);
        } else {
            IronSource.showRewardedVideo();
        }
    }

    /* renamed from: b */
    public final void m22463b(IronSourceBannerLayout banner) {
        IronSource.loadBanner(banner);
    }

    /* renamed from: b */
    public final void m22464b(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        IronLog.INTERNAL.error(message);
    }

    /* renamed from: c */
    public final String m22465c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C6889c.m20540g(context);
    }

    /* renamed from: c */
    public final JSONObject m22466c() {
        JSONObject jSONObject = new JSONObject();
        try {
            ConcurrentHashMap<String, AdapterBaseWrapper> networkAdaptersMap = C6996d.m21220b().m21238d();
            Intrinsics.checkNotNullExpressionValue(networkAdaptersMap, "networkAdaptersMap");
            for (Map.Entry<String, AdapterBaseWrapper> entry : networkAdaptersMap.entrySet()) {
                if (entry.getValue().getAdapterBaseInterface() != null) {
                    C7127e c7127e = f16655a;
                    String key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                    String m22450a = c7127e.m22450a(key);
                    AdapterBaseInterface adapterBaseInterface = entry.getValue().getAdapterBaseInterface();
                    Intrinsics.checkNotNullExpressionValue(adapterBaseInterface, "entry.value.adapterBaseInterface");
                    String adapterVersion = adapterBaseInterface.getAdapterVersion();
                    Intrinsics.checkNotNullExpressionValue(adapterVersion, "adapterBaseInterface.adapterVersion");
                    jSONObject.putOpt(m22450a, c7127e.m22443a(adapterVersion, adapterBaseInterface.getNetworkSDKVersion()));
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: d */
    public final ConcurrentHashMap<String, List<String>> m22467d() {
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.putAll(C6996d.m21220b().m21237c());
        concurrentHashMap.putAll(C7049h0.m21734b().m21739c());
        return concurrentHashMap;
    }

    /* renamed from: e */
    public final boolean m22468e() {
        return IronSource.isInterstitialReady();
    }

    /* renamed from: f */
    public final boolean m22469f() {
        return IronSource.isRewardedVideoAvailable();
    }

    /* renamed from: g */
    public final void m22470g() {
        IronSource.loadInterstitial();
    }

    /* renamed from: h */
    public final void m22471h() {
        IronSource.loadRewardedVideo();
    }

    /* renamed from: i */
    public final void m22472i() {
        C7044g0.m21602o().m21618P();
    }
}
