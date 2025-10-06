package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.GP */
/* loaded from: assets/audience_network.dex */
public final class C4281GP {
    public int A00;
    public final int A01;
    public final InterfaceC4280GO[] A02;

    public C4281GP(InterfaceC4280GO... interfaceC4280GOArr) {
        this.A02 = interfaceC4280GOArr;
        this.A01 = interfaceC4280GOArr.length;
    }

    public final InterfaceC4280GO A00(int i2) {
        return this.A02[i2];
    }

    public final InterfaceC4280GO[] A01() {
        return (InterfaceC4280GO[]) this.A02.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.A02, ((C4281GP) obj).A02);
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            int result = Arrays.hashCode(this.A02);
            this.A00 = (17 * 31) + result;
        }
        return this.A00;
    }
}
