package com.facebook.ads.redexgen.p284X;

import java.io.File;

/* renamed from: com.facebook.ads.redexgen.X.bC */
/* loaded from: assets/audience_network.dex */
public final class C5556bC implements InterfaceC331203<File> {
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC331203
    public final C331102<File> A3I(File file, InterfaceC33300L interfaceC33300L) {
        if (file.exists()) {
            return new C331102<>(true, file);
        }
        return new C331102<>(false, null);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC331203
    public final void A4R(File file, InterfaceC33300L interfaceC33300L) {
    }
}
