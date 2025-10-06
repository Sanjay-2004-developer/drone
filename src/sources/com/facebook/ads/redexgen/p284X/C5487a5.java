package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Map;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.a5 */
/* loaded from: assets/audience_network.dex */
public class C5487a5 extends AbstractRunnableC4507K8 {
    public static byte[] A05;
    public static String[] A06 = {"Gpv8eHHTEOtePQmo1OD6muRo415gTvmp", "m8VLVbL9uinkegCEMoYL3DBV4Qd", "9DesmfPYImwpHbFMCkN8D4N2A0eEtTnA", "p6qK7niiHhY9MGJ6cPP69YBKuDETC8Y4", "5iURk91XNbuPvrJWt8OL2zSUhjl2Moa0", "44pBDqZwGccZEwpE1ClPCXXxeIB", "3LUdHIp1lrC6CN8jsqyi77AXm4NZ0z", "iLxtTrJV"};
    public final /* synthetic */ long A00;
    public final /* synthetic */ C5525ah A01;
    public final /* synthetic */ C34241s A02;
    public final /* synthetic */ C4186Eo A03;
    public final /* synthetic */ C38008D A04;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            String[] strArr = A06;
            if (strArr[1].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A06[2] = "zvIoaGxek6NRisBEUIKkM8UdU9N5bmYn";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 50);
            i5++;
        }
    }

    public static void A02() {
        A05 = new byte[]{33, Base64.padSymbol, 19, 54, 51, 34, 38, 55, 32, 114, 38, 59, Utf8.REPLACEMENT_BYTE, 55, Base64.padSymbol, 39, 38, 124, 90, 77, 77, 80, 77, 36, 58, 46, 119, 106, 110, 102, 108, 118, 119};
        if (A06[4].charAt(21) == 'x') {
            throw new RuntimeException();
        }
        A06[2] = "OuAVUMSSWbttlxL4z5HkeS5T535dgvDy";
    }

    static {
        A02();
    }

    public C5487a5(C4186Eo c4186Eo, C34241s c34241s, C5525ah c5525ah, long j2, C38008D c38008d) {
        this.A03 = c4186Eo;
        this.A02 = c34241s;
        this.A01 = c5525ah;
        this.A00 = j2;
        this.A04 = c38008d;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        Map A01;
        this.A03.A0P(this.A02);
        this.A03.A0M(this.A01);
        A01 = this.A03.A01(this.A00);
        A01.put(A00(18, 5, 13), A00(0, 2, 62));
        A01.put(A00(23, 3, 123), A00(26, 7, 49));
        this.A03.A05(this.A04.A03(EnumC38048H.A05), A01);
        this.A03.ABH(new C4455JG(AdErrorType.NETWORK_ERROR, A00(2, 16, 96)));
    }
}
