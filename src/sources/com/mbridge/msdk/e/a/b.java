package com.mbridge.msdk.e.a;

import java.util.concurrent.BlockingQueue;

/* compiled from: CacheDispatcher.java */
/* loaded from: classes3.dex */
public final class b extends Thread {

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue<m<?>> f13063a;

    /* renamed from: b, reason: collision with root package name */
    private final BlockingQueue<m<?>> f13064b;

    /* renamed from: c, reason: collision with root package name */
    private final a f13065c;

    /* renamed from: d, reason: collision with root package name */
    private final q f13066d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f13067e = false;

    /* renamed from: f, reason: collision with root package name */
    private final w f13068f;

    public b(BlockingQueue<m<?>> blockingQueue, BlockingQueue<m<?>> blockingQueue2, a aVar, q qVar) {
        this.f13063a = blockingQueue;
        this.f13064b = blockingQueue2;
        this.f13065c = aVar;
        this.f13066d = qVar;
        this.f13068f = new w(this, blockingQueue2, qVar);
    }

    public final void a() {
        this.f13067e = true;
        interrupt();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[Catch: all -> 0x00ef, TryCatch #1 {all -> 0x00ef, blocks: (B:7:0x0018, B:11:0x001e, B:15:0x0027, B:17:0x0033, B:19:0x003b, B:20:0x0041, B:22:0x004b, B:24:0x0056, B:25:0x005c, B:27:0x0075, B:33:0x0082, B:35:0x0096, B:36:0x009c, B:38:0x00a2, B:40:0x00b6, B:41:0x00bd, B:45:0x00c8, B:46:0x00cf, B:48:0x00dc, B:49:0x00e8), top: B:6:0x0018, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c A[Catch: all -> 0x00ef, TryCatch #1 {all -> 0x00ef, blocks: (B:7:0x0018, B:11:0x001e, B:15:0x0027, B:17:0x0033, B:19:0x003b, B:20:0x0041, B:22:0x004b, B:24:0x0056, B:25:0x005c, B:27:0x0075, B:33:0x0082, B:35:0x0096, B:36:0x009c, B:38:0x00a2, B:40:0x00b6, B:41:0x00bd, B:45:0x00c8, B:46:0x00cf, B:48:0x00dc, B:49:0x00e8), top: B:6:0x0018, outer: #0 }] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.e.a.b.run():void");
    }
}
