package com.iab.omid.library.bytedance2.walking.async;

import com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC6684b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.bytedance2.walking.async.c */
/* loaded from: classes3.dex */
public class C6685c implements AbstractAsyncTaskC6684b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f14153a;

    /* renamed from: b */
    private final ThreadPoolExecutor f14154b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC6684b> f14155c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC6684b f14156d = null;

    public C6685c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f14153a = linkedBlockingQueue;
        this.f14154b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: a */
    private void m19784a() {
        AbstractAsyncTaskC6684b poll = this.f14155c.poll();
        this.f14156d = poll;
        if (poll != null) {
            poll.m19780a(this.f14154b);
        }
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC6684b.a
    /* renamed from: a */
    public void mo19781a(AbstractAsyncTaskC6684b abstractAsyncTaskC6684b) {
        this.f14156d = null;
        m19784a();
    }

    /* renamed from: b */
    public void m19785b(AbstractAsyncTaskC6684b abstractAsyncTaskC6684b) {
        abstractAsyncTaskC6684b.m19778a(this);
        this.f14155c.add(abstractAsyncTaskC6684b);
        if (this.f14156d == null) {
            m19784a();
        }
    }
}
