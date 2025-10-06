package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.facebook.ads.redexgen.X.Vn */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5227Vn implements InterfaceC4170EY {
    public static String[] A05 = {"2", "A1R5XmGNdue", "Xf2fF", "2MZr802CwBgh98iwI2LX9r8AFH0stAP", "PWtCslqWMOhLlWMecFeGOSMcL", "Nab9jbcw8W2RSLeSFi8qaY40Uhnm56i", "UlYKNWRAV2IAyBS", "QHLbHyQnMMy3J3Z"};
    public InterfaceC5328XT A00;
    public AbstractC39089z A01;
    public Object A02;
    public final ArrayList<InterfaceC4169EX> A04 = new ArrayList<>(1);
    public final C4181Ej A03 = new C4181Ej();

    public abstract void A02();

    public abstract void A03(InterfaceC5328XT interfaceC5328XT, boolean z);

    public final C4181Ej A00(C4168EW c4168ew) {
        return this.A03.A02(0, c4168ew, 0L);
    }

    public final void A01(AbstractC39089z abstractC39089z, Object obj) {
        this.A01 = abstractC39089z;
        this.A02 = obj;
        Iterator<InterfaceC4169EX> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().ACz(this, abstractC39089z, obj);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4170EY
    public final void A3K(Handler handler, InterfaceC4184Em interfaceC4184Em) {
        this.A03.A07(handler, interfaceC4184Em);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4170EY
    public final void ADx(InterfaceC5328XT interfaceC5328XT, boolean z, InterfaceC4169EX interfaceC4169EX) {
        InterfaceC5328XT interfaceC5328XT2 = this.A00;
        C4336HI.A03(interfaceC5328XT2 == null || interfaceC5328XT2 == interfaceC5328XT);
        this.A04.add(interfaceC4169EX);
        if (this.A00 == null) {
            this.A00 = interfaceC5328XT;
            A03(interfaceC5328XT, z);
        } else {
            AbstractC39089z abstractC39089z = this.A01;
            if (abstractC39089z == null) {
                return;
            }
            interfaceC4169EX.ACz(this, abstractC39089z, this.A02);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4170EY
    public final void AEV(InterfaceC4169EX interfaceC4169EX) {
        this.A04.remove(interfaceC4169EX);
        if (this.A04.isEmpty()) {
            this.A00 = null;
            this.A01 = null;
            if (A05[2].length() == 23) {
                throw new RuntimeException();
            }
            A05[2] = "TEgrTEJPhaeJK53iaQZF";
            this.A02 = null;
            A02();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4170EY
    public final void AEX(InterfaceC4184Em interfaceC4184Em) {
        this.A03.A0D(interfaceC4184Em);
    }
}
