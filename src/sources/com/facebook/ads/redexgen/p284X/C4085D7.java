package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.facebook.ads.redexgen.X.D7 */
/* loaded from: assets/audience_network.dex */
public class C4085D7 extends Exception {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) + IMediaPlayer.MEDIA_ERROR_TIMED_OUT);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{40, 67, 75, 78, 71, 70, 2, 86, 81, 2, 83, 87, 71, 84, 91, 2, 87, 80, 70, 71, 84, 78, 91, 75, 80, 73, 2, 79, 71, 70, 75, 67, 2, 69, 81, 70, 71, 69, 85};
    }

    public C4085D7(Throwable th) {
        super(A00(0, 39, 116), th);
    }
}
