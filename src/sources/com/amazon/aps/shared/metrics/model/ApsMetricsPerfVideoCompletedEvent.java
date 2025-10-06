package com.amazon.aps.shared.metrics.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* compiled from: ApsMetricsPerfVideoCompletedEvent.kt */
@Metadata(m29323d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m29324d2 = {"Lcom/amazon/aps/shared/metrics/model/ApsMetricsPerfVideoCompletedEvent;", "Lcom/amazon/aps/shared/metrics/model/ApsMetricsPerfEventBase;", "timestamp", "", "(J)V", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "DTBAndroidSDK_release"}, m29325k = 1, m29326mv = {1, 6, 0}, m29328xi = 48)
/* loaded from: classes.dex */
public final /* data */ class ApsMetricsPerfVideoCompletedEvent extends ApsMetricsPerfEventBase {
    private final long timestamp;

    /* renamed from: component1, reason: from getter */
    private final long getTimestamp() {
        return this.timestamp;
    }

    public static /* synthetic */ ApsMetricsPerfVideoCompletedEvent copy$default(ApsMetricsPerfVideoCompletedEvent apsMetricsPerfVideoCompletedEvent, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = apsMetricsPerfVideoCompletedEvent.timestamp;
        }
        return apsMetricsPerfVideoCompletedEvent.copy(j2);
    }

    public final ApsMetricsPerfVideoCompletedEvent copy(long timestamp) {
        return new ApsMetricsPerfVideoCompletedEvent(timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ApsMetricsPerfVideoCompletedEvent) && this.timestamp == ((ApsMetricsPerfVideoCompletedEvent) other).timestamp;
    }

    public int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m29334m(this.timestamp);
    }

    public String toString() {
        return "ApsMetricsPerfVideoCompletedEvent(timestamp=" + this.timestamp + ')';
    }

    public ApsMetricsPerfVideoCompletedEvent(long j2) {
        super(null, j2, 0L, 5, null);
        this.timestamp = j2;
    }
}
