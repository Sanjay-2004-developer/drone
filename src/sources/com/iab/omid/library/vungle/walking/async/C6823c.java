package com.iab.omid.library.vungle.walking.async;

import com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC6822b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.vungle.walking.async.c */
/* loaded from: classes3.dex */
public class C6823c implements AbstractAsyncTaskC6822b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f14531a;

    /* renamed from: b */
    private final ThreadPoolExecutor f14532b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC6822b> f14533c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC6822b f14534d = null;

    public C6823c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f14531a = linkedBlockingQueue;
        this.f14532b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: a */
    private void m20489a() {
        AbstractAsyncTaskC6822b poll = this.f14533c.poll();
        this.f14534d = poll;
        if (poll != null) {
            poll.m20485a(this.f14532b);
        }
    }

    @Override // com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC6822b.a
    /* renamed from: a */
    public void mo20486a(AbstractAsyncTaskC6822b abstractAsyncTaskC6822b) {
        this.f14534d = null;
        m20489a();
    }

    /* renamed from: b */
    public void m20490b(AbstractAsyncTaskC6822b abstractAsyncTaskC6822b) {
        abstractAsyncTaskC6822b.m20483a(this);
        this.f14533c.add(abstractAsyncTaskC6822b);
        if (this.f14534d == null) {
            m20489a();
        }
    }
}
