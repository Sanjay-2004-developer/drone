package com.applovin.exoplayer2.p063l;

import java.util.Collections;
import java.util.PriorityQueue;

/* renamed from: com.applovin.exoplayer2.l.aa */
/* loaded from: classes.dex */
public final class C1384aa {

    /* renamed from: rT */
    private final Object f5078rT = new Object();
    private final PriorityQueue<Integer> acK = new PriorityQueue<>(10, Collections.reverseOrder());
    private int acL = Integer.MIN_VALUE;

    /* renamed from: cR */
    public void m5796cR(int i2) {
        synchronized (this.f5078rT) {
            this.acK.add(Integer.valueOf(i2));
            this.acL = Math.max(this.acL, i2);
        }
    }

    /* renamed from: fF */
    public void m5797fF(int i2) {
        synchronized (this.f5078rT) {
            this.acK.remove(Integer.valueOf(i2));
            this.acL = this.acK.isEmpty() ? Integer.MIN_VALUE : ((Integer) C1392ai.m5848R(this.acK.peek())).intValue();
            this.f5078rT.notifyAll();
        }
    }
}
