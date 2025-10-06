package com.ironsource.environment;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import kotlin.Metadata;

@Metadata(m29323d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0005\u0010\u0007R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0003\u0010\u0007R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\u000b\u0010\u0007R\"\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010\"\u0004\b\u000b\u0010\u0011¨\u0006\u0015"}, m29324d2 = {"Lcom/ironsource/environment/g;", "", "", "b", "Z", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "()Z", "(Z)V", "shouldUseAppSet", "shouldUseAdvertisingId", "d", "a", "shouldReuseAdvertisingId", "", "e", "I", "()I", "(I)V", "userAgentExpirationThresholdInHours", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.environment.g */
/* loaded from: classes3.dex */
public final class C6893g {

    /* renamed from: a */
    public static final C6893g f14594a = new C6893g();

    /* renamed from: b, reason: from kotlin metadata */
    private static boolean shouldUseAppSet = true;

    /* renamed from: c, reason: from kotlin metadata */
    private static boolean shouldUseAdvertisingId = true;

    /* renamed from: d, reason: from kotlin metadata */
    private static boolean shouldReuseAdvertisingId;

    /* renamed from: e, reason: from kotlin metadata */
    private static int userAgentExpirationThresholdInHours;

    private C6893g() {
    }

    /* renamed from: a */
    public final void m20560a(int i2) {
        userAgentExpirationThresholdInHours = i2;
    }

    /* renamed from: a */
    public final void m20561a(boolean z) {
        shouldReuseAdvertisingId = z;
    }

    /* renamed from: a */
    public final boolean m20562a() {
        return shouldReuseAdvertisingId;
    }

    /* renamed from: b */
    public final void m20563b(boolean z) {
        shouldUseAdvertisingId = z;
    }

    /* renamed from: b */
    public final boolean m20564b() {
        return shouldUseAdvertisingId;
    }

    /* renamed from: c */
    public final void m20565c(boolean z) {
        shouldUseAppSet = z;
    }

    /* renamed from: c */
    public final boolean m20566c() {
        return shouldUseAppSet;
    }

    /* renamed from: d */
    public final int m20567d() {
        return userAgentExpirationThresholdInHours;
    }
}
