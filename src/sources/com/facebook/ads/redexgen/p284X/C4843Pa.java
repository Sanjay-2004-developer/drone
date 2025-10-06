package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.p433io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.Pa */
/* loaded from: assets/audience_network.dex */
public final class C4843Pa {
    public static byte[] A09;
    public static String[] A0A = {"gG8B5BBzXX0tXn8mAXm3GrlCsmKREgEL", "fszKDaGs6AGUXXOQg2WnNIBtS95Yz1Wh", "pnaE4meNhzrzHKSDh8PgaIlwU76aGgw8", "2ARCPk0NRRRG", "SMbVAXo8eG5PUWUAvoNRrVLTO99Zprm", "yA01QlsAfT3JJVyfy2ZKp77MLzjsBWHz", "Xgpz8alFBhAPNTQJpcXFzk4NTQQyuYWJ", "Svb9BuXOcdwLltO0M440Yd8RGfHrN1wk"};
    public final C5371YA A00;
    public final InterfaceC4419If A01;
    public final C4964RX A02;
    public final AbstractC4782Ob A03;
    public final AbstractC4731Nm A04;
    public final AbstractC4651MU A05;
    public final C4987Ru A06;
    public final String A07;
    public final Map<String, String> A08;

    public static String A05(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A09, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 96);
        }
        return new String(copyOfRange);
    }

    public static void A08() {
        A09 = new byte[]{62, 42, 57, 53, Base64.padSymbol, 43};
    }

    static {
        A08();
    }

    public C4843Pa(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, C4964RX c4964rx, String str, Map<String, String> extraParams) {
        AbstractC4731Nm abstractC4731Nm = new AbstractC4731Nm() { // from class: com.facebook.ads.redexgen.X.7F
            public static String[] A01 = {"m3H5fDZT", "tfUidThth72U8se7Apa4PT2ZGwk9ZGOU", "C7sqCneijRx2oiAJ7jgCjnbvSplD6Hvu", "CUEN1UWJGCJ8qOG4MMTMPK9Ub", "uwIe", "I7QxkSDWYBotgEGySbiUy5NvkBUV0QEh", "dizwBFytggLGpocgnk6CXcKxg", "vsUFvcPPfrfWhSaT8AiBmEZ9b5CjjyAT"};

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373473 c373473) {
                String str2;
                C4987Ru c4987Ru;
                str2 = C4843Pa.this.A07;
                C4988Rv c4988Rv = new C4988Rv(str2, c373473.A03(), c373473.A01(), c373473.A02());
                if (c373473.A00() >= 0.05d) {
                    c4988Rv.A06(c373473.A01());
                }
                c4987Ru = C4843Pa.this.A06;
                c4987Ru.A0C(c4988Rv);
                String[] strArr = A01;
                if (strArr[6].length() == strArr[0].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[2] = "q64iGrGvaw5ijPmr6ZKPys7vT4QnDerr";
                strArr2[5] = "OAtIhinrRl4iSEKbz1e7g3lvuawk4XhB";
            }
        };
        this.A04 = abstractC4731Nm;
        AbstractC4651MU abstractC4651MU = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.7D
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373372 c373372) {
                C4843Pa.this.A09();
            }
        };
        this.A05 = abstractC4651MU;
        AbstractC4782Ob abstractC4782Ob = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.7C
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                C4843Pa.this.A09();
            }
        };
        this.A03 = abstractC4782Ob;
        this.A00 = c5371ya;
        this.A01 = interfaceC4419If;
        this.A07 = str;
        this.A08 = extraParams;
        this.A02 = c4964rx;
        this.A06 = new C4987Ru(str);
        c4964rx.getEventBus().A03(abstractC4731Nm, abstractC4651MU, abstractC4782Ob);
    }

    private Map<String, String> A07(String str) {
        HashMap hashMap = new HashMap();
        Map<String, String> map = this.A08;
        if (map != null) {
            hashMap.putAll(map);
        }
        hashMap.put(A05(0, 6, 56), str);
        return hashMap;
    }

    public final void A09() {
        String A04 = C4987Ru.A04(this.A06.A0B());
        if (A04 != null) {
            InterfaceC4419If interfaceC4419If = this.A01;
            if (A0A[4].length() == 13) {
                throw new RuntimeException();
            }
            A0A[3] = "qc6G14080U";
            String encodedFrameData = this.A07;
            interfaceC4419If.A9f(encodedFrameData, A07(A04));
        }
    }

    public final void A0A() {
        C4969Rc c4969Rc = new C4969Rc(this);
        if (this.A02.A0l()) {
            ExecutorC4584LP.A00(c4969Rc);
        } else {
            this.A02.getStateHandler().post(c4969Rc);
        }
    }
}
