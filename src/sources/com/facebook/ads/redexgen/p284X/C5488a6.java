package com.facebook.ads.redexgen.p284X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import java.util.Arrays;
import kotlin.p433io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.a6 */
/* loaded from: assets/audience_network.dex */
public class C5488a6 implements InterfaceC33680y {
    public static byte[] A02;
    public static String[] A03 = {"CodBKn6Rx4Nd2NCJ9VlYeJoUvBmT0K9p", "5Rf8WjvcJZOUdeEvkpnEyeT6h0OK8cqO", "9H9umRBAwWbsUQsHVAjP1GvoefoGWKiv", "nqryT6E7", "BkgpBj4q", "vUmBCwuwnOwC6wDkIlhiKnb32h6Srhe1", "47HB5bdSxtP74yDXUEGozfNjn4WOkRGN", "xids5JFtyjlo4uGEh5DI8Wwgi7h0jVQM"};
    public final /* synthetic */ C4194Ew A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            int i6 = (copyOfRange[i5] ^ i4) ^ 34;
            String[] strArr = A03;
            if (strArr[5].charAt(5) == strArr[1].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "sVZQ6Ml9fBzEITS5ybXWTtwXQoWqWbAN";
            strArr2[1] = "MwEMOJFXQFuJpU8zWQ85tYeWswvxAO3B";
            copyOfRange[i5] = (byte) i6;
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{111, 56, 99, 98, 56, 56, 56, 58, 15, 42, 47, 62, 58, 43, 60, 110, 39, Base64.padSymbol, 110, 32, 59, 34, 34, 110, 33, 32, 110, 34, 33, 47, 42, 7, 32, 58, 43, 60, Base64.padSymbol, 58, 39, 58, 39, 47, 34, 15, 42, 93, 122, 96, 113, 102, 103, 96, 125, 96, 125, 117, 120, 52, 125, 121, 100, 102, 113, 103, 103, 125, 123, 122, 52, 114, 125, 102, 113, 112, 106, 101, 84, 106, 104, Byte.MAX_VALUE, 98, 125, 98, Byte.MAX_VALUE, 114, 47, 32, 42, 60, 33, 39, 42, 96, 39, 32, 58, 43, 32, 58, 96, 47, 45, 58, 39, 33, 32, 96, 24, 7, 11, 25, 110, Byte.MAX_VALUE, 102, 11, 10, 45, 10, 16, 1, 22, 23, 16, 13, 16, 13, 5, 8, 40, 11, 3, 3, 13, 10, 3, 45, 9, 20, 22, 1, 23, 23, 13, 11, 10};
    }

    static {
        A01();
    }

    public C5488a6(C4194Ew c4194Ew, Runnable runnable) {
        this.A00 = c4194Ew;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void ABb(C5527aj c5527aj, String str, boolean z) {
        this.A00.A06.A0C();
        boolean z2 = !TextUtils.isEmpty(str);
        if (z && z2) {
            try {
                Intent intent = new Intent(A00(85, 26, 108));
                intent.setData(C4535Kc.A00(str));
                C4522KN.A0B(this.A00.A0B, intent);
            } catch (C4520KL e2) {
                Throwable cause = e2.getCause();
                Throwable th = e2;
                if (cause != null) {
                    th = e2.getCause();
                }
                this.A00.A0B.A07().A9M(A00(74, 11, 41), C37847x.A04, new C37857y(th));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void ABc(C5527aj c5527aj) {
        this.A00.A06.A04();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void ABd(C5527aj c5527aj) {
        this.A00.A06.A05();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void ABe(C5527aj c5527aj) {
        if (c5527aj != this.A00.A00) {
            return;
        }
        if (c5527aj == null) {
            this.A00.A0B.A07().A9M(A00(111, 3, 45), C37847x.A0X, new C37857y(A00(8, 37, 108)));
            ABf(c5527aj, AdError.internalError(2004));
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A01 = c5527aj;
        this.A00.A0H();
        this.A00.A06.A0F(c5527aj);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void ABf(C5527aj c5527aj, AdError adError) {
        if (c5527aj != this.A00.A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A0M(c5527aj);
        this.A00.A0B.A0E().A4p(adError.getErrorCode(), adError.getErrorMessage());
        this.A00.A06.A0G(new C4455JG(adError.getErrorCode(), adError.getErrorMessage()));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void ABg(C5527aj c5527aj) {
        C4468JU.A05(A00(114, 31, 70), A00(45, 29, 54), A00(0, 8, 121));
        this.A00.A06.A0D();
        this.A00.A0K();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void ABh() {
        this.A00.A06.A08();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void ABi() {
        this.A00.A06.A06();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void ABj() {
        this.A00.A06.A07();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33680y
    public final void onInterstitialActivityDestroyed() {
        this.A00.A06.A02();
    }
}
