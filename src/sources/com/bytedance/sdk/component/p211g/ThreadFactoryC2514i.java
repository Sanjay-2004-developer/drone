package com.bytedance.sdk.component.p211g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: TTThreadFactory.java */
/* renamed from: com.bytedance.sdk.component.g.i */
/* loaded from: classes2.dex */
public class ThreadFactoryC2514i implements ThreadFactory {
    public static final String THREAD_GROUP_NAME_PRE = "csj_g_";
    public static final String THREAD_NAME_PRE = "csj_";

    /* renamed from: a */
    protected final ThreadGroup f8701a;

    /* renamed from: b */
    protected final String f8702b;

    /* renamed from: c */
    protected int f8703c;

    /* renamed from: d */
    private final AtomicInteger f8704d;

    public ThreadFactoryC2514i(String str) {
        this(5, str);
    }

    public ThreadFactoryC2514i(int i2, String str) {
        this.f8704d = new AtomicInteger(1);
        this.f8703c = i2;
        this.f8701a = new ThreadGroup(THREAD_GROUP_NAME_PRE + str);
        this.f8702b = THREAD_NAME_PRE + str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread m13418a = m13418a(this.f8701a, runnable, this.f8702b + this.f8704d.getAndIncrement());
        if (m13418a.isDaemon()) {
            m13418a.setDaemon(false);
        }
        int i2 = this.f8703c;
        if (i2 > 10 || i2 < 1) {
            this.f8703c = 5;
        }
        m13418a.setPriority(this.f8703c);
        return m13418a;
    }

    /* renamed from: a */
    protected Thread m13418a(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }
}
