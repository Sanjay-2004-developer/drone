package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: GeckoConfig.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: s, reason: collision with root package name */
    private static ThreadPoolExecutor f2091s;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2092a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f2093b;

    /* renamed from: c, reason: collision with root package name */
    final Executor f2094c;

    /* renamed from: d, reason: collision with root package name */
    final com.bykv.vk.openvk.preload.geckox.j.a f2095d;

    /* renamed from: e, reason: collision with root package name */
    public final IStatisticMonitor f2096e;

    /* renamed from: f, reason: collision with root package name */
    public final INetWork f2097f;

    /* renamed from: g, reason: collision with root package name */
    public final List<String> f2098g;

    /* renamed from: h, reason: collision with root package name */
    public final List<String> f2099h;

    /* renamed from: i, reason: collision with root package name */
    final com.bykv.vk.openvk.preload.geckox.a.a.a f2100i;

    /* renamed from: j, reason: collision with root package name */
    public final Long f2101j;

    /* renamed from: k, reason: collision with root package name */
    public final String f2102k;

    /* renamed from: l, reason: collision with root package name */
    public final String f2103l;

    /* renamed from: m, reason: collision with root package name */
    public final String f2104m;

    /* renamed from: n, reason: collision with root package name */
    public final String f2105n;

    /* renamed from: o, reason: collision with root package name */
    public final String f2106o;

    /* renamed from: p, reason: collision with root package name */
    public final File f2107p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f2108q;

    /* renamed from: r, reason: collision with root package name */
    public JSONObject f2109r;

    /* synthetic */ b(a aVar, byte b2) {
        this(aVar);
    }

    private b(a aVar) {
        Context context = aVar.f2115d;
        this.f2092a = context;
        if (context == null) {
            throw new IllegalArgumentException("context == null");
        }
        List<String> list = aVar.f2113b;
        this.f2098g = list;
        this.f2099h = aVar.f2114c;
        this.f2095d = aVar.f2118g;
        this.f2100i = aVar.f2121j;
        Long l2 = aVar.f2122k;
        this.f2101j = l2;
        if (TextUtils.isEmpty(aVar.f2123l)) {
            this.f2102k = com.bykv.vk.openvk.preload.geckox.utils.a.a(context);
        } else {
            this.f2102k = aVar.f2123l;
        }
        String str = aVar.f2124m;
        this.f2103l = str;
        this.f2105n = aVar.f2127p;
        this.f2106o = aVar.f2128q;
        if (aVar.f2126o == null) {
            this.f2107p = new File(context.getFilesDir(), "gecko_offline_res_x");
        } else {
            this.f2107p = aVar.f2126o;
        }
        String str2 = aVar.f2125n;
        this.f2104m = str2;
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("host == null");
        }
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        if (l2 == null) {
            throw new IllegalArgumentException("appId == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("deviceId key empty");
        }
        if (aVar.f2116e == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.bykv.vk.openvk.preload.geckox.b.1
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName("csj_gecko_update");
                    thread.setPriority(3);
                    return thread;
                }
            });
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            this.f2093b = threadPoolExecutor;
        } else {
            this.f2093b = aVar.f2116e;
        }
        if (aVar.f2117f == null) {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.bykv.vk.openvk.preload.geckox.b.2
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName("csj_gecko_check_update");
                    thread.setPriority(3);
                    return thread;
                }
            });
            threadPoolExecutor2.allowCoreThreadTimeOut(true);
            this.f2094c = threadPoolExecutor2;
        } else {
            this.f2094c = aVar.f2117f;
        }
        this.f2097f = aVar.f2112a;
        this.f2096e = aVar.f2119h;
        this.f2108q = aVar.f2120i;
    }

    public static ThreadPoolExecutor a() {
        if (f2091s == null) {
            synchronized (b.class) {
                if (f2091s == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    f2091s = threadPoolExecutor;
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f2091s;
    }

    public static void a(ThreadPoolExecutor threadPoolExecutor) {
        f2091s = threadPoolExecutor;
    }

    /* compiled from: GeckoConfig.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        INetWork f2112a;

        /* renamed from: b, reason: collision with root package name */
        List<String> f2113b;

        /* renamed from: c, reason: collision with root package name */
        List<String> f2114c;

        /* renamed from: d, reason: collision with root package name */
        Context f2115d;

        /* renamed from: e, reason: collision with root package name */
        Executor f2116e;

        /* renamed from: f, reason: collision with root package name */
        Executor f2117f;

        /* renamed from: g, reason: collision with root package name */
        com.bykv.vk.openvk.preload.geckox.j.a f2118g;

        /* renamed from: h, reason: collision with root package name */
        IStatisticMonitor f2119h;

        /* renamed from: i, reason: collision with root package name */
        boolean f2120i = true;

        /* renamed from: j, reason: collision with root package name */
        com.bykv.vk.openvk.preload.geckox.a.a.a f2121j;

        /* renamed from: k, reason: collision with root package name */
        Long f2122k;

        /* renamed from: l, reason: collision with root package name */
        String f2123l;

        /* renamed from: m, reason: collision with root package name */
        String f2124m;

        /* renamed from: n, reason: collision with root package name */
        String f2125n;

        /* renamed from: o, reason: collision with root package name */
        File f2126o;

        /* renamed from: p, reason: collision with root package name */
        String f2127p;

        /* renamed from: q, reason: collision with root package name */
        String f2128q;

        public a(Context context) {
            this.f2115d = context.getApplicationContext();
        }
    }
}
