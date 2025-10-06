package com.bytedance.sdk.component.g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: TTThreadFactory.java */
/* loaded from: classes2.dex */
public class i implements ThreadFactory {
    public static final String THREAD_GROUP_NAME_PRE = "csj_g_";
    public static final String THREAD_NAME_PRE = "csj_";

    /* renamed from: a, reason: collision with root package name */
    protected final ThreadGroup f4003a;

    /* renamed from: b, reason: collision with root package name */
    protected final String f4004b;

    /* renamed from: c, reason: collision with root package name */
    protected int f4005c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicInteger f4006d;

    public i(String str) {
        this(5, str);
    }

    public i(int i2, String str) {
        this.f4006d = new AtomicInteger(1);
        this.f4005c = i2;
        this.f4003a = new ThreadGroup(THREAD_GROUP_NAME_PRE + str);
        this.f4004b = THREAD_NAME_PRE + str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread a2 = a(this.f4003a, runnable, this.f4004b + this.f4006d.getAndIncrement());
        if (a2.isDaemon()) {
            a2.setDaemon(false);
        }
        int i2 = this.f4005c;
        if (i2 > 10 || i2 < 1) {
            this.f4005c = 5;
        }
        a2.setPriority(this.f4005c);
        return a2;
    }

    protected Thread a(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }
}
