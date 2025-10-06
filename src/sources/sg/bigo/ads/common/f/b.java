package sg.bigo.ads.common.f;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class b implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private final String f18477a;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicInteger f18478b = new AtomicInteger(1);

    /* renamed from: c, reason: collision with root package name */
    private final ThreadFactory f18479c = Executors.defaultThreadFactory();

    public b(String str) {
        this.f18477a = "BGAd-".concat(String.valueOf(str));
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f18479c.newThread(runnable);
        newThread.setName(this.f18477a + "-" + this.f18478b.getAndIncrement());
        return newThread;
    }
}
