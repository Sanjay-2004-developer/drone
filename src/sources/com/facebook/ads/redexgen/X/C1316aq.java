package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.aq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1316aq extends K8 {
    public static byte[] A02;
    public static String[] A03 = {"oskFp91e5pmXbfqncEKHUOJlooKh56jY", "lReJ4EGI0ZfzcS4beAfFSCPJefxJWm51", "X9zy5AMUM8AKtatrcfePQZWL0uWUICrn", "wxwSRA3odXIdIsY7f5yZfv3v7", "O6Pxh8VVn00f1EJnP312TgPdEktEk3X8", "2QJh3yF6", "0YwPA87fpumxZ406JTpoKHsZ368w", "aJIZZEX98MAeULDgBorQq277OQTM9IaN"};
    public final /* synthetic */ C03970v A00;
    public final /* synthetic */ String A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 67);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        byte[] bArr = {29, 41, 28, 40, 44, 28, 37, 26, 48, 22, 26, 24, 39, 39, 32, 37, 30};
        String[] strArr = A03;
        if (strArr[2].charAt(10) != strArr[7].charAt(10)) {
            throw new RuntimeException();
        }
        A03[5] = "QkfkB";
        A02 = bArr;
    }

    static {
        A02();
    }

    public C1316aq(C03970v c03970v, String str) {
        this.A00 = c03970v;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        C7S c7s;
        C7S c7s2;
        CountDownLatch countDownLatch;
        boolean A0J;
        C03960u c03960u;
        C03960u c03960u2;
        C03960u c03960u3;
        String A00 = A00(0, 17, 116);
        try {
            countDownLatch = this.A00.A06;
            countDownLatch.await();
            A0J = this.A00.A0J(this.A01);
            if (A0J) {
                c03960u = this.A00.A02;
                ((C1Q) c03960u.A05().get(this.A01)).A04((int) (System.currentTimeMillis() / 1000));
                c03960u2 = this.A00.A02;
                c03960u2.A07(this.A01);
                c03960u3 = this.A00.A02;
                c03960u3.A06();
                this.A00.A08();
            }
        } catch (InterruptedException e2) {
            c7s2 = this.A00.A03;
            c7s2.A07().A9M(A00, C05677x.A1B, new C05687y(e2));
        } catch (JSONException e3) {
            this.A00.A0M();
            c7s = this.A00.A03;
            c7s.A07().A9M(A00, C05677x.A1A, new C05687y(e3));
        }
    }
}
