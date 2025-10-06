package com.mbridge.msdk.dycreator.bus;

/* loaded from: classes3.dex */
class AsyncPoster implements Runnable {

    /* renamed from: a */
    private final PendingPostQueue f19727a = new PendingPostQueue();

    /* renamed from: b */
    private final EventBus f19728b;

    AsyncPoster(EventBus eventBus) {
        this.f19728b = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        this.f19727a.m24746a(PendingPost.m24742a(subscription, obj));
        EventBus.f19732a.execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost m24744a = this.f19727a.m24744a();
        if (m24744a == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f19728b.m24740a(m24744a);
    }
}
