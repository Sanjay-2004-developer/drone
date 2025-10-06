package com.adcolony.sdk;

/* renamed from: com.adcolony.sdk.f */
/* loaded from: classes.dex */
class C0668f {

    /* renamed from: a */
    private boolean f469a;

    C0668f() {
    }

    /* renamed from: a */
    public synchronized void m442a(long j2) {
        if (!this.f469a) {
            try {
                wait(j2);
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: a */
    public synchronized void m443a(boolean z) {
        this.f469a = z;
        if (z) {
            notifyAll();
        }
    }

    /* renamed from: a */
    public boolean m444a() {
        return this.f469a;
    }
}
