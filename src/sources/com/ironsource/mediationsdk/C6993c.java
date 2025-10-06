package com.ironsource.mediationsdk;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.C7095n0;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J1\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004HÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, m29324d2 = {"Lcom/ironsource/mediationsdk/c;", "", "Lcom/ironsource/mediationsdk/n0$d;", "a", "", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "d", "sdkState", "isRetryForMoreThan15Secs", "isDemandOnlyInitRequested", "isAdUnitInitRequested", "", "toString", "", "hashCode", "other", "equals", "Lcom/ironsource/mediationsdk/n0$d;", "e", "()Lcom/ironsource/mediationsdk/n0$d;", "Z", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "()Z", "g", C7354f.f19060a, "<init>", "(Lcom/ironsource/mediationsdk/n0$d;ZZZ)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.c */
/* loaded from: classes3.dex */
final /* data */ class C6993c {

    /* renamed from: a, reason: from kotlin metadata */
    private final C7095n0.d sdkState;

    /* renamed from: b, reason: from kotlin metadata */
    private final boolean isRetryForMoreThan15Secs;

    /* renamed from: c, reason: from kotlin metadata */
    private final boolean isDemandOnlyInitRequested;

    /* renamed from: d, reason: from kotlin metadata */
    private final boolean isAdUnitInitRequested;

    public C6993c(C7095n0.d sdkState, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(sdkState, "sdkState");
        this.sdkState = sdkState;
        this.isRetryForMoreThan15Secs = z;
        this.isDemandOnlyInitRequested = z2;
        this.isAdUnitInitRequested = z3;
    }

    /* renamed from: a */
    public static /* synthetic */ C6993c m21192a(C6993c c6993c, C7095n0.d dVar, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dVar = c6993c.sdkState;
        }
        if ((i2 & 2) != 0) {
            z = c6993c.isRetryForMoreThan15Secs;
        }
        if ((i2 & 4) != 0) {
            z2 = c6993c.isDemandOnlyInitRequested;
        }
        if ((i2 & 8) != 0) {
            z3 = c6993c.isAdUnitInitRequested;
        }
        return c6993c.m21193a(dVar, z, z2, z3);
    }

    /* renamed from: a */
    public final C6993c m21193a(C7095n0.d sdkState, boolean isRetryForMoreThan15Secs, boolean isDemandOnlyInitRequested, boolean isAdUnitInitRequested) {
        Intrinsics.checkNotNullParameter(sdkState, "sdkState");
        return new C6993c(sdkState, isRetryForMoreThan15Secs, isDemandOnlyInitRequested, isAdUnitInitRequested);
    }

    /* renamed from: a, reason: from getter */
    public final C7095n0.d getSdkState() {
        return this.sdkState;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsRetryForMoreThan15Secs() {
        return this.isRetryForMoreThan15Secs;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsDemandOnlyInitRequested() {
        return this.isDemandOnlyInitRequested;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsAdUnitInitRequested() {
        return this.isAdUnitInitRequested;
    }

    /* renamed from: e */
    public final C7095n0.d m21198e() {
        return this.sdkState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C6993c)) {
            return false;
        }
        C6993c c6993c = (C6993c) other;
        return this.sdkState == c6993c.sdkState && this.isRetryForMoreThan15Secs == c6993c.isRetryForMoreThan15Secs && this.isDemandOnlyInitRequested == c6993c.isDemandOnlyInitRequested && this.isAdUnitInitRequested == c6993c.isAdUnitInitRequested;
    }

    /* renamed from: f */
    public final boolean m21199f() {
        return this.isAdUnitInitRequested;
    }

    /* renamed from: g */
    public final boolean m21200g() {
        return this.isDemandOnlyInitRequested;
    }

    /* renamed from: h */
    public final boolean m21201h() {
        return this.isRetryForMoreThan15Secs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.sdkState.hashCode() * 31;
        boolean z = this.isRetryForMoreThan15Secs;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (hashCode + i2) * 31;
        boolean z2 = this.isDemandOnlyInitRequested;
        int i4 = z2;
        if (z2 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        boolean z3 = this.isAdUnitInitRequested;
        return i5 + (z3 ? 1 : z3 ? 1 : 0);
    }

    public String toString() {
        return "AdUnitInitStateInfo(sdkState=" + this.sdkState + ", isRetryForMoreThan15Secs=" + this.isRetryForMoreThan15Secs + ", isDemandOnlyInitRequested=" + this.isDemandOnlyInitRequested + ", isAdUnitInitRequested=" + this.isAdUnitInitRequested + ')';
    }
}
