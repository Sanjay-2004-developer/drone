package com.bykv.vk.openvk.component.video.a.b.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.bykv.vk.openvk.component.video.a.b.d;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: DiskLruCache.java */
/* loaded from: classes.dex */
public class c extends com.bykv.vk.openvk.component.video.a.b.a.a {

    /* renamed from: a, reason: collision with root package name */
    public final File f1432a;

    /* renamed from: b, reason: collision with root package name */
    private final LinkedHashMap<String, File> f1433b = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: c, reason: collision with root package name */
    private final ReentrantReadWriteLock f1434c;

    /* renamed from: d, reason: collision with root package name */
    private final ReentrantReadWriteLock.ReadLock f1435d;

    /* renamed from: e, reason: collision with root package name */
    private final ReentrantReadWriteLock.WriteLock f1436e;

    /* renamed from: f, reason: collision with root package name */
    private final Set<a> f1437f;

    /* renamed from: g, reason: collision with root package name */
    private volatile long f1438g;

    /* renamed from: h, reason: collision with root package name */
    private volatile float f1439h;

    /* renamed from: i, reason: collision with root package name */
    private final b f1440i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f1441j;

    /* renamed from: k, reason: collision with root package name */
    private final Handler f1442k;

    /* compiled from: DiskLruCache.java */
    public interface a {
        void a(String str);

        void a(Set<String> set);
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.f1437f.add(aVar);
        }
    }

    public c(File file) throws IOException {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1434c = reentrantReadWriteLock;
        this.f1435d = reentrantReadWriteLock.readLock();
        this.f1436e = reentrantReadWriteLock.writeLock();
        this.f1437f = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f1438g = 104857600L;
        this.f1439h = 0.5f;
        this.f1440i = new b();
        this.f1441j = new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                f.b(new h("cleanupCmd", 1) { // from class: com.bykv.vk.openvk.component.video.a.b.a.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.b(c.this.f1438g);
                    }
                });
            }
        };
        this.f1442k = new Handler(Looper.getMainLooper());
        if (file == null || !file.exists() || !file.isDirectory() || !file.canRead() || !file.canWrite()) {
            if (file == null) {
                str = " dir null";
            } else {
                str = "exists: " + file.exists() + ", isDirectory: " + file.isDirectory() + ", canRead: " + file.canRead() + ", canWrite: " + file.canWrite();
            }
            throw new IOException("dir error!  " + str);
        }
        this.f1432a = file;
        f.b(new h("DiskLruCache", 5) { // from class: com.bykv.vk.openvk.component.video.a.b.a.c.2
            @Override // java.lang.Runnable
            public void run() {
                c.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.f1436e.lock();
        try {
            File[] listFiles = this.f1432a.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                final HashMap hashMap = new HashMap(listFiles.length);
                ArrayList arrayList = new ArrayList(listFiles.length);
                for (File file : listFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                        hashMap.put(file, Long.valueOf(file.lastModified()));
                    }
                }
                Collections.sort(arrayList, new Comparator<File>() { // from class: com.bykv.vk.openvk.component.video.a.b.a.c.3
                    @Override // java.util.Comparator
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        long longValue = ((Long) hashMap.get(file2)).longValue() - ((Long) hashMap.get(file3)).longValue();
                        if (longValue < 0) {
                            return -1;
                        }
                        return longValue > 0 ? 1 : 0;
                    }
                });
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    this.f1433b.put(a(file2), file2);
                }
            }
            this.f1436e.unlock();
            c();
        } catch (Throwable th) {
            this.f1436e.unlock();
            throw th;
        }
    }

    public void a(long j2) {
        this.f1438g = j2;
        c();
    }

    private void c() {
        this.f1442k.removeCallbacks(this.f1441j);
        this.f1442k.postDelayed(this.f1441j, WorkRequest.MIN_BACKOFF_MILLIS);
    }

    public void a() {
        d.c().d();
        Context a2 = e.a();
        if (a2 != null) {
            com.bykv.vk.openvk.component.video.a.b.b.c.a(a2).a(0);
        }
        this.f1442k.removeCallbacks(this.f1441j);
        f.b(new h("clear", 1) { // from class: com.bykv.vk.openvk.component.video.a.b.a.c.4
            @Override // java.lang.Runnable
            public void run() {
                c.this.b(0L);
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.a.b.a.a
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f1440i.a(str);
    }

    @Override // com.bykv.vk.openvk.component.video.a.b.a.a
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f1440i.b(str);
    }

    @Override // com.bykv.vk.openvk.component.video.a.b.a.a
    public File c(String str) {
        this.f1435d.lock();
        File file = this.f1433b.get(str);
        this.f1435d.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.f1432a, str);
        this.f1436e.lock();
        this.f1433b.put(str, file2);
        this.f1436e.unlock();
        Iterator<a> it = this.f1437f.iterator();
        while (it.hasNext()) {
            it.next().a(str);
        }
        c();
        return file2;
    }

    @Override // com.bykv.vk.openvk.component.video.a.b.a.a
    public File d(String str) {
        if (!this.f1435d.tryLock()) {
            return null;
        }
        File file = this.f1433b.get(str);
        this.f1435d.unlock();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4 A[LOOP:3: B:39:0x00de->B:41:0x00e4, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(long r13) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.component.video.a.b.a.c.b(long):void");
    }

    private String a(File file) {
        return file.getName();
    }

    /* compiled from: DiskLruCache.java */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final Map<String, Integer> f1451a;

        private b() {
            this.f1451a = new HashMap();
        }

        synchronized void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = this.f1451a.get(str);
                if (num == null) {
                    this.f1451a.put(str, 1);
                } else {
                    this.f1451a.put(str, Integer.valueOf(num.intValue() + 1));
                }
            }
        }

        synchronized void b(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = this.f1451a.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.f1451a.remove(str);
                } else {
                    this.f1451a.put(str, Integer.valueOf(num.intValue() - 1));
                }
            }
        }

        synchronized boolean c(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.f1451a.containsKey(str);
        }
    }
}
