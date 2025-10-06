package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.facebook.ads.redexgen.X.LD */
/* loaded from: assets/audience_network.dex */
public final class C4572LD {
    public static byte[] A00;
    public static final Pattern A01;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 124);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{89, 45, 2, 90, 16, 5, 45, 2, 90, 42, 16, 92, 11, 95, 44, 90, 88, 42, 48, 92, 43, 44, 95, 91, 120, 78, 73, 73, 94, 85, 79, 27, 72, 79, 90, 88, 80, 27, 79, 73, 90, 88, 94, 33, 45, 47, 108, 36, 35, 33, 39, 32, 45, 45, 41, 108, 35, 38, 49};
    }

    static {
        A07();
        A01 = Pattern.compile(A02(0, 24, 13));
    }

    public static String A00() {
        return A06(new Exception(A02(24, 19, 71)), -1, -1, false);
    }

    public static String A01(int i2) {
        if (i2 <= 0) {
            return null;
        }
        float rate = new Random().nextFloat();
        if (rate >= 1.0f / i2) {
            return null;
        }
        return A00();
    }

    public static String A03(Context context, Throwable th) {
        int A0I = C4403IP.A0I(context);
        int maxStacktraceLines = C4403IP.A02(context);
        return A06(th, A0I, maxStacktraceLines, C4403IP.A1H(context));
    }

    public static String A04(String str) {
        Matcher matcher = A01.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return str;
    }

    public static String A06(Throwable th, int i2, int i3, boolean z) {
        String A02 = A02(0, 0, 122);
        if (th == null) {
            return A02;
        }
        try {
            C5114Ty c5114Ty = new C5114Ty();
            InterfaceC4570LB result = c5114Ty;
            if (i3 >= 0) {
                result = new C5112Tw(result, i3);
            }
            if (i2 >= 0) {
                result = new C5111Tv(result, i2, i2);
            }
            if (z) {
                result = new C5113Tx(result);
            }
            InterfaceC4570LB input = new C5115Tz(c5114Ty, 1, result);
            th.printStackTrace(new PrintWriter(new C4571LC(input)));
            input.flush();
            return c5114Ty.toString();
        } catch (Exception unused) {
            return A02;
        }
    }

    public static boolean A08(C4569LA c4569la) {
        String middle = c4569la.A02();
        if (middle == null) {
            return false;
        }
        if (A0A(middle)) {
            return true;
        }
        Iterator<String> it = c4569la.A01().iterator();
        while (it.hasNext()) {
            if (A0A(it.next())) {
                return true;
            }
        }
        Iterator<String> it2 = c4569la.A00().iterator();
        while (it2.hasNext()) {
            if (A0A(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0A(String str) {
        return str.contains(A02(43, 16, 62));
    }
}
