package com.facebook.ads.redexgen.p284X;

import java.io.ByteArrayInputStream;

/* renamed from: com.facebook.ads.redexgen.X.b8 */
/* loaded from: assets/audience_network.dex */
public final class C5552b8 implements InterfaceC33290K {
    public ByteArrayInputStream A00;
    public final byte[] A01;

    public C5552b8(byte[] bArr) {
        this.A01 = bArr;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33290K
    public final void ADc(int i2) throws C5551b7 {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.A01);
        this.A00 = byteArrayInputStream;
        byteArrayInputStream.skip(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33290K
    public final void close() throws C5551b7 {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33290K
    public final int length() throws C5551b7 {
        return this.A01.length;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33290K
    public final int read(byte[] bArr) throws C5551b7 {
        return this.A00.read(bArr, 0, bArr.length);
    }
}
