package com.iab.omid.library.adcolony.walking.a;

import com.iab.omid.library.adcolony.walking.a.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class c implements b.a {

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f7902a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f7903b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f7904c = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    private b f7905d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f7902a = linkedBlockingQueue;
        this.f7903b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f7904c.poll();
        this.f7905d = poll;
        if (poll != null) {
            poll.a(this.f7903b);
        }
    }

    @Override // com.iab.omid.library.adcolony.walking.a.b.a
    public void a(b bVar) {
        this.f7905d = null;
        a();
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f7904c.add(bVar);
        if (this.f7905d == null) {
            a();
        }
    }
}
