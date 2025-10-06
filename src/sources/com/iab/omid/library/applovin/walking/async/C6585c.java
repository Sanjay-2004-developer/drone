package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC6584b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.applovin.walking.async.c */
/* loaded from: classes3.dex */
public class C6585c implements AbstractAsyncTaskC6584b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f13848a;

    /* renamed from: b */
    private final ThreadPoolExecutor f13849b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC6584b> f13850c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC6584b f13851d = null;

    public C6585c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f13848a = linkedBlockingQueue;
        this.f13849b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: a */
    private void m19435a() {
        AbstractAsyncTaskC6584b poll = this.f13850c.poll();
        this.f13851d = poll;
        if (poll != null) {
            poll.m19431a(this.f13849b);
        }
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC6584b.a
    /* renamed from: a */
    public void mo19432a(AbstractAsyncTaskC6584b abstractAsyncTaskC6584b) {
        this.f13851d = null;
        m19435a();
    }

    /* renamed from: b */
    public void m19436b(AbstractAsyncTaskC6584b abstractAsyncTaskC6584b) {
        abstractAsyncTaskC6584b.m19429a(this);
        this.f13850c.add(abstractAsyncTaskC6584b);
        if (this.f13851d == null) {
            m19435a();
        }
    }
}
