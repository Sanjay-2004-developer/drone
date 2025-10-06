package com.mbridge.msdk.foundation.same.net;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RequestQueue.java */
/* loaded from: classes3.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static final String f13914a = "k";

    /* renamed from: b, reason: collision with root package name */
    private final Context f13915b;

    /* renamed from: c, reason: collision with root package name */
    private final c f13916c;

    /* renamed from: e, reason: collision with root package name */
    private ExecutorService f13918e;

    /* renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.net.stack.b f13920g;

    /* renamed from: d, reason: collision with root package name */
    private final Set<j> f13917d = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final AtomicInteger f13919f = new AtomicInteger();

    public k(Context context) {
        a();
        this.f13915b = context.getApplicationContext();
        this.f13916c = new d(new Handler(Looper.getMainLooper()));
    }

    public k(Context context, com.mbridge.msdk.foundation.same.net.stack.b bVar) {
        this.f13920g = bVar;
        a();
        this.f13915b = context.getApplicationContext();
        this.f13916c = new d(new Handler(Looper.getMainLooper()));
    }

    private void a() {
        ac a2 = ac.a();
        if (a2.a("c_v_r_q_t", true)) {
            try {
                this.f13918e = new ThreadPoolExecutor(a2.a("v_r_q_c_s", 10), a2.a("v_r_q_m_s", 25), a2.a("v_r_q_c_t", 15), TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
                return;
            } catch (Exception unused) {
                this.f13918e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadPoolExecutor.DiscardPolicy());
                return;
            }
        }
        this.f13918e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadPoolExecutor.DiscardPolicy());
    }

    public final void a(final j jVar) {
        jVar.a(this);
        synchronized (this) {
            this.f13917d.add(jVar);
        }
        jVar.a(this.f13919f.incrementAndGet());
        aa.b(f13914a, "add-to-queue request=" + jVar.b());
        this.f13918e.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.k.1
            @Override // java.lang.Runnable
            public final void run() {
                if (k.this.f13920g == null) {
                    new i(k.this.f13916c).a(jVar);
                } else {
                    new i(k.this.f13916c, k.this.f13920g).a(jVar);
                }
            }
        });
    }

    final void b(j jVar) {
        synchronized (this) {
            this.f13917d.remove(jVar);
        }
    }
}
