package com.mbridge.msdk.p327e;

import android.util.Log;
import com.mbridge.msdk.p327e.p328a.AbstractC7486m;
import com.mbridge.msdk.p327e.p328a.C7479f;
import com.mbridge.msdk.p327e.p328a.C7487n;
import com.mbridge.msdk.p327e.p328a.C7488o;
import com.mbridge.msdk.p327e.p328a.C7494u;
import com.mbridge.msdk.p327e.p328a.p329a.C7465b;
import com.mbridge.msdk.p327e.p328a.p329a.C7472i;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: Network.java */
/* renamed from: com.mbridge.msdk.e.n */
/* loaded from: classes3.dex */
final class C7509n {

    /* renamed from: a */
    private InterfaceC7512q f20012a;

    /* renamed from: b */
    private final int f20013b;

    /* renamed from: c */
    private final C7510o f20014c;

    /* renamed from: d */
    private final AbstractC7517v f20015d;

    /* renamed from: e */
    private final int f20016e;

    /* renamed from: f */
    private C7487n f20017f;

    /* renamed from: g */
    private final Executor f20018g;

    public C7509n(int i2, C7510o c7510o, AbstractC7517v abstractC7517v, int i3) {
        this.f20013b = i2;
        this.f20014c = c7510o;
        this.f20015d = abstractC7517v;
        this.f20016e = i3;
        this.f20018g = new ThreadPoolExecutor(1, i2, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.e.n.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "MBridgeReportResponseThread");
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
    }

    /* renamed from: a */
    public final void m24983a(InterfaceC7512q interfaceC7512q) {
        this.f20012a = interfaceC7512q;
    }

    /* renamed from: a */
    public final void m24984a(C7514s c7514s, Map<String, String> map, boolean z) {
        C7516u c7516u;
        if (C7520y.m25049a(map)) {
            InterfaceC7512q interfaceC7512q = this.f20012a;
            if (interfaceC7512q != null) {
                try {
                    interfaceC7512q.mo24989a(c7514s, 0, "params is null");
                    return;
                } catch (Exception e2) {
                    if (C7462a.f19844a) {
                        Log.e("TrackManager", "send error", e2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        try {
            if (!C7520y.m25052b(this.f20017f)) {
                C7465b c7465b = new C7465b(this.f20014c.m24987c());
                C7479f c7479f = new C7479f(this.f20018g);
                int i2 = this.f20013b;
                if (i2 <= 0) {
                    i2 = 4;
                }
                C7487n c7487n = new C7487n(c7465b, c7479f, i2, new C7472i());
                this.f20017f = c7487n;
                c7487n.m24875a();
            }
            if (this.f20016e == 1) {
                c7516u = new C7516u(this.f20014c.m24986b(), 1, this.f20014c.m24985a());
            } else {
                c7516u = new C7516u(this.f20014c.m24986b(), 1);
            }
            c7516u.m25023a(map);
            c7516u.m24839a(false);
            c7516u.m24850b(true);
            c7516u.m24852c(true);
            c7516u.m25022a(this.f20015d);
            c7516u.m25020a(z ? AbstractC7486m.b.HIGH : AbstractC7486m.b.NORMAL);
            c7516u.m25021a((C7488o.b) new b(this.f20012a, c7514s));
            c7516u.m24844a((C7488o.a) new a(this.f20012a, c7514s));
            this.f20017f.m24874a(c7516u);
        } catch (Exception e3) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "send error", e3);
            }
            if (C7520y.m25052b(this.f20012a)) {
                this.f20012a.mo24989a(c7514s, 0, e3.getMessage());
            }
        }
    }

    /* compiled from: Network.java */
    /* renamed from: com.mbridge.msdk.e.n$b */
    private static final class b implements C7488o.b {

        /* renamed from: a */
        private final InterfaceC7512q f20022a;

        /* renamed from: b */
        private final C7514s f20023b;

        public b(InterfaceC7512q interfaceC7512q, C7514s c7514s) {
            this.f20022a = interfaceC7512q;
            this.f20023b = c7514s;
        }

        @Override // com.mbridge.msdk.p327e.p328a.C7488o.b
        /* renamed from: a */
        public final void mo24884a(Object obj) {
            if (C7520y.m25052b(this.f20022a)) {
                try {
                    this.f20022a.mo24988a(this.f20023b);
                } catch (Exception e2) {
                    if (C7462a.f19844a) {
                        Log.e("TrackManager", "onResponse error", e2);
                    }
                }
            }
        }
    }

    /* compiled from: Network.java */
    /* renamed from: com.mbridge.msdk.e.n$a */
    private static final class a implements C7488o.a {

        /* renamed from: a */
        private final InterfaceC7512q f20020a;

        /* renamed from: b */
        private final C7514s f20021b;

        public a(InterfaceC7512q interfaceC7512q, C7514s c7514s) {
            this.f20020a = interfaceC7512q;
            this.f20021b = c7514s;
        }

        @Override // com.mbridge.msdk.p327e.p328a.C7488o.a
        /* renamed from: a */
        public final void mo24883a(C7494u c7494u) {
            if (C7520y.m25052b(this.f20020a)) {
                try {
                    this.f20020a.mo24989a(this.f20021b, 0, c7494u.getMessage());
                } catch (Exception e2) {
                    if (C7462a.f19844a) {
                        Log.e("TrackManager", "onErrorResponse error", e2);
                    }
                }
            }
        }
    }
}
