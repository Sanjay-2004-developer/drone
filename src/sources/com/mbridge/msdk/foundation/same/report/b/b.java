package com.mbridge.msdk.foundation.same.report.b;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

/* compiled from: AnrMonitor.java */
/* loaded from: classes3.dex */
public class b extends Thread {

    /* renamed from: b, reason: collision with root package name */
    private static volatile b f14014b;

    /* renamed from: a, reason: collision with root package name */
    private int f14015a;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f14016c;

    /* renamed from: d, reason: collision with root package name */
    private volatile a f14017d;

    /* renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.report.b.a f14018e;

    /* compiled from: AnrMonitor.java */
    private class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private boolean f14020b;

        /* renamed from: c, reason: collision with root package name */
        private long f14021c;

        /* renamed from: d, reason: collision with root package name */
        private long f14022d;

        private a() {
            this.f14022d = SystemClock.uptimeMillis();
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (b.this) {
                Log.d("ANRMonitorActivity", "check task done");
                this.f14020b = true;
                this.f14022d = SystemClock.uptimeMillis();
            }
        }

        final void a() {
            this.f14020b = false;
            this.f14021c = SystemClock.uptimeMillis();
            b.this.f14016c.postAtFrontOfQueue(this);
        }

        final boolean b() {
            return !this.f14020b || this.f14022d - this.f14021c >= ((long) b.this.f14015a);
        }
    }

    public final b a(int i2, com.mbridge.msdk.foundation.same.report.b.a aVar) {
        this.f14015a = i2;
        this.f14018e = aVar;
        return this;
    }

    public static b a() {
        if (f14014b == null) {
            synchronized (b.class) {
                if (f14014b == null) {
                    f14014b = new b();
                }
            }
        }
        return f14014b;
    }

    private b() {
        super("AnrMonitor-Thread");
        this.f14015a = 5000;
        this.f14016c = new Handler(Looper.getMainLooper());
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            if (!isInterrupted() && (this.f14017d == null || this.f14017d.f14020b)) {
                synchronized (this) {
                    if (this.f14017d == null) {
                        this.f14017d = new a();
                    }
                    this.f14017d.a();
                    long j2 = this.f14015a;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    while (j2 > 0) {
                        try {
                            wait(j2);
                        } catch (InterruptedException e2) {
                            Log.w("AnrMonitor", e2.toString());
                        }
                        j2 = this.f14015a - (SystemClock.uptimeMillis() - uptimeMillis);
                    }
                    if (!this.f14017d.b()) {
                        com.mbridge.msdk.foundation.same.report.b.a aVar = this.f14018e;
                        if (aVar != null) {
                            aVar.a();
                        }
                    } else if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.f14018e != null) {
                        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                        this.f14018e.a(c.b(stackTrace), stackTrace);
                    }
                }
            } else {
                try {
                    sleep(this.f14015a);
                } catch (Exception unused) {
                }
            }
        }
    }
}
