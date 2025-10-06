package com.ironsource.environment;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* renamed from: com.ironsource.environment.a */
/* loaded from: classes3.dex */
public class C6887a extends Thread {

    /* renamed from: l */
    private static final int f14561l = 1;

    /* renamed from: m */
    private static final InterfaceC6888b f14562m = new a();

    /* renamed from: n */
    private static final InterfaceC6901j f14563n = new b();

    /* renamed from: d */
    private final int f14567d;

    /* renamed from: a */
    private InterfaceC6888b f14564a = f14562m;

    /* renamed from: b */
    private InterfaceC6901j f14565b = f14563n;

    /* renamed from: c */
    private final Handler f14566c = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private String f14568e = "";

    /* renamed from: f */
    private boolean f14569f = false;

    /* renamed from: g */
    private boolean f14570g = false;

    /* renamed from: h */
    private volatile int f14571h = 0;

    /* renamed from: i */
    private int f14572i = 1;

    /* renamed from: j */
    private int f14573j = 0;

    /* renamed from: k */
    private final Runnable f14574k = new c();

    /* renamed from: com.ironsource.environment.a$a */
    class a implements InterfaceC6888b {
        a() {
        }

        @Override // com.ironsource.environment.InterfaceC6888b
        /* renamed from: a */
        public void mo20524a() {
        }

        @Override // com.ironsource.environment.InterfaceC6888b
        /* renamed from: b */
        public void mo20525b() {
            throw new RuntimeException("ANRHandler has given up");
        }
    }

    /* renamed from: com.ironsource.environment.a$b */
    class b implements InterfaceC6901j {
        b() {
        }

        @Override // com.ironsource.environment.InterfaceC6901j
        /* renamed from: a */
        public void mo20526a(InterruptedException interruptedException) {
            Log.w("ANRHandler", "Interrupted: " + interruptedException.getMessage());
        }
    }

    /* renamed from: com.ironsource.environment.a$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6887a c6887a = C6887a.this;
            c6887a.f14571h = (c6887a.f14571h + 1) % Integer.MAX_VALUE;
        }
    }

    public C6887a(int i2) {
        this.f14567d = i2;
    }

    /* renamed from: a */
    private String m20514a(StackTraceElement[] stackTraceElementArr) {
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

    /* renamed from: a */
    public int m20515a() {
        return this.f14573j;
    }

    /* renamed from: a */
    public C6887a m20516a(InterfaceC6888b interfaceC6888b) {
        if (interfaceC6888b == null) {
            interfaceC6888b = f14562m;
        }
        this.f14564a = interfaceC6888b;
        return this;
    }

    /* renamed from: a */
    public C6887a m20517a(InterfaceC6901j interfaceC6901j) {
        if (interfaceC6901j == null) {
            interfaceC6901j = f14563n;
        }
        this.f14565b = interfaceC6901j;
        return this;
    }

    /* renamed from: a */
    public C6887a m20518a(String str) {
        if (str == null) {
            str = "";
        }
        this.f14568e = str;
        return this;
    }

    /* renamed from: a */
    public C6887a m20519a(boolean z) {
        this.f14570g = z;
        return this;
    }

    /* renamed from: a */
    public void m20520a(int i2) {
        this.f14572i = i2;
    }

    /* renamed from: b */
    public int m20521b() {
        return this.f14572i;
    }

    /* renamed from: b */
    public C6887a m20522b(boolean z) {
        this.f14569f = z;
        return this;
    }

    /* renamed from: c */
    public C6887a m20523c() {
        this.f14568e = null;
        return this;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("|ANR-ANRHandler|");
        int i2 = -1;
        while (!isInterrupted() && this.f14573j < this.f14572i) {
            int i3 = this.f14571h;
            this.f14566c.post(this.f14574k);
            try {
                Thread.sleep(this.f14567d);
                if (this.f14571h != i3) {
                    this.f14573j = 0;
                } else if (this.f14570g || !Debug.isDebuggerConnected()) {
                    this.f14573j++;
                    this.f14564a.mo20524a();
                    String str = C6891e.f14578k;
                    if (str != null && !str.trim().isEmpty()) {
                        new C6899h(C6891e.f14578k, String.valueOf(System.currentTimeMillis()), "ANR").m20603a();
                    }
                } else {
                    if (this.f14571h != i2) {
                        Log.w("ANRHandler", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                    }
                    i2 = this.f14571h;
                }
            } catch (InterruptedException e2) {
                this.f14565b.mo20526a(e2);
                return;
            }
        }
        if (this.f14573j >= this.f14572i) {
            this.f14564a.mo20525b();
        }
    }
}
