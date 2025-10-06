package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* renamed from: com.facebook.ads.redexgen.X.YC */
/* loaded from: assets/audience_network.dex */
public class C5373YC implements InterfaceC4891QM {
    public static byte[] A04;
    public static String[] A05 = {"YemVV2CAzinSYko79pvdFyiaYh6Ax0NW", "FtFCRkuseyQck6qipAKyAgz81MNc63Vq", "zQJLp3VKHBLQ3ByylDAuuS44tkTO3MMG", "42Yp5AyXW20j54q75pN0MZ83oMgNP5AR", "H6ih9Bh2z", "6YmusGfII7QcqEjcRVkg771Wm5bkMvFZ", "MrQdRQonl4dLBaJwcA8", "V6zsFfxQuHmo6VBO3CkkHMQL74uZQLm4"};
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ CallableC36976L A02;
    public final /* synthetic */ C36986M A03;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 94);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{24, 3, 6, 3, 2, 26, 3, 62, 33, 44, 45, 39};
    }

    static {
        A01();
    }

    public C5373YC(CallableC36976L callableC36976L, C36986M c36986m, long j2, long j3) {
        this.A02 = callableC36976L;
        this.A03 = c36986m;
        this.A00 = j2;
        this.A01 = j3;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4891QM
    public final void AB7(boolean z) {
        C37537S c37537s;
        BlockingQueue blockingQueue;
        C37537S c37537s2;
        Map map;
        C37537S c37537s3;
        c37537s = this.A02.A01.A04;
        if (C37056T.A06(c37537s)) {
            C37046S c37046s = new C37046S(this.A03.A06, this.A03.A07, A00(7, 5, 22), this.A03.A02, this.A03.A08);
            c37537s2 = this.A02.A01.A04;
            C37056T.A04(c37537s2, c37046s, z);
            if (!z) {
                c37537s3 = this.A02.A01.A04;
                C37056T.A05(c37537s3, this.A03.A06, this.A03.A07, this.A03.A08, A00(7, 5, 22), this.A03.A02, 2112, null, Long.valueOf(this.A00), Long.valueOf(System.currentTimeMillis() - this.A01), null);
            }
            map = C37026Q.A0G;
            if (A05[1].charAt(13) == 'O') {
                throw new RuntimeException();
            }
            A05[1] = "tpujksKgYg5a3fdXCIDkrfoMaur1s0eW";
            map.put(c37046s.A04, c37046s);
        }
        try {
            blockingQueue = this.A02.A00;
            blockingQueue.put(true);
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4891QM
    public final void ABJ(Throwable th) {
        C37537S c37537s;
        BlockingQueue blockingQueue;
        C37537S c37537s2;
        c37537s = this.A02.A01.A04;
        if (C37056T.A06(c37537s)) {
            c37537s2 = this.A02.A01.A04;
            String str = this.A03.A06;
            String str2 = this.A03.A07;
            String str3 = this.A03.A08;
            String A00 = A00(7, 5, 22);
            String str4 = this.A03.A02;
            String th2 = th != null ? th.toString() : A00(0, 7, 51);
            Long valueOf = Long.valueOf(System.currentTimeMillis() - this.A01);
            String[] strArr = A05;
            if (strArr[3].charAt(20) == strArr[0].charAt(20)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[2] = "AayJnSlXKOYoed0ZHJ3UlPrg44Go7inE";
            strArr2[7] = "t2uUu9WqhkybHrBNVhVVT1YnAGopOKs6";
            C37056T.A05(c37537s2, str, str2, str3, A00, str4, 2119, th2, null, valueOf, null);
        }
        try {
            blockingQueue = this.A02.A00;
            blockingQueue.put(false);
        } catch (InterruptedException unused) {
        }
    }
}
