package com.iab.omid.library.mmadbridge.walking.async;

import com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC6776b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.mmadbridge.walking.async.c */
/* loaded from: classes3.dex */
public class C6777c implements AbstractAsyncTaskC6776b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f14403a;

    /* renamed from: b */
    private final ThreadPoolExecutor f14404b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC6776b> f14405c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC6776b f14406d = null;

    public C6777c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f14403a = linkedBlockingQueue;
        this.f14404b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: a */
    private void m20254a() {
        AbstractAsyncTaskC6776b poll = this.f14405c.poll();
        this.f14406d = poll;
        if (poll != null) {
            poll.m20250a(this.f14404b);
        }
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC6776b.a
    /* renamed from: a */
    public void mo20251a(AbstractAsyncTaskC6776b abstractAsyncTaskC6776b) {
        this.f14406d = null;
        m20254a();
    }

    /* renamed from: b */
    public void m20255b(AbstractAsyncTaskC6776b abstractAsyncTaskC6776b) {
        abstractAsyncTaskC6776b.m20248a(this);
        this.f14405c.add(abstractAsyncTaskC6776b);
        if (this.f14406d == null) {
            m20254a();
        }
    }
}
