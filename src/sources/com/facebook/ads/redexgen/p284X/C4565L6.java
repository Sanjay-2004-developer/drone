package com.facebook.ads.redexgen.p284X;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.L6 */
/* loaded from: assets/audience_network.dex */
public final class C4565L6 implements Closeable {
    public C4564L5 A00;
    public boolean A01;
    public final C4563L4 A02;
    public final Runnable A03;

    public C4565L6(long j2, Runnable runnable) {
        C4563L4 c4563l4 = new C4563L4(j2);
        this.A02 = c4563l4;
        c4563l4.A02();
        this.A03 = runnable;
        this.A01 = false;
    }

    private final synchronized void A03() {
        if (this.A00 == null && !this.A01) {
            this.A00 = new C4564L5(this);
        }
    }

    public final C4563L4 A04() {
        return this.A02;
    }

    public final synchronized void A05() {
        if (this.A01) {
            return;
        }
        if (this.A00 == null) {
            this.A00 = new C4564L5(this);
        }
        this.A00.A00();
    }

    public final synchronized void A06() {
        if (this.A02.A05() && !this.A01) {
            A03();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        C4564L5 executing;
        synchronized (this) {
            this.A01 = true;
            executing = this.A00;
        }
        if (executing != null) {
            executing.close();
        }
    }
}
