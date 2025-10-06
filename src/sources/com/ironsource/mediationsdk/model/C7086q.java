package com.ironsource.mediationsdk.model;

import com.ironsource.sdk.constants.C7198a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, m29324d2 = {"Lcom/ironsource/mediationsdk/model/q;", "Lcom/ironsource/mediationsdk/model/BasePlacement;", "", "toString", "", C7198a.f17390i, "placementName", "", "isDefault", "<init>", "(ILjava/lang/String;Z)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.model.q */
/* loaded from: classes3.dex */
public final class C7086q extends BasePlacement {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7086q(int i2, String placementName, boolean z) {
        super(i2, placementName, z, null);
        Intrinsics.checkNotNullParameter(placementName, "placementName");
    }

    @Override // com.ironsource.mediationsdk.model.BasePlacement
    public String toString() {
        return super.toString() + ", placement id: " + getCom.ironsource.sdk.constants.a.i java.lang.String();
    }
}
