package com.mbridge.msdk.p327e.p328a;

import java.util.concurrent.BlockingQueue;

/* compiled from: CacheDispatcher.java */
/* renamed from: com.mbridge.msdk.e.a.b */
/* loaded from: classes3.dex */
public final class C7475b extends Thread {

    /* renamed from: a */
    private final BlockingQueue<AbstractC7486m<?>> f19871a;

    /* renamed from: b */
    private final BlockingQueue<AbstractC7486m<?>> f19872b;

    /* renamed from: c */
    private final InterfaceC7463a f19873c;

    /* renamed from: d */
    private final InterfaceC7490q f19874d;

    /* renamed from: e */
    private volatile boolean f19875e = false;

    /* renamed from: f */
    private final C7496w f19876f;

    public C7475b(BlockingQueue<AbstractC7486m<?>> blockingQueue, BlockingQueue<AbstractC7486m<?>> blockingQueue2, InterfaceC7463a interfaceC7463a, InterfaceC7490q interfaceC7490q) {
        this.f19871a = blockingQueue;
        this.f19872b = blockingQueue2;
        this.f19873c = interfaceC7463a;
        this.f19874d = interfaceC7490q;
        this.f19876f = new C7496w(this, blockingQueue2, interfaceC7490q);
    }

    /* renamed from: a */
    public final void m24825a() {
        this.f19875e = true;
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.p327e.p328a.C7475b.run():void");
    }
}
