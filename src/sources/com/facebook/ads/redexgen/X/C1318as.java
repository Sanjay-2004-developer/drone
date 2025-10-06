package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.as, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1318as extends K8 {
    public static byte[] A02;
    public final /* synthetic */ C03970v A00;
    public final /* synthetic */ JSONObject A01;

    static {
        A02();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 21);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{7, 19, 4, 16, 20, 4, 15, 2, 24, 62, 2, 0, 17, 17, 8, 15, 6};
    }

    public C1318as(C03970v c03970v, JSONObject jSONObject) {
        this.A00 = c03970v;
        this.A01 = jSONObject;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        C7S c7s;
        C7S c7s2;
        CountDownLatch countDownLatch;
        C03960u c03960u;
        C03960u c03960u2;
        CountDownLatch countDownLatch2;
        try {
            countDownLatch = this.A00.A05;
            countDownLatch.await();
            c03960u = this.A00.A02;
            synchronized (c03960u) {
                c03960u2 = this.A00.A02;
                c03960u2.A0B(this.A01);
                countDownLatch2 = this.A00.A06;
                countDownLatch2.countDown();
            }
        } catch (InterruptedException e2) {
            c7s2 = this.A00.A03;
            c7s2.A07().A9M(A00(0, 17, 116), C05677x.A1B, new C05687y(e2));
        } catch (JSONException e3) {
            this.A00.A0M();
            c7s = this.A00.A03;
            c7s.A07().A9M(A00(0, 17, 116), C05677x.A1A, new C05687y(e3));
        }
    }
}
