package com.ironsource.mediationsdk.model;

import com.ironsource.sdk.constants.C7198a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\r"}, m29324d2 = {"Lcom/ironsource/mediationsdk/model/i;", "Lcom/ironsource/mediationsdk/model/BasePlacement;", "", "toString", "", C7198a.f17390i, "placementName", "", "isDefault", "Lcom/ironsource/mediationsdk/model/r;", "placementAvailabilitySettings", "<init>", "(ILjava/lang/String;ZLcom/ironsource/mediationsdk/model/r;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.model.i */
/* loaded from: classes3.dex */
public class C7078i extends BasePlacement {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7078i(int i2, String placementName, boolean z, C7087r c7087r) {
        super(i2, placementName, z, c7087r);
        Intrinsics.checkNotNullParameter(placementName, "placementName");
    }

    @Override // com.ironsource.mediationsdk.model.BasePlacement
    public String toString() {
        return super.toString() + ", placementId: " + getCom.ironsource.sdk.constants.a.i java.lang.String();
    }
}
