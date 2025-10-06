package com.aliyun.sls.android.producer.utils;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class ThreadUtils {
    private static final ExecutorService CACHED_THREAD_POOL = Executors.newCachedThreadPool();

    private ThreadUtils() {
    }

    public static void exec(Runnable runnable) {
        CACHED_THREAD_POOL.execute(runnable);
    }

    public static Executor cachedExecutors() {
        return CACHED_THREAD_POOL;
    }
}
