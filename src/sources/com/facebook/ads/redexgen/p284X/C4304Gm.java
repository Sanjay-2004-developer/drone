package com.facebook.ads.redexgen.p284X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Gm */
/* loaded from: assets/audience_network.dex */
public class C4304Gm extends IOException {
    public final int A00;
    public final C4298Gg A01;

    public C4304Gm(IOException iOException, C4298Gg c4298Gg, int i2) {
        super(iOException);
        this.A01 = c4298Gg;
        this.A00 = i2;
    }

    public C4304Gm(String str, C4298Gg c4298Gg, int i2) {
        super(str);
        this.A01 = c4298Gg;
        this.A00 = i2;
    }

    public C4304Gm(String str, IOException iOException, C4298Gg c4298Gg, int i2) {
        super(str, iOException);
        this.A01 = c4298Gg;
        this.A00 = i2;
    }
}
