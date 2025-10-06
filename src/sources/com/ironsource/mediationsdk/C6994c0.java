package com.ironsource.mediationsdk;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0007\u001a\u00020\u0002HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, m29324d2 = {"Lcom/ironsource/mediationsdk/c0;", "", "", "a", "b", "appKey", "userId", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "()Ljava/lang/String;", "d", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.c0 */
/* loaded from: classes3.dex */
public final /* data */ class C6994c0 {

    /* renamed from: a, reason: from kotlin metadata */
    private final String appKey;

    /* renamed from: b, reason: from kotlin metadata */
    private final String userId;

    public C6994c0(String appKey, String userId) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.appKey = appKey;
        this.userId = userId;
    }

    /* renamed from: a */
    public static /* synthetic */ C6994c0 m21202a(C6994c0 c6994c0, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c6994c0.appKey;
        }
        if ((i2 & 2) != 0) {
            str2 = c6994c0.userId;
        }
        return c6994c0.m21203a(str, str2);
    }

    /* renamed from: a */
    public final C6994c0 m21203a(String appKey, String userId) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new C6994c0(appKey, userId);
    }

    /* renamed from: a, reason: from getter */
    public final String getAppKey() {
        return this.appKey;
    }

    /* renamed from: b, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: c */
    public final String m21206c() {
        return this.appKey;
    }

    /* renamed from: d */
    public final String m21207d() {
        return this.userId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C6994c0)) {
            return false;
        }
        C6994c0 c6994c0 = (C6994c0) other;
        return Intrinsics.areEqual(this.appKey, c6994c0.appKey) && Intrinsics.areEqual(this.userId, c6994c0.userId);
    }

    public int hashCode() {
        return (this.appKey.hashCode() * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "InitConfig(appKey=" + this.appKey + ", userId=" + this.userId + ')';
    }
}
