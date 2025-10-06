package com.mbridge.msdk.e;

import android.util.Log;
import com.mbridge.msdk.e.a.m;
import com.mbridge.msdk.e.a.o;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: Network.java */
/* loaded from: classes3.dex */
final class n {

    /* renamed from: a, reason: collision with root package name */
    private q f13203a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13204b;

    /* renamed from: c, reason: collision with root package name */
    private final o f13205c;

    /* renamed from: d, reason: collision with root package name */
    private final v f13206d;

    /* renamed from: e, reason: collision with root package name */
    private final int f13207e;

    /* renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.e.a.n f13208f;

    /* renamed from: g, reason: collision with root package name */
    private final Executor f13209g;

    public n(int i2, o oVar, v vVar, int i3) {
        this.f13204b = i2;
        this.f13205c = oVar;
        this.f13206d = vVar;
        this.f13207e = i3;
        this.f13209g = new ThreadPoolExecutor(1, i2, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.e.n.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "MBridgeReportResponseThread");
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
    }

    public final void a(q qVar) {
        this.f13203a = qVar;
    }

    public final void a(s sVar, Map<String, String> map, boolean z) {
        u uVar;
        if (y.a(map)) {
            q qVar = this.f13203a;
            if (qVar != null) {
                try {
                    qVar.a(sVar, 0, "params is null");
                    return;
                } catch (Exception e2) {
                    if (com.mbridge.msdk.e.a.f13036a) {
                        Log.e("TrackManager", "send error", e2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        try {
            if (!y.b(this.f13208f)) {
                com.mbridge.msdk.e.a.a.b bVar = new com.mbridge.msdk.e.a.a.b(this.f13205c.c());
                com.mbridge.msdk.e.a.f fVar = new com.mbridge.msdk.e.a.f(this.f13209g);
                int i2 = this.f13204b;
                if (i2 <= 0) {
                    i2 = 4;
                }
                com.mbridge.msdk.e.a.n nVar = new com.mbridge.msdk.e.a.n(bVar, fVar, i2, new com.mbridge.msdk.e.a.a.i());
                this.f13208f = nVar;
                nVar.a();
            }
            if (this.f13207e == 1) {
                uVar = new u(this.f13205c.b(), 1, this.f13205c.a());
            } else {
                uVar = new u(this.f13205c.b(), 1);
            }
            uVar.a(map);
            uVar.a(false);
            uVar.b(true);
            uVar.c(true);
            uVar.a(this.f13206d);
            uVar.a(z ? m.b.HIGH : m.b.NORMAL);
            uVar.a((o.b) new b(this.f13203a, sVar));
            uVar.a((o.a) new a(this.f13203a, sVar));
            this.f13208f.a(uVar);
        } catch (Exception e3) {
            if (com.mbridge.msdk.e.a.f13036a) {
                Log.e("TrackManager", "send error", e3);
            }
            if (y.b(this.f13203a)) {
                this.f13203a.a(sVar, 0, e3.getMessage());
            }
        }
    }

    /* compiled from: Network.java */
    private static final class b implements o.b {

        /* renamed from: a, reason: collision with root package name */
        private final q f13213a;

        /* renamed from: b, reason: collision with root package name */
        private final s f13214b;

        public b(q qVar, s sVar) {
            this.f13213a = qVar;
            this.f13214b = sVar;
        }

        @Override // com.mbridge.msdk.e.a.o.b
        public final void a(Object obj) {
            if (y.b(this.f13213a)) {
                try {
                    this.f13213a.a(this.f13214b);
                } catch (Exception e2) {
                    if (com.mbridge.msdk.e.a.f13036a) {
                        Log.e("TrackManager", "onResponse error", e2);
                    }
                }
            }
        }
    }

    /* compiled from: Network.java */
    private static final class a implements o.a {

        /* renamed from: a, reason: collision with root package name */
        private final q f13211a;

        /* renamed from: b, reason: collision with root package name */
        private final s f13212b;

        public a(q qVar, s sVar) {
            this.f13211a = qVar;
            this.f13212b = sVar;
        }

        @Override // com.mbridge.msdk.e.a.o.a
        public final void a(com.mbridge.msdk.e.a.u uVar) {
            if (y.b(this.f13211a)) {
                try {
                    this.f13211a.a(this.f13212b, 0, uVar.getMessage());
                } catch (Exception e2) {
                    if (com.mbridge.msdk.e.a.f13036a) {
                        Log.e("TrackManager", "onErrorResponse error", e2);
                    }
                }
            }
        }
    }
}
