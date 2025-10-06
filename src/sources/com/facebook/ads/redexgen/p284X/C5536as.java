package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.as */
/* loaded from: assets/audience_network.dex */
public class C5536as extends AbstractRunnableC4507K8 {
    public static byte[] A02;
    public final /* synthetic */ C33650v A00;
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

    public C5536as(C33650v c33650v, JSONObject jSONObject) {
        this.A00 = c33650v;
        this.A01 = jSONObject;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C37537S c37537s;
        C37537S c37537s2;
        CountDownLatch countDownLatch;
        C33640u c33640u;
        C33640u c33640u2;
        CountDownLatch countDownLatch2;
        try {
            countDownLatch = this.A00.A05;
            countDownLatch.await();
            c33640u = this.A00.A02;
            synchronized (c33640u) {
                c33640u2 = this.A00.A02;
                c33640u2.A0B(this.A01);
                countDownLatch2 = this.A00.A06;
                countDownLatch2.countDown();
            }
        } catch (InterruptedException e2) {
            c37537s2 = this.A00.A03;
            c37537s2.A07().A9M(A00(0, 17, 116), C37847x.A1B, new C37857y(e2));
        } catch (JSONException e3) {
            this.A00.A0M();
            c37537s = this.A00.A03;
            c37537s.A07().A9M(A00(0, 17, 116), C37847x.A1A, new C37857y(e3));
        }
    }
}
