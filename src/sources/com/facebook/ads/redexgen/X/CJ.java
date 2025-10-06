package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: assets/audience_network.dex */
public final class CJ {
    public static byte[] A00;
    public static String[] A01 = {"vniJFRP", "oJtPNZwcQG6hLH64wW6tXvk3sbQ9WwGW", "zry57w6QfhfaFpFxdZgKHC1xYn", "fo4QeY", "i9CLNlynjhorIFu8zs9NEh7lWGRKe1E6", "M5SbcVIJ6zX6bTvbAFwxovtl6mtBjy6T", "O1VKgn8XNf4GQEXWcT9RCCs6YBao3Pp0", "jcDd8FEzgCzhSc3FOh8Nko0kxmmUpCTh"};

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 50);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{-28, 7, 7, -4, -43, 8, 3, 1, -23, 8, -3, 0, -85, -60, -55, -53, -58, -58, -59, -56, -54, -69, -70, 118, -58, -55, -55, -66, 118, -52, -69, -56, -55, -65, -59, -60, -112, 118};
    }

    static {
        A04();
    }

    public static int A00(byte[] bArr) {
        int i2;
        CI parsedAtom = A01(bArr);
        if (parsedAtom != null) {
            i2 = parsedAtom.A00;
            return i2;
        }
        if (A01[0].length() == 21) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[3] = "fw1Vu3";
        strArr[2] = "Fgm9cv2CAdprrHHvAJvClRGcka";
        return -1;
    }

    public static CI A01(byte[] bArr) {
        C0788Hh c0788Hh = new C0788Hh(bArr);
        if (c0788Hh.A07() < 32) {
            return null;
        }
        c0788Hh.A0Y(0);
        if (c0788Hh.A08() != c0788Hh.A04() + 4 || c0788Hh.A08() != C1.A0s) {
            return null;
        }
        int dataSize = C1.A01(c0788Hh.A08());
        if (dataSize > 1) {
            Log.w(A02(0, 12, 98), A02(12, 26, 36) + dataSize);
            return null;
        }
        UUID uuid = new UUID(c0788Hh.A0L(), c0788Hh.A0L());
        if (dataSize == 1) {
            int atomType = c0788Hh.A0H() * 16;
            if (A01[0].length() == 21) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "thpi9L";
            strArr[2] = "TMAT5NZ1bWTkNSNpNaLonMSfAF";
            c0788Hh.A0Z(atomType);
        }
        int atomSize = c0788Hh.A0H();
        if (atomSize != c0788Hh.A04()) {
            return null;
        }
        byte[] bArr2 = new byte[atomSize];
        c0788Hh.A0c(bArr2, 0, atomSize);
        return new CI(uuid, dataSize, bArr2);
    }

    public static UUID A03(byte[] bArr) {
        UUID uuid;
        CI parsedAtom = A01(bArr);
        if (parsedAtom != null) {
            uuid = parsedAtom.A01;
            return uuid;
        }
        return null;
    }
}
