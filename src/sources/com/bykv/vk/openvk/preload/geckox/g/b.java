package com.bykv.vk.openvk.preload.geckox.g;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: SelectChannelVersionLock.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, Lock> f2190a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static ReentrantLock f2191b = new ReentrantLock();

    /* renamed from: c, reason: collision with root package name */
    private String f2192c;

    /* renamed from: d, reason: collision with root package name */
    private FileLock f2193d;

    private b(String str, FileLock fileLock) {
        this.f2192c = str;
        this.f2193d = fileLock;
    }

    public static b a(String str) throws Exception {
        f2191b.lock();
        try {
            FileLock a2 = FileLock.a(str);
            Map<String, Lock> map = f2190a;
            Lock lock = map.get(str);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put(str, lock);
            }
            lock.lock();
            return new b(str, a2);
        } catch (Exception e2) {
            f2191b.unlock();
            throw e2;
        }
    }

    public final void a() {
        try {
            this.f2193d.a();
            this.f2193d.b();
            Lock lock = f2190a.get(this.f2192c);
            if (lock != null) {
                lock.unlock();
            }
        } finally {
            f2191b.unlock();
        }
    }
}
