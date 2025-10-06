package com.mbridge.msdk.foundation.same.report.p354b;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

/* compiled from: AnrMonitor.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.b.b */
/* loaded from: classes3.dex */
public class C7681b extends Thread {

    /* renamed from: b */
    private static volatile C7681b f20923b;

    /* renamed from: a */
    private int f20924a;

    /* renamed from: c */
    private final Handler f20925c;

    /* renamed from: d */
    private volatile a f20926d;

    /* renamed from: e */
    private InterfaceC7680a f20927e;

    /* compiled from: AnrMonitor.java */
    /* renamed from: com.mbridge.msdk.foundation.same.report.b.b$a */
    private class a implements Runnable {

        /* renamed from: b */
        private boolean f20929b;

        /* renamed from: c */
        private long f20930c;

        /* renamed from: d */
        private long f20931d;

        private a() {
            this.f20931d = SystemClock.uptimeMillis();
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (C7681b.this) {
                Log.d("ANRMonitorActivity", "check task done");
                this.f20929b = true;
                this.f20931d = SystemClock.uptimeMillis();
            }
        }

        /* renamed from: a */
        final void m25988a() {
            this.f20929b = false;
            this.f20930c = SystemClock.uptimeMillis();
            C7681b.this.f20925c.postAtFrontOfQueue(this);
        }

        /* renamed from: b */
        final boolean m25989b() {
            return !this.f20929b || this.f20931d - this.f20930c >= ((long) C7681b.this.f20924a);
        }
    }

    /* renamed from: a */
    public final C7681b m25986a(int i2, InterfaceC7680a interfaceC7680a) {
        this.f20924a = i2;
        this.f20927e = interfaceC7680a;
        return this;
    }

    /* renamed from: a */
    public static C7681b m25984a() {
        if (f20923b == null) {
            synchronized (C7681b.class) {
                if (f20923b == null) {
                    f20923b = new C7681b();
                }
            }
        }
        return f20923b;
    }

    private C7681b() {
        super("AnrMonitor-Thread");
        this.f20924a = 5000;
        this.f20925c = new Handler(Looper.getMainLooper());
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            if (!isInterrupted() && (this.f20926d == null || this.f20926d.f20929b)) {
                synchronized (this) {
                    if (this.f20926d == null) {
                        this.f20926d = new a();
                    }
                    this.f20926d.m25988a();
                    long j2 = this.f20924a;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    while (j2 > 0) {
                        try {
                            wait(j2);
                        } catch (InterruptedException e2) {
                            Log.w("AnrMonitor", e2.toString());
                        }
                        j2 = this.f20924a - (SystemClock.uptimeMillis() - uptimeMillis);
                    }
                    if (!this.f20926d.m25989b()) {
                        InterfaceC7680a interfaceC7680a = this.f20927e;
                        if (interfaceC7680a != null) {
                            interfaceC7680a.mo25979a();
                        }
                    } else if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.f20927e != null) {
                        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                        this.f20927e.mo25980a(C7682c.m25996b(stackTrace), stackTrace);
                    }
                }
            } else {
                try {
                    sleep(this.f20924a);
                } catch (Exception unused) {
                }
            }
        }
    }
}
