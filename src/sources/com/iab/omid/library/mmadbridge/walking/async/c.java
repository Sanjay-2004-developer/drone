package com.iab.omid.library.mmadbridge.walking.async;

import com.iab.omid.library.mmadbridge.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class c implements b.a {

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f8711a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f8712b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f8713c = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    private b f8714d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f8711a = linkedBlockingQueue;
        this.f8712b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f8713c.poll();
        this.f8714d = poll;
        if (poll != null) {
            poll.a(this.f8712b);
        }
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.b.a
    public void a(b bVar) {
        this.f8714d = null;
        a();
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f8713c.add(bVar);
        if (this.f8714d == null) {
            a();
        }
    }
}
