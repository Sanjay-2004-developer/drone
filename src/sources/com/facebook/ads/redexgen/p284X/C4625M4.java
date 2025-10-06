package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import android.view.View;
import java.util.Arrays;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.M4 */
/* loaded from: assets/audience_network.dex */
public final class C4625M4 {
    public static byte[] A00;
    public static String[] A01 = {"Ja1bzDC4XO6MJovALms6", "IsGiV6tW8eEZvxsgDHoXbhWPQfEYRFJe", "F2wXUvOdg1ErZ5Wo6Cgjufn4T4zC8kyY", "0BOYk9mrV7ZAWg7WZWP8YYSS1bLPwSw8", "ohe2pYr3qvUc9pGZYOoHj0caDSEXBlEt", "i3VOTigCB6pNI1", "51BdPbZeK1jUSv1wKhHS", "aZfUmaE3Xil8RoSsFIMTsgdGf"};

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            String[] strArr = A01;
            if (strArr[1].charAt(18) != strArr[4].charAt(18)) {
                throw new RuntimeException();
            }
            A01[3] = "NODd4hgwoPsa2k2MnOsaUDtymSUydbAu";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 118);
            i5++;
        }
    }

    public static void A02() {
        A00 = new byte[]{Base64.padSymbol, 57, 58, 14, 31, 18, 30, 21, 24, 30, 53, 30, 15, 12, 20, 9, 16, 9, 46, 38, 35, 111, 59, 32, 111, Base64.padSymbol, 42, 33, 43, 42, Base64.padSymbol, 111, 1, 46, 59, 38, 57, 42, 111, 59, 42, 34, Utf8.REPLACEMENT_BYTE, 35, 46, 59, 42, 97, 111, 10, 34, Utf8.REPLACEMENT_BYTE, 59, 54, 111, 14, 33, 43, Base64.padSymbol, 32, 38, 43, 111, 25, 38, 42, 56, 111, 56, 38, 35, 35, 111, 45, 42, 111, Base64.padSymbol, 42, 59, 58, Base64.padSymbol, 33, 42, 43, 97, 52, 59, 46, 51, 44, Utf8.REPLACEMENT_BYTE, 5, 46, Utf8.REPLACEMENT_BYTE, 55, 42, 54, 59, 46, Utf8.REPLACEMENT_BYTE};
    }

    static {
        A02();
    }

    public static View A00(C5371YA c5371ya, Throwable th) {
        A03(c5371ya, th);
        return new View(c5371ya);
    }

    public static void A03(C5371YA c5371ya, Throwable th) {
        c5371ya.A07().A9M(A01(85, 15, 44), C37847x.A1v, new C37857y(th));
        Log.e(A01(0, 17, 13), A01(17, 68, 57), th);
    }
}
