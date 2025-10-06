package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.U9 */
/* loaded from: assets/audience_network.dex */
public class C5125U9 implements InterfaceC4913Qi {
    public static byte[] A03;
    public final /* synthetic */ long A00;
    public final /* synthetic */ C4480Jg A01;
    public final /* synthetic */ C4483Jj A02;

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

    public C5125U9(C4483Jj c4483Jj, C4480Jg c4480Jg, long j2) {
        this.A02 = c4483Jj;
        this.A01 = c4480Jg;
        this.A00 = j2;
    }

    private final void A02(C4925Qu c4925Qu) {
        C5371YA c5371ya;
        long j2;
        C5371YA c5371ya2;
        long j3;
        C4484Jk c4484Jk;
        C5371YA c5371ya3;
        C5371YA c5371ya4;
        long j4;
        C4479Jf.A06(this.A01);
        try {
            InterfaceC4911Qg response = c4925Qu.A00();
            if (response != null) {
                String A64 = response.A64();
                c4484Jk = this.A02.A05;
                c5371ya3 = this.A02.A04;
                C4486Jm serverResponse = c4484Jk.A06(c5371ya3, A64, this.A00);
                if (serverResponse.A01() == EnumC4485Jl.A03) {
                    C5121U5 c5121u5 = (C5121U5) serverResponse;
                    String A04 = c5121u5.A04();
                    AdErrorType adErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(c5121u5.A03(), AdErrorType.ERROR_MESSAGE);
                    if (A04 != null) {
                        A64 = A04;
                    }
                    c5371ya4 = this.A02.A04;
                    InterfaceC33370S A0E = c5371ya4.A0E();
                    j4 = this.A02.A00;
                    A0E.A2r(C4581LM.A01(j4), adErrorTypeFromCode.getErrorCode(), A64, adErrorTypeFromCode.isPublicError());
                    this.A02.A0D(C4455JG.A01(adErrorTypeFromCode, A64));
                    return;
                }
            }
            AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
            String errorMessage = c4925Qu.getMessage();
            c5371ya2 = this.A02.A04;
            InterfaceC33370S A0E2 = c5371ya2.A0E();
            j3 = this.A02.A00;
            A0E2.A2r(C4581LM.A01(j3), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
            this.A02.A0D(C4455JG.A01(adErrorType, errorMessage));
        } catch (JSONException e2) {
            AdErrorType adErrorType2 = AdErrorType.NETWORK_ERROR;
            String errorMessage2 = c4925Qu.getMessage();
            c5371ya = this.A02.A04;
            InterfaceC33370S A0E3 = c5371ya.A0E();
            j2 = this.A02.A00;
            A0E3.A2r(C4581LM.A01(j2), adErrorType2.getErrorCode(), A00(16, 15, 65) + e2.getMessage(), adErrorType2.isPublicError());
            this.A02.A0D(C4455JG.A01(adErrorType2, errorMessage2));
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4913Qi
    public final void AAu(InterfaceC4911Qg interfaceC4911Qg) {
        C4468JU.A05(A00(79, 10, 46), A00(52, 27, 18), A00(0, 8, 90));
        if (interfaceC4911Qg != null) {
            String A64 = interfaceC4911Qg.A64();
            C4479Jf.A06(this.A01);
            this.A02.A0N(A64, this.A00, this.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4913Qi
    public final void ABI(Exception exc) {
        C5371YA c5371ya;
        long j2;
        C4468JU.A05(A00(89, 7, 58), A00(31, 21, 53), A00(8, 8, 45));
        if (C4925Qu.class.equals(exc.getClass())) {
            A02((C4925Qu) exc);
            return;
        }
        AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
        String errorMessage = exc.getMessage();
        c5371ya = this.A02.A04;
        InterfaceC33370S A0E = c5371ya.A0E();
        j2 = this.A02.A00;
        A0E.A2r(C4581LM.A01(j2), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
        this.A02.A0D(C4455JG.A01(adErrorType, errorMessage));
    }
}
