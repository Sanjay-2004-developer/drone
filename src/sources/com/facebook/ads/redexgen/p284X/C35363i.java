package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.os.Bundle;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.3i */
/* loaded from: assets/audience_network.dex */
public final class C35363i {
    public static final InterfaceC35353h A01;
    public final Object A00;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            A01 = new C4153EH();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A01 = new C4154EI();
        } else {
            A01 = new C5438ZG();
        }
    }

    public C35363i() {
        this.A00 = A01.AAC(this);
    }

    public C35363i(Object obj) {
        this.A00 = obj;
    }

    public final C35343g A00(int i2) {
        return null;
    }

    public final C35343g A01(int i2) {
        return null;
    }

    public final Object A02() {
        return this.A00;
    }

    public final List<C35343g> A03(String str, int i2) {
        return null;
    }

    public final boolean A04(int i2, int i3, Bundle bundle) {
        return false;
    }
}
