package com.applovin.exoplayer2.l;

import java.util.Collections;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class aa {
    private final Object rT = new Object();
    private final PriorityQueue<Integer> acK = new PriorityQueue<>(10, Collections.reverseOrder());
    private int acL = Integer.MIN_VALUE;

    public void cR(int i2) {
        synchronized (this.rT) {
            this.acK.add(Integer.valueOf(i2));
            this.acL = Math.max(this.acL, i2);
        }
    }

    public void fF(int i2) {
        synchronized (this.rT) {
            this.acK.remove(Integer.valueOf(i2));
            this.acL = this.acK.isEmpty() ? Integer.MIN_VALUE : ((Integer) ai.R(this.acK.peek())).intValue();
            this.rT.notifyAll();
        }
    }
}
