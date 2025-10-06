package com.amazon.aps.shared.metrics;

import com.amazon.aps.shared.APSAnalytics;
import com.amazon.aps.shared.analytics.APSEventSeverity;
import com.amazon.aps.shared.analytics.APSEventType;
import com.amazon.aps.shared.metrics.model.ApsMetricsCustomEventInfo;
import com.amazon.aps.shared.metrics.model.ApsMetricsCustomModel;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataModel;
import com.amazon.aps.shared.metrics.model.ApsMetricsEvent;
import com.ironsource.sdk.constants.C7198a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ApsMetricsCustomEventModelBuilder.kt */
@Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m29324d2 = {"Lcom/amazon/aps/shared/metrics/ApsMetricsCustomEventModelBuilder;", "", "()V", C7198a.h.f17604k0, "", "eventValue", "extraAttrs", "Lorg/json/JSONObject;", "build", "withEventDetail", "extraAttributes", "withEventName", "withEventValue", "DTBAndroidSDK_release"}, m29325k = 1, m29326mv = {1, 6, 0}, m29328xi = 48)
/* loaded from: classes.dex */
public final class ApsMetricsCustomEventModelBuilder {
    private String eventName;
    private String eventValue;
    private JSONObject extraAttrs;

    public final ApsMetricsCustomEventModelBuilder withEventName(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        return this;
    }

    public final ApsMetricsCustomEventModelBuilder withEventValue(String eventValue) {
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        this.eventValue = eventValue;
        return this;
    }

    public final ApsMetricsCustomEventModelBuilder withEventDetail(JSONObject extraAttributes) {
        Intrinsics.checkNotNullParameter(extraAttributes, "extraAttributes");
        this.extraAttrs = extraAttributes;
        return this;
    }

    public final JSONObject build() {
        try {
            String str = this.eventName;
            if (str == null) {
                return null;
            }
            return new ApsMetricsDataModel(new ApsMetricsEvent(new ApsMetricsCustomModel(new ApsMetricsCustomEventInfo(str, this.eventValue, this.extraAttrs)))).toJsonObject();
        } catch (RuntimeException e2) {
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Error builing the custom metrics object from builder", e2);
            return null;
        }
    }
}
