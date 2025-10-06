package com.facebook.ads.redexgen.p284X;

import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.GD */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4271GD implements InterfaceC4955RO {
    public final EnumC4947RG A00;
    public final C35684E A01;

    public AbstractC4271GD(C35684E c35684e, EnumC4947RG enumC4947RG) {
        this.A01 = c35684e;
        this.A00 = enumC4947RG;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4955RO
    public void A3V(Map<InterfaceC4937R6, EnumC4960RT> map, Map<InterfaceC4297Gf, EnumC4947RG> map2) {
        map2.put(this.A01, this.A00);
    }
}
