package com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1895d;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1897e;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1888c;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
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
/* renamed from: com.bykv.vk.openvk.component.video.a.b.a.c */
/* loaded from: classes.dex */
public class C1884c extends AbstractC1882a {

    /* renamed from: a */
    public final File f5875a;

    /* renamed from: b */
    private final LinkedHashMap<String, File> f5876b = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: c */
    private final ReentrantReadWriteLock f5877c;

    /* renamed from: d */
    private final ReentrantReadWriteLock.ReadLock f5878d;

    /* renamed from: e */
    private final ReentrantReadWriteLock.WriteLock f5879e;

    /* renamed from: f */
    private final Set<a> f5880f;

    /* renamed from: g */
    private volatile long f5881g;

    /* renamed from: h */
    private volatile float f5882h;

    /* renamed from: i */
    private final b f5883i;

    /* renamed from: j */
    private final Runnable f5884j;

    /* renamed from: k */
    private final Handler f5885k;

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.a.c$a */
    public interface a {
        /* renamed from: a */
        void mo10200a(String str);

        /* renamed from: a */
        void mo10201a(Set<String> set);
    }

    /* renamed from: a */
    public void m10198a(a aVar) {
        if (aVar != null) {
            this.f5880f.add(aVar);
        }
    }

    public C1884c(File file) throws IOException {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f5877c = reentrantReadWriteLock;
        this.f5878d = reentrantReadWriteLock.readLock();
        this.f5879e = reentrantReadWriteLock.writeLock();
        this.f5880f = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f5881g = 104857600L;
        this.f5882h = 0.5f;
        this.f5883i = new b();
        this.f5884j = new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                C2511f.m13401b(new AbstractRunnableC2513h("cleanupCmd", 1) { // from class: com.bykv.vk.openvk.component.video.a.b.a.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C1884c.this.m10193b(C1884c.this.f5881g);
                    }
                });
            }
        };
        this.f5885k = new Handler(Looper.getMainLooper());
        if (file == null || !file.exists() || !file.isDirectory() || !file.canRead() || !file.canWrite()) {
            if (file == null) {
                str = " dir null";
            } else {
                str = "exists: " + file.exists() + ", isDirectory: " + file.isDirectory() + ", canRead: " + file.canRead() + ", canWrite: " + file.canWrite();
            }
            throw new IOException("dir error!  " + str);
        }
        this.f5875a = file;
        C2511f.m13401b(new AbstractRunnableC2513h("DiskLruCache", 5) { // from class: com.bykv.vk.openvk.component.video.a.b.a.c.2
            @Override // java.lang.Runnable
            public void run() {
                C1884c.this.m10192b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10192b() {
        this.f5879e.lock();
        try {
            File[] listFiles = this.f5875a.listFiles();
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
                    this.f5876b.put(m10190a(file2), file2);
                }
            }
            this.f5879e.unlock();
            m10195c();
        } catch (Throwable th) {
            this.f5879e.unlock();
            throw th;
        }
    }

    /* renamed from: a */
    public void m10197a(long j2) {
        this.f5881g = j2;
        m10195c();
    }

    /* renamed from: c */
    private void m10195c() {
        this.f5885k.removeCallbacks(this.f5884j);
        this.f5885k.postDelayed(this.f5884j, WorkRequest.MIN_BACKOFF_MILLIS);
    }

    /* renamed from: a */
    public void m10196a() {
        C1895d.m10235c().m10247d();
        Context m10250a = C1897e.m10250a();
        if (m10250a != null) {
            C1888c.m10224a(m10250a).m10228a(0);
        }
        this.f5885k.removeCallbacks(this.f5884j);
        C2511f.m13401b(new AbstractRunnableC2513h("clear", 1) { // from class: com.bykv.vk.openvk.component.video.a.b.a.c.4
            @Override // java.lang.Runnable
            public void run() {
                C1884c.this.m10193b(0L);
            }
        });
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.AbstractC1882a
    /* renamed from: a */
    public void mo10182a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f5883i.m10202a(str);
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.AbstractC1882a
    /* renamed from: b */
    public void mo10183b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f5883i.m10203b(str);
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.AbstractC1882a
    /* renamed from: c */
    public File mo10184c(String str) {
        this.f5878d.lock();
        File file = this.f5876b.get(str);
        this.f5878d.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.f5875a, str);
        this.f5879e.lock();
        this.f5876b.put(str, file2);
        this.f5879e.unlock();
        Iterator<a> it = this.f5880f.iterator();
        while (it.hasNext()) {
            it.next().mo10200a(str);
        }
        m10195c();
        return file2;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.AbstractC1882a
    /* renamed from: d */
    public File mo10185d(String str) {
        if (!this.f5878d.tryLock()) {
            return null;
        }
        File file = this.f5876b.get(str);
        this.f5878d.unlock();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4 A[LOOP:3: B:39:0x00de->B:41:0x00e4, LOOP_END] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m10193b(long r13) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1884c.m10193b(long):void");
    }

    /* renamed from: a */
    private String m10190a(File file) {
        return file.getName();
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.a.c$b */
    private static final class b {

        /* renamed from: a */
        private final Map<String, Integer> f5894a;

        private b() {
            this.f5894a = new HashMap();
        }

        /* renamed from: a */
        synchronized void m10202a(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = this.f5894a.get(str);
                if (num == null) {
                    this.f5894a.put(str, 1);
                } else {
                    this.f5894a.put(str, Integer.valueOf(num.intValue() + 1));
                }
            }
        }

        /* renamed from: b */
        synchronized void m10203b(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = this.f5894a.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.f5894a.remove(str);
                } else {
                    this.f5894a.put(str, Integer.valueOf(num.intValue() - 1));
                }
            }
        }

        /* renamed from: c */
        synchronized boolean m10204c(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.f5894a.containsKey(str);
        }
    }
}
