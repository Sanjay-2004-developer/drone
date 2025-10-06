package com.facebook.ads.redexgen.p284X;

import android.os.Bundle;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.facebook.ads.AdError;
import com.facebook.ads.InterfaceC3292Ad;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.Zg */
/* loaded from: assets/audience_network.dex */
public final class C5462Zg extends C344028 implements S2SRewardedVideoAdExtendedListener {
    public static byte[] A02;
    public final C5469Zn A00;
    public final C343927 A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 24);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{103, 96, 122, 113, 107, 124, 124, 97, 124, 113, 109, 97, 106, 107, 113, 101, 107, 119, 34, 37, Utf8.REPLACEMENT_BYTE, 52, 57, Base64.padSymbol, 52, Base64.padSymbol, 34, 47, 46, 36, 52, 47, 62, 57, 42, Utf8.REPLACEMENT_BYTE, 34, 36, 37, 52, 32, 46, 50, 62, Base64.padSymbol, 60, 53, 45, 59, 60, 36, 51, 62, 59, 54, 51, 38, 59, Base64.padSymbol, 60, 45, 38, 59, Utf8.REPLACEMENT_BYTE, 55, 45, 57, 55, 43, 74, 77, 75, 70, 92, 75, 75, 86, 75, 70, 84, 92, 74, 74, 88, 94, 92, 70, 82, 92, 64};
    }

    public C5462Zg(String str, InterfaceC34422A interfaceC34422A, C5469Zn c5469Zn, C343927 c343927) {
        super(str, interfaceC34422A);
        this.A00 = c5469Zn;
        this.A01 = c343927;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(InterfaceC3292Ad interfaceC3292Ad) {
        super.A00.AC7(2104, super.A01, null);
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(InterfaceC3292Ad interfaceC3292Ad) {
        Bundle bundle = new Bundle();
        bundle.putLong(A00(43, 26, 106), this.A00.A0G());
        bundle.putInt(A00(18, 25, 115), this.A01.A00);
        super.A00.AC7(2100, super.A01, bundle);
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(InterfaceC3292Ad interfaceC3292Ad, AdError adError) {
        Bundle bundle = new Bundle();
        bundle.putString(A00(69, 21, 1), adError.getErrorMessage());
        bundle.putInt(A00(0, 18, 54), adError.getErrorCode());
        super.A00.AC7(IronSourceConstants.IS_CHECK_CAPPED_TRUE, super.A01, bundle);
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(InterfaceC3292Ad interfaceC3292Ad) {
        super.A00.AC7(2105, super.A01, null);
    }

    @Override // com.facebook.ads.S2SRewardedVideoAdListener
    public final void onRewardServerFailed() {
        super.A00.AC7(3002, super.A01, null);
    }

    @Override // com.facebook.ads.S2SRewardedVideoAdListener
    public final void onRewardServerSuccess() {
        super.A00.AC7(3001, super.A01, null);
    }

    @Override // com.facebook.ads.RewardedVideoAdExtendedListener
    public final void onRewardedVideoActivityDestroyed() {
        super.A00.AC7(2106, super.A01, null);
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoClosed() {
        super.A00.AC7(IronSourceConstants.IS_CALLBACK_LOAD_ERROR, super.A01, null);
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoCompleted() {
        super.A00.AC7(PathInterpolatorCompat.MAX_NUM_POINTS, super.A01, null);
    }
}
