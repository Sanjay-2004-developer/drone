package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import com.facebook.ads.internal.protocol.AdErrorType;

/* renamed from: com.facebook.ads.redexgen.X.Kf */
/* loaded from: assets/audience_network.dex */
public final class C4538Kf {
    public static AdError A00(C4455JG c4455jg) {
        if (c4455jg.A03().isPublicError()) {
            return new AdError(c4455jg.A03().getErrorCode(), c4455jg.A04());
        }
        return new AdError(AdErrorType.UNKNOWN_ERROR.getErrorCode(), AdErrorType.UNKNOWN_ERROR.getDefaultErrorMessage());
    }
}
