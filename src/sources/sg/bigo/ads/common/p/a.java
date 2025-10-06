package sg.bigo.ads.common.p;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f18704a = new AtomicInteger();

    public static int a() {
        return f18704a.incrementAndGet();
    }

    public static void a(int i2) {
        f18704a.set(i2);
    }
}
