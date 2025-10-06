package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbConstants;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1934b;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1906g;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1883b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1884c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1888c;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.p211g.C2512g;
import com.ironsource.sdk.constants.C7198a;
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
/* renamed from: com.bykv.vk.openvk.component.video.a.b.f */
/* loaded from: classes.dex */
public class C1904f {

    /* renamed from: d */
    private static volatile C1904f f5978d;

    /* renamed from: a */
    private volatile ServerSocket f5979a;

    /* renamed from: b */
    private volatile int f5980b;

    /* renamed from: c */
    private final AtomicInteger f5981c = new AtomicInteger(0);

    /* renamed from: e */
    private volatile C1888c f5982e;

    /* renamed from: f */
    private volatile C1884c f5983f;

    /* renamed from: g */
    private volatile C1883b f5984g;

    /* renamed from: h */
    private final SparseArray<Set<C1906g>> f5985h;

    /* renamed from: i */
    private final C1906g.c f5986i;

    /* renamed from: j */
    private volatile C1890c f5987j;

    /* renamed from: k */
    private volatile C1890c f5988k;

    /* renamed from: l */
    private final Runnable f5989l;

    /* renamed from: m */
    private final AtomicBoolean f5990m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m10278b(String str, String str2) {
    }

    /* renamed from: a */
    boolean m10294a(int i2, String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.f5985h) {
            Set<C1906g> set = this.f5985h.get(i2);
            if (set != null) {
                for (C1906g c1906g : set) {
                    if (c1906g != null && str.equals(c1906g.f5865h)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    public static C1904f m10274a() {
        if (f5978d == null) {
            synchronized (C1904f.class) {
                if (f5978d == null) {
                    f5978d = new C1904f();
                }
            }
        }
        return f5978d;
    }

    private C1904f() {
        SparseArray<Set<C1906g>> sparseArray = new SparseArray<>(2);
        this.f5985h = sparseArray;
        this.f5986i = new C1906g.c() { // from class: com.bykv.vk.openvk.component.video.a.b.f.1
            @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.C1906g.c
            /* renamed from: a */
            public void mo10298a(C1906g c1906g) {
                synchronized (C1904f.this.f5985h) {
                    Set set = (Set) C1904f.this.f5985h.get(c1906g.m10180f());
                    if (set != null) {
                        set.add(c1906g);
                    }
                }
            }

            @Override // com.bykv.p106vk.openvk.component.video.p107a.p111b.C1906g.c
            /* renamed from: b */
            public void mo10299b(C1906g c1906g) {
                if (C1897e.f5959c) {
                    Log.d("ProxyServer", "afterExecute, ProxyTask: " + c1906g);
                }
                int f2 = c1906g.m10180f();
                synchronized (C1904f.this.f5985h) {
                    Set set = (Set) C1904f.this.f5985h.get(f2);
                    if (set != null) {
                        set.remove(c1906g);
                    }
                }
            }
        };
        this.f5989l = new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.f.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int i2 = 0;
                    C1904f.this.f5979a = new ServerSocket(0, 50, InetAddress.getByName(C1904f.this.m10290i()));
                    C1904f c1904f = C1904f.this;
                    c1904f.f5980b = c1904f.f5979a.getLocalPort();
                    if (C1904f.this.f5980b == -1) {
                        C1904f.m10278b("socket not bound", "");
                        C1904f.this.m10282e();
                        return;
                    }
                    C1909j.m10344a(C1904f.this.m10290i(), C1904f.this.f5980b);
                    if (C1904f.this.m10286g()) {
                        C1935c.m10697b("ProxyServer", "run:  state = ", C1904f.this.f5981c);
                        if (C1904f.this.f5981c.compareAndSet(0, 1)) {
                            C1935c.m10697b("ProxyServer", "run:  state = ", C1904f.this.f5981c);
                            if (C1897e.f5959c) {
                                C1935c.m10695b("ProxyServer", "proxy server start!");
                            }
                            while (C1904f.this.f5981c.get() == 1) {
                                try {
                                    try {
                                        Socket accept = C1904f.this.f5979a.accept();
                                        C1888c c1888c = C1904f.this.f5982e;
                                        if (c1888c != null) {
                                            final C1906g m10329a = new C1906g.a().m10326a(c1888c).m10328a(accept).m10327a(C1904f.this.f5986i).m10329a();
                                            C2511f.m13403c().execute(new AbstractRunnableC2513h("ProxyTask", 10) { // from class: com.bykv.vk.openvk.component.video.a.b.f.2.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    m10329a.run();
                                                }
                                            });
                                        } else {
                                            C1912a.m10367a(accept);
                                        }
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                        C1904f.m10278b("accept error", Log.getStackTraceString(e2));
                                        i2++;
                                        if (i2 > 3) {
                                            break;
                                        }
                                    }
                                } catch (Throwable th) {
                                    String stackTraceString = Log.getStackTraceString(th);
                                    Log.e("ProxyServer", "proxy server crashed!  " + stackTraceString);
                                    C1904f.m10278b("error", stackTraceString);
                                }
                            }
                            if (C1897e.f5959c) {
                                C1935c.m10695b("ProxyServer", "proxy server closed!");
                            }
                            C1904f.this.m10282e();
                        }
                    }
                } catch (IOException e3) {
                    if (C1897e.f5959c) {
                        Log.e("ProxyServer", "create ServerSocket error!  " + Log.getStackTraceString(e3));
                    }
                    C1904f.m10278b("create ServerSocket error", Log.getStackTraceString(e3));
                    C1904f.this.m10282e();
                }
            }
        };
        this.f5990m = new AtomicBoolean();
        sparseArray.put(0, new HashSet());
        sparseArray.put(1, new HashSet());
    }

    /* renamed from: b */
    C1890c m10295b() {
        return this.f5987j;
    }

    /* renamed from: c */
    C1890c m10296c() {
        return this.f5988k;
    }

    /* renamed from: a */
    void m10293a(C1888c c1888c) {
        this.f5982e = c1888c;
    }

    /* renamed from: a */
    void m10292a(C1884c c1884c) {
        this.f5983f = c1884c;
    }

    /* renamed from: a */
    public String m10291a(boolean z, boolean z2, String str, String... strArr) {
        String str2;
        if (strArr == null || strArr.length == 0) {
            m10278b("url", "url is empty");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            m10278b(C7198a.h.f17580W, "key is empty");
            return strArr[0];
        }
        if (this.f5982e == null) {
            m10278b("db", "VideoProxyDB is null");
            return strArr[0];
        }
        if ((z ? this.f5984g : this.f5983f) == null) {
            m10278b("cache", "Cache is null");
            return strArr[0];
        }
        int i2 = this.f5981c.get();
        if (i2 != 1) {
            m10278b("state", "ProxyServer is not running, " + i2);
            return strArr[0];
        }
        List<String> m10361a = C1912a.m10361a(strArr);
        if (m10361a == null) {
            m10278b("url", "url not start with http/https");
            return strArr[0];
        }
        String m10339a = C1908i.m10339a(str, z2 ? str : C1934b.m10683a(str), m10361a);
        if (m10339a == null) {
            m10278b("url", "combine proxy url error");
            return strArr[0];
        }
        if (z) {
            str2 = DtbConstants.HTTPS + m10290i() + ":" + this.f5980b + "?f=1&" + m10339a;
        } else {
            str2 = DtbConstants.HTTPS + m10290i() + ":" + this.f5980b + "?" + m10339a;
        }
        return str2.replaceFirst(ApsMetricsDataMap.APSMETRICS_FIELD_SDK, "");
    }

    /* renamed from: d */
    public void m10297d() {
        if (this.f5990m.compareAndSet(false, true)) {
            Thread thread = new Thread(this.f5989l);
            thread.setName("csj_proxy_server");
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m10282e() {
        if (this.f5981c.compareAndSet(1, 2) || this.f5981c.compareAndSet(0, 2)) {
            C1912a.m10366a(this.f5979a);
            m10283f();
        }
    }

    /* renamed from: f */
    private void m10283f() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f5985h) {
            int size = this.f5985h.size();
            for (int i2 = 0; i2 < size; i2++) {
                SparseArray<Set<C1906g>> sparseArray = this.f5985h;
                Set<C1906g> set = sparseArray.get(sparseArray.keyAt(i2));
                if (set != null) {
                    arrayList.addAll(set);
                    set.clear();
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C1906g) it.next()).mo10173a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public boolean m10286g() {
        C2512g c2512g = new C2512g(new a(m10290i(), this.f5980b), 5, 1);
        C2511f.m13403c().submit(c2512g);
        m10288h();
        try {
            if (!((Boolean) c2512g.get()).booleanValue()) {
                Log.e("ProxyServer", "Ping error");
                m10278b("ping error", "");
                m10282e();
                return false;
            }
            C1935c.m10695b("ProxyServer", "pingTest: ");
            if (C1897e.f5959c) {
                C1935c.m10695b("ProxyServer", "Ping OK!");
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            m10278b("ping error", Log.getStackTraceString(th));
            m10282e();
            return false;
        }
    }

    /* compiled from: ProxyServer.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.f$a */
    private static final class a implements Callable<Boolean> {

        /* renamed from: a */
        private final String f5995a;

        /* renamed from: b */
        private final int f5996b;

        a(String str, int i2) {
            this.f5995a = str;
            this.f5996b = i2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Socket socket;
            Throwable th;
            try {
                C1935c.m10695b("ProxyServer", "call: ");
                socket = new Socket(this.f5995a, this.f5996b);
                try {
                    socket.setSoTimeout(2000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write("Ping\n".getBytes(C1912a.f6058a));
                    outputStream.flush();
                    if ("OK".equals(new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine())) {
                        return true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        C1935c.m10695b("ProxyServer", "call: " + th.getMessage());
                        C1904f.m10278b("ping error", Log.getStackTraceString(th));
                        C1912a.m10367a(socket);
                        return false;
                    } finally {
                        C1912a.m10367a(socket);
                    }
                }
            } catch (Throwable th3) {
                socket = null;
                th = th3;
            }
            C1912a.m10367a(socket);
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
    /* renamed from: h */
    private void m10288h() {
        Socket socket;
        ?? r0 = 0;
        r0 = 0;
        try {
            try {
                r0 = this.f5979a.accept();
                r0.setSoTimeout(2000);
                boolean equals = "Ping".equals(new BufferedReader(new InputStreamReader(r0.getInputStream())).readLine());
                socket = r0;
                if (equals) {
                    OutputStream outputStream = r0.getOutputStream();
                    outputStream.write("OK\n".getBytes(C1912a.f6058a));
                    outputStream.flush();
                    socket = r0;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                m10278b("ping error", Log.getStackTraceString(e2));
                socket = r0;
            }
            C1912a.m10367a(socket);
            r0 = "ProxyServer";
            C1935c.m10695b("ProxyServer", "answerPing: ");
        } catch (Throwable th) {
            C1912a.m10367a((Socket) r0);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public String m10290i() {
        return new String(Base64.decode("MTI3LjAuMC4x".getBytes(), 0));
    }
}
