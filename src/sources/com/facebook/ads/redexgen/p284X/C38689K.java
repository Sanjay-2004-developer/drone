package com.facebook.ads.redexgen.p284X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.9K */
/* loaded from: assets/audience_network.dex */
public final class C38689K extends Exception {
    public final int A00;
    public final int A01;

    public C38689K(int i2, String str, Throwable th, int i3) {
        super(str, th);
        this.A01 = i2;
        this.A00 = i3;
    }

    public static C38689K A00(IOException iOException) {
        return new C38689K(0, null, iOException, -1);
    }

    public static C38689K A01(Exception exc, int i2) {
        return new C38689K(1, null, exc, i2);
    }

    public static C38689K A02(RuntimeException runtimeException) {
        return new C38689K(2, null, runtimeException, -1);
    }
}
