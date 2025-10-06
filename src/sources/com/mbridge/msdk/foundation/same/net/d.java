package com.mbridge.msdk.foundation.same.net;

import android.os.Handler;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.concurrent.Executor;

/* compiled from: ExecutorDelivery.java */
/* loaded from: classes3.dex */
public class d implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f13802a = "d";

    /* renamed from: b, reason: collision with root package name */
    private final Executor f13803b;

    public d(final Handler handler) {
        this.f13803b = new Executor() { // from class: com.mbridge.msdk.foundation.same.net.d.1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public final void a(j<?> jVar, l<?> lVar) {
        aa.b(this.f13802a, "postResponse response=" + lVar.f13923a);
        Executor executor = this.f13803b;
        if (executor != null) {
            executor.execute(new a(jVar, lVar));
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public final void a(j<?> jVar, com.mbridge.msdk.foundation.same.net.b.a aVar) {
        aa.b(this.f13802a, "postError error=" + aVar.f13799a);
        if (this.f13803b != null) {
            this.f13803b.execute(new a(jVar, l.a(aVar)));
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public final void a(final j<?> jVar) {
        aa.b(this.f13802a, "postFinish request=" + jVar.b());
        Executor executor = this.f13803b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.2
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.q();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public final void b(final j<?> jVar) {
        aa.b(this.f13802a, "postCancel request=" + jVar.b());
        Executor executor = this.f13803b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.3
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.o();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public final void c(final j<?> jVar) {
        aa.b(this.f13802a, "postPreExecute request=" + jVar.b());
        Executor executor = this.f13803b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.4
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.p();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public final void d(final j<?> jVar) {
        aa.b(this.f13802a, "postNetworking request=" + jVar.b());
        Executor executor = this.f13803b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.5
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.s();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public final void e(final j<?> jVar) {
        aa.b(this.f13802a, "postRetry request=" + jVar.b());
        Executor executor = this.f13803b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.6
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.r();
                }
            });
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public final void a(final j<?> jVar, final long j2, final long j3) {
        aa.b(this.f13802a, "postDownloadProgress downloadedSize=" + j3 + "/ fileSize=" + j2);
        Executor executor = this.f13803b;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.d.7
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.a(j2, j3);
                }
            });
        }
    }

    /* compiled from: ExecutorDelivery.java */
    private class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final j f13822b;

        /* renamed from: c, reason: collision with root package name */
        private final l f13823c;

        public a(j jVar, l lVar) {
            this.f13822b = jVar;
            this.f13823c = lVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f13822b.d()) {
                this.f13822b.a("canceled-at-delivery");
                this.f13822b.o();
                return;
            }
            if (this.f13823c.f13924b == null) {
                this.f13822b.a(this.f13823c);
            } else {
                this.f13822b.a(this.f13823c.f13924b);
            }
            this.f13822b.a("done");
            this.f13822b.q();
        }
    }
}
