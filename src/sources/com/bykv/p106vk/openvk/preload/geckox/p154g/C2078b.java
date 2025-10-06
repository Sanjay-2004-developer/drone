package com.bykv.p106vk.openvk.preload.geckox.p154g;

import com.bykv.p106vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: SelectChannelVersionLock.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.g.b */
/* loaded from: classes.dex */
public final class C2078b {

    /* renamed from: a */
    private static final Map<String, Lock> f6695a = new HashMap();

    /* renamed from: b */
    private static ReentrantLock f6696b = new ReentrantLock();

    /* renamed from: c */
    private String f6697c;

    /* renamed from: d */
    private FileLock f6698d;

    private C2078b(String str, FileLock fileLock) {
        this.f6697c = str;
        this.f6698d = fileLock;
    }

    /* renamed from: a */
    public static C2078b m11013a(String str) throws Exception {
        f6696b.lock();
        try {
            FileLock m11045a = FileLock.m11045a(str);
            Map<String, Lock> map = f6695a;
            Lock lock = map.get(str);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put(str, lock);
            }
            lock.lock();
            return new C2078b(str, m11045a);
        } catch (Exception e2) {
            f6696b.unlock();
            throw e2;
        }
    }

    /* renamed from: a */
    public final void m11014a() {
        try {
            this.f6698d.m11050a();
            this.f6698d.m11051b();
            Lock lock = f6695a.get(this.f6697c);
            if (lock != null) {
                lock.unlock();
            }
        } finally {
            f6696b.unlock();
        }
    }
}
