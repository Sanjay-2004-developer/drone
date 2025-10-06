package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONException;

/* loaded from: assets/audience_network.dex */
public class U9 implements InterfaceC1018Qi {
    public static byte[] A03;
    public final /* synthetic */ long A00;
    public final /* synthetic */ C0838Jg A01;
    public final /* synthetic */ C0840Jj A02;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 10);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{97, 52, 101, 97, 96, 101, 105, 53, 16, 70, 18, 30, 70, 16, 65, 68, 1, 24, 4, 5, 14, 51, 40, 46, 59, Utf8.REPLACEMENT_BYTE, 34, 36, 37, 113, 107, 108, 90, 77, 73, 90, 77, 31, 90, 77, 77, 80, 77, 31, 80, 92, 92, 74, 77, 77, 90, 91, 75, 125, 106, 110, 125, 106, 56, 106, 125, 104, 116, 113, 125, 124, 56, 107, 109, 123, 123, 125, 107, 107, 126, 109, 116, 116, 97, 75, 74, 103, 75, 73, 84, 72, 65, 80, 65, 95, 94, 117, 66, 66, 95, 66};
    }

    public U9(C0840Jj c0840Jj, C0838Jg c0838Jg, long j2) {
        this.A02 = c0840Jj;
        this.A01 = c0838Jg;
        this.A00 = j2;
    }

    private final void A02(C1030Qu c1030Qu) {
        YA ya;
        long j2;
        YA ya2;
        long j3;
        C0841Jk c0841Jk;
        YA ya3;
        YA ya4;
        long j4;
        Jf.A06(this.A01);
        try {
            InterfaceC1016Qg response = c1030Qu.A00();
            if (response != null) {
                String A64 = response.A64();
                c0841Jk = this.A02.A05;
                ya3 = this.A02.A04;
                C0843Jm serverResponse = c0841Jk.A06(ya3, A64, this.A00);
                if (serverResponse.A01() == EnumC0842Jl.A03) {
                    U5 u5 = (U5) serverResponse;
                    String A04 = u5.A04();
                    AdErrorType adErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(u5.A03(), AdErrorType.ERROR_MESSAGE);
                    if (A04 != null) {
                        A64 = A04;
                    }
                    ya4 = this.A02.A04;
                    C0S A0E = ya4.A0E();
                    j4 = this.A02.A00;
                    A0E.A2r(LM.A01(j4), adErrorTypeFromCode.getErrorCode(), A64, adErrorTypeFromCode.isPublicError());
                    this.A02.A0D(JG.A01(adErrorTypeFromCode, A64));
                    return;
                }
            }
            AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
            String errorMessage = c1030Qu.getMessage();
            ya2 = this.A02.A04;
            C0S A0E2 = ya2.A0E();
            j3 = this.A02.A00;
            A0E2.A2r(LM.A01(j3), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
            this.A02.A0D(JG.A01(adErrorType, errorMessage));
        } catch (JSONException e2) {
            AdErrorType adErrorType2 = AdErrorType.NETWORK_ERROR;
            String errorMessage2 = c1030Qu.getMessage();
            ya = this.A02.A04;
            C0S A0E3 = ya.A0E();
            j2 = this.A02.A00;
            A0E3.A2r(LM.A01(j2), adErrorType2.getErrorCode(), A00(16, 15, 65) + e2.getMessage(), adErrorType2.isPublicError());
            this.A02.A0D(JG.A01(adErrorType2, errorMessage2));
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1018Qi
    public final void AAu(InterfaceC1016Qg interfaceC1016Qg) {
        JU.A05(A00(79, 10, 46), A00(52, 27, 18), A00(0, 8, 90));
        if (interfaceC1016Qg != null) {
            String A64 = interfaceC1016Qg.A64();
            Jf.A06(this.A01);
            this.A02.A0N(A64, this.A00, this.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1018Qi
    public final void ABI(Exception exc) {
        YA ya;
        long j2;
        JU.A05(A00(89, 7, 58), A00(31, 21, 53), A00(8, 8, 45));
        if (C1030Qu.class.equals(exc.getClass())) {
            A02((C1030Qu) exc);
            return;
        }
        AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
        String errorMessage = exc.getMessage();
        ya = this.A02.A04;
        C0S A0E = ya.A0E();
        j2 = this.A02.A00;
        A0E.A2r(LM.A01(j2), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
        this.A02.A0D(JG.A01(adErrorType, errorMessage));
    }
}
