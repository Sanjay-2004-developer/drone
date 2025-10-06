package com.facebook.ads.redexgen.p284X;

import android.view.View;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.aB */
/* loaded from: assets/audience_network.dex */
public class C5493aB implements InterfaceC33660w {
    public static byte[] A02;
    public static String[] A03 = {"7FIKHU9lgq27", "AgQqvAltXhi1bYF8zppFCZ", "CRAmwsbXNtyv0vmCJJ9qOPCwxUiND3E6", "ItQqdqoRYHMWKQzbVRTeHzNwEAi", "W2szVhKnaW", "HNVKE5hkEvipBMdeuLWXlSQ07SgK2Jmi", "9NOG2BA2dnlUEqMWgY53wMXC47FXKBrl", "EneshuO9jiHnlHF2bjWwp7WA0EKVaMOF"};
    public final /* synthetic */ C4195Ex A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            byte b2 = (byte) ((copyOfRange[i5] - i4) - 16);
            if (A03[2].charAt(4) == 'y') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[5] = "2VG06oAYTcRzKBDE7gWFCU36hzL5px1b";
            strArr[7] = "j1xG2z3v9jq0UO66H2WqYNbpklLAu6IG";
            copyOfRange[i5] = b2;
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{116, 118, 118, -95, 119, -97, -97, 116, -124, -93, -80, -80, -89, -76, 98, -85, -81, -78, -76, -89, -75, -75, -85, -79, -80, 98, -88, -85, -76, -89, -90, -118, -119, 93, 124, -119, -119, Byte.MIN_VALUE, -115, 103, -118, -126, -126, -124, -119, -126, 100, -120, -117, -115, Byte.MIN_VALUE, -114, -114, -124, -118, -119};
    }

    static {
        A01();
    }

    public C5493aB(C4195Ex c4195Ex, Runnable runnable) {
        this.A00 = c4195Ex;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33660w
    public final void AAi(C5528ak c5528ak) {
        C4135Dz c4135Dz;
        c4135Dz = this.A00.A01;
        c4135Dz.A0E().A3q();
        this.A00.A06.A0C();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33660w
    public final void AAj(C5528ak c5528ak, View view) {
        C4135Dz c4135Dz;
        c4135Dz = this.A00.A01;
        c4135Dz.A0E().A3p(c5528ak == ((AbstractC5491a9) this.A00).A00);
        if (c5528ak != ((AbstractC5491a9) this.A00).A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        InterfaceC33580o interfaceC33580o = ((AbstractC5491a9) this.A00).A01;
        ((AbstractC5491a9) this.A00).A01 = c5528ak;
        this.A00.A00 = view;
        if (!this.A00.A0C) {
            this.A00.A06.A0F(c5528ak);
        } else {
            this.A00.A06.A0E(view);
            this.A00.A0M(interfaceC33580o);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33660w
    public final void AAk(C5528ak c5528ak) {
        C4135Dz c4135Dz;
        C4468JU.A05(A00(31, 25, 11), A00(8, 23, 50), A00(0, 8, 46));
        c4135Dz = this.A00.A01;
        c4135Dz.A0E().A3s();
        this.A00.A06.A0D();
        this.A00.A0K();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33660w
    public final void ABm(C5528ak c5528ak, C4455JG c4455jg) {
        C4135Dz c4135Dz;
        c4135Dz = this.A00.A01;
        c4135Dz.A0E().A3r(c5528ak == ((AbstractC5491a9) this.A00).A00, c4455jg.A03().getErrorCode());
        if (c5528ak != ((AbstractC5491a9) this.A00).A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A0M(c5528ak);
        this.A00.ABH(c4455jg);
    }
}
