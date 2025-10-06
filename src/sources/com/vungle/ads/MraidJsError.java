package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: VungleError.kt */
@Metadata(m29323d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m29324d2 = {"Lcom/vungle/ads/MraidJsError;", "Lcom/vungle/ads/VungleError;", "errorMessage", "", "(Ljava/lang/String;)V", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class MraidJsError extends VungleError {
    /* JADX WARN: Multi-variable type inference failed */
    public MraidJsError() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ MraidJsError(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }

    public MraidJsError(String str) {
        super(130, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, str, null, null, null, 56, null);
    }
}
