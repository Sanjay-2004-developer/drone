package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.Ub */
/* loaded from: assets/audience_network.dex */
public class C5153Ub implements InterfaceC4848Pf {
    public static String[] A01 = {"T9VzL8fHxpfySiwwlXedeY7mX", "guyVlBlOMcVDAIfN1wPFopCO0r0Zk0gq", "ttKJ4peW2WPtu1OROjgTykJGR", "A5J8ePX4fIk14ZpUSfaCkLGHXqqMAYt6", "kQp8myZeu", "7L0NbJj9RoUIRUZ", "UhNplE17b8XX", "zMftdbZDucx4tcPG97oOAYZ8vQU5TBbw"};
    public final /* synthetic */ C5147UV A00;

    public C5153Ub(C5147UV c5147uv) {
        this.A00 = c5147uv;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4848Pf
    public final void ADP() {
        AtomicBoolean atomicBoolean;
        InterfaceC4437Ix interfaceC4437Ix;
        InterfaceC4437Ix interfaceC4437Ix2;
        AtomicBoolean atomicBoolean2;
        atomicBoolean = this.A00.A0E;
        atomicBoolean.set(true);
        interfaceC4437Ix = this.A00.A02;
        if (interfaceC4437Ix != null) {
            interfaceC4437Ix2 = this.A00.A02;
            atomicBoolean2 = this.A00.A0D;
            boolean z = atomicBoolean2.get();
            if (A01[1].charAt(3) == 'h') {
                throw new RuntimeException();
            }
            A01[3] = "0cRb1Hjpfivo5OpVdykyl3dtou8RqpBl";
            interfaceC4437Ix2.ACK(z);
        }
    }
}
