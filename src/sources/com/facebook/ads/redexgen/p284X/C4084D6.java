package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;

/* renamed from: com.facebook.ads.redexgen.X.D6 */
/* loaded from: assets/audience_network.dex */
public final class C4084D6 {
    public final String A00;
    public final boolean A01;

    public C4084D6(String str, boolean z) {
        this.A00 = str;
        this.A01 = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != C4084D6.class) {
            return false;
        }
        C4084D6 c4084d6 = (C4084D6) obj;
        return TextUtils.equals(this.A00, c4084d6.A00) && this.A01 == c4084d6.A01;
    }

    public final int hashCode() {
        int result = 1 * 31;
        String str = this.A00;
        int prime = str == null ? 0 : str.hashCode();
        int result2 = (result + prime) * 31;
        int prime2 = this.A01 ? 1231 : 1237;
        return result2 + prime2;
    }
}
