package com.ironsource.lifecycle.timer;

import android.util.Log;
import com.ironsource.lifecycle.c;
import com.ironsource.lifecycle.d;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: g, reason: collision with root package name */
    private static final String f9105g = "a";

    /* renamed from: a, reason: collision with root package name */
    private final d f9106a;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f9107b;

    /* renamed from: c, reason: collision with root package name */
    private final com.ironsource.lifecycle.timer.b f9108c;

    /* renamed from: e, reason: collision with root package name */
    private Timer f9110e;

    /* renamed from: d, reason: collision with root package name */
    private final Object f9109d = new Object();

    /* renamed from: f, reason: collision with root package name */
    private final c f9111f = new C0219a();

    /* renamed from: com.ironsource.lifecycle.timer.a$a, reason: collision with other inner class name */
    class C0219a implements c {
        C0219a() {
        }

        @Override // com.ironsource.lifecycle.c
        public void a() {
        }

        @Override // com.ironsource.lifecycle.c
        public void b() {
            a.this.f9108c.c(System.currentTimeMillis());
            a.this.c();
        }

        @Override // com.ironsource.lifecycle.c
        public void c() {
            a.this.f9108c.b(System.currentTimeMillis());
            a aVar = a.this;
            aVar.b(aVar.f9108c.a());
        }

        @Override // com.ironsource.lifecycle.c
        public void d() {
        }
    }

    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.this.f9106a.b(a.this.f9111f);
            a.this.f9108c.b();
            a.this.f9107b.run();
        }
    }

    public a(Runnable runnable, d dVar, com.ironsource.lifecycle.timer.b bVar) {
        this.f9107b = runnable;
        this.f9106a = dVar;
        this.f9108c = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j2) {
        synchronized (this.f9109d) {
            c();
            Timer timer = new Timer();
            this.f9110e = timer;
            timer.schedule(new b(), j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        synchronized (this.f9109d) {
            Timer timer = this.f9110e;
            if (timer != null) {
                timer.cancel();
                this.f9110e = null;
            }
        }
    }

    public void a() {
        a(0L);
    }

    public void a(long j2) {
        if (j2 < 0) {
            Log.d(f9105g, "cannot start timer with delay < 0");
            return;
        }
        this.f9106a.a(this.f9111f);
        this.f9108c.a(j2);
        if (this.f9106a.e()) {
            this.f9108c.c(System.currentTimeMillis());
        } else {
            b(j2);
        }
    }

    public void b() {
        c();
        this.f9106a.b(this.f9111f);
        this.f9108c.b();
    }
}
