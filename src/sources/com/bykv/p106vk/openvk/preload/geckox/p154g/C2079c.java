package com.bykv.p106vk.openvk.preload.geckox.p154g;

import android.os.Process;
import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2095c;
import com.bykv.p106vk.openvk.preload.geckox.utils.ExecutorC2097e;
import com.bykv.p106vk.openvk.preload.geckox.utils.FileLock;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: UsingLock.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.g.c */
/* loaded from: classes.dex */
public final class C2079c {

    /* renamed from: a */
    private static final Map<String, Pair<FileLock, AtomicLong>> f6699a = new HashMap();

    /* renamed from: a */
    public static void m11015a(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = f6699a;
        synchronized (map) {
            Pair<FileLock, AtomicLong> pair = map.get(str);
            if (pair == null) {
                Pair<FileLock, AtomicLong> pair2 = new Pair<>(FileLock.m11046a(str, Process.myPid()), new AtomicLong(0L));
                map.put(str, pair2);
                pair = pair2;
            }
            ((AtomicLong) pair.second).incrementAndGet();
        }
    }

    /* renamed from: b */
    public static void m11016b(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = f6699a;
        synchronized (map) {
            Pair<FileLock, AtomicLong> pair = map.get(str);
            if (pair == null) {
                throw new RuntimeException("using.lock illegal state");
            }
            long decrementAndGet = ((AtomicLong) pair.second).decrementAndGet();
            if (decrementAndGet < 0) {
                throw new RuntimeException("using.lock count illegal");
            }
            if (decrementAndGet == 0) {
                ((FileLock) pair.first).m11050a();
                map.remove(str);
            }
        }
    }

    /* renamed from: c */
    public static void m11017c(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = f6699a;
        synchronized (map) {
            FileLock m11047b = FileLock.m11047b(str);
            if (m11047b == null) {
                return;
            }
            Pair<FileLock, AtomicLong> pair = map.get(str);
            if (pair != null && ((AtomicLong) pair.second).get() != 0) {
                m11047b.m11050a();
                FileLock.m11046a(str, Process.myPid());
                return;
            }
            File parentFile = new File(str).getParentFile();
            final File file = new File(parentFile.getAbsolutePath() + "--pending-delete");
            if (parentFile.renameTo(file)) {
                m11047b.m11050a();
                m11047b.m11051b();
                ExecutorC2097e.m11064a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.g.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2095c.m11060a(file);
                    }
                });
            }
        }
    }
}
