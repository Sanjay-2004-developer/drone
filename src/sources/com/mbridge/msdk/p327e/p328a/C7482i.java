package com.mbridge.msdk.p327e.p328a;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* compiled from: NetworkDispatcher.java */
/* renamed from: com.mbridge.msdk.e.a.i */
/* loaded from: classes3.dex */
public final class C7482i extends Thread {

    /* renamed from: a */
    private final BlockingQueue<AbstractC7486m<?>> f19891a;

    /* renamed from: b */
    private final InterfaceC7481h f19892b;

    /* renamed from: c */
    private final InterfaceC7463a f19893c;

    /* renamed from: d */
    private final InterfaceC7490q f19894d;

    /* renamed from: e */
    private volatile boolean f19895e = false;

    public C7482i(BlockingQueue<AbstractC7486m<?>> blockingQueue, InterfaceC7481h interfaceC7481h, InterfaceC7463a interfaceC7463a, InterfaceC7490q interfaceC7490q) {
        this.f19891a = blockingQueue;
        this.f19892b = interfaceC7481h;
        this.f19893c = interfaceC7463a;
        this.f19894d = interfaceC7490q;
    }

    /* renamed from: a */
    public final void m24834a() {
        this.f19895e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                AbstractC7486m<?> take = this.f19891a.take();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                take.m24842a(3);
                try {
                    try {
                        if (take.m24862l()) {
                            take.m24848a("network-discard-cancelled");
                            take.m24871u();
                        } else {
                            TrafficStats.setThreadStatsTag(take.m24857g());
                            C7484k mo24799a = this.f19892b.mo24799a(take);
                            if (mo24799a.f19900e && take.m24870t()) {
                                take.m24848a("not-modified");
                                take.m24871u();
                            } else {
                                C7488o<?> mo24840a = take.mo24840a(mo24799a);
                                if (take.m24865o() && mo24840a.f19938b != null) {
                                    this.f19893c.mo24795a(take.m24859i(), mo24840a.f19938b);
                                }
                                take.m24869s();
                                this.f19894d.mo24829a(take, mo24840a);
                                take.m24845a(mo24840a);
                            }
                        }
                    } catch (C7494u e2) {
                        e2.m24886a(SystemClock.elapsedRealtime() - elapsedRealtime);
                        this.f19894d.mo24831a(take, e2);
                        take.m24871u();
                    } catch (Exception e3) {
                        C7495v.m24888a(e3, "Unhandled exception %s", e3.toString());
                        C7494u c7494u = new C7494u(e3);
                        c7494u.m24886a(SystemClock.elapsedRealtime() - elapsedRealtime);
                        this.f19894d.mo24831a(take, c7494u);
                        take.m24871u();
                    }
                    take.m24842a(4);
                } catch (Throwable th) {
                    take.m24842a(4);
                    throw th;
                }
            } catch (InterruptedException unused) {
                if (this.f19895e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                C7495v.m24890c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
