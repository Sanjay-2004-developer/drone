package com.ironsource.mediationsdk.utils;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.mediationsdk.impressionData.C7053b;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u001f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010 \u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011¨\u0006#"}, m29324d2 = {"Lcom/ironsource/mediationsdk/utils/b;", "", "Lorg/json/JSONObject;", "a", "config", "", "toString", "", "hashCode", "other", "", "equals", "Lorg/json/JSONObject;", "b", "()Lorg/json/JSONObject;", "Z", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "()Z", "isExternalArmEventsEnabled", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Ljava/lang/String;", "()Ljava/lang/String;", "externalArmEventsUrl", "d", "e", "shouldUseAppSet", "shouldReuseAdvId", C7354f.f19060a, "I", "g", "()I", "userAgentExpirationThresholdInHours", "shouldUseSharedThreadPool", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.utils.b */
/* loaded from: classes3.dex */
public final /* data */ class C7140b {

    /* renamed from: a, reason: from kotlin metadata */
    private final JSONObject config;

    /* renamed from: b, reason: from kotlin metadata */
    private final boolean isExternalArmEventsEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    private final String externalArmEventsUrl;

    /* renamed from: d, reason: from kotlin metadata */
    private final boolean shouldUseAppSet;

    /* renamed from: e, reason: from kotlin metadata */
    private final boolean shouldReuseAdvId;

    /* renamed from: f, reason: from kotlin metadata */
    private final int userAgentExpirationThresholdInHours;

    /* renamed from: g, reason: from kotlin metadata */
    private final boolean shouldUseSharedThreadPool;

    public C7140b(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.isExternalArmEventsEnabled = config.optBoolean("isExternalArmEventsEnabled", true);
        String optString = config.optString("externalArmEventsUrl", C7053b.f16033j);
        Intrinsics.checkNotNullExpressionValue(optString, "config.optString(EXTERNA…AL_EVENTS_IMPRESSION_URL)");
        this.externalArmEventsUrl = optString;
        this.shouldUseAppSet = config.optBoolean(C6894a.f14606D0, true);
        this.shouldReuseAdvId = config.optBoolean("radvid", false);
        this.userAgentExpirationThresholdInHours = config.optInt("uaeh", 0);
        this.shouldUseSharedThreadPool = config.optBoolean("sharedThreadPool", false);
    }

    /* renamed from: a */
    public static /* synthetic */ C7140b m22579a(C7140b c7140b, JSONObject jSONObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jSONObject = c7140b.config;
        }
        return c7140b.m22580a(jSONObject);
    }

    /* renamed from: a */
    public final C7140b m22580a(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new C7140b(config);
    }

    /* renamed from: a, reason: from getter */
    public final JSONObject getConfig() {
        return this.config;
    }

    /* renamed from: b */
    public final JSONObject m22582b() {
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
        return (other instanceof C7140b) && Intrinsics.areEqual(this.config, ((C7140b) other).config);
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
