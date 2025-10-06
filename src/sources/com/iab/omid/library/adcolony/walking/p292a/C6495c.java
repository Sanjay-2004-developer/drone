package com.iab.omid.library.adcolony.walking.p292a;

import com.iab.omid.library.adcolony.walking.p292a.AbstractAsyncTaskC6494b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.adcolony.walking.a.c */
/* loaded from: classes3.dex */
public class C6495c implements AbstractAsyncTaskC6494b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f13594a;

    /* renamed from: b */
    private final ThreadPoolExecutor f13595b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC6494b> f13596c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC6494b f13597d = null;

    public C6495c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f13594a = linkedBlockingQueue;
        this.f13595b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: a */
    private void m18966a() {
        AbstractAsyncTaskC6494b poll = this.f13596c.poll();
        this.f13597d = poll;
        if (poll != null) {
            poll.m18962a(this.f13595b);
        }
    }

    @Override // com.iab.omid.library.adcolony.walking.p292a.AbstractAsyncTaskC6494b.a
    /* renamed from: a */
    public void mo18963a(AbstractAsyncTaskC6494b abstractAsyncTaskC6494b) {
        this.f13597d = null;
        m18966a();
    }

    /* renamed from: b */
    public void m18967b(AbstractAsyncTaskC6494b abstractAsyncTaskC6494b) {
        abstractAsyncTaskC6494b.m18960a(this);
        this.f13596c.add(abstractAsyncTaskC6494b);
        if (this.f13597d == null) {
            m18966a();
        }
    }
}
