package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.ArrayList;

/* renamed from: com.facebook.ads.redexgen.X.aI */
/* loaded from: assets/audience_network.dex */
public class C5500aI implements InterfaceC36946I {
    public static String[] A05 = {"udExhBBZigXHD765", "VCbgsgLtwNII3DWSf3Df", "sJ3cSki5Ts1gkpIy0", "hudoenMQ7OfQJqKUwYviTAHkC5956B", "3GiDDKpH2PPu7", "VAV0OzmNbR17K1ZAu", "eIBPlY8UdwZIA15YBWaPzTw3Re1i6Niv", "w6ShnqqW6c5InpRu2fdQvGfdyx0XiT7r"};
    public final /* synthetic */ AbstractC5510aS A00;
    public final /* synthetic */ InterfaceC34101e A01;
    public final /* synthetic */ C34111f A02;
    public final /* synthetic */ C5371YA A03;
    public final /* synthetic */ boolean A04;

    public C5500aI(C34111f c34111f, C5371YA c5371ya, boolean z, AbstractC5510aS abstractC5510aS, InterfaceC34101e interfaceC34101e) {
        this.A02 = c34111f;
        this.A03 = c5371ya;
        this.A04 = z;
        this.A00 = abstractC5510aS;
        this.A01 = interfaceC34101e;
    }

    private void A00(boolean z) {
        ArrayList arrayList;
        if (z) {
            C5371YA c5371ya = this.A03;
            String[] strArr = A05;
            if (strArr[7].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[5] = "ua1Hqbcww3qJrVJ6O";
            strArr2[2] = "2U70GzBDbPON7gkn8";
            if (C4403IP.A1P(c5371ya) && this.A04) {
                arrayList = this.A02.A02;
                arrayList.add(C4789Oi.A01(this.A03, this.A00, 1, new C5501aJ(this)));
                return;
            } else {
                this.A01.AAQ();
                return;
            }
        }
        this.A01.AAP(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAn() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAw() {
        A00(true);
    }
}
