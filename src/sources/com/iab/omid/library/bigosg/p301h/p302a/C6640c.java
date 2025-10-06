package com.iab.omid.library.bigosg.p301h.p302a;

import com.iab.omid.library.bigosg.p301h.p302a.AbstractAsyncTaskC6639b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.bigosg.h.a.c */
/* loaded from: classes3.dex */
public final class C6640c implements AbstractAsyncTaskC6639b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f14017a;

    /* renamed from: b */
    private final ThreadPoolExecutor f14018b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC6639b> f14019c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC6639b f14020d = null;

    public C6640c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f14017a = linkedBlockingQueue;
        this.f14018b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: b */
    private void m19554b() {
        AbstractAsyncTaskC6639b poll = this.f14019c.poll();
        this.f14020d = poll;
        if (poll != null) {
            poll.m19550a(this.f14018b);
        }
    }

    @Override // com.iab.omid.library.bigosg.p301h.p302a.AbstractAsyncTaskC6639b.a
    /* renamed from: a */
    public final void mo19551a() {
        this.f14020d = null;
        m19554b();
    }

    /* renamed from: a */
    public final void m19555a(AbstractAsyncTaskC6639b abstractAsyncTaskC6639b) {
        abstractAsyncTaskC6639b.f14015d = this;
        this.f14019c.add(abstractAsyncTaskC6639b);
        if (this.f14020d == null) {
            m19554b();
        }
    }
}
