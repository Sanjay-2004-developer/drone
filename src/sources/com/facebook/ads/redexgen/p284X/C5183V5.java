package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.V5 */
/* loaded from: assets/audience_network.dex */
public final class C5183V5 implements InterfaceC4294Gc {
    public final int A00;
    public final InterfaceC4294Gc A01;
    public final C4365Hl A02;

    public C5183V5(InterfaceC4294Gc interfaceC4294Gc, C4365Hl c4365Hl, int i2) {
        this.A01 = (InterfaceC4294Gc) C4336HI.A01(interfaceC4294Gc);
        this.A02 = (C4365Hl) C4336HI.A01(c4365Hl);
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final Uri A85() {
        return this.A01.A85();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final long ADb(C4298Gg c4298Gg) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.ADb(c4298Gg);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final void close() throws IOException {
        this.A01.close();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.read(bArr, i2, i3);
    }
}
