package com.mbridge.msdk.foundation.same.p343e;

import android.content.Context;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.tools.C7714ac;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: CommonTaskLoader.java */
/* renamed from: com.mbridge.msdk.foundation.same.e.b */
/* loaded from: classes3.dex */
public final class C7626b {

    /* renamed from: a */
    ThreadPoolExecutor f20618a;

    /* renamed from: b */
    HashMap<Long, AbstractRunnableC7625a> f20619b;

    /* renamed from: c */
    WeakReference<Context> f20620c;

    public C7626b(Context context, int i2) {
        if (C7714ac.m26204a().m26215a("c_t_l_t_p", true)) {
            this.f20618a = C7627c.m25749a();
        } else {
            if (i2 == 0) {
                this.f20618a = new ThreadPoolExecutor(1, 5, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            } else {
                this.f20618a = new ThreadPoolExecutor(i2, (i2 * 2) + 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            }
            this.f20618a.allowCoreThreadTimeOut(true);
        }
        this.f20619b = new HashMap<>();
        this.f20620c = new WeakReference<>(context);
    }

    public C7626b(Context context) {
        if (C7714ac.m26204a().m26215a("c_t_l_t_p", true)) {
            this.f20618a = C7627c.m25749a();
        } else {
            if (C7714ac.m26204a().m26215a("c_t_p_t_l", true)) {
                int availableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
                this.f20618a = new ThreadPoolExecutor(availableProcessors, availableProcessors, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            } else {
                this.f20618a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            }
            this.f20618a.allowCoreThreadTimeOut(true);
        }
        this.f20619b = new HashMap<>();
        this.f20620c = new WeakReference<>(context);
    }

    /* renamed from: b */
    private synchronized void m25744b(final AbstractRunnableC7625a abstractRunnableC7625a, final AbstractRunnableC7625a.a aVar) {
        this.f20619b.put(Long.valueOf(AbstractRunnableC7625a.f20609b), abstractRunnableC7625a);
        abstractRunnableC7625a.f20611d = new AbstractRunnableC7625a.a() { // from class: com.mbridge.msdk.foundation.same.e.b.1
            @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a.a
            /* renamed from: a */
            public final void mo24618a(AbstractRunnableC7625a.b bVar) {
                if (bVar == AbstractRunnableC7625a.b.CANCEL) {
                    C7626b.this.f20619b.remove(Long.valueOf(AbstractRunnableC7625a.f20609b));
                } else if (bVar == AbstractRunnableC7625a.b.FINISH) {
                    C7626b.this.f20619b.remove(Long.valueOf(AbstractRunnableC7625a.f20609b));
                } else if (bVar == AbstractRunnableC7625a.b.RUNNING && C7626b.this.f20620c.get() == null) {
                    C7626b.this.m25745a();
                }
                AbstractRunnableC7625a.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo24618a(bVar);
                }
            }
        };
    }

    /* renamed from: a */
    public final synchronized void m25745a() {
        try {
            Iterator<Map.Entry<Long, AbstractRunnableC7625a>> it = this.f20619b.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().m25743d();
            }
            this.f20619b.clear();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m25746a(AbstractRunnableC7625a abstractRunnableC7625a) {
        m25744b(abstractRunnableC7625a, null);
        this.f20618a.execute(abstractRunnableC7625a);
    }

    /* renamed from: a */
    public final void m25747a(AbstractRunnableC7625a abstractRunnableC7625a, AbstractRunnableC7625a.a aVar) {
        m25744b(abstractRunnableC7625a, aVar);
        this.f20618a.execute(abstractRunnableC7625a);
    }
}
