package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.a4 */
/* loaded from: assets/audience_network.dex */
public class C5486a4 implements InterfaceC337313 {
    public static byte[] A07;
    public static String[] A08 = {"NdU3dTBV9vpPy6YybD2Qky8Xp9oiymUK", "iGXlqhzjj4re98AW13mRmUxQt0ip7heY", "i4JUsV98mtHDxTx4GI", "uX4rqc35PVKyGMlab4Ievks4AeXTKuCR", "rLO13ppjW7wMy", "YX8F9O1K3gbo5OniWABn3Un2bmHHQded", "vQnjhTu4uDmsPPd6tCmWM2PRV3nZ7tVA", "6doRqStA7fW6oocsKlayDSgQ6jqa5ScM"};
    public final /* synthetic */ long A03;
    public final /* synthetic */ C4186Eo A04;
    public final /* synthetic */ C38008D A05;
    public final /* synthetic */ Runnable A06;
    public boolean A02 = false;
    public boolean A01 = false;
    public boolean A00 = false;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A07, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 102);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{57, 46, 46, 51, 46, 67, 93, 73};
    }

    static {
        A01();
    }

    public C5486a4(C4186Eo c4186Eo, Runnable runnable, long j2, C38008D c38008d) {
        this.A04 = c4186Eo;
        this.A06 = runnable;
        this.A03 = j2;
        this.A05 = c38008d;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC337313
    public final void ACA(C5525ah c5525ah) {
        if (!this.A00) {
            this.A00 = true;
            this.A04.A05(this.A05.A03(EnumC38048H.A03), null);
        }
        if (this.A04.A06 != null) {
            this.A04.A06.A0C();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC337313
    public final void ACB(C5525ah c5525ah) {
        Map A01;
        if (c5525ah != this.A04.A00) {
            return;
        }
        this.A04.A0E().removeCallbacks(this.A06);
        this.A04.A01 = c5525ah;
        this.A04.A06.A0F(c5525ah);
        if (!this.A02) {
            this.A02 = true;
            A01 = this.A04.A01(this.A03);
            this.A04.A05(this.A05.A03(EnumC38048H.A05), A01);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC337313
    public final void ACC(C5525ah c5525ah) {
        if (!this.A01) {
            this.A01 = true;
            C4186Eo c4186Eo = this.A04;
            C38008D c38008d = this.A05;
            EnumC38048H enumC38048H = EnumC38048H.A04;
            String[] strArr = A08;
            if (strArr[3].charAt(16) != strArr[0].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "w5hMaJohNUScvyTMb6YchiksjKW7iU2S";
            strArr2[0] = "lwejxTPFHVjkcDrib15s3w6szJ9sWeR6";
            c4186Eo.A05(c38008d.A03(enumC38048H), null);
        }
        this.A04.A0K();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC337313
    public final void ACE(C5525ah c5525ah, C4455JG c4455jg) {
        Map A01;
        if (c5525ah != this.A04.A00) {
            return;
        }
        this.A04.A0E().removeCallbacks(this.A06);
        this.A04.A0M(c5525ah);
        if (!this.A02) {
            this.A02 = true;
            A01 = this.A04.A01(this.A03);
            A01.put(A00(0, 5, 58), String.valueOf(c4455jg.A03().getErrorCode()));
            A01.put(A00(5, 3, 72), String.valueOf(c4455jg.A04()));
            this.A04.A05(this.A05.A03(EnumC38048H.A05), A01);
        }
        this.A04.ABH(c4455jg);
    }
}
