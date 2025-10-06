package com.mbridge.msdk.foundation.same.net;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.same.net.stack.InterfaceC7674b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RequestQueue.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.k */
/* loaded from: classes3.dex */
public class C7668k {

    /* renamed from: a */
    private static final String f20816a = "k";

    /* renamed from: b */
    private final Context f20817b;

    /* renamed from: c */
    private final InterfaceC7638c f20818c;

    /* renamed from: e */
    private ExecutorService f20820e;

    /* renamed from: g */
    private InterfaceC7674b f20822g;

    /* renamed from: d */
    private final Set<AbstractC7667j> f20819d = new HashSet();

    /* renamed from: f */
    private final AtomicInteger f20821f = new AtomicInteger();

    public C7668k(Context context) {
        m25888a();
        this.f20817b = context.getApplicationContext();
        this.f20818c = new C7640d(new Handler(Looper.getMainLooper()));
    }

    public C7668k(Context context, InterfaceC7674b interfaceC7674b) {
        this.f20822g = interfaceC7674b;
        m25888a();
        this.f20817b = context.getApplicationContext();
        this.f20818c = new C7640d(new Handler(Looper.getMainLooper()));
    }

    /* renamed from: a */
    private void m25888a() {
        C7714ac m26204a = C7714ac.m26204a();
        if (m26204a.m26215a("c_v_r_q_t", true)) {
            try {
                this.f20820e = new ThreadPoolExecutor(m26204a.m26213a("v_r_q_c_s", 10), m26204a.m26213a("v_r_q_m_s", 25), m26204a.m26213a("v_r_q_c_t", 15), TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
                return;
            } catch (Exception unused) {
                this.f20820e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadPoolExecutor.DiscardPolicy());
                return;
            }
        }
        this.f20820e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadPoolExecutor.DiscardPolicy());
    }

    /* renamed from: a */
    public final void m25890a(final AbstractC7667j abstractC7667j) {
        abstractC7667j.m25862a(this);
        synchronized (this) {
            this.f20819d.add(abstractC7667j);
        }
        abstractC7667j.m25861a(this.f20821f.incrementAndGet());
        C7712aa.m26195b(f20816a, "add-to-queue request=" + abstractC7667j.m25870b());
        this.f20820e.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.k.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C7668k.this.f20822g == null) {
                    new C7666i(C7668k.this.f20818c).m25858a(abstractC7667j);
                } else {
                    new C7666i(C7668k.this.f20818c, C7668k.this.f20822g).m25858a(abstractC7667j);
                }
            }
        });
    }

    /* renamed from: b */
    final void m25891b(AbstractC7667j abstractC7667j) {
        synchronized (this) {
            this.f20819d.remove(abstractC7667j);
        }
    }
}
