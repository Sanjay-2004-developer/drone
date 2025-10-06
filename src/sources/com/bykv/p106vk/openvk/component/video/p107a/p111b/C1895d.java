package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1934b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1885b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1883b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1884c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1887b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1888c;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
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
/* renamed from: com.bykv.vk.openvk.component.video.a.b.d */
/* loaded from: classes.dex */
public class C1895d {

    /* renamed from: e */
    private static volatile C1895d f5928e;

    /* renamed from: a */
    private volatile int f5929a = 163840;

    /* renamed from: b */
    private final SparseArray<Map<String, C1885b>> f5930b;

    /* renamed from: c */
    private final b<Runnable> f5931c;

    /* renamed from: d */
    private final ExecutorService f5932d;

    /* renamed from: f */
    private volatile C1888c f5933f;

    /* renamed from: g */
    private volatile C1884c f5934g;

    /* renamed from: h */
    private volatile C1883b f5935h;

    /* renamed from: i */
    private final HashSet<a> f5936i;

    /* renamed from: j */
    private final C1885b.b f5937j;

    /* renamed from: k */
    private volatile C1890c f5938k;

    /* renamed from: l */
    private volatile C1890c f5939l;

    /* renamed from: m */
    private volatile String f5940m;

    /* renamed from: n */
    private volatile boolean f5941n;

    /* renamed from: a */
    void m10239a(C1884c c1884c) {
        this.f5934g = c1884c;
    }

    /* renamed from: a */
    void m10240a(C1888c c1888c) {
        this.f5933f = c1888c;
    }

    /* renamed from: a */
    public void m10237a(int i2) {
        if (i2 > 0) {
            this.f5929a = i2;
        }
        if (C1897e.f5959c) {
            Log.i("TAG_PROXY_Preloader", "MaxPreloadSize: " + i2);
        }
    }

    private C1895d() {
        SparseArray<Map<String, C1885b>> sparseArray = new SparseArray<>(2);
        this.f5930b = sparseArray;
        this.f5936i = new HashSet<>();
        this.f5937j = new C1885b.b() { // from class: com.bykv.vk.openvk.component.video.a.b.d.1
            @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.C1885b.b
            /* renamed from: a */
            public void mo10220a(C1885b c1885b) {
                int f2 = c1885b.m10180f();
                synchronized (C1895d.this.f5930b) {
                    Map map = (Map) C1895d.this.f5930b.get(f2);
                    if (map != null) {
                        map.remove(c1885b.f5865h);
                    }
                }
                if (C1897e.f5959c) {
                    Log.d("TAG_PROXY_Preloader", "afterExecute, key: " + c1885b.f5865h);
                }
            }
        };
        b<Runnable> bVar = new b<>();
        this.f5931c = bVar;
        ExecutorService m10233a = m10233a(bVar);
        this.f5932d = m10233a;
        bVar.m10249a((ThreadPoolExecutor) m10233a);
        sparseArray.put(0, new HashMap());
        sparseArray.put(1, new HashMap());
    }

    /* renamed from: a */
    public synchronized void m10238a(long j2, long j3, long j4) {
    }

    /* renamed from: a */
    C1890c m10236a() {
        return this.f5938k;
    }

    /* renamed from: b */
    C1890c m10246b() {
        return this.f5939l;
    }

    /* renamed from: c */
    public static C1895d m10235c() {
        if (f5928e == null) {
            synchronized (C1895d.class) {
                if (f5928e == null) {
                    f5928e = new C1895d();
                }
            }
        }
        return f5928e;
    }

    /* renamed from: a */
    void m10242a(boolean z, String str) {
        C1885b remove;
        this.f5940m = str;
        this.f5941n = z;
        if (C1897e.f5959c) {
            Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, " + str);
        }
        HashSet hashSet = null;
        HashSet hashSet2 = null;
        if (str == null) {
            synchronized (this.f5936i) {
                if (!this.f5936i.isEmpty()) {
                    hashSet2 = new HashSet(this.f5936i);
                    this.f5936i.clear();
                }
            }
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    m10243a(aVar.f5950a, aVar.f5951b, aVar.f5952c, aVar.f5953d, aVar.f5954e, aVar.f5955f);
                    if (C1897e.f5959c) {
                        Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, resume preload: " + aVar.f5953d);
                    }
                }
                return;
            }
            return;
        }
        int i2 = C1897e.f5964h;
        if (i2 != 3 && i2 != 2) {
            if (i2 == 1) {
                synchronized (this.f5930b) {
                    Map<String, C1885b> map = this.f5930b.get(C1887b.m10221a(z));
                    remove = map != null ? map.remove(str) : null;
                }
                if (remove != null) {
                    remove.mo10173a();
                    return;
                }
                return;
            }
            return;
        }
        synchronized (this.f5930b) {
            int size = this.f5930b.size();
            for (int i3 = 0; i3 < size; i3++) {
                SparseArray<Map<String, C1885b>> sparseArray = this.f5930b;
                Map<String, C1885b> map2 = sparseArray.get(sparseArray.keyAt(i3));
                if (map2 != null) {
                    Collection<C1885b> values = map2.values();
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
            C1885b c1885b = (C1885b) it2.next();
            c1885b.mo10173a();
            if (C1897e.f5959c) {
                Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, cancel preload: " + c1885b.f5864g);
            }
        }
        if (i2 == 3) {
            synchronized (this.f5936i) {
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    a aVar2 = (a) ((C1885b) it3.next()).f5896n;
                    if (aVar2 != null) {
                        this.f5936i.add(aVar2);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m10244a(boolean z, boolean z2, int i2, String str, String... strArr) {
        m10243a(z, z2, i2, str, null, strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x015a A[Catch: all -> 0x01cf, TryCatch #2 {all -> 0x01cf, blocks: (B:48:0x00d6, B:50:0x00dd, B:52:0x00e2, B:53:0x00e4, B:57:0x00eb, B:59:0x00ef, B:60:0x0105, B:65:0x0109, B:68:0x010d, B:70:0x0111, B:71:0x0122, B:74:0x0126, B:76:0x012a, B:78:0x0132, B:80:0x0136, B:81:0x014c, B:83:0x0150, B:85:0x015a, B:87:0x016a, B:89:0x0172, B:91:0x017e, B:94:0x0182, B:95:0x01c3, B:101:0x01cd, B:55:0x00e5, B:56:0x00ea), top: B:47:0x00d6, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0181  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m10243a(boolean r23, boolean r24, int r25, java.lang.String r26, java.util.Map<java.lang.String, java.lang.String> r27, java.lang.String... r28) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.component.video.p107a.p111b.C1895d.m10243a(boolean, boolean, int, java.lang.String, java.util.Map, java.lang.String[]):void");
    }

    /* renamed from: a */
    public void m10241a(String str) {
        m10245a(false, false, str);
    }

    /* renamed from: a */
    public void m10245a(final boolean z, final boolean z2, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C1912a.m10362a(new AbstractRunnableC2513h("cancel b b S") { // from class: com.bykv.vk.openvk.component.video.a.b.d.2
            @Override // java.lang.Runnable
            public void run() {
                C1885b c1885b;
                synchronized (C1895d.this.f5930b) {
                    Map map = (Map) C1895d.this.f5930b.get(C1887b.m10221a(z));
                    if (map != null) {
                        c1885b = (C1885b) map.remove(z2 ? str : C1934b.m10683a(str));
                    } else {
                        c1885b = null;
                    }
                }
                if (c1885b != null) {
                    c1885b.mo10173a();
                }
            }
        });
    }

    /* renamed from: d */
    public void m10247d() {
        C1912a.m10362a(new AbstractRunnableC2513h("cancelAll") { // from class: com.bykv.vk.openvk.component.video.a.b.d.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<C1885b> arrayList = new ArrayList();
                synchronized (C1895d.this.f5930b) {
                    int size = C1895d.this.f5930b.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Map map = (Map) C1895d.this.f5930b.get(C1895d.this.f5930b.keyAt(i2));
                        if (map != null) {
                            arrayList.addAll(map.values());
                            map.clear();
                        }
                    }
                    C1895d.this.f5931c.clear();
                }
                for (C1885b c1885b : arrayList) {
                    c1885b.mo10173a();
                    if (C1897e.f5959c) {
                        Log.w("TAG_PROXY_Preloader", "PreloadTask: " + c1885b + ", canceled!!!");
                    }
                }
            }
        });
    }

    /* compiled from: Preloader.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.d$a */
    private static final class a {

        /* renamed from: a */
        final boolean f5950a;

        /* renamed from: b */
        final boolean f5951b;

        /* renamed from: c */
        final int f5952c;

        /* renamed from: d */
        final String f5953d;

        /* renamed from: e */
        final Map<String, String> f5954e;

        /* renamed from: f */
        final String[] f5955f;

        a(boolean z, boolean z2, int i2, String str, Map<String, String> map, String[] strArr) {
            this.f5950a = z;
            this.f5951b = z2;
            this.f5952c = i2;
            this.f5953d = str;
            this.f5954e = map;
            this.f5955f = strArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f5950a == aVar.f5950a && this.f5951b == aVar.f5951b && this.f5952c == aVar.f5952c) {
                return this.f5953d.equals(aVar.f5953d);
            }
            return false;
        }

        public int hashCode() {
            return ((((((this.f5950a ? 1 : 0) * 31) + (this.f5951b ? 1 : 0)) * 31) + this.f5952c) * 31) + this.f5953d.hashCode();
        }
    }

    /* compiled from: Preloader.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.d$b */
    private static final class b<T> extends LinkedBlockingDeque<T> {

        /* renamed from: a */
        private ThreadPoolExecutor f5956a;

        private b() {
        }

        /* renamed from: a */
        public void m10249a(ThreadPoolExecutor threadPoolExecutor) {
            synchronized (this) {
                if (this.f5956a != null) {
                    throw new IllegalStateException("You can only call setExecutor() once!");
                }
                if (threadPoolExecutor == null) {
                    throw new NullPointerException("executor argument can't be null!");
                }
                this.f5956a = threadPoolExecutor;
            }
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(T t) {
            synchronized (this) {
                int poolSize = this.f5956a.getPoolSize();
                int activeCount = this.f5956a.getActiveCount();
                int maximumPoolSize = this.f5956a.getMaximumPoolSize();
                if (activeCount >= poolSize && poolSize < maximumPoolSize) {
                    if (C1897e.f5959c) {
                        Log.i("TAG_PROXY_TT", "create new preloader thread");
                    }
                    return false;
                }
                return offerFirst(t);
            }
        }
    }

    /* renamed from: a */
    private static ExecutorService m10233a(final b<Runnable> bVar) {
        int m10351a = C1912a.m10351a();
        return new ThreadPoolExecutor(0, m10351a < 1 ? 1 : m10351a > 4 ? 4 : m10351a, 60L, TimeUnit.SECONDS, bVar, new ThreadFactory() { // from class: com.bykv.vk.openvk.component.video.a.b.d.4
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
                if (C1897e.f5959c) {
                    Log.i("TAG_PROXY_Preloader", "new preload thead: " + thread.getName());
                }
                return thread;
            }
        }, new RejectedExecutionHandler() { // from class: com.bykv.vk.openvk.component.video.a.b.d.5
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                try {
                    b.this.offerFirst(runnable);
                    if (C1897e.f5959c) {
                        Log.i("TAG_PROXY_TT", "task rejected in preloader, put first!!!");
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }
}
