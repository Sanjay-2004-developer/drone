package com.apm.insight.p019k;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.apm.insight.C0786h;
import com.apm.insight.Npth;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.C0773b;
import com.apm.insight.entity.C0774c;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.runtime.C0845a;
import com.apm.insight.runtime.C0871o;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.C0877u;
import com.apm.insight.runtime.p021a.C0851f;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;

/* renamed from: com.apm.insight.k.g */
/* loaded from: classes.dex */
public final class C0805g {

    /* renamed from: a */
    private static final ConcurrentHashMap<Object, ConcurrentLinkedQueue<C0774c>> f1293a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static final HashMap<Object, HashMap<String, ConcurrentLinkedQueue<C0774c>>> f1294b = new HashMap<>();

    /* renamed from: c */
    private static volatile C0805g f1295c;

    /* renamed from: e */
    private volatile boolean f1297e = false;

    /* renamed from: f */
    private Runnable f1298f = new Runnable() { // from class: com.apm.insight.k.g.1
        @Override // java.lang.Runnable
        public void run() {
            if (Npth.isStopUpload()) {
                return;
            }
            if (!C0805g.f1294b.isEmpty() && C0871o.m2127e()) {
                C0805g.m1595f();
            }
            C0805g.this.m1598c();
            C0805g.this.f1296d.m2197a(C0805g.this.f1298f, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        }
    };

    /* renamed from: d */
    private final C0877u f1296d = C0872p.m2145b();

    private C0805g() {
    }

    /* renamed from: a */
    public static C0805g m1586a() {
        if (f1295c == null) {
            synchronized (C0805g.class) {
                if (f1295c == null) {
                    f1295c = new C0805g();
                }
            }
        }
        return f1295c;
    }

    /* renamed from: a */
    public static void m1588a(C0774c c0774c) {
        m1589a(C0786h.m1430a(), c0774c);
    }

    /* renamed from: a */
    public static void m1589a(final Object obj, final C0774c c0774c) {
        String str;
        Handler m2194a = C0872p.m2145b().m2194a();
        if (m2194a == null || m2194a.getLooper() != Looper.myLooper()) {
            C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.k.g.2
                @Override // java.lang.Runnable
                public void run() {
                    C0805g.m1589a(obj, c0774c);
                }
            });
            return;
        }
        if (obj == null) {
            obj = C0786h.m1430a();
        }
        if (!C0871o.m2127e()) {
            C0828q.m1774a("EventUploadQueue", "enqueue before init.");
            m1592c(obj, c0774c);
            return;
        }
        if (!C0845a.m1939a(obj)) {
            C0799a.m1516b();
        }
        m1595f();
        try {
            str = c0774c.m1343h().getString("log_type");
        } catch (JSONException e2) {
            e2.printStackTrace();
            str = null;
        }
        if (TextUtils.isEmpty(str) || !C0845a.m1940a(obj, str)) {
            C0828q.m1774a("EventUploadQueue", "logType " + str + " not sampled");
            return;
        }
        C0828q.m1774a("EventUploadQueue", "logType " + str + " enqueued");
        m1591b(obj, c0774c);
    }

    /* renamed from: b */
    private static void m1591b(Object obj, C0774c c0774c) {
        ConcurrentHashMap<Object, ConcurrentLinkedQueue<C0774c>> concurrentHashMap;
        ConcurrentLinkedQueue<C0774c> concurrentLinkedQueue;
        synchronized (obj) {
            concurrentHashMap = f1293a;
            concurrentLinkedQueue = concurrentHashMap.get(obj);
            if (concurrentLinkedQueue == null) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                concurrentHashMap.put(obj, concurrentLinkedQueue);
            }
        }
        concurrentLinkedQueue.add(c0774c);
        int size = concurrentHashMap.size();
        boolean z = size >= 30;
        C0828q.m1778b("[enqueue] size=" + size);
        if (z) {
            m1596g();
        }
    }

    /* renamed from: c */
    private static void m1592c(Object obj, C0774c c0774c) {
        ConcurrentLinkedQueue<C0774c> concurrentLinkedQueue;
        try {
            String string = c0774c.m1343h().getString("log_type");
            HashMap<Object, HashMap<String, ConcurrentLinkedQueue<C0774c>>> hashMap = f1294b;
            synchronized (hashMap) {
                HashMap<String, ConcurrentLinkedQueue<C0774c>> hashMap2 = hashMap.get(string);
                if (hashMap2 == null) {
                    hashMap2 = new HashMap<>();
                    hashMap.put(obj, hashMap2);
                }
                concurrentLinkedQueue = hashMap2.get(string);
                if (concurrentLinkedQueue == null) {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                    hashMap2.put(string, concurrentLinkedQueue);
                }
            }
            concurrentLinkedQueue.add(c0774c);
            if (concurrentLinkedQueue.size() > 100) {
                concurrentLinkedQueue.poll();
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m1595f() {
        HashMap hashMap;
        HashMap<Object, HashMap<String, ConcurrentLinkedQueue<C0774c>>> hashMap2 = f1294b;
        synchronized (hashMap2) {
            hashMap = new HashMap(hashMap2);
            hashMap2.clear();
        }
        if (!C0845a.m1942b()) {
            C0828q.m1774a("EventUploadQueue", "ApmConfig not inited, clear cache.");
            return;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            for (Map.Entry entry2 : ((HashMap) entry.getValue()).entrySet()) {
                String str = (String) entry2.getKey();
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) entry2.getValue();
                if (concurrentLinkedQueue == null || (C0845a.m1942b() && !C0845a.m1940a(entry.getKey(), str))) {
                    C0828q.m1774a("EventUploadQueue", "logType " + str + " not sampled");
                } else {
                    while (!concurrentLinkedQueue.isEmpty()) {
                        try {
                            C0774c c0774c = (C0774c) concurrentLinkedQueue.poll();
                            if (c0774c != null) {
                                m1591b(entry.getKey(), c0774c);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
    }

    /* renamed from: g */
    private static void m1596g() {
        if (!C0871o.m2127e() || Npth.isStopUpload()) {
            return;
        }
        try {
            C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.k.g.3
                @Override // java.lang.Runnable
                public void run() {
                    C0805g.m1586a().m1598c();
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m1597b() {
        if (f1293a.isEmpty()) {
            this.f1296d.m2197a(this.f1298f, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        } else {
            this.f1296d.m2196a(this.f1298f);
        }
    }

    /* renamed from: c */
    public void m1598c() {
        synchronized (this.f1296d) {
            if (this.f1297e) {
                return;
            }
            this.f1297e = true;
            LinkedList linkedList = new LinkedList();
            for (Map.Entry<Object, ConcurrentLinkedQueue<C0774c>> entry : f1293a.entrySet()) {
                ConcurrentLinkedQueue<C0774c> value = entry.getValue();
                Object key = entry.getKey();
                while (!value.isEmpty()) {
                    for (int i2 = 0; i2 < 30; i2++) {
                        try {
                            if (value.isEmpty()) {
                                break;
                            }
                            linkedList.add(value.poll());
                        } catch (Throwable th) {
                            C0828q.m1779b(th);
                        }
                    }
                    if (linkedList.isEmpty()) {
                        break;
                    }
                    C0772a m2031a = C0851f.m2028a().m2031a(linkedList, C0773b.m1347a(key));
                    if (m2031a != null) {
                        C0828q.m1772a((Object) "upload events");
                        C0802d.m1554a().m1555a(m2031a.m1343h());
                    }
                    linkedList.clear();
                }
            }
            this.f1297e = false;
        }
    }
}
