package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;

/* renamed from: com.facebook.ads.redexgen.X.GE */
/* loaded from: assets/audience_network.dex */
public final class C4272GE {
    public final int A00;
    public final int A01;
    public final String A02;

    public C4272GE(int i2, int i3, String str) {
        this.A00 = i2;
        this.A01 = i3;
        this.A02 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4272GE c4272ge = (C4272GE) obj;
        if (this.A00 == c4272ge.A00 && this.A01 == c4272ge.A01 && TextUtils.equals(this.A02, c4272ge.A02)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A00;
        int i2 = result * 31;
        int result2 = this.A01;
        int result3 = (i2 + result2) * 31;
        String str = this.A02;
        int result4 = str != null ? str.hashCode() : 0;
        return result3 + result4;
    }
}
