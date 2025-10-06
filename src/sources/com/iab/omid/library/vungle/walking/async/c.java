package com.iab.omid.library.vungle.walking.async;

import com.iab.omid.library.vungle.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class c implements b.a {

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f8839a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f8840b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f8841c = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    private b f8842d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f8839a = linkedBlockingQueue;
        this.f8840b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f8841c.poll();
        this.f8842d = poll;
        if (poll != null) {
            poll.a(this.f8840b);
        }
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.a
    public void a(b bVar) {
        this.f8842d = null;
        a();
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f8841c.add(bVar);
        if (this.f8842d == null) {
            a();
        }
    }
}
