package com.ironsource.mediationsdk.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ironsource/mediationsdk/model/o;", "Lcom/ironsource/mediationsdk/model/BasePlacement;", "", com.ironsource.sdk.constants.a.f11060i, "", "placementName", "", "isDefault", "Lcom/ironsource/mediationsdk/model/r;", "placementAvailabilitySettings", "<init>", "(ILjava/lang/String;ZLcom/ironsource/mediationsdk/model/r;)V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class o extends BasePlacement {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(int i2, String placementName, boolean z, r rVar) {
        super(i2, placementName, z, rVar);
        Intrinsics.checkNotNullParameter(placementName, "placementName");
    }
}
