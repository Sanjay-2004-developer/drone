package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class c implements b.a {

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f8156a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f8157b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f8158c = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    private b f8159d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f8156a = linkedBlockingQueue;
        this.f8157b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f8158c.poll();
        this.f8159d = poll;
        if (poll != null) {
            poll.a(this.f8157b);
        }
    }

    @Override // com.iab.omid.library.applovin.walking.async.b.a
    public void a(b bVar) {
        this.f8159d = null;
        a();
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f8158c.add(bVar);
        if (this.f8159d == null) {
            a();
        }
    }
}
