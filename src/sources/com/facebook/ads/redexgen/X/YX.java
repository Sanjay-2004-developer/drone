package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class YX implements InterfaceC04231v {
    public static byte[] A03;
    public C05035a A00;
    public YA A01;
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

    public YX(C05035a c05035a, YA ya, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = c05035a;
        this.A01 = ya;
        this.A02 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04231v
    public final void ABH(JG jg) {
        C0855Jz.A00(new C1214Ya(this, jg));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04231v
    public final void ACD(List<C1307ah> list) {
        C6Q manager = new C6Q(this.A01);
        String firstRequestId = A02(6, 7, 70);
        for (C1307ah c1307ah : list) {
            if (A02(6, 7, 70).equals(firstRequestId)) {
                firstRequestId = c1307ah.A0G();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c1307ah.A0E().A0G() != null) {
                    manager.A0b(new C6O(c1307ah.A0E().A0G().getUrl(), c1307ah.A0E().A0G().getHeight(), c1307ah.A0E().A0G().getWidth(), c1307ah.A0G(), A02(0, 6, 2)));
                }
                if (c1307ah.A0E().A0F() != null) {
                    manager.A0b(new C6O(c1307ah.A0E().A0F().getUrl(), c1307ah.A0E().A0F().getHeight(), c1307ah.A0E().A0F().getWidth(), c1307ah.A0G(), A02(0, 6, 2)));
                }
                if (!TextUtils.isEmpty(c1307ah.A0E().A0d())) {
                    manager.A0a(new C6M(c1307ah.A0E().A0d(), c1307ah.A0G(), A02(0, 6, 2), c1307ah.A0E().A0A()));
                }
            }
        }
        manager.A0W(new YY(this, list), new C6J(firstRequestId, A02(0, 6, 2)));
    }
}
