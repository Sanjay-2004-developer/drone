package com.applovin.exoplayer2.p063l;

/* renamed from: com.applovin.exoplayer2.l.g */
/* loaded from: classes.dex */
public class C1399g {
    private boolean abQ;

    /* renamed from: bR */
    private final InterfaceC1396d f5087bR;

    public C1399g() {
        this(InterfaceC1396d.abJ);
    }

    public C1399g(InterfaceC1396d interfaceC1396d) {
        this.f5087bR = interfaceC1396d;
    }

    /* renamed from: oN */
    public synchronized boolean m5950oN() {
        if (this.abQ) {
            return false;
        }
        this.abQ = true;
        notifyAll();
        return true;
    }

    /* renamed from: oO */
    public synchronized boolean m5951oO() {
        boolean z;
        z = this.abQ;
        this.abQ = false;
        return z;
    }

    /* renamed from: oP */
    public synchronized void m5952oP() throws InterruptedException {
        while (!this.abQ) {
            wait();
        }
    }

    /* renamed from: oQ */
    public synchronized void m5953oQ() {
        boolean z = false;
        while (!this.abQ) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: hB */
    public synchronized boolean m5949hB() {
        return this.abQ;
    }
}
