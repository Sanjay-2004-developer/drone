package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.IOException;
import java.util.Arrays;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.Dq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0695Dq implements Runnable {
    public static byte[] A02;
    public final /* synthetic */ C0703Dy A00;
    public final /* synthetic */ DownloadAction[] A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 126);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{30, 53, 45, 52, 54, 53, 59, 62, 23, 59, 52, 59, Base64.padSymbol, Utf8.REPLACEMENT_BYTE, 40, 105, 92, 75, 74, 80, 74, 77, 80, 87, 94, 25, 88, 90, 77, 80, 86, 87, 74, 25, 95, 88, 80, 85, 92, 93, 23};
    }

    public RunnableC0695Dq(C0703Dy c0703Dy, DownloadAction[] downloadActionArr) {
        this.A00 = c0703Dy;
        this.A01 = downloadActionArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0685De c0685De;
        if (K0.A02(this)) {
            return;
        }
        try {
            try {
                c0685De = this.A00.A09;
                c0685De.A02(this.A01);
            } catch (IOException e2) {
                Log.e(A00(0, 15, 36), A00(15, 26, 71), e2);
            }
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
