package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.lang.Thread;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.8L */
/* loaded from: assets/audience_network.dex */
public final class C38078L {
    public static boolean A00;
    public static boolean A01;
    public static byte[] A02;
    public static String[] A03 = {"qrNp1wG", "4f9SKAEMWw8LBpPH9ClfYFaSVVluVAOE", "62aVnpwn360RV3u8SEcmxFYidJmBvefX", "Gce9ySP9MgoEln4cNVrEo5sJO8CSkBrv", "GAv6eBsy68sSiadtgyjEU9blJSusD372", "OMedkGV5dbFzDsS0dZcen", "wlEAAxVLaYYUt0VSnPi", "2B4l1t7rFez9Iyb0KdS6JKEUq9HBo8Fu"};
    public static final AtomicBoolean A04;
    public static final AtomicBoolean A05;
    public static final AtomicBoolean A06;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            if (A03[1].charAt(3) == 'A') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[4] = "IDfTBPjSyvL4biEe7dLkbKSavqcQmadb";
            strArr[2] = "Oy3yacq1X2KDRnpIDSUXWs28RTZJmhMt";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 60);
            i5++;
        }
    }

    public static void A03() {
        A02 = new byte[]{-60, -52, -60, -8, -58, -55, -59, -57, -66, -70, -71, -19, -36, -31, -35, -26, -37, -35, -58, -35, -20, -17, -25, -22, -29, -62, -77, -70, -113, -40, -35, -40, -29, -40, -48, -37, -40, -23, -48, -29, -40, -34, -35, -113, -30, -29, -48, -31, -29, -44, -45, -60, -43, -36, -111, -24, -46, -28, -111, -46, -35, -29, -42, -46, -43, -22, -111, -38, -33, -38, -27, -38, -46, -35, -38, -21, -42, -43, -110, -111, -60, -36, -38, -31, -31, -38, -33, -40, -97, -62, -40, -34, -119, -51, -40, -41, -112, -35, -119, -52, -54, -43, -43, -119, -86, -34, -51, -46, -50, -41, -52, -50, -73, -50, -35, -32, -40, -37, -44, -86, -51, -36, -105, -46, -41, -46, -35, -46, -54, -43, -46, -29, -50, -111, -110, -105, -119, -68, -40, -42, -50, -119, -49, -34, -41, -52, -35, -46, -40, -41, -54, -43, -46, -35, -30, -119, -42, -54, -30, -119, -41, -40, -35, -119, -32, -40, -37, -44, -119, -39, -37, -40, -39, -50, -37, -43, -30, -105, -66, -51, -58, -31, -33, -24, -33, -20, -29, -35, -9, -4, -9, 2, -9, -17, -6, -9, 8, -13, 5, 10, 5, 16, 5, -3, 8, 5, 22, 1, -60, -59, -68, 10, 11, 16, -68, -1, -3, 8, 8, 1, 0, -54};
    }

    static {
        A03();
        A06 = new AtomicBoolean();
        A04 = new AtomicBoolean();
        A05 = new AtomicBoolean();
    }

    public static C5355Xu A00() {
        return new C5355Xu();
    }

    public static C5354Xt A01(C5370Y9 c5370y9) {
        return new C5354Xt(c5370y9);
    }

    public static void A04(AudienceNetworkAds.InitListener initListener, AudienceNetworkAds.InitResult initResult) {
        ExecutorC4584LP.A01.execute(new C5356Xv(initListener, initResult));
    }

    public static void A06(C5370Y9 c5370y9) {
        if (C4405IR.A0P(c5370y9) && !A05.getAndSet(true)) {
            try {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = new C37747n(Thread.getDefaultUncaughtExceptionHandler(), c5370y9, new C5352Xr());
                Thread.setDefaultUncaughtExceptionHandler(defaultUncaughtExceptionHandler);
            } catch (Exception e2) {
                c5370y9.A07().A9M(A02(Opcodes.PUTFIELD, 7, 62), C37847x.A1X, new C37857y(e2));
            }
        }
    }

    public static void A07(C5370Y9 c5370y9) {
        A0G(c5370y9, null, null, 3);
    }

    public static void A08(C5370Y9 c5370y9) {
        A0G(c5370y9, null, null, 3);
    }

    public static void A09(C5370Y9 c5370y9) {
        if (C4403IP.A1q(c5370y9)) {
            A0E(c5370y9, 0);
        }
        if (C4403IP.A1x(c5370y9)) {
            A0B(c5370y9);
        }
    }

    public static void A0A(C5370Y9 c5370y9) {
        if (C4403IP.A1r(c5370y9)) {
            A0F(c5370y9, null, 3);
        }
    }

    public static void A0B(C5370Y9 c5370y9) {
        ExecutorC4595La.A06.execute(new C5357Xw(c5370y9));
    }

    public static void A0C(C5370Y9 c5370y9) {
        C37787r.A0C(c5370y9, new C5351Xq(c5370y9), new C5361Y0(), BuildConfigApi.isDebug());
        c5370y9.A09();
    }

    public static void A0E(C5370Y9 c5370y9, int i2) {
        C37527R.A01(c5370y9);
        if (A04.getAndSet(true)) {
            return;
        }
        if (AdInternalSettings.isDebugBuild() || AdInternalSettings.isDebuggerOn()) {
            C4468JU.A02();
        }
        A06(c5370y9);
        C4510KB.A00(C4403IP.A0n(c5370y9), BuildConfigApi.isDebug(), A00(), A01(c5370y9));
        C36876B.A03(C4403IP.A03(c5370y9));
        C4930Qz.A09(new C5353Xs(c5370y9));
        if (i2 == 3) {
            Log.e(A02(8, 17, 60), A02(89, 89, 45));
            c5370y9.A07().A9g(A02(Opcodes.GETSTATIC, 3, 33), C37847x.A0R, new C37857y(A02(Opcodes.IFNULL, 24, 96)));
        }
        ActivityUtils.A04(c5370y9, AudienceNetworkActivity.class);
        ExecutorC4595La.A05(c5370y9);
        C4430Iq.A05(c5370y9);
        C33650v.A01(c5370y9);
        if (C4403IP.A0y(c5370y9)) {
            C362257.A00(c5370y9);
        }
        if (C4403IP.A1X(c5370y9)) {
            C5343Xi.A02().A7k(c5370y9);
        }
    }

    public static void A0F(C5370Y9 c5370y9, AudienceNetworkAds.InitListener initListener, int i2) {
        C37527R.A01(c5370y9);
        boolean z = false;
        synchronized (C38078L.class) {
            boolean execute = A00;
            if (!execute) {
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        boolean execute2 = A01;
                        if (!execute2) {
                            A01 = true;
                            z = true;
                        }
                    }
                }
                A00 = true;
                z = true;
            }
        }
        if (z) {
            A0E(c5370y9, i2);
            ExecutorC4595La.A08.execute(new C5358Xx(c5370y9, initListener));
        } else {
            if (i2 != 1) {
                return;
            }
            String A022 = A02(51, 38, 53);
            if (initListener != null) {
                A04(initListener, new C38068K(true, A022));
            } else {
                Log.w(A02(8, 17, 60), A022);
            }
        }
    }

    public static void A0G(C5370Y9 c5370y9, MultithreadedBundleWrapper multithreadedBundleWrapper, AudienceNetworkAds.InitListener initListener, int i2) {
        C4468JU.A05(A02(Opcodes.NEWARRAY, 10, 82), A02(25, 26, 51), A02(0, 8, 87));
        C4930Qz.A06();
        A0F(c5370y9, initListener, i2);
    }

    public static synchronized boolean A0H() {
        boolean z;
        synchronized (C38078L.class) {
            z = A00;
        }
        return z;
    }
}
