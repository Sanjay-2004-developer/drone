package com.facebook.ads.redexgen.p284X;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* renamed from: com.facebook.ads.redexgen.X.V6 */
/* loaded from: assets/audience_network.dex */
public final class C5184V6 implements InterfaceC4313Gv {
    public HandlerC4307Gp<? extends InterfaceC4308Gq> A00;
    public IOException A01;
    public final ExecutorService A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final <T extends InterfaceC4308Gq> long A04(T t, InterfaceC4306Go<T> interfaceC4306Go, int i2) {
        Looper myLooper = Looper.myLooper();
        C4336HI.A04(myLooper != null);
        this.A01 = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC4307Gp(this, myLooper, t, interfaceC4306Go, i2, elapsedRealtime).A06(0L);
        return elapsedRealtime;
    }

    public C5184V6(String str) {
        this.A02 = C4377Hx.A0T(str);
    }

    public final void A05() {
        this.A00.A07(false);
    }

    public final void A06(int i2) throws IOException {
        IOException iOException = this.A01;
        if (iOException == null) {
            HandlerC4307Gp<? extends InterfaceC4308Gq> handlerC4307Gp = this.A00;
            if (handlerC4307Gp != null) {
                if (i2 == Integer.MIN_VALUE) {
                    i2 = handlerC4307Gp.A03;
                }
                handlerC4307Gp.A05(i2);
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void A07(InterfaceC4309Gr interfaceC4309Gr) {
        HandlerC4307Gp<? extends InterfaceC4308Gq> handlerC4307Gp = this.A00;
        if (handlerC4307Gp != null) {
            handlerC4307Gp.A07(true);
        }
        if (interfaceC4309Gr != null) {
            this.A02.execute(new RunnableC4310Gs(interfaceC4309Gr));
        }
        this.A02.shutdown();
    }

    public final boolean A08() {
        return this.A00 != null;
    }
}
