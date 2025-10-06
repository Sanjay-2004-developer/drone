package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

/* compiled from: VungleError.kt */
@Metadata(m29323d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m29324d2 = {"Lcom/vungle/ads/SdkAlreadyInitialized;", "Lcom/vungle/ads/VungleError;", "()V", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class SdkAlreadyInitialized extends VungleError {
    public SdkAlreadyInitialized() {
        super(null, Sdk.SDKError.Reason.ALREADY_INITIALIZED, "Config: Vungle SDK is already initialized", null, null, null, 57, null);
    }
}
