package com.facebook.ads.redexgen.X;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* loaded from: assets/audience_network.dex */
public final class V6 implements InterfaceC0776Gv {
    public HandlerC0770Gp<? extends InterfaceC0771Gq> A00;
    public IOException A01;
    public final ExecutorService A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final <T extends InterfaceC0771Gq> long A04(T t, InterfaceC0769Go<T> interfaceC0769Go, int i2) {
        Looper myLooper = Looper.myLooper();
        HI.A04(myLooper != null);
        this.A01 = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC0770Gp(this, myLooper, t, interfaceC0769Go, i2, elapsedRealtime).A06(0L);
        return elapsedRealtime;
    }

    public V6(String str) {
        this.A02 = C0804Hx.A0T(str);
    }

    public final void A05() {
        this.A00.A07(false);
    }

    public final void A06(int i2) throws IOException {
        IOException iOException = this.A01;
        if (iOException == null) {
            HandlerC0770Gp<? extends InterfaceC0771Gq> handlerC0770Gp = this.A00;
            if (handlerC0770Gp != null) {
                if (i2 == Integer.MIN_VALUE) {
                    i2 = handlerC0770Gp.A03;
                }
                handlerC0770Gp.A05(i2);
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void A07(InterfaceC0772Gr interfaceC0772Gr) {
        HandlerC0770Gp<? extends InterfaceC0771Gq> handlerC0770Gp = this.A00;
        if (handlerC0770Gp != null) {
            handlerC0770Gp.A07(true);
        }
        if (interfaceC0772Gr != null) {
            this.A02.execute(new RunnableC0773Gs(interfaceC0772Gr));
        }
        this.A02.shutdown();
    }

    public final boolean A08() {
        return this.A00 != null;
    }
}
