package com.facebook.ads.redexgen.p284X;

import java.util.Collections;
import java.util.PriorityQueue;

/* renamed from: com.facebook.ads.redexgen.X.Hl */
/* loaded from: assets/audience_network.dex */
public final class C4365Hl {
    public final Object A01 = new Object();
    public final PriorityQueue<Integer> A02 = new PriorityQueue<>(10, Collections.reverseOrder());
    public int A00 = Integer.MIN_VALUE;

    public final void A00(int i2) {
        synchronized (this.A01) {
            this.A02.add(Integer.valueOf(i2));
            this.A00 = Math.max(this.A00, i2);
        }
    }

    public final void A01(int i2) throws InterruptedException {
        synchronized (this.A01) {
            while (this.A00 != i2) {
                this.A01.wait();
            }
        }
    }

    public final void A02(int i2) throws C4364Hk {
        synchronized (this.A01) {
            if (this.A00 != i2) {
                throw new C4364Hk(i2, this.A00);
            }
        }
    }

    public final void A03(int i2) {
        synchronized (this.A01) {
            this.A02.remove(Integer.valueOf(i2));
            this.A00 = this.A02.isEmpty() ? Integer.MIN_VALUE : this.A02.peek().intValue();
            this.A01.notifyAll();
        }
    }
}
