package com.ironsource.mediationsdk;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.C6905n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0007\u001a\u00020\u0002HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, m29324d2 = {"Lcom/ironsource/mediationsdk/f0;", "", "", "a", "b", C6905n.f14815b, C6905n.f14838i1, "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "()Ljava/lang/String;", "d", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.f0 */
/* loaded from: classes3.dex */
public final /* data */ class C7041f0 {

    /* renamed from: a, reason: from kotlin metadata */
    private final String advId;

    /* renamed from: b, reason: from kotlin metadata */
    private final String advIdType;

    public C7041f0(String advId, String advIdType) {
        Intrinsics.checkNotNullParameter(advId, "advId");
        Intrinsics.checkNotNullParameter(advIdType, "advIdType");
        this.advId = advId;
        this.advIdType = advIdType;
    }

    /* renamed from: a */
    public static /* synthetic */ C7041f0 m21487a(C7041f0 c7041f0, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c7041f0.advId;
        }
        if ((i2 & 2) != 0) {
            str2 = c7041f0.advIdType;
        }
        return c7041f0.m21488a(str, str2);
    }

    /* renamed from: a */
    public final C7041f0 m21488a(String advId, String advIdType) {
        Intrinsics.checkNotNullParameter(advId, "advId");
        Intrinsics.checkNotNullParameter(advIdType, "advIdType");
        return new C7041f0(advId, advIdType);
    }

    /* renamed from: a, reason: from getter */
    public final String getAdvId() {
        return this.advId;
    }

    /* renamed from: b, reason: from getter */
    public final String getAdvIdType() {
        return this.advIdType;
    }

    /* renamed from: c */
    public final String m21491c() {
        return this.advId;
    }

    /* renamed from: d */
    public final String m21492d() {
        return this.advIdType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C7041f0)) {
            return false;
        }
        C7041f0 c7041f0 = (C7041f0) other;
        return Intrinsics.areEqual(this.advId, c7041f0.advId) && Intrinsics.areEqual(this.advIdType, c7041f0.advIdType);
    }

    public int hashCode() {
        return (this.advId.hashCode() * 31) + this.advIdType.hashCode();
    }

    public String toString() {
        return "IronSourceAdvId(advId=" + this.advId + ", advIdType=" + this.advIdType + ')';
    }
}
