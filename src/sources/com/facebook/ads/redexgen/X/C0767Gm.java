package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Gm, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0767Gm extends IOException {
    public final int A00;
    public final C0763Gg A01;

    public C0767Gm(IOException iOException, C0763Gg c0763Gg, int i2) {
        super(iOException);
        this.A01 = c0763Gg;
        this.A00 = i2;
    }

    public C0767Gm(String str, C0763Gg c0763Gg, int i2) {
        super(str);
        this.A01 = c0763Gg;
        this.A00 = i2;
    }

    public C0767Gm(String str, IOException iOException, C0763Gg c0763Gg, int i2) {
        super(str, iOException);
        this.A01 = c0763Gg;
        this.A00 = i2;
    }
}
