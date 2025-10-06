package com.ironsource.mediationsdk.testSuite;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0006R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, m29324d2 = {"Lcom/ironsource/mediationsdk/testSuite/d;", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "networkSettings", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "", "a", "", "Ljava/lang/String;", "mAdNetworkName", "b", "Z", "mIsBiddingNetwork", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Ljava/lang/Boolean;", "mUseTestAds", "adNetworkName", "isBiddingNetwork", "useTestAds", "<init>", "(Ljava/lang/String;ZLjava/lang/Boolean;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.testSuite.d */
/* loaded from: classes3.dex */
public final class C7126d {

    /* renamed from: a, reason: from kotlin metadata */
    private final String mAdNetworkName;

    /* renamed from: b, reason: from kotlin metadata */
    private final boolean mIsBiddingNetwork;

    /* renamed from: c, reason: from kotlin metadata */
    private final Boolean mUseTestAds;

    public C7126d(String str, boolean z, Boolean bool) {
        this.mAdNetworkName = str;
        this.mIsBiddingNetwork = z;
        this.mUseTestAds = bool;
    }

    public /* synthetic */ C7126d(String str, boolean z, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i2 & 4) != 0 ? Boolean.FALSE : bool);
    }

    /* renamed from: a */
    public final boolean m22441a() {
        return Intrinsics.areEqual(this.mUseTestAds, Boolean.TRUE);
    }

    /* renamed from: a */
    public final boolean m22442a(NetworkSettings networkSettings, IronSource.AD_UNIT adUnit) {
        Intrinsics.checkNotNullParameter(networkSettings, "networkSettings");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        String str = this.mAdNetworkName;
        if (str == null || str.length() == 0) {
            return true;
        }
        C7127e c7127e = C7127e.f16655a;
        return Intrinsics.areEqual(c7127e.m22448a(networkSettings), this.mAdNetworkName) && c7127e.m22459a(networkSettings, adUnit) == this.mIsBiddingNetwork;
    }
}
