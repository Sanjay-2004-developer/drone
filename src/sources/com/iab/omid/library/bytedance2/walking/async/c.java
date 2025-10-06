package com.iab.omid.library.bytedance2.walking.async;

import com.iab.omid.library.bytedance2.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class c implements b.a {

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f8461a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f8462b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f8463c = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    private b f8464d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f8461a = linkedBlockingQueue;
        this.f8462b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f8463c.poll();
        this.f8464d = poll;
        if (poll != null) {
            poll.a(this.f8462b);
        }
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.a
    public void a(b bVar) {
        this.f8464d = null;
        a();
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f8463c.add(bVar);
        if (this.f8464d == null) {
            a();
        }
    }
}
