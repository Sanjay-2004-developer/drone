package com.bykv.p106vk.openvk.preload.geckox.p154g;

import com.bykv.p106vk.openvk.preload.geckox.utils.C2094b;
import com.bykv.p106vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: ChannelUpdateLock.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.g.a */
/* loaded from: classes.dex */
public final class C2077a {

    /* renamed from: a */
    private static final Map<String, Lock> f6692a = new HashMap();

    /* renamed from: b */
    private FileLock f6693b;

    /* renamed from: c */
    private String f6694c;

    private C2077a(String str, FileLock fileLock) {
        this.f6694c = str;
        this.f6693b = fileLock;
    }

    /* renamed from: a */
    public static C2077a m11011a(String str) throws Exception {
        Map<String, Lock> map = f6692a;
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
                FileLock m11048c = FileLock.m11048c(str);
                if (m11048c == null) {
                    lock.unlock();
                    return null;
                }
                return new C2077a(str, m11048c);
            } catch (Exception e2) {
                lock.lock();
                C2094b.m11057a(new RuntimeException(e2));
                return null;
            }
        }
    }

    /* renamed from: a */
    public final void m11012a() {
        Map<String, Lock> map = f6692a;
        synchronized (map) {
            try {
                this.f6693b.m11050a();
                this.f6693b.m11051b();
                map.get(this.f6694c).unlock();
            } catch (Throwable th) {
                f6692a.get(this.f6694c).unlock();
                throw th;
            }
        }
    }
}
