package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.File;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.facebook.ads.redexgen.X.Uv */
/* loaded from: assets/audience_network.dex */
public final class C5173Uv extends C4324H6 {
    public static byte[] A00;
    public static final Pattern A01;
    public static final Pattern A02;
    public static final Pattern A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C5173Uv A00(File file, C4328HA c4328ha) {
        String name = file.getName();
        if (!name.endsWith(A06(1, 7, 12))) {
            file = A05(file, c4328ha);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        Matcher matcher = A03.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file.length();
        String A0C = c4328ha.A0C(Integer.parseInt(matcher.group(1)));
        if (A0C == null) {
            return null;
        }
        return new C5173Uv(A0C, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file);
    }

    public static String A06(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 9);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{64, 67, -117, 72, 67, 122, -115, -124, -96, 106, 112, 109, 107, -98, 112, 106, -98, -90, 109, 107, -98, 112, 106, -98, -90, 109, 107, -98, 112, -72, 115, -98, 112, -89, -70, -79, 102, -93, 109, 115, 112, 110, -95, 115, 109, -95, -87, 112, 110, -95, 115, 109, -95, -87, 112, 110, -95, 115, -69, 119, -95, 115, -86, -67, -76, 105, -107, 95, -109, -101, 98, 96, -109, 101, 95, -109, -101, 98, 96, -109, 101, 95, -109, -101, 98, 96, -109, 101, -83, 106, -109, 101, -100, -81, -90, 91};
    }

    static {
        A07();
        A01 = Pattern.compile(A06(8, 29, 57), 32);
        A02 = Pattern.compile(A06(37, 29, 60), 32);
        A03 = Pattern.compile(A06(66, 30, 46), 32);
    }

    public C5173Uv(String str, long j2, long j3, long j4, File file) {
        super(str, j2, j3, j4, file);
    }

    public static C5173Uv A01(String str, long j2) {
        return new C5173Uv(str, j2, -1L, C7963C.TIME_UNSET, null);
    }

    public static C5173Uv A02(String str, long j2) {
        return new C5173Uv(str, j2, -1L, C7963C.TIME_UNSET, null);
    }

    public static C5173Uv A03(String str, long j2, long j3) {
        return new C5173Uv(str, j2, j3, C7963C.TIME_UNSET, null);
    }

    public static File A04(File file, int i2, long j2, long j3) {
        StringBuilder append = new StringBuilder().append(i2);
        String A06 = A06(0, 1, 9);
        return new File(file, append.append(A06).append(j2).append(A06).append(j3).append(A06(1, 7, 12)).toString());
    }

    public static File A05(File file, C4328HA c4328ha) {
        String filename;
        String name = file.getName();
        Matcher matcher = A02.matcher(name);
        if (matcher.matches()) {
            String filename2 = matcher.group(1);
            filename = C4377Hx.A0O(filename2);
            if (filename == null) {
                return null;
            }
        } else {
            matcher = A01.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            filename = matcher.group(1);
        }
        File parentFile = file.getParentFile();
        int A08 = c4328ha.A08(filename);
        String filename3 = matcher.group(2);
        long parseLong = Long.parseLong(filename3);
        String filename4 = matcher.group(3);
        File A04 = A04(parentFile, A08, parseLong, Long.parseLong(filename4));
        if (file.renameTo(A04)) {
            return A04;
        }
        return null;
    }

    public final C5173Uv A08(int i2) {
        C4336HI.A04(this.A05);
        long currentTimeMillis = System.currentTimeMillis();
        return new C5173Uv(this.A04, this.A02, this.A01, currentTimeMillis, A04(this.A03.getParentFile(), i2, this.A02, currentTimeMillis));
    }
}
