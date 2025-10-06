package com.mbridge.msdk.dycreator.bus;

/* loaded from: classes3.dex */
final class PendingPostQueue {

    /* renamed from: a */
    private PendingPost f19760a;

    /* renamed from: b */
    private PendingPost f19761b;

    PendingPostQueue() {
    }

    /* renamed from: a */
    final synchronized void m24746a(PendingPost pendingPost) {
        try {
            if (pendingPost == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            PendingPost pendingPost2 = this.f19761b;
            if (pendingPost2 != null) {
                pendingPost2.f19759c = pendingPost;
                this.f19761b = pendingPost;
            } else {
                if (this.f19760a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f19761b = pendingPost;
                this.f19760a = pendingPost;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    final synchronized PendingPost m24744a() {
        PendingPost pendingPost;
        pendingPost = this.f19760a;
        if (pendingPost != null) {
            PendingPost pendingPost2 = pendingPost.f19759c;
            this.f19760a = pendingPost2;
            if (pendingPost2 == null) {
                this.f19761b = null;
            }
        }
        return pendingPost;
    }

    /* renamed from: a */
    final synchronized PendingPost m24745a(int i2) throws InterruptedException {
        if (this.f19760a == null) {
            wait(i2);
        }
        return m24744a();
    }
}
