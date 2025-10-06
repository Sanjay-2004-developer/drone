package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.p433io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.6H */
/* loaded from: assets/audience_network.dex */
public final class C36936H {
    public static byte[] A03;
    public static String[] A04 = {"fwnF9NqGlDDvd3tmLjHzlBLQ0vKEWHbi", "JyVh64c57ZQhNNoyVwIaBwBMCWCp47TX", "NiVjB9zhlvCIBmozr5iuMf4XPmRpTykj", "aMEAUKQnrJbxe7", "r8tEg4U8ig5A4Tipsx9WF382DZkzVk0N", "", "NXFd2c7X4J9ga52f6GNSRbndM6EeYerJ", "Iv2mUp4tdjLGTNz"};
    public static final AtomicBoolean A05;
    public C5370Y9 A00;
    public String A01;
    public final C4565L6 A02 = new C4565L6(300000000000L, new C5378YH(this));

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 91);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A03 = new byte[]{114, 125, 114, Byte.MAX_VALUE, 124, 116, 42, 33, 48, 51, 43, 54, 47, 59, 48, Base64.padSymbol, 52, 33, 75, 93, 75, 75, 81, 87, 86, 71, 76, 81, 85, 93};
    }

    static {
        A04();
        A05 = new AtomicBoolean(false);
    }

    public static InterfaceC38118P A00(C5370Y9 c5370y9) {
        if (C4403IP.A11(c5370y9)) {
            return C38128Q.A01(A01(0, 6, 104), A01(18, 12, 67), A01(6, 12, 63));
        }
        C5342Xh A00 = C38128Q.A00();
        String[] strArr = A04;
        if (strArr[2].charAt(0) != strArr[6].charAt(0)) {
            throw new RuntimeException();
        }
        A04[0] = "UkANKLN4N59lG96lj5R5seL3Uvk1PYyc";
        return A00;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        C5370Y9 c5370y9;
        synchronized (this) {
            c5370y9 = this.A00;
        }
        if (c5370y9 == null) {
            return;
        }
        String A0B = C38148S.A00().A01(c5370y9, true).A0B(A00(c5370y9));
        synchronized (this) {
            this.A01 = A0B;
        }
    }

    public static void A03() {
        A05.set(true);
    }

    public final synchronized String A06(C5370Y9 c5370y9) {
        this.A00 = c5370y9;
        c5370y9.A07().AA1();
        if (this.A00.A06().AFY() || ((A05.get() && C4403IP.A1Z(this.A00)) || this.A01 == null)) {
            A02();
            this.A02.A04().A03();
            A05.set(false);
        }
        this.A02.A06();
        return this.A01;
    }

    public final void A07() {
        this.A02.A05();
    }
}
