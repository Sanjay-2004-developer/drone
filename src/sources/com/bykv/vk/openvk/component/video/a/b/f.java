package com.bykv.vk.openvk.component.video.a.b;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbConstants;
import com.bykv.vk.openvk.component.video.a.b.g;
import com.ironsource.sdk.constants.a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ProxyServer.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: d, reason: collision with root package name */
    private static volatile f f1535d;

    /* renamed from: a, reason: collision with root package name */
    private volatile ServerSocket f1536a;

    /* renamed from: b, reason: collision with root package name */
    private volatile int f1537b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicInteger f1538c = new AtomicInteger(0);

    /* renamed from: e, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.component.video.a.b.b.c f1539e;

    /* renamed from: f, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.component.video.a.b.a.c f1540f;

    /* renamed from: g, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.component.video.a.b.a.b f1541g;

    /* renamed from: h, reason: collision with root package name */
    private final SparseArray<Set<g>> f1542h;

    /* renamed from: i, reason: collision with root package name */
    private final g.c f1543i;

    /* renamed from: j, reason: collision with root package name */
    private volatile c f1544j;

    /* renamed from: k, reason: collision with root package name */
    private volatile c f1545k;

    /* renamed from: l, reason: collision with root package name */
    private final Runnable f1546l;

    /* renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f1547m;

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2) {
    }

    boolean a(int i2, String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.f1542h) {
            Set<g> set = this.f1542h.get(i2);
            if (set != null) {
                for (g gVar : set) {
                    if (gVar != null && str.equals(gVar.f1422h)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static f a() {
        if (f1535d == null) {
            synchronized (f.class) {
                if (f1535d == null) {
                    f1535d = new f();
                }
            }
        }
        return f1535d;
    }

    private f() {
        SparseArray<Set<g>> sparseArray = new SparseArray<>(2);
        this.f1542h = sparseArray;
        this.f1543i = new g.c() { // from class: com.bykv.vk.openvk.component.video.a.b.f.1
            @Override // com.bykv.vk.openvk.component.video.a.b.g.c
            public void a(g gVar) {
                synchronized (f.this.f1542h) {
                    Set set = (Set) f.this.f1542h.get(gVar.f());
                    if (set != null) {
                        set.add(gVar);
                    }
                }
            }

            @Override // com.bykv.vk.openvk.component.video.a.b.g.c
            public void b(g gVar) {
                if (e.f1516c) {
                    Log.d("ProxyServer", "afterExecute, ProxyTask: " + gVar);
                }
                int f2 = gVar.f();
                synchronized (f.this.f1542h) {
                    Set set = (Set) f.this.f1542h.get(f2);
                    if (set != null) {
                        set.remove(gVar);
                    }
                }
            }
        };
        this.f1546l = new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.f.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int i2 = 0;
                    f.this.f1536a = new ServerSocket(0, 50, InetAddress.getByName(f.this.i()));
                    f fVar = f.this;
                    fVar.f1537b = fVar.f1536a.getLocalPort();
                    if (f.this.f1537b == -1) {
                        f.b("socket not bound", "");
                        f.this.e();
                        return;
                    }
                    j.a(f.this.i(), f.this.f1537b);
                    if (f.this.g()) {
                        com.bykv.vk.openvk.component.video.api.f.c.b("ProxyServer", "run:  state = ", f.this.f1538c);
                        if (f.this.f1538c.compareAndSet(0, 1)) {
                            com.bykv.vk.openvk.component.video.api.f.c.b("ProxyServer", "run:  state = ", f.this.f1538c);
                            if (e.f1516c) {
                                com.bykv.vk.openvk.component.video.api.f.c.b("ProxyServer", "proxy server start!");
                            }
                            while (f.this.f1538c.get() == 1) {
                                try {
                                    try {
                                        Socket accept = f.this.f1536a.accept();
                                        com.bykv.vk.openvk.component.video.a.b.b.c cVar = f.this.f1539e;
                                        if (cVar != null) {
                                            final g a2 = new g.a().a(cVar).a(accept).a(f.this.f1543i).a();
                                            com.bytedance.sdk.component.g.f.c().execute(new com.bytedance.sdk.component.g.h("ProxyTask", 10) { // from class: com.bykv.vk.openvk.component.video.a.b.f.2.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    a2.run();
                                                }
                                            });
                                        } else {
                                            com.bykv.vk.openvk.component.video.a.c.a.a(accept);
                                        }
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                        f.b("accept error", Log.getStackTraceString(e2));
                                        i2++;
                                        if (i2 > 3) {
                                            break;
                                        }
                                    }
                                } catch (Throwable th) {
                                    String stackTraceString = Log.getStackTraceString(th);
                                    Log.e("ProxyServer", "proxy server crashed!  " + stackTraceString);
                                    f.b("error", stackTraceString);
                                }
                            }
                            if (e.f1516c) {
                                com.bykv.vk.openvk.component.video.api.f.c.b("ProxyServer", "proxy server closed!");
                            }
                            f.this.e();
                        }
                    }
                } catch (IOException e3) {
                    if (e.f1516c) {
                        Log.e("ProxyServer", "create ServerSocket error!  " + Log.getStackTraceString(e3));
                    }
                    f.b("create ServerSocket error", Log.getStackTraceString(e3));
                    f.this.e();
                }
            }
        };
        this.f1547m = new AtomicBoolean();
        sparseArray.put(0, new HashSet());
        sparseArray.put(1, new HashSet());
    }

    c b() {
        return this.f1544j;
    }

    c c() {
        return this.f1545k;
    }

    void a(com.bykv.vk.openvk.component.video.a.b.b.c cVar) {
        this.f1539e = cVar;
    }

    void a(com.bykv.vk.openvk.component.video.a.b.a.c cVar) {
        this.f1540f = cVar;
    }

    public String a(boolean z, boolean z2, String str, String... strArr) {
        String str2;
        if (strArr == null || strArr.length == 0) {
            b("url", "url is empty");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            b(a.h.W, "key is empty");
            return strArr[0];
        }
        if (this.f1539e == null) {
            b("db", "VideoProxyDB is null");
            return strArr[0];
        }
        if ((z ? this.f1541g : this.f1540f) == null) {
            b("cache", "Cache is null");
            return strArr[0];
        }
        int i2 = this.f1538c.get();
        if (i2 != 1) {
            b("state", "ProxyServer is not running, " + i2);
            return strArr[0];
        }
        List<String> a2 = com.bykv.vk.openvk.component.video.a.c.a.a(strArr);
        if (a2 == null) {
            b("url", "url not start with http/https");
            return strArr[0];
        }
        String a3 = i.a(str, z2 ? str : com.bykv.vk.openvk.component.video.api.f.b.a(str), a2);
        if (a3 == null) {
            b("url", "combine proxy url error");
            return strArr[0];
        }
        if (z) {
            str2 = DtbConstants.HTTPS + i() + ":" + this.f1537b + "?f=1&" + a3;
        } else {
            str2 = DtbConstants.HTTPS + i() + ":" + this.f1537b + "?" + a3;
        }
        return str2.replaceFirst(ApsMetricsDataMap.APSMETRICS_FIELD_SDK, "");
    }

    public void d() {
        if (this.f1547m.compareAndSet(false, true)) {
            Thread thread = new Thread(this.f1546l);
            thread.setName("csj_proxy_server");
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.f1538c.compareAndSet(1, 2) || this.f1538c.compareAndSet(0, 2)) {
            com.bykv.vk.openvk.component.video.a.c.a.a(this.f1536a);
            f();
        }
    }

    private void f() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f1542h) {
            int size = this.f1542h.size();
            for (int i2 = 0; i2 < size; i2++) {
                SparseArray<Set<g>> sparseArray = this.f1542h;
                Set<g> set = sparseArray.get(sparseArray.keyAt(i2));
                if (set != null) {
                    arrayList.addAll(set);
                    set.clear();
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean g() {
        com.bytedance.sdk.component.g.g gVar = new com.bytedance.sdk.component.g.g(new a(i(), this.f1537b), 5, 1);
        com.bytedance.sdk.component.g.f.c().submit(gVar);
        h();
        try {
            if (!((Boolean) gVar.get()).booleanValue()) {
                Log.e("ProxyServer", "Ping error");
                b("ping error", "");
                e();
                return false;
            }
            com.bykv.vk.openvk.component.video.api.f.c.b("ProxyServer", "pingTest: ");
            if (e.f1516c) {
                com.bykv.vk.openvk.component.video.api.f.c.b("ProxyServer", "Ping OK!");
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            b("ping error", Log.getStackTraceString(th));
            e();
            return false;
        }
    }

    /* compiled from: ProxyServer.java */
    private static final class a implements Callable<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        private final String f1552a;

        /* renamed from: b, reason: collision with root package name */
        private final int f1553b;

        a(String str, int i2) {
            this.f1552a = str;
            this.f1553b = i2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Socket socket;
            Throwable th;
            try {
                com.bykv.vk.openvk.component.video.api.f.c.b("ProxyServer", "call: ");
                socket = new Socket(this.f1552a, this.f1553b);
                try {
                    socket.setSoTimeout(2000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write("Ping\n".getBytes(com.bykv.vk.openvk.component.video.a.c.a.f1615a));
                    outputStream.flush();
                    if ("OK".equals(new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine())) {
                        return true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        com.bykv.vk.openvk.component.video.api.f.c.b("ProxyServer", "call: " + th.getMessage());
                        f.b("ping error", Log.getStackTraceString(th));
                        com.bykv.vk.openvk.component.video.a.c.a.a(socket);
                        return false;
                    } finally {
                        com.bykv.vk.openvk.component.video.a.c.a.a(socket);
                    }
                }
            } catch (Throwable th3) {
                socket = null;
                th = th3;
            }
            com.bykv.vk.openvk.component.video.a.c.a.a(socket);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r0v6 */
    private void h() {
        Socket socket;
        ?? r0 = 0;
        r0 = 0;
        try {
            try {
                r0 = this.f1536a.accept();
                r0.setSoTimeout(2000);
                boolean equals = "Ping".equals(new BufferedReader(new InputStreamReader(r0.getInputStream())).readLine());
                socket = r0;
                if (equals) {
                    OutputStream outputStream = r0.getOutputStream();
                    outputStream.write("OK\n".getBytes(com.bykv.vk.openvk.component.video.a.c.a.f1615a));
                    outputStream.flush();
                    socket = r0;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                b("ping error", Log.getStackTraceString(e2));
                socket = r0;
            }
            com.bykv.vk.openvk.component.video.a.c.a.a(socket);
            r0 = "ProxyServer";
            com.bykv.vk.openvk.component.video.api.f.c.b("ProxyServer", "answerPing: ");
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.a.c.a.a((Socket) r0);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i() {
        return new String(Base64.decode("MTI3LjAuMC4x".getBytes(), 0));
    }
}
