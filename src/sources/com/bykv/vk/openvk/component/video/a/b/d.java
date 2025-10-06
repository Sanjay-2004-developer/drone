package com.bykv.vk.openvk.component.video.a.b;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.vk.openvk.component.video.a.b.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: Preloader.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: e, reason: collision with root package name */
    private static volatile d f1485e;

    /* renamed from: a, reason: collision with root package name */
    private volatile int f1486a = 163840;

    /* renamed from: b, reason: collision with root package name */
    private final SparseArray<Map<String, com.bykv.vk.openvk.component.video.a.b.b>> f1487b;

    /* renamed from: c, reason: collision with root package name */
    private final b<Runnable> f1488c;

    /* renamed from: d, reason: collision with root package name */
    private final ExecutorService f1489d;

    /* renamed from: f, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.component.video.a.b.b.c f1490f;

    /* renamed from: g, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.component.video.a.b.a.c f1491g;

    /* renamed from: h, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.component.video.a.b.a.b f1492h;

    /* renamed from: i, reason: collision with root package name */
    private final HashSet<a> f1493i;

    /* renamed from: j, reason: collision with root package name */
    private final b.InterfaceC0093b f1494j;

    /* renamed from: k, reason: collision with root package name */
    private volatile c f1495k;

    /* renamed from: l, reason: collision with root package name */
    private volatile c f1496l;

    /* renamed from: m, reason: collision with root package name */
    private volatile String f1497m;

    /* renamed from: n, reason: collision with root package name */
    private volatile boolean f1498n;

    void a(com.bykv.vk.openvk.component.video.a.b.a.c cVar) {
        this.f1491g = cVar;
    }

    void a(com.bykv.vk.openvk.component.video.a.b.b.c cVar) {
        this.f1490f = cVar;
    }

    public void a(int i2) {
        if (i2 > 0) {
            this.f1486a = i2;
        }
        if (e.f1516c) {
            Log.i("TAG_PROXY_Preloader", "MaxPreloadSize: " + i2);
        }
    }

    private d() {
        SparseArray<Map<String, com.bykv.vk.openvk.component.video.a.b.b>> sparseArray = new SparseArray<>(2);
        this.f1487b = sparseArray;
        this.f1493i = new HashSet<>();
        this.f1494j = new b.InterfaceC0093b() { // from class: com.bykv.vk.openvk.component.video.a.b.d.1
            @Override // com.bykv.vk.openvk.component.video.a.b.b.InterfaceC0093b
            public void a(com.bykv.vk.openvk.component.video.a.b.b bVar) {
                int f2 = bVar.f();
                synchronized (d.this.f1487b) {
                    Map map = (Map) d.this.f1487b.get(f2);
                    if (map != null) {
                        map.remove(bVar.f1422h);
                    }
                }
                if (e.f1516c) {
                    Log.d("TAG_PROXY_Preloader", "afterExecute, key: " + bVar.f1422h);
                }
            }
        };
        b<Runnable> bVar = new b<>();
        this.f1488c = bVar;
        ExecutorService a2 = a(bVar);
        this.f1489d = a2;
        bVar.a((ThreadPoolExecutor) a2);
        sparseArray.put(0, new HashMap());
        sparseArray.put(1, new HashMap());
    }

    public synchronized void a(long j2, long j3, long j4) {
    }

    c a() {
        return this.f1495k;
    }

    c b() {
        return this.f1496l;
    }

    public static d c() {
        if (f1485e == null) {
            synchronized (d.class) {
                if (f1485e == null) {
                    f1485e = new d();
                }
            }
        }
        return f1485e;
    }

    void a(boolean z, String str) {
        com.bykv.vk.openvk.component.video.a.b.b remove;
        this.f1497m = str;
        this.f1498n = z;
        if (e.f1516c) {
            Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, " + str);
        }
        HashSet hashSet = null;
        HashSet hashSet2 = null;
        if (str == null) {
            synchronized (this.f1493i) {
                if (!this.f1493i.isEmpty()) {
                    hashSet2 = new HashSet(this.f1493i);
                    this.f1493i.clear();
                }
            }
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    a(aVar.f1507a, aVar.f1508b, aVar.f1509c, aVar.f1510d, aVar.f1511e, aVar.f1512f);
                    if (e.f1516c) {
                        Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, resume preload: " + aVar.f1510d);
                    }
                }
                return;
            }
            return;
        }
        int i2 = e.f1521h;
        if (i2 != 3 && i2 != 2) {
            if (i2 == 1) {
                synchronized (this.f1487b) {
                    Map<String, com.bykv.vk.openvk.component.video.a.b.b> map = this.f1487b.get(com.bykv.vk.openvk.component.video.a.b.b.b.a(z));
                    remove = map != null ? map.remove(str) : null;
                }
                if (remove != null) {
                    remove.a();
                    return;
                }
                return;
            }
            return;
        }
        synchronized (this.f1487b) {
            int size = this.f1487b.size();
            for (int i3 = 0; i3 < size; i3++) {
                SparseArray<Map<String, com.bykv.vk.openvk.component.video.a.b.b>> sparseArray = this.f1487b;
                Map<String, com.bykv.vk.openvk.component.video.a.b.b> map2 = sparseArray.get(sparseArray.keyAt(i3));
                if (map2 != null) {
                    Collection<com.bykv.vk.openvk.component.video.a.b.b> values = map2.values();
                    if (values != null && !values.isEmpty()) {
                        if (hashSet == null) {
                            hashSet = new HashSet();
                        }
                        hashSet.addAll(values);
                    }
                    map2.clear();
                }
            }
        }
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            com.bykv.vk.openvk.component.video.a.b.b bVar = (com.bykv.vk.openvk.component.video.a.b.b) it2.next();
            bVar.a();
            if (e.f1516c) {
                Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, cancel preload: " + bVar.f1421g);
            }
        }
        if (i2 == 3) {
            synchronized (this.f1493i) {
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    a aVar2 = (a) ((com.bykv.vk.openvk.component.video.a.b.b) it3.next()).f1453n;
                    if (aVar2 != null) {
                        this.f1493i.add(aVar2);
                    }
                }
            }
        }
    }

    public void a(boolean z, boolean z2, int i2, String str, String... strArr) {
        a(z, z2, i2, str, null, strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x015a A[Catch: all -> 0x01cf, TryCatch #2 {all -> 0x01cf, blocks: (B:48:0x00d6, B:50:0x00dd, B:52:0x00e2, B:53:0x00e4, B:57:0x00eb, B:59:0x00ef, B:60:0x0105, B:65:0x0109, B:68:0x010d, B:70:0x0111, B:71:0x0122, B:74:0x0126, B:76:0x012a, B:78:0x0132, B:80:0x0136, B:81:0x014c, B:83:0x0150, B:85:0x015a, B:87:0x016a, B:89:0x0172, B:91:0x017e, B:94:0x0182, B:95:0x01c3, B:101:0x01cd, B:55:0x00e5, B:56:0x00ea), top: B:47:0x00d6, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(boolean r23, boolean r24, int r25, java.lang.String r26, java.util.Map<java.lang.String, java.lang.String> r27, java.lang.String... r28) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.component.video.a.b.d.a(boolean, boolean, int, java.lang.String, java.util.Map, java.lang.String[]):void");
    }

    public void a(String str) {
        a(false, false, str);
    }

    public void a(final boolean z, final boolean z2, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bykv.vk.openvk.component.video.a.c.a.a(new com.bytedance.sdk.component.g.h("cancel b b S") { // from class: com.bykv.vk.openvk.component.video.a.b.d.2
            @Override // java.lang.Runnable
            public void run() {
                com.bykv.vk.openvk.component.video.a.b.b bVar;
                synchronized (d.this.f1487b) {
                    Map map = (Map) d.this.f1487b.get(com.bykv.vk.openvk.component.video.a.b.b.b.a(z));
                    if (map != null) {
                        bVar = (com.bykv.vk.openvk.component.video.a.b.b) map.remove(z2 ? str : com.bykv.vk.openvk.component.video.api.f.b.a(str));
                    } else {
                        bVar = null;
                    }
                }
                if (bVar != null) {
                    bVar.a();
                }
            }
        });
    }

    public void d() {
        com.bykv.vk.openvk.component.video.a.c.a.a(new com.bytedance.sdk.component.g.h("cancelAll") { // from class: com.bykv.vk.openvk.component.video.a.b.d.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<com.bykv.vk.openvk.component.video.a.b.b> arrayList = new ArrayList();
                synchronized (d.this.f1487b) {
                    int size = d.this.f1487b.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Map map = (Map) d.this.f1487b.get(d.this.f1487b.keyAt(i2));
                        if (map != null) {
                            arrayList.addAll(map.values());
                            map.clear();
                        }
                    }
                    d.this.f1488c.clear();
                }
                for (com.bykv.vk.openvk.component.video.a.b.b bVar : arrayList) {
                    bVar.a();
                    if (e.f1516c) {
                        Log.w("TAG_PROXY_Preloader", "PreloadTask: " + bVar + ", canceled!!!");
                    }
                }
            }
        });
    }

    /* compiled from: Preloader.java */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        final boolean f1507a;

        /* renamed from: b, reason: collision with root package name */
        final boolean f1508b;

        /* renamed from: c, reason: collision with root package name */
        final int f1509c;

        /* renamed from: d, reason: collision with root package name */
        final String f1510d;

        /* renamed from: e, reason: collision with root package name */
        final Map<String, String> f1511e;

        /* renamed from: f, reason: collision with root package name */
        final String[] f1512f;

        a(boolean z, boolean z2, int i2, String str, Map<String, String> map, String[] strArr) {
            this.f1507a = z;
            this.f1508b = z2;
            this.f1509c = i2;
            this.f1510d = str;
            this.f1511e = map;
            this.f1512f = strArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f1507a == aVar.f1507a && this.f1508b == aVar.f1508b && this.f1509c == aVar.f1509c) {
                return this.f1510d.equals(aVar.f1510d);
            }
            return false;
        }

        public int hashCode() {
            return ((((((this.f1507a ? 1 : 0) * 31) + (this.f1508b ? 1 : 0)) * 31) + this.f1509c) * 31) + this.f1510d.hashCode();
        }
    }

    /* compiled from: Preloader.java */
    private static final class b<T> extends LinkedBlockingDeque<T> {

        /* renamed from: a, reason: collision with root package name */
        private ThreadPoolExecutor f1513a;

        private b() {
        }

        public void a(ThreadPoolExecutor threadPoolExecutor) {
            synchronized (this) {
                if (this.f1513a != null) {
                    throw new IllegalStateException("You can only call setExecutor() once!");
                }
                if (threadPoolExecutor == null) {
                    throw new NullPointerException("executor argument can't be null!");
                }
                this.f1513a = threadPoolExecutor;
            }
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(T t) {
            synchronized (this) {
                int poolSize = this.f1513a.getPoolSize();
                int activeCount = this.f1513a.getActiveCount();
                int maximumPoolSize = this.f1513a.getMaximumPoolSize();
                if (activeCount >= poolSize && poolSize < maximumPoolSize) {
                    if (e.f1516c) {
                        Log.i("TAG_PROXY_TT", "create new preloader thread");
                    }
                    return false;
                }
                return offerFirst(t);
            }
        }
    }

    private static ExecutorService a(final b<Runnable> bVar) {
        int a2 = com.bykv.vk.openvk.component.video.a.c.a.a();
        return new ThreadPoolExecutor(0, a2 < 1 ? 1 : a2 > 4 ? 4 : a2, 60L, TimeUnit.SECONDS, bVar, new ThreadFactory() { // from class: com.bykv.vk.openvk.component.video.a.b.d.4
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable) { // from class: com.bykv.vk.openvk.component.video.a.b.d.4.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        super.run();
                    }
                };
                thread.setName("csj_video_preload_" + thread.getId());
                thread.setDaemon(true);
                if (e.f1516c) {
                    Log.i("TAG_PROXY_Preloader", "new preload thead: " + thread.getName());
                }
                return thread;
            }
        }, new RejectedExecutionHandler() { // from class: com.bykv.vk.openvk.component.video.a.b.d.5
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                try {
                    b.this.offerFirst(runnable);
                    if (e.f1516c) {
                        Log.i("TAG_PROXY_TT", "task rejected in preloader, put first!!!");
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }
}
