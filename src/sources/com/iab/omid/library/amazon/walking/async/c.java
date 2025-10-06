package com.iab.omid.library.amazon.walking.async;

import com.iab.omid.library.amazon.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class c implements b.a {

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f8028a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f8029b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f8030c = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    private b f8031d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f8028a = linkedBlockingQueue;
        this.f8029b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f8030c.poll();
        this.f8031d = poll;
        if (poll != null) {
            poll.a(this.f8029b);
        }
    }

    @Override // com.iab.omid.library.amazon.walking.async.b.a
    public void a(b bVar) {
        this.f8031d = null;
        a();
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f8030c.add(bVar);
        if (this.f8031d == null) {
            a();
        }
    }
}
