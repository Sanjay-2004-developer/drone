package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.Pa, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0984Pa {
    public static byte[] A09;
    public static String[] A0A = {"gG8B5BBzXX0tXn8mAXm3GrlCsmKREgEL", "fszKDaGs6AGUXXOQg2WnNIBtS95Yz1Wh", "pnaE4meNhzrzHKSDh8PgaIlwU76aGgw8", "2ARCPk0NRRRG", "SMbVAXo8eG5PUWUAvoNRrVLTO99Zprm", "yA01QlsAfT3JJVyfy2ZKp77MLzjsBWHz", "Xgpz8alFBhAPNTQJpcXFzk4NTQQyuYWJ", "Svb9BuXOcdwLltO0M440Yd8RGfHrN1wk"};
    public final YA A00;
    public final InterfaceC0812If A01;
    public final RX A02;
    public final AbstractC0959Ob A03;
    public final AbstractC0944Nm A04;
    public final MU A05;
    public final C1056Ru A06;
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

    public C0984Pa(YA ya, InterfaceC0812If interfaceC0812If, RX rx, String str, Map<String, String> extraParams) {
        AbstractC0944Nm abstractC0944Nm = new AbstractC0944Nm() { // from class: com.facebook.ads.redexgen.X.7F
            public static String[] A01 = {"m3H5fDZT", "tfUidThth72U8se7Apa4PT2ZGwk9ZGOU", "C7sqCneijRx2oiAJ7jgCjnbvSplD6Hvu", "CUEN1UWJGCJ8qOG4MMTMPK9Ub", "uwIe", "I7QxkSDWYBotgEGySbiUy5NvkBUV0QEh", "dizwBFytggLGpocgnk6CXcKxg", "vsUFvcPPfrfWhSaT8AiBmEZ9b5CjjyAT"};

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC05708a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass73 anonymousClass73) {
                String str2;
                C1056Ru c1056Ru;
                str2 = C0984Pa.this.A07;
                C1057Rv c1057Rv = new C1057Rv(str2, anonymousClass73.A03(), anonymousClass73.A01(), anonymousClass73.A02());
                if (anonymousClass73.A00() >= 0.05d) {
                    c1057Rv.A06(anonymousClass73.A01());
                }
                c1056Ru = C0984Pa.this.A06;
                c1056Ru.A0C(c1057Rv);
                String[] strArr = A01;
                if (strArr[6].length() == strArr[0].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[2] = "q64iGrGvaw5ijPmr6ZKPys7vT4QnDerr";
                strArr2[5] = "OAtIhinrRl4iSEKbz1e7g3lvuawk4XhB";
            }
        };
        this.A04 = abstractC0944Nm;
        MU mu = new MU() { // from class: com.facebook.ads.redexgen.X.7D
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC05708a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass72 anonymousClass72) {
                C0984Pa.this.A09();
            }
        };
        this.A05 = mu;
        AbstractC0959Ob abstractC0959Ob = new AbstractC0959Ob() { // from class: com.facebook.ads.redexgen.X.7C
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC05708a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass75 anonymousClass75) {
                C0984Pa.this.A09();
            }
        };
        this.A03 = abstractC0959Ob;
        this.A00 = ya;
        this.A01 = interfaceC0812If;
        this.A07 = str;
        this.A08 = extraParams;
        this.A02 = rx;
        this.A06 = new C1056Ru(str);
        rx.getEventBus().A03(abstractC0944Nm, mu, abstractC0959Ob);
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
        String A04 = C1056Ru.A04(this.A06.A0B());
        if (A04 != null) {
            InterfaceC0812If interfaceC0812If = this.A01;
            if (A0A[4].length() == 13) {
                throw new RuntimeException();
            }
            A0A[3] = "qc6G14080U";
            String encodedFrameData = this.A07;
            interfaceC0812If.A9f(encodedFrameData, A07(A04));
        }
    }

    public final void A0A() {
        C1038Rc c1038Rc = new C1038Rc(this);
        if (this.A02.A0l()) {
            LP.A00(c1038Rc);
        } else {
            this.A02.getStateHandler().post(c1038Rc);
        }
    }
}
