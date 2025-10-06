package com.ironsource.mediationsdk.utils;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u001f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010 \u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011¨\u0006#"}, d2 = {"Lcom/ironsource/mediationsdk/utils/b;", "", "Lorg/json/JSONObject;", "a", "config", "", "toString", "", "hashCode", "other", "", "equals", "Lorg/json/JSONObject;", "b", "()Lorg/json/JSONObject;", "Z", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "()Z", "isExternalArmEventsEnabled", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Ljava/lang/String;", "()Ljava/lang/String;", "externalArmEventsUrl", "d", "e", "shouldUseAppSet", "shouldReuseAdvId", com.mbridge.msdk.c.f.f12324a, "I", "g", "()I", "userAgentExpirationThresholdInHours", "shouldUseSharedThreadPool", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final /* data */ class b {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final JSONObject config;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isExternalArmEventsEnabled;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String externalArmEventsUrl;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldUseAppSet;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldReuseAdvId;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int userAgentExpirationThresholdInHours;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldUseSharedThreadPool;

    public b(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.isExternalArmEventsEnabled = config.optBoolean("isExternalArmEventsEnabled", true);
        String optString = config.optString("externalArmEventsUrl", com.ironsource.mediationsdk.impressionData.b.f9920j);
        Intrinsics.checkNotNullExpressionValue(optString, "config.optString(EXTERNA…AL_EVENTS_IMPRESSION_URL)");
        this.externalArmEventsUrl = optString;
        this.shouldUseAppSet = config.optBoolean(com.ironsource.environment.globaldata.a.D0, true);
        this.shouldReuseAdvId = config.optBoolean("radvid", false);
        this.userAgentExpirationThresholdInHours = config.optInt("uaeh", 0);
        this.shouldUseSharedThreadPool = config.optBoolean("sharedThreadPool", false);
    }

    public static /* synthetic */ b a(b bVar, JSONObject jSONObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jSONObject = bVar.config;
        }
        return bVar.a(jSONObject);
    }

    public final b a(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new b(config);
    }

    /* renamed from: a, reason: from getter */
    public final JSONObject getConfig() {
        return this.config;
    }

    public final JSONObject b() {
        return this.config;
    }

    /* renamed from: c, reason: from getter */
    public final String getExternalArmEventsUrl() {
        return this.externalArmEventsUrl;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShouldReuseAdvId() {
        return this.shouldReuseAdvId;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShouldUseAppSet() {
        return this.shouldUseAppSet;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof b) && Intrinsics.areEqual(this.config, ((b) other).config);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShouldUseSharedThreadPool() {
        return this.shouldUseSharedThreadPool;
    }

    /* renamed from: g, reason: from getter */
    public final int getUserAgentExpirationThresholdInHours() {
        return this.userAgentExpirationThresholdInHours;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsExternalArmEventsEnabled() {
        return this.isExternalArmEventsEnabled;
    }

    public int hashCode() {
        return this.config.hashCode();
    }

    public String toString() {
        return "ApplicationGeneralSettings(config=" + this.config + ')';
    }
}
