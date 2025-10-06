package com.ironsource.environment;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* loaded from: classes3.dex */
public class a extends Thread {

    /* renamed from: l, reason: collision with root package name */
    private static final int f8868l = 1;

    /* renamed from: m, reason: collision with root package name */
    private static final com.ironsource.environment.b f8869m = new C0212a();

    /* renamed from: n, reason: collision with root package name */
    private static final j f8870n = new b();

    /* renamed from: d, reason: collision with root package name */
    private final int f8874d;

    /* renamed from: a, reason: collision with root package name */
    private com.ironsource.environment.b f8871a = f8869m;

    /* renamed from: b, reason: collision with root package name */
    private j f8872b = f8870n;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f8873c = new Handler(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    private String f8875e = "";

    /* renamed from: f, reason: collision with root package name */
    private boolean f8876f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f8877g = false;

    /* renamed from: h, reason: collision with root package name */
    private volatile int f8878h = 0;

    /* renamed from: i, reason: collision with root package name */
    private int f8879i = 1;

    /* renamed from: j, reason: collision with root package name */
    private int f8880j = 0;

    /* renamed from: k, reason: collision with root package name */
    private final Runnable f8881k = new c();

    /* renamed from: com.ironsource.environment.a$a, reason: collision with other inner class name */
    class C0212a implements com.ironsource.environment.b {
        C0212a() {
        }

        @Override // com.ironsource.environment.b
        public void a() {
        }

        @Override // com.ironsource.environment.b
        public void b() {
            throw new RuntimeException("ANRHandler has given up");
        }
    }

    class b implements j {
        b() {
        }

        @Override // com.ironsource.environment.j
        public void a(InterruptedException interruptedException) {
            Log.w("ANRHandler", "Interrupted: " + interruptedException.getMessage());
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            aVar.f8878h = (aVar.f8878h + 1) % Integer.MAX_VALUE;
        }
    }

    public a(int i2) {
        this.f8874d = i2;
    }

    private String a(StackTraceElement[] stackTraceElementArr) {
        String str = "";
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement != null) {
                    str = str + stackTraceElement.toString() + ";\n";
                }
            }
        }
        return str;
    }

    public int a() {
        return this.f8880j;
    }

    public a a(com.ironsource.environment.b bVar) {
        if (bVar == null) {
            bVar = f8869m;
        }
        this.f8871a = bVar;
        return this;
    }

    public a a(j jVar) {
        if (jVar == null) {
            jVar = f8870n;
        }
        this.f8872b = jVar;
        return this;
    }

    public a a(String str) {
        if (str == null) {
            str = "";
        }
        this.f8875e = str;
        return this;
    }

    public a a(boolean z) {
        this.f8877g = z;
        return this;
    }

    public void a(int i2) {
        this.f8879i = i2;
    }

    public int b() {
        return this.f8879i;
    }

    public a b(boolean z) {
        this.f8876f = z;
        return this;
    }

    public a c() {
        this.f8875e = null;
        return this;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("|ANR-ANRHandler|");
        int i2 = -1;
        while (!isInterrupted() && this.f8880j < this.f8879i) {
            int i3 = this.f8878h;
            this.f8873c.post(this.f8881k);
            try {
                Thread.sleep(this.f8874d);
                if (this.f8878h != i3) {
                    this.f8880j = 0;
                } else if (this.f8877g || !Debug.isDebuggerConnected()) {
                    this.f8880j++;
                    this.f8871a.a();
                    String str = e.f8885k;
                    if (str != null && !str.trim().isEmpty()) {
                        new h(e.f8885k, String.valueOf(System.currentTimeMillis()), "ANR").a();
                    }
                } else {
                    if (this.f8878h != i2) {
                        Log.w("ANRHandler", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                    }
                    i2 = this.f8878h;
                }
            } catch (InterruptedException e2) {
                this.f8872b.a(e2);
                return;
            }
        }
        if (this.f8880j >= this.f8879i) {
            this.f8871a.b();
        }
    }
}
