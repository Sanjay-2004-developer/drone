package com.iab.omid.library.bigosg.h.a;

import com.iab.omid.library.bigosg.h.a.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class c implements b.a {

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f8325a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f8326b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f8327c = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    private b f8328d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f8325a = linkedBlockingQueue;
        this.f8326b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void b() {
        b poll = this.f8327c.poll();
        this.f8328d = poll;
        if (poll != null) {
            poll.a(this.f8326b);
        }
    }

    @Override // com.iab.omid.library.bigosg.h.a.b.a
    public final void a() {
        this.f8328d = null;
        b();
    }

    public final void a(b bVar) {
        bVar.f8323d = this;
        this.f8327c.add(bVar);
        if (this.f8328d == null) {
            b();
        }
    }
}
