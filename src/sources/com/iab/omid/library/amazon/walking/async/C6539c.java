package com.iab.omid.library.amazon.walking.async;

import com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.amazon.walking.async.c */
/* loaded from: classes3.dex */
public class C6539c implements AbstractAsyncTaskC6538b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f13720a;

    /* renamed from: b */
    private final ThreadPoolExecutor f13721b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC6538b> f13722c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC6538b f13723d = null;

    public C6539c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f13720a = linkedBlockingQueue;
        this.f13721b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: a */
    private void m19201a() {
        AbstractAsyncTaskC6538b poll = this.f13722c.poll();
        this.f13723d = poll;
        if (poll != null) {
            poll.m19197a(this.f13721b);
        }
    }

    @Override // com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b.a
    /* renamed from: a */
    public void mo19198a(AbstractAsyncTaskC6538b abstractAsyncTaskC6538b) {
        this.f13723d = null;
        m19201a();
    }

    /* renamed from: b */
    public void m19202b(AbstractAsyncTaskC6538b abstractAsyncTaskC6538b) {
        abstractAsyncTaskC6538b.m19195a(this);
        this.f13722c.add(abstractAsyncTaskC6538b);
        if (this.f13723d == null) {
            m19201a();
        }
    }
}
