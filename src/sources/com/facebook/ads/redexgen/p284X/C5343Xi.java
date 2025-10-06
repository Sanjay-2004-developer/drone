package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;

/* renamed from: com.facebook.ads.redexgen.X.Xi */
/* loaded from: assets/audience_network.dex */
public final class C5343Xi implements InterfaceC37557U {
    public static C5343Xi A07;
    public static byte[] A08;
    public static String[] A09 = {"kZNWMB05A80rolZkZr5gINRkemJedumA", "PGnlsDLswmZGHAGkHnqyou4j", "CQczeQcoxNMNqPeDO5UPH4delPie3CF6", "Ozs7AQnIuhnl4TF488yhCLnc3lqg3Tqv", "QUMQF15y8F49TOv2Mbtf3pi6YRJU7tsl", "iRM3Hx3PCEqf", "8yEJzjy1AvS4vnL", "zEXAgd0MZ6iopjt"};
    public InterfaceC33400V A00;
    public InterfaceC37066U A01;
    public InterfaceC37547T A02;
    public InterfaceC37707j A03;
    public C38098N A04;
    public InterfaceC4431Ir A05;
    public InterfaceC4296Ge A06;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String A06(int r4, int r5, int r6) {
        /*
            byte[] r1 = com.facebook.ads.redexgen.p284X.C5343Xi.A08
            int r0 = r4 + r5
            byte[] r3 = java.util.Arrays.copyOfRange(r1, r4, r0)
            r4 = 0
        L9:
            int r5 = r3.length
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5343Xi.A09
            r0 = 6
            r1 = r2[r0]
            r0 = 7
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L22
        L1c:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L22:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5343Xi.A09
            java.lang.String r1 = "Hv2WK1fJh7GnXaP"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "jwUFRNkRPBL5IaL"
            r0 = 7
            r2[r0] = r1
            if (r4 >= r5) goto L5c
            r5 = r3[r4]
            int r5 = r5 - r6
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5343Xi.A09
            r0 = 4
            r1 = r2[r0]
            r0 = 0
            r2 = r2[r0]
            r0 = 26
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L48
            goto L1c
        L48:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5343Xi.A09
            java.lang.String r1 = "3jbuj6iR6sIerVLqEJ9xAsC0KuP7QrbG"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "qsuffxm3RCjhy50iWQEl04Txy4tWGAPw"
            r0 = 3
            r2[r0] = r1
            int r0 = r5 + (-98)
            byte r0 = (byte) r0
            r3[r4] = r0
            int r4 = r4 + 1
            goto L9
        L5c:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5343Xi.A06(int, int, int):java.lang.String");
    }

    public static void A07() {
        A08 = new byte[]{-61, -57, -14, -58, -56, -64, -60, -62, -16, 2, 16, 16, 6, 12, 11, -67, 1, -2, 17, -2, -67, 6, 11, 6, 17, 6, -2, 9, 6, 23, 2, 1, 33, 20, 31, 30, 33, 35, 2, 20, 34, 34, 24, 30, 29, -13, 16, 35, 16, -8, 29, 24, 35, 24, 16, 27, 24, 41, 20, 19};
        if (A09[1].length() == 32) {
            throw new RuntimeException();
        }
        String[] strArr = A09;
        strArr[2] = "XQj6tBQR93KUWcmqG7acynHpkyXbPHo4";
        strArr[3] = "0fPU7ngiro1m2vFzwgFa3cBnolZ3o5pA";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0C(C5370Y9 c5370y9) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(c5370y9);
        InterfaceC4296Ge A05 = A05(c5370y9, this.A03, A03(c5370y9));
        this.A06 = A05;
        A09(c5370y9, A00(c5370y9, A05));
        A0A(c5370y9, this.A06);
        A0B(c5370y9, this.A06);
        InterfaceC4296Ge interfaceC4296Ge = this.A06;
        if (interfaceC4296Ge != null) {
            interfaceC4296Ge.A5i();
        }
    }

    static {
        A07();
    }

    public static InterfaceC36715u A00(C5370Y9 c5370y9, InterfaceC4296Ge interfaceC4296Ge) {
        if (!C4403IP.A1Q(c5370y9) || interfaceC4296Ge == null) {
            return null;
        }
        return AbstractC36725v.A00().A00(interfaceC4296Ge);
    }

    public static InterfaceC37707j A01(C5370Y9 c5370y9) {
        return AbstractC37717k.A00().A00(c5370y9, new C5350Xp());
    }

    public static synchronized C5343Xi A02() {
        C5343Xi c5343Xi;
        synchronized (C5343Xi.class) {
            if (A07 == null) {
                A07 = new C5343Xi();
            }
            c5343Xi = A07;
        }
        return c5343Xi;
    }

    public static InterfaceC4912Qh A03(C5370Y9 c5370y9) {
        if (!C4403IP.A1M(c5370y9)) {
            return null;
        }
        return C4930Qz.A01(c5370y9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    /* renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final synchronized InterfaceC4296Ge A7y() {
        return this.A06;
    }

    public static InterfaceC4296Ge A05(C5370Y9 c5370y9, InterfaceC37707j interfaceC37707j, InterfaceC4912Qh interfaceC4912Qh) {
        if (!C4403IP.A2A(c5370y9) || interfaceC4912Qh == null) {
            return null;
        }
        return AbstractC4953RM.A00().A00(c5370y9, interfaceC37707j, interfaceC4912Qh, C4488Jo.A04(c5370y9), new C5344Xj(new C4480Jg(c5370y9, A06(0, 0, 122), null, EnumC4459JL.A07, AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT ? AdSettings.getTestAdType().getAdTypeString() : null, 0, AdSettings.isTestMode(c5370y9), AdSettings.isMixedAudience(), new C4464JQ(), C4572LD.A01(C4403IP.A0J(c5370y9)), null, null), c5370y9), C4951RK.A00().A00());
    }

    public static void A08() {
        String A06 = A06(8, 24, 59);
        if (A09[5].length() == 20) {
            throw new RuntimeException();
        }
        A09[5] = "4ii3kc4oT9MJsiDOLfNQb5ib2";
        C4468JU.A05(A06(32, 28, 77), A06, A06(0, 8, 46));
    }

    public static void A09(C5370Y9 c5370y9, InterfaceC36715u interfaceC36715u) {
        if (!C4403IP.A1Q(c5370y9) || interfaceC36715u == null) {
            return;
        }
        AbstractC36695s.A00().A00(interfaceC36715u, c5370y9);
    }

    public static void A0A(C5370Y9 c5370y9, InterfaceC4296Ge interfaceC4296Ge) {
        if (!C4403IP.A0k(c5370y9) || interfaceC4296Ge == null) {
            return;
        }
        new C36916F(c5370y9, interfaceC4296Ge, new C36926G(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(C5370Y9 c5370y9, InterfaceC4296Ge interfaceC4296Ge) {
        if (interfaceC4296Ge == null) {
            return;
        }
        C4406IS.A00(c5370y9, interfaceC4296Ge);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final InterfaceC4419If A5q(C5370Y9 c5370y9) {
        return C5159Uh.A01(c5370y9);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final synchronized InterfaceC37547T A65(C37537S c37537s) {
        if (this.A02 == null) {
            this.A02 = new C5345Xk(this);
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final synchronized InterfaceC37066U A6G() {
        if (this.A01 == null) {
            this.A01 = new C5372YB();
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final synchronized InterfaceC37707j A6d(C37537S c37537s) {
        if (this.A03 == null) {
            this.A03 = A01(c37537s.A01());
        }
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final synchronized InterfaceC37837w A6e(C37537S c37537s) {
        return new C5359Xy(c37537s);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final synchronized InterfaceC37567V A6o(C37537S c37537s) {
        return new C4130Du(this, c37537s);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final synchronized InterfaceC33400V A70(C37537S c37537s) {
        if (!C4403IP.A0w(c37537s)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = AbstractC33410W.A00().A00(new C5348Xn(c37537s));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final synchronized InterfaceC37587X A7i(C37537S c37537s) {
        return new C5346Xl(c37537s);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final C5370Y9 A7j(Context context) {
        C5370Y9 sdkContext = C37527R.A00();
        if (sdkContext == null) {
            C5370Y9 sdkContext2 = new C5370Y9(context, this);
            C37527R.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final synchronized InterfaceC4431Ir A7k(C5370Y9 c5370y9) {
        if (this.A05 == null) {
            this.A05 = new C5166Uo(c5370y9);
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37557U
    public final synchronized C38098N A7q() {
        if (this.A04 == null) {
            this.A04 = new C38098N();
            A08();
        }
        return this.A04;
    }
}
