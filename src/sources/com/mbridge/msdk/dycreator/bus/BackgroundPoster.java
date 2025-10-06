package com.mbridge.msdk.dycreator.bus;

import android.util.Log;

/* loaded from: classes3.dex */
final class BackgroundPoster implements Runnable {

    /* renamed from: a */
    private final PendingPostQueue f19729a = new PendingPostQueue();

    /* renamed from: b */
    private volatile boolean f19730b;

    /* renamed from: c */
    private final EventBus f19731c;

    BackgroundPoster(EventBus eventBus) {
        this.f19731c = eventBus;
    }

    public final void enqueue(Subscription subscription, Object obj) {
        PendingPost m24742a = PendingPost.m24742a(subscription, obj);
        synchronized (this) {
            this.f19729a.m24746a(m24742a);
            if (!this.f19730b) {
                this.f19730b = true;
                EventBus.f19732a.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                PendingPost m24745a = this.f19729a.m24745a(1000);
                if (m24745a == null) {
                    synchronized (this) {
                        m24745a = this.f19729a.m24744a();
                        if (m24745a == null) {
                            return;
                        }
                    }
                }
                this.f19731c.m24740a(m24745a);
            } catch (InterruptedException e2) {
                Log.w("Event", Thread.currentThread().getName() + " was interruppted", e2);
                return;
            } finally {
                this.f19730b = false;
            }
        }
    }
}
