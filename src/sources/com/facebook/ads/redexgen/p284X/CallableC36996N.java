package com.facebook.ads.redexgen.p284X;

import android.net.TrafficStats;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: com.facebook.ads.redexgen.X.6N */
/* loaded from: assets/audience_network.dex */
public class CallableC36996N implements Callable<Boolean> {
    public static byte[] A02;
    public static String[] A03 = {"4L70rbdc", "PBHhMXx0npnpwTY", "91GJPzFmEyeOW3DYeKz29HPCrWXW0gNC", "umTRidE45okZulrVlJrHIV8", "kRbho3HgdeG0CdJ8rA209tRImftPXEnI", "60YY30c8MY", "ZuHjaYDngPTOcLYvMZdLe8TI8ruUn8GD", "lL0vcWHD5F"};
    public final C36986M A00;
    public final /* synthetic */ C37026Q A01;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 32);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{114, 126, 109, 116, 106, 111, 43, 52, 57, 56, 50};
        if (A03[1].length() != 15) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[7] = "XFV0lH04tD";
        strArr[5] = "8rdCtS3Igw";
    }

    static {
        A02();
    }

    public CallableC36996N(C37026Q c37026q, C36986M c36986m) {
        this.A01 = c37026q;
        this.A00 = c36986m;
    }

    private final Boolean A00() {
        String A01;
        C37537S c37537s;
        C37537S c37537s2;
        InterfaceC330900 A032;
        Map map;
        if (C4499K0.A02(this)) {
            return null;
        }
        try {
            TrafficStats.setThreadStatsTag(61453);
            if (this.A00.A04) {
                A01 = A01(0, 6, 63);
            } else {
                A01 = A01(6, 5, 125);
            }
            String str = this.A00.A08;
            String creativeType = this.A00.A07;
            C331506 c331506 = new C331506(str, creativeType, this.A00.A06, A01, this.A00.A02, this.A00.A05);
            c331506.A04 = this.A00.A03;
            c331506.A02 = this.A00.A01;
            c331506.A05 = this.A00.A04;
            c37537s = this.A01.A04;
            if (C37056T.A06(c37537s)) {
                map = C37026Q.A0F;
                map.put(this.A00.A08, c331506);
            }
            c37537s2 = this.A01.A04;
            A032 = C37026Q.A03(c37537s2.A01());
            return Boolean.valueOf(A032.AEj(c331506) != null);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            return null;
        }
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
        if (C4499K0.A02(this)) {
            return null;
        }
        try {
            return A00();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            return null;
        }
    }
}
