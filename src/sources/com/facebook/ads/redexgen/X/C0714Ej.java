package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.facebook.ads.redexgen.X.Ej, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0714Ej {
    public static String[] A04 = {"XHo", "ubtbrXFiKU0aMD9WZdFFXMvL5SNCKhBD", "k9cdhOGQS1oEdCdR21VeueSE4nGT", "BZNadIlHUT8LbNbZ8qdMYncW4fXCJJFh", "22DNreJXUwzG5I9t9ymbmjKefjfUTWMr", "OkM0GcBH5aVjMNZagw1JqhxPR8ijdnHI", "ik3Hzc9el9B7KCBCFVHKN4tCPL2D2JGF", "0FgMGgJ2UsG2ZcXwt2m5OtQLezKmVI44"};
    public final int A00;
    public final EW A01;
    public final long A02;
    public final CopyOnWriteArrayList<C0713Ei> A03;

    public C0714Ej() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public C0714Ej(CopyOnWriteArrayList<C0713Ei> copyOnWriteArrayList, int i2, EW ew, long j2) {
        this.A03 = copyOnWriteArrayList;
        this.A00 = i2;
        this.A01 = ew;
        this.A02 = j2;
    }

    private long A00(long j2) {
        long A01 = C9E.A01(j2);
        if (A01 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        long mediaTimeMs = this.A02;
        return mediaTimeMs + A01;
    }

    private void A01(Handler handler, Runnable runnable) {
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public final C0714Ej A02(int i2, EW ew, long j2) {
        return new C0714Ej(this.A03, i2, ew, j2);
    }

    public final void A03() {
        HI.A04(this.A01 != null);
        Iterator<C0713Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C0713Ei next = it.next();
            InterfaceC0717Em listener = next.A01;
            A01(next.A00, new EZ(this, listener));
        }
    }

    public final void A04() {
        HI.A04(this.A01 != null);
        String[] strArr = A04;
        if (strArr[4].charAt(4) != strArr[1].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[4] = "rYA4ryMG3XFm73cnSWA4HWNW3HUxv7KC";
        strArr2[1] = "1YJ2rSWw51hvYcz1kikUBhJeKIWd76IZ";
        Iterator<C0713Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C0713Ei next = it.next();
            InterfaceC0717Em listener = next.A01;
            A01(next.A00, new RunnableC0705Ea(this, listener));
        }
    }

    public final void A05() {
        HI.A04(this.A01 != null);
        Iterator<C0713Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C0713Ei next = it.next();
            InterfaceC0717Em listener = next.A01;
            A01(next.A00, new RunnableC0710Ef(this, listener));
        }
    }

    public final void A06(int i2, Format format, int i3, Object obj, long j2) {
        A0C(new C0716El(1, i2, format, i3, obj, A00(j2), C.TIME_UNSET));
    }

    public final void A07(Handler handler, InterfaceC0717Em interfaceC0717Em) {
        HI.A03((handler == null || interfaceC0717Em == null) ? false : true);
        this.A03.add(new C0713Ei(handler, interfaceC0717Em));
    }

    public final void A08(C0715Ek c0715Ek, C0716El c0716El) {
        Iterator<C0713Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C0713Ei next = it.next();
            InterfaceC0717Em listener = next.A01;
            A01(next.A00, new RunnableC0708Ed(this, listener, c0715Ek, c0716El));
        }
    }

    public final void A09(C0715Ek c0715Ek, C0716El c0716El) {
        Iterator<C0713Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C0713Ei next = it.next();
            InterfaceC0717Em listener = next.A01;
            A01(next.A00, new RunnableC0707Ec(this, listener, c0715Ek, c0716El));
        }
    }

    public final void A0A(C0715Ek c0715Ek, C0716El c0716El) {
        Iterator<C0713Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C0713Ei next = it.next();
            InterfaceC0717Em listener = next.A01;
            A01(next.A00, new RunnableC0706Eb(this, listener, c0715Ek, c0716El));
        }
    }

    public final void A0B(C0715Ek c0715Ek, C0716El c0716El, IOException iOException, boolean z) {
        Iterator<C0713Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C0713Ei next = it.next();
            A01(next.A00, new RunnableC0709Ee(this, next.A01, c0715Ek, c0716El, iOException, z));
        }
    }

    public final void A0C(C0716El c0716El) {
        Iterator<C0713Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C0713Ei next = it.next();
            InterfaceC0717Em listener = next.A01;
            A01(next.A00, new RunnableC0712Eh(this, listener, c0716El));
        }
    }

    public final void A0D(InterfaceC0717Em interfaceC0717Em) {
        Iterator<C0713Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C0713Ei listenerAndHandler = it.next();
            if (listenerAndHandler.A01 == interfaceC0717Em) {
                this.A03.remove(listenerAndHandler);
            }
        }
    }

    public final void A0E(C0763Gg c0763Gg, int i2, int i3, Format format, int i4, Object obj, long j2, long j3, long j4) {
        A0A(new C0715Ek(c0763Gg, j4, 0L, 0L), new C0716El(i2, i3, format, i4, obj, A00(j2), A00(j3)));
    }

    public final void A0F(C0763Gg c0763Gg, int i2, int i3, Format format, int i4, Object obj, long j2, long j3, long j4, long j5, long j6) {
        A08(new C0715Ek(c0763Gg, j4, j5, j6), new C0716El(i2, i3, format, i4, obj, A00(j2), A00(j3)));
    }

    public final void A0G(C0763Gg c0763Gg, int i2, int i3, Format format, int i4, Object obj, long j2, long j3, long j4, long j5, long j6) {
        A09(new C0715Ek(c0763Gg, j4, j5, j6), new C0716El(i2, i3, format, i4, obj, A00(j2), A00(j3)));
    }

    public final void A0H(C0763Gg c0763Gg, int i2, int i3, Format format, int i4, Object obj, long j2, long j3, long j4, long j5, long j6, IOException iOException, boolean z) {
        A0B(new C0715Ek(c0763Gg, j4, j5, j6), new C0716El(i2, i3, format, i4, obj, A00(j2), A00(j3)), iOException, z);
    }
}
