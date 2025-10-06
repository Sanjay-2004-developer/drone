package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.Arrays;
import java.util.Locale;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.YO */
/* loaded from: assets/audience_network.dex */
public final class C5385YO implements InterfaceC36685r {
    public static byte[] A02;
    public static final String A03;
    public final InterfaceC36715u A00;
    public final C37026Q A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 112);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{50, 84, 71, 78, 81, 67, 70, 75, 80, 73, 2, 7, 70, 2, 67, 85, 85, 71, 86, 85, 58, 92, 79, 86, 89, 75, 78, 83, 88, 81, 10, 83, 87, 75, 81, 79, 36, 10, 15, 93, 35, 69, 56, Utf8.REPLACEMENT_BYTE, 66, 52, 55, 60, 65, 58, -13, 64, 52, 69, 62, 72, 67, 13, -13, -8, 70, 25, 59, 46, 53, 56, 42, 45, 50, 55, 48, -23, Utf8.REPLACEMENT_BYTE, 50, 45, 46, 56, 3, -23, -18, 60, -33, -82, -31, -31, -79, -78, -81, -81, -88, -35, -77, -82, -83, -88, -84, -84, -32, -76, -88, -36, -83, -36, -82, -88, -83, -36, -83, -36, -32, -83, -33, -35, -34, -34, -32, -81, 58, 60, 47, 48, 47, 62, 45, 50, 19, 12, 9, 12, 13, 21, 12};
    }

    static {
        A02();
        A03 = C5385YO.class.getSimpleName();
    }

    public C5385YO(InterfaceC36715u interfaceC36715u, C5370Y9 c5370y9) {
        this.A00 = interfaceC36715u;
        interfaceC36715u.A3L(new C5387YQ(this));
        this.A01 = new C37026Q(c5370y9);
        A01();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(0, 20, 114), Integer.valueOf(this.A00.A5x().size()));
        }
        for (InterfaceC36745x interfaceC36745x : this.A00.A5x()) {
            switch (C36705t.A00[interfaceC36745x.A84().ordinal()]) {
                case 1:
                    A04(interfaceC36745x.getUrl());
                    break;
                case 2:
                    A06(interfaceC36745x.getUrl());
                    break;
                case 3:
                    A05(interfaceC36745x.getUrl());
                    break;
            }
        }
        this.A01.A0W(new C5386YP(this), new C36956J(A00(81, 36, 11), A00(125, 7, 46)));
    }

    private void A04(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(20, 20, 122), str);
        }
        C37006O c37006o = new C37006O(str, -1, -1, A00(81, 36, 11), A00(125, 7, 46));
        c37006o.A01 = A00(117, 8, 90);
        this.A01.A0b(c37006o);
    }

    private void A05(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(40, 21, 99), str);
        }
        C36986M c36986m = new C36986M(str, A00(81, 36, 11), A00(125, 7, 46));
        c36986m.A04 = true;
        c36986m.A02 = A00(117, 8, 90);
        this.A01.A0X(c36986m);
    }

    private void A06(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(61, 20, 89), str);
        }
        C36986M c36986m = new C36986M(str, A00(81, 36, 11), A00(125, 7, 46));
        c36986m.A04 = false;
        c36986m.A02 = A00(117, 8, 90);
        this.A01.A0a(c36986m);
    }
}
