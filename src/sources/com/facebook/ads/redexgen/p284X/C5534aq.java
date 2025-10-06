package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.aq */
/* loaded from: assets/audience_network.dex */
public class C5534aq extends AbstractRunnableC4507K8 {
    public static byte[] A02;
    public static String[] A03 = {"oskFp91e5pmXbfqncEKHUOJlooKh56jY", "lReJ4EGI0ZfzcS4beAfFSCPJefxJWm51", "X9zy5AMUM8AKtatrcfePQZWL0uWUICrn", "wxwSRA3odXIdIsY7f5yZfv3v7", "O6Pxh8VVn00f1EJnP312TgPdEktEk3X8", "2QJh3yF6", "0YwPA87fpumxZ406JTpoKHsZ368w", "aJIZZEX98MAeULDgBorQq277OQTM9IaN"};
    public final /* synthetic */ C33650v A00;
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

    public C5534aq(C33650v c33650v, String str) {
        this.A00 = c33650v;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C37537S c37537s;
        C37537S c37537s2;
        CountDownLatch countDownLatch;
        boolean A0J;
        C33640u c33640u;
        C33640u c33640u2;
        C33640u c33640u3;
        String A00 = A00(0, 17, 116);
        try {
            countDownLatch = this.A00.A06;
            countDownLatch.await();
            A0J = this.A00.A0J(this.A01);
            if (A0J) {
                c33640u = this.A00.A02;
                ((C33961Q) c33640u.A05().get(this.A01)).A04((int) (System.currentTimeMillis() / 1000));
                c33640u2 = this.A00.A02;
                c33640u2.A07(this.A01);
                c33640u3 = this.A00.A02;
                c33640u3.A06();
                this.A00.A08();
            }
        } catch (InterruptedException e2) {
            c37537s2 = this.A00.A03;
            c37537s2.A07().A9M(A00, C37847x.A1B, new C37857y(e2));
        } catch (JSONException e3) {
            this.A00.A0M();
            c37537s = this.A00.A03;
            c37537s.A07().A9M(A00, C37847x.A1A, new C37857y(e3));
        }
    }
}
