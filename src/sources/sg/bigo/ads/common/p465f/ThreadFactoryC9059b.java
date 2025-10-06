package sg.bigo.ads.common.p465f;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: sg.bigo.ads.common.f.b */
/* loaded from: classes4.dex */
public final class ThreadFactoryC9059b implements ThreadFactory {

    /* renamed from: a */
    private final String f26249a;

    /* renamed from: b */
    private final AtomicInteger f26250b = new AtomicInteger(1);

    /* renamed from: c */
    private final ThreadFactory f26251c = Executors.defaultThreadFactory();

    public ThreadFactoryC9059b(String str) {
        this.f26249a = "BGAd-".concat(String.valueOf(str));
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f26251c.newThread(runnable);
        newThread.setName(this.f26249a + "-" + this.f26250b.getAndIncrement());
        return newThread;
    }
}
