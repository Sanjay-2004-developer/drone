package com.bykv.vk.openvk.preload.geckox.g;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: ChannelUpdateLock.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, Lock> f2187a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private FileLock f2188b;

    /* renamed from: c, reason: collision with root package name */
    private String f2189c;

    private a(String str, FileLock fileLock) {
        this.f2189c = str;
        this.f2188b = fileLock;
    }

    public static a a(String str) throws Exception {
        Map<String, Lock> map = f2187a;
        synchronized (map) {
            Lock lock = map.get(str);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put(str, lock);
            }
            if (!lock.tryLock()) {
                return null;
            }
            try {
                FileLock c2 = FileLock.c(str);
                if (c2 == null) {
                    lock.unlock();
                    return null;
                }
                return new a(str, c2);
            } catch (Exception e2) {
                lock.lock();
                com.bykv.vk.openvk.preload.geckox.utils.b.a(new RuntimeException(e2));
                return null;
            }
        }
    }

    public final void a() {
        Map<String, Lock> map = f2187a;
        synchronized (map) {
            try {
                this.f2188b.a();
                this.f2188b.b();
                map.get(this.f2189c).unlock();
            } catch (Throwable th) {
                f2187a.get(this.f2189c).unlock();
                throw th;
            }
        }
    }
}
