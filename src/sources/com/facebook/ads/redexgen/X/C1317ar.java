package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.ar, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1317ar extends K8 {
    public static byte[] A02;
    public static String[] A03 = {"CdCLIQRd", "Gozok8EGiq89CC7S8QZsNr", "pl5lQHAXyLio1ost", "M44cRouQCRL7K0vypo2P04DU", "Y2GzUIW8g3L", "Bs9wehYqNd3BdGUVOwkaAN", "ajmsB695tQiR2xtfKUGvlSwazulcZzs7", "Sy9bhDNhoUd7kDt0yrvFBLns12VVbk64"};
    public final /* synthetic */ C03970v A00;
    public final /* synthetic */ String A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            int i6 = (copyOfRange[i5] - i4) - 47;
            if (A03[6].charAt(27) != 'c') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[5] = "CuQnTMvQt2iEBPylhK7T15";
            strArr[1] = "FSZFy24WJ9CShZHmahty6u";
            copyOfRange[i5] = (byte) i6;
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        if (A03[6].charAt(27) != 'c') {
            throw new RuntimeException();
        }
        A03[3] = "LuOw";
        A02 = new byte[]{-99, -87, -100, -88, -84, -100, -91, -102, -80, -106, -102, -104, -89, -89, -96, -91, -98};
    }

    static {
        A02();
    }

    public C1317ar(C03970v c03970v, String str) {
        this.A00 = c03970v;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        C7S c7s;
        C7S c7s2;
        CountDownLatch countDownLatch;
        C03960u c03960u;
        C03960u c03960u2;
        C03960u c03960u3;
        boolean A0J;
        C03960u c03960u4;
        try {
            countDownLatch = this.A00.A06;
            countDownLatch.await();
            c03960u = this.A00.A02;
            synchronized (c03960u) {
                c03960u2 = this.A00.A02;
                Iterator<String> keys = c03960u2.A05().keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    A0J = this.A00.A0J(this.A01);
                    if (A0J) {
                        C03970v c03970v = this.A00;
                        c03960u4 = c03970v.A02;
                        c03970v.A0E((C1Q) c03960u4.A05().get(next), next, next.equals(this.A01));
                    }
                }
                c03960u3 = this.A00.A02;
                c03960u3.A06();
                this.A00.A08();
            }
        } catch (InterruptedException e2) {
            c7s2 = this.A00.A03;
            InterfaceC05667w A07 = c7s2.A07();
            String encryptedId = A00(0, 17, 8);
            A07.A9M(encryptedId, C05677x.A1B, new C05687y(e2));
        } catch (JSONException e3) {
            this.A00.A0M();
            c7s = this.A00.A03;
            InterfaceC05667w A072 = c7s.A07();
            String encryptedId2 = A00(0, 17, 8);
            A072.A9M(encryptedId2, C05677x.A1A, new C05687y(e3));
        }
    }
}
