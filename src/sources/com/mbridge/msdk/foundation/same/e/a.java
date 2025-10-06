package com.mbridge.msdk.foundation.same.e;

/* compiled from: CommonTask.java */
/* loaded from: classes3.dex */
public abstract class a implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public static long f13746b;

    /* renamed from: c, reason: collision with root package name */
    public b f13747c = b.READY;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0265a f13748d;

    /* compiled from: CommonTask.java */
    /* renamed from: com.mbridge.msdk.foundation.same.e.a$a, reason: collision with other inner class name */
    public interface InterfaceC0265a {
        void a(b bVar);
    }

    /* compiled from: CommonTask.java */
    public enum b {
        READY,
        RUNNING,
        PAUSE,
        CANCEL,
        FINISH
    }

    public abstract void a();

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f13747c == b.READY) {
                a(b.RUNNING);
                a();
                a(b.FINISH);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public a() {
        f13746b++;
    }

    public final void d() {
        if (this.f13747c != b.CANCEL) {
            a(b.CANCEL);
            b();
        }
    }

    private void a(b bVar) {
        this.f13747c = bVar;
        InterfaceC0265a interfaceC0265a = this.f13748d;
        if (interfaceC0265a != null) {
            interfaceC0265a.a(bVar);
        }
    }
}
