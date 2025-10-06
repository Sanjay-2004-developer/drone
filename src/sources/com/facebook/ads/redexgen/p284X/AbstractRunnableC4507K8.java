package com.facebook.ads.redexgen.p284X;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.K8 */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractRunnableC4507K8 implements Runnable {
    public static byte[] A01;
    public static final AtomicBoolean A02;
    public static final AtomicBoolean A03;
    public static final AtomicReference<InterfaceC4497Jy> A04;
    public final C4495Jw A00;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 116);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{124, 91, 64, 64, 79, 76, 66, 75, 14, 77, 92, 75, 79, 90, 75, 74, 0, 14, 122, 70, 92, 75, 79, 74, 20, 14};
    }

    public abstract void A06();

    static {
        A02();
        A02 = new AtomicBoolean();
        A03 = new AtomicBoolean(false);
        A04 = new AtomicReference<>();
    }

    public AbstractRunnableC4507K8() {
        if (A03.get()) {
            this.A00 = C4512KD.A01(new C4511KC(A01(0, 26, 90) + Thread.currentThread().getName()));
        } else {
            this.A00 = null;
        }
    }

    public static void A03(boolean z) {
        A03.set(z);
    }

    public static void A04(boolean z, InterfaceC4497Jy interfaceC4497Jy) {
        A02.set(z);
        A04.set(interfaceC4497Jy);
    }

    public final C4495Jw A05() {
        return this.A00;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            if (A03.get()) {
                C4512KD.A03(this);
            }
            try {
                A06();
            } catch (Throwable th) {
                if (A02.get()) {
                    C4514KF.A00().A9E(IronSourceConstants.BN_INSTANCE_RELOAD_ERROR, th);
                    InterfaceC4497Jy interfaceC4497Jy = A04.get();
                    if (interfaceC4497Jy != null) {
                        interfaceC4497Jy.AEc(th, this);
                    }
                } else {
                    throw th;
                }
            }
            if (A03.get()) {
                C4512KD.A04(this);
            }
        } catch (Throwable th2) {
            C4499K0.A00(th2, this);
        }
    }
}
