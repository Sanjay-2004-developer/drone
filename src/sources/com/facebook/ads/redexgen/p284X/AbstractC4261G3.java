package com.facebook.ads.redexgen.p284X;

import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.G3 */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4261G3 implements InterfaceC4955RO {
    public final C4303Gl A00;
    public final EnumC4960RT A01;

    public AbstractC4261G3(C4303Gl c4303Gl, EnumC4960RT enumC4960RT) {
        this.A00 = c4303Gl;
        this.A01 = enumC4960RT;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4955RO
    public void A3V(Map<InterfaceC4937R6, EnumC4960RT> map, Map<InterfaceC4297Gf, EnumC4947RG> map2) {
        map.put(this.A00, this.A01);
    }
}
