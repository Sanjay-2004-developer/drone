package com.mbridge.msdk.foundation.same.p343e;

/* compiled from: CommonTask.java */
/* renamed from: com.mbridge.msdk.foundation.same.e.a */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableC7625a implements Runnable {

    /* renamed from: b */
    public static long f20609b;

    /* renamed from: c */
    public b f20610c = b.READY;

    /* renamed from: d */
    public a f20611d;

    /* compiled from: CommonTask.java */
    /* renamed from: com.mbridge.msdk.foundation.same.e.a$a */
    public interface a {
        /* renamed from: a */
        void mo24618a(b bVar);
    }

    /* compiled from: CommonTask.java */
    /* renamed from: com.mbridge.msdk.foundation.same.e.a$b */
    public enum b {
        READY,
        RUNNING,
        PAUSE,
        CANCEL,
        FINISH
    }

    /* renamed from: a */
    public abstract void mo24570a();

    /* renamed from: b */
    public abstract void mo24573b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f20610c == b.READY) {
                m25742a(b.RUNNING);
                mo24570a();
                m25742a(b.FINISH);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public AbstractRunnableC7625a() {
        f20609b++;
    }

    /* renamed from: d */
    public final void m25743d() {
        if (this.f20610c != b.CANCEL) {
            m25742a(b.CANCEL);
            mo24573b();
        }
    }

    /* renamed from: a */
    private void m25742a(b bVar) {
        this.f20610c = bVar;
        a aVar = this.f20611d;
        if (aVar != null) {
            aVar.mo24618a(bVar);
        }
    }
}
