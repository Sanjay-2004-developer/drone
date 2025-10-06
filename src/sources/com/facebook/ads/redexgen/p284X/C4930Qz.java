package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.Qz */
/* loaded from: assets/audience_network.dex */
public final class C4930Qz {
    public static InterfaceC4910Qf A00;
    public static byte[] A01;
    public static String[] A02 = {"b", "jWWIi2TrnHAAyoG5itvaKpzBpE6rwsKb", "4piz2zd6PBPCOA5LKuru6huyc0Gk9hmI", "ThWxRwfxtMClt6xxWNEGrvPqHoOGiBgN", "VC0ltrZe3ujZ5yBmE9F34w5pTHRf8GMT", "g0Z7XyqsbnnTrD4DkPgr08gcmreNHhpx", "VVYGWntGozQ2sTcwE1XxLnyTeGzWkyyX", "XVqTwdXEkxL4UUDwn3dakWK60VTsxJd5"};
    public static final Set<String> A03;
    public static final Set<String> A04;
    public static final AtomicBoolean A05;

    public static String A05(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 56);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        A01 = new byte[]{36, 101, 110, 8, 85, 68, 11, 77, 77, 2, Byte.MAX_VALUE, 10, 123, 99, 73, 104, 8, 85, 98, 15, 86, 84, 94, 81, 8, 82, 77, 74, 8, 111, 85, 73, 81, 7, 48, Byte.MAX_VALUE, 32, 7, 58, 38, 2, Utf8.REPLACEMENT_BYTE, 42, 33, 62, 34, 103, 27, 33, 42, 8, 36, 58, 62, 126, 37, 26, 36, 99, 53, 30, Utf8.REPLACEMENT_BYTE, 113, 70, 13, Byte.MAX_VALUE, 119, 30, 59, 10, 123, 54, 3, 12, 43, 35, 38, 123, Base64.padSymbol, Utf8.REPLACEMENT_BYTE, 59, 54, 62, 14, 10, 44, 53, 23, 0, 42, 14, 114, 69, 107, 64, 81, 82, 74, 87, 78, 76, 75, 66, 5, 71, 64, 67, 74, 87, 64, 5, 76, 75, 76, 81, 4, 113, 115, 113, 96, 31, 72, 71, 115, 75, 77, 98, 79, 2, 93, 72, 124, 123, 77, 71, 80, 124, 97, 28, 64, 89, 78, 100, 20, 35, 54, 62, 37, 39, 59, 54, 57, 50, 8, 58, 56, 51, 50, 8, 56, 57, 7, 12, 29, 30, 6, 27, 2, 19, 8, Base64.padSymbol, 85, 32, 53, 9, 53, 13, 36, 94, 55, 82, 49, 49, 50, 3, 36, 23, 40, 21, 33, 47, 95, 11, 1, 54, 90, 109};
    }

    static {
        A07();
        HashSet hashSet = new HashSet();
        A03 = hashSet;
        HashSet hashSet2 = new HashSet();
        A04 = hashSet2;
        hashSet.add(A05(6, 29, 2));
        hashSet2.add(A05(Opcodes.JSR, 29, 95));
        hashSet2.add(A05(35, 29, 116));
        hashSet2.add(A05(64, 29, 119));
        hashSet2.add(A05(116, 29, 17));
        A05 = new AtomicBoolean();
    }

    public static InterfaceC4912Qh A00(C37537S c37537s) {
        return A03(true, c37537s);
    }

    public static InterfaceC4912Qh A01(C37537S c37537s) {
        return A02(true, c37537s);
    }

    public static InterfaceC4912Qh A02(boolean z, C37537S c37537s) {
        C4916Ql c4916Ql = new C4916Ql();
        C4919Qo A042 = A04(c37537s);
        if (!A0B(c37537s)) {
            c4916Ql.A02(A04);
            c4916Ql.A01(A03);
        }
        if (C4537Ke.A04()) {
            Map<String, String> A022 = C4537Ke.A02();
            String[] strArr = A02;
            if (strArr[2].charAt(7) == strArr[1].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[5] = "6CjO7LbqJIONUadrRHmx0RuGBypxStir";
            strArr2[3] = "VKsjD9ddp6JrHwn0FL0Df9QGs7RhJ4JT";
            A042.A08(A022);
        }
        C4375Hv A002 = AbstractC4914Qj.A00();
        C4916Ql networkModuleConfigurationBuilder = c4916Ql.A00(A042.A09());
        return A002.A00(networkModuleConfigurationBuilder.A03(z).A04(c37537s.A04().A8o()).A05(), c37537s.A07(), ExecutorC4595La.A01());
    }

    public static InterfaceC4912Qh A03(boolean z, C37537S c37537s) {
        return AbstractC4914Qj.A00().A00(new C4916Ql().A03(z).A00(A04(c37537s).A09()).A04(c37537s.A04().A8o()).A05(), c37537s.A07(), ExecutorC4595La.A01());
    }

    public static C4919Qo A04(C37537S c37537s) {
        A08(c37537s);
        C4919Qo c4919Qo = new C4919Qo();
        if (A0B(c37537s) || C4537Ke.A04()) {
            c4919Qo.A02(360000).A04(120000);
        } else {
            c4919Qo.A02(C4403IP.A08(c37537s)).A04(C4403IP.A0A(c37537s));
        }
        c4919Qo.A03(C4403IP.A09(c37537s)).A05(C4403IP.A0B(c37537s)).A06(C4403IP.A0C(c37537s));
        synchronized (C4930Qz.class) {
            InterfaceC4910Qf interfaceC4910Qf = A00;
            if (interfaceC4910Qf != null && (interfaceC4910Qf instanceof InterfaceC4910Qf)) {
                c4919Qo.A07(interfaceC4910Qf);
            }
        }
        return c4919Qo;
    }

    public static void A06() {
        A05.set(true);
    }

    public static void A08(C37537S c37537s) {
        if (!A05.get()) {
            c37537s.A07().A9M(A05(Opcodes.IF_ICMPLT, 7, 81), C37847x.A20, new C37857y(A05(93, 23, 29)));
        }
    }

    public static synchronized void A09(InterfaceC4910Qf interfaceC4910Qf) {
        synchronized (C4930Qz.class) {
            A00 = interfaceC4910Qf;
        }
    }

    public static boolean A0A(C37537S c37537s) {
        int i2 = Build.VERSION.SDK_INT;
        String A052 = A05(Opcodes.I2B, 16, 111);
        if (i2 < 17) {
            return Settings.System.getInt(c37537s.getContentResolver(), A052, 0) != 0;
        }
        int i3 = Settings.Global.getInt(c37537s.getContentResolver(), A052, 0);
        if (A02[0].length() != 1) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[2] = "6SlcDzdssqL5L6jmaJN4q0YtRJ9ZiIN0";
        strArr[1] = "IhCDgNyX5tEXKuNPsF1SGphg5lyX1n5g";
        return i3 != 0;
    }

    public static boolean A0B(C37537S c37537s) {
        String A86 = c37537s.A04().A86();
        if (!TextUtils.isEmpty(A86)) {
            String urlPrefix = A05(3, 3, 30);
            if (!A86.endsWith(urlPrefix)) {
                String urlPrefix2 = A05(0, 3, 50);
                if (A86.endsWith(urlPrefix2)) {
                }
            }
            return true;
        }
        return false;
    }
}
