package com.adcolony.sdk;

/* loaded from: classes.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    private boolean f371a;

    f() {
    }

    public synchronized void a(long j2) {
        if (!this.f371a) {
            try {
                wait(j2);
            } catch (InterruptedException unused) {
            }
        }
    }

    public synchronized void a(boolean z) {
        this.f371a = z;
        if (z) {
            notifyAll();
        }
    }

    public boolean a() {
        return this.f371a;
    }
}
