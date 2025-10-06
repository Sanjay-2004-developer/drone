package com.vungle.ads;

import com.ironsource.sdk.constants.C7198a;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

/* compiled from: VungleError.kt */
@Metadata(m29323d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m29324d2 = {"Lcom/vungle/ads/InvalidWaterfallPlacementError;", "Lcom/vungle/ads/VungleError;", C7198a.f17390i, "", "(Ljava/lang/String;)V", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class InvalidWaterfallPlacementError extends VungleError {
    public InvalidWaterfallPlacementError(String str) {
        super(222, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID, str + " header bidding status does not match with loadAd parameters", str, null, null, 48, null);
    }
}
