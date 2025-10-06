package com.iab.omid.library.ironsrc.walking.async;

import com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC6730b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.ironsrc.walking.async.c */
/* loaded from: classes3.dex */
public class C6731c implements AbstractAsyncTaskC6730b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f14278a;

    /* renamed from: b */
    private final ThreadPoolExecutor f14279b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC6730b> f14280c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC6730b f14281d = null;

    public C6731c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f14278a = linkedBlockingQueue;
        this.f14279b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: a */
    private void m20019a() {
        AbstractAsyncTaskC6730b poll = this.f14280c.poll();
        this.f14281d = poll;
        if (poll != null) {
            poll.m20015a(this.f14279b);
        }
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC6730b.a
    /* renamed from: a */
    public void mo20016a(AbstractAsyncTaskC6730b abstractAsyncTaskC6730b) {
        this.f14281d = null;
        m20019a();
    }

    /* renamed from: b */
    public void m20020b(AbstractAsyncTaskC6730b abstractAsyncTaskC6730b) {
        abstractAsyncTaskC6730b.m20013a(this);
        this.f14280c.add(abstractAsyncTaskC6730b);
        if (this.f14281d == null) {
            m20019a();
        }
    }
}
