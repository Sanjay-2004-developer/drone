package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.facebook.ads.redexgen.X.Ej */
/* loaded from: assets/audience_network.dex */
public final class C4181Ej {
    public static String[] A04 = {"XHo", "ubtbrXFiKU0aMD9WZdFFXMvL5SNCKhBD", "k9cdhOGQS1oEdCdR21VeueSE4nGT", "BZNadIlHUT8LbNbZ8qdMYncW4fXCJJFh", "22DNreJXUwzG5I9t9ymbmjKefjfUTWMr", "OkM0GcBH5aVjMNZagw1JqhxPR8ijdnHI", "ik3Hzc9el9B7KCBCFVHKN4tCPL2D2JGF", "0FgMGgJ2UsG2ZcXwt2m5OtQLezKmVI44"};
    public final int A00;
    public final C4168EW A01;
    public final long A02;
    public final CopyOnWriteArrayList<C4180Ei> A03;

    public C4181Ej() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public C4181Ej(CopyOnWriteArrayList<C4180Ei> copyOnWriteArrayList, int i2, C4168EW c4168ew, long j2) {
        this.A03 = copyOnWriteArrayList;
        this.A00 = i2;
        this.A01 = c4168ew;
        this.A02 = j2;
    }

    private long A00(long j2) {
        long A01 = C38629E.A01(j2);
        if (A01 == C7963C.TIME_UNSET) {
            return C7963C.TIME_UNSET;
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

    public final C4181Ej A02(int i2, C4168EW c4168ew, long j2) {
        return new C4181Ej(this.A03, i2, c4168ew, j2);
    }

    public final void A03() {
        C4336HI.A04(this.A01 != null);
        Iterator<C4180Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C4180Ei next = it.next();
            InterfaceC4184Em listener = next.A01;
            A01(next.A00, new RunnableC4171EZ(this, listener));
        }
    }

    public final void A04() {
        C4336HI.A04(this.A01 != null);
        String[] strArr = A04;
        if (strArr[4].charAt(4) != strArr[1].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[4] = "rYA4ryMG3XFm73cnSWA4HWNW3HUxv7KC";
        strArr2[1] = "1YJ2rSWw51hvYcz1kikUBhJeKIWd76IZ";
        Iterator<C4180Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C4180Ei next = it.next();
            InterfaceC4184Em listener = next.A01;
            A01(next.A00, new RunnableC4172Ea(this, listener));
        }
    }

    public final void A05() {
        C4336HI.A04(this.A01 != null);
        Iterator<C4180Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C4180Ei next = it.next();
            InterfaceC4184Em listener = next.A01;
            A01(next.A00, new RunnableC4177Ef(this, listener));
        }
    }

    public final void A06(int i2, Format format, int i3, Object obj, long j2) {
        A0C(new C4183El(1, i2, format, i3, obj, A00(j2), C7963C.TIME_UNSET));
    }

    public final void A07(Handler handler, InterfaceC4184Em interfaceC4184Em) {
        C4336HI.A03((handler == null || interfaceC4184Em == null) ? false : true);
        this.A03.add(new C4180Ei(handler, interfaceC4184Em));
    }

    public final void A08(C4182Ek c4182Ek, C4183El c4183El) {
        Iterator<C4180Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C4180Ei next = it.next();
            InterfaceC4184Em listener = next.A01;
            A01(next.A00, new RunnableC4175Ed(this, listener, c4182Ek, c4183El));
        }
    }

    public final void A09(C4182Ek c4182Ek, C4183El c4183El) {
        Iterator<C4180Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C4180Ei next = it.next();
            InterfaceC4184Em listener = next.A01;
            A01(next.A00, new RunnableC4174Ec(this, listener, c4182Ek, c4183El));
        }
    }

    public final void A0A(C4182Ek c4182Ek, C4183El c4183El) {
        Iterator<C4180Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C4180Ei next = it.next();
            InterfaceC4184Em listener = next.A01;
            A01(next.A00, new RunnableC4173Eb(this, listener, c4182Ek, c4183El));
        }
    }

    public final void A0B(C4182Ek c4182Ek, C4183El c4183El, IOException iOException, boolean z) {
        Iterator<C4180Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C4180Ei next = it.next();
            A01(next.A00, new RunnableC4176Ee(this, next.A01, c4182Ek, c4183El, iOException, z));
        }
    }

    public final void A0C(C4183El c4183El) {
        Iterator<C4180Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C4180Ei next = it.next();
            InterfaceC4184Em listener = next.A01;
            A01(next.A00, new RunnableC4179Eh(this, listener, c4183El));
        }
    }

    public final void A0D(InterfaceC4184Em interfaceC4184Em) {
        Iterator<C4180Ei> it = this.A03.iterator();
        while (it.hasNext()) {
            C4180Ei listenerAndHandler = it.next();
            if (listenerAndHandler.A01 == interfaceC4184Em) {
                this.A03.remove(listenerAndHandler);
            }
        }
    }

    public final void A0E(C4298Gg c4298Gg, int i2, int i3, Format format, int i4, Object obj, long j2, long j3, long j4) {
        A0A(new C4182Ek(c4298Gg, j4, 0L, 0L), new C4183El(i2, i3, format, i4, obj, A00(j2), A00(j3)));
    }

    public final void A0F(C4298Gg c4298Gg, int i2, int i3, Format format, int i4, Object obj, long j2, long j3, long j4, long j5, long j6) {
        A08(new C4182Ek(c4298Gg, j4, j5, j6), new C4183El(i2, i3, format, i4, obj, A00(j2), A00(j3)));
    }

    public final void A0G(C4298Gg c4298Gg, int i2, int i3, Format format, int i4, Object obj, long j2, long j3, long j4, long j5, long j6) {
        A09(new C4182Ek(c4298Gg, j4, j5, j6), new C4183El(i2, i3, format, i4, obj, A00(j2), A00(j3)));
    }

    public final void A0H(C4298Gg c4298Gg, int i2, int i3, Format format, int i4, Object obj, long j2, long j3, long j4, long j5, long j6, IOException iOException, boolean z) {
        A0B(new C4182Ek(c4298Gg, j4, j5, j6), new C4183El(i2, i3, format, i4, obj, A00(j2), A00(j3)), iOException, z);
    }
}
