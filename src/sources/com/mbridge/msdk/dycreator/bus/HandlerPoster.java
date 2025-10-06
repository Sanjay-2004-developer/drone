package com.mbridge.msdk.dycreator.bus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* loaded from: classes3.dex */
final class HandlerPoster extends Handler {

    /* renamed from: a */
    private final PendingPostQueue f19752a;

    /* renamed from: b */
    private final int f19753b;

    /* renamed from: c */
    private final EventBus f19754c;

    /* renamed from: d */
    private boolean f19755d;

    HandlerPoster(EventBus eventBus, Looper looper, int i2) {
        super(looper);
        this.f19754c = eventBus;
        this.f19753b = i2;
        this.f19752a = new PendingPostQueue();
    }

    /* renamed from: a */
    final void m24741a(Subscription subscription, Object obj) {
        PendingPost m24742a = PendingPost.m24742a(subscription, obj);
        synchronized (this) {
            this.f19752a.m24746a(m24742a);
            if (!this.f19755d) {
                this.f19755d = true;
                if (!sendMessage(obtainMessage())) {
                    throw new EventBusException("Could not send handler message");
                }
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            do {
                PendingPost m24744a = this.f19752a.m24744a();
                if (m24744a == null) {
                    synchronized (this) {
                        m24744a = this.f19752a.m24744a();
                        if (m24744a == null) {
                            return;
                        }
                    }
                }
                this.f19754c.m24740a(m24744a);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f19753b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f19755d = true;
        } finally {
            this.f19755d = false;
        }
    }
}
