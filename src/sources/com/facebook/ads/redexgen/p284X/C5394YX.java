package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.YX */
/* loaded from: assets/audience_network.dex */
public final class C5394YX implements InterfaceC34271v {
    public static byte[] A03;
    public C36515a A00;
    public C5371YA A01;
    public final NativeAdBase.MediaCacheFlag A02;

    static {
        A03();
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 87);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{59, 52, 33, 60, 35, 48, 100, Byte.MAX_VALUE, 122, Byte.MAX_VALUE, 126, 102, Byte.MAX_VALUE};
    }

    public C5394YX(C36515a c36515a, C5371YA c5371ya, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = c36515a;
        this.A01 = c5371ya;
        this.A02 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34271v
    public final void ABH(C4455JG c4455jg) {
        C4498Jz.A00(new C5397Ya(this, c4455jg));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34271v
    public final void ACD(List<C5525ah> list) {
        C37026Q manager = new C37026Q(this.A01);
        String firstRequestId = A02(6, 7, 70);
        for (C5525ah c5525ah : list) {
            if (A02(6, 7, 70).equals(firstRequestId)) {
                firstRequestId = c5525ah.A0G();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c5525ah.A0E().A0G() != null) {
                    manager.A0b(new C37006O(c5525ah.A0E().A0G().getUrl(), c5525ah.A0E().A0G().getHeight(), c5525ah.A0E().A0G().getWidth(), c5525ah.A0G(), A02(0, 6, 2)));
                }
                if (c5525ah.A0E().A0F() != null) {
                    manager.A0b(new C37006O(c5525ah.A0E().A0F().getUrl(), c5525ah.A0E().A0F().getHeight(), c5525ah.A0E().A0F().getWidth(), c5525ah.A0G(), A02(0, 6, 2)));
                }
                if (!TextUtils.isEmpty(c5525ah.A0E().A0d())) {
                    manager.A0a(new C36986M(c5525ah.A0E().A0d(), c5525ah.A0G(), A02(0, 6, 2), c5525ah.A0E().A0A()));
                }
            }
        }
        manager.A0W(new C5395YY(this, list), new C36956J(firstRequestId, A02(0, 6, 2)));
    }
}
