package com.facebook.ads.redexgen.p284X;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.L3 */
/* loaded from: assets/audience_network.dex */
public final class C4562L3 {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 126);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{38, 42, 40, 107, 35, 36, 38, 32, 39, 42, 42, 46, 107, 46, 36, 49, 36, 43, 36};
    }

    public static PackageInfo A00(C37537S c37537s) {
        return A01(c37537s, A02(0, 19, 59));
    }

    public static PackageInfo A01(C37537S c37537s, String str) {
        PackageManager packageManager;
        if (TextUtils.isEmpty(str) || (packageManager = c37537s.getPackageManager()) == null) {
            return null;
        }
        try {
            return packageManager.getPackageInfo(str, 1);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        } catch (RuntimeException unused2) {
            return null;
        }
    }

    public static boolean A04(C37537S c37537s, String str) {
        PackageInfo packageInfo = A01(c37537s, str);
        return packageInfo != null;
    }
}
