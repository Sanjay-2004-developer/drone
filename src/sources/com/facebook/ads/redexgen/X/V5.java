package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public final class V5 implements InterfaceC0759Gc {
    public final int A00;
    public final InterfaceC0759Gc A01;
    public final C0792Hl A02;

    public V5(InterfaceC0759Gc interfaceC0759Gc, C0792Hl c0792Hl, int i2) {
        this.A01 = (InterfaceC0759Gc) HI.A01(interfaceC0759Gc);
        this.A02 = (C0792Hl) HI.A01(c0792Hl);
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final Uri A85() {
        return this.A01.A85();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final long ADb(C0763Gg c0763Gg) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.ADb(c0763Gg);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final void close() throws IOException {
        this.A01.close();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0759Gc
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.read(bArr, i2, i3);
    }
}
