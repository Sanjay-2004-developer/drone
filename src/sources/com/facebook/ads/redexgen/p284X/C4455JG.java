package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;

/* renamed from: com.facebook.ads.redexgen.X.JG */
/* loaded from: assets/audience_network.dex */
public final class C4455JG {
    public final AdErrorType A00;
    public final String A01;

    public C4455JG(int i2, String str) {
        this(AdErrorType.adErrorTypeFromCode(i2), str);
    }

    public C4455JG(AdErrorType adErrorType, String str) {
        str = TextUtils.isEmpty(str) ? adErrorType.getDefaultErrorMessage() : str;
        this.A00 = adErrorType;
        this.A01 = str;
    }

    public static C4455JG A00(AdErrorType adErrorType) {
        return new C4455JG(adErrorType, (String) null);
    }

    public static C4455JG A01(AdErrorType adErrorType, String str) {
        return new C4455JG(adErrorType, str);
    }

    public static C4455JG A02(C4456JH c4456jh) {
        return new C4455JG(c4456jh.A00(), c4456jh.A01());
    }

    public final AdErrorType A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }
}
