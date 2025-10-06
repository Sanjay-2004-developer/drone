package com.bykv.p106vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.preload.geckox.net.INetWork;
import com.bykv.p106vk.openvk.preload.geckox.p139a.p140a.C2023a;
import com.bykv.p106vk.openvk.preload.geckox.p157j.InterfaceC2084a;
import com.bykv.p106vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2093a;
import java.io.File;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: GeckoConfig.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.b */
/* loaded from: classes.dex */
public class C2031b {

    /* renamed from: s */
    private static ThreadPoolExecutor f6596s;

    /* renamed from: a */
    public final Context f6597a;

    /* renamed from: b */
    public final Executor f6598b;

    /* renamed from: c */
    final Executor f6599c;

    /* renamed from: d */
    final InterfaceC2084a f6600d;

    /* renamed from: e */
    public final IStatisticMonitor f6601e;

    /* renamed from: f */
    public final INetWork f6602f;

    /* renamed from: g */
    public final List<String> f6603g;

    /* renamed from: h */
    public final List<String> f6604h;

    /* renamed from: i */
    final C2023a f6605i;

    /* renamed from: j */
    public final Long f6606j;

    /* renamed from: k */
    public final String f6607k;

    /* renamed from: l */
    public final String f6608l;

    /* renamed from: m */
    public final String f6609m;

    /* renamed from: n */
    public final String f6610n;

    /* renamed from: o */
    public final String f6611o;

    /* renamed from: p */
    public final File f6612p;

    /* renamed from: q */
    public final boolean f6613q;

    /* renamed from: r */
    public JSONObject f6614r;

    /* synthetic */ C2031b(a aVar, byte b2) {
        this(aVar);
    }

    private C2031b(a aVar) {
        Context context = aVar.f6620d;
        this.f6597a = context;
        if (context == null) {
            throw new IllegalArgumentException("context == null");
        }
        List<String> list = aVar.f6618b;
        this.f6603g = list;
        this.f6604h = aVar.f6619c;
        this.f6600d = aVar.f6623g;
        this.f6605i = aVar.f6626j;
        Long l2 = aVar.f6627k;
        this.f6606j = l2;
        if (TextUtils.isEmpty(aVar.f6628l)) {
            this.f6607k = C2093a.m11053a(context);
        } else {
            this.f6607k = aVar.f6628l;
        }
        String str = aVar.f6629m;
        this.f6608l = str;
        this.f6610n = aVar.f6632p;
        this.f6611o = aVar.f6633q;
        if (aVar.f6631o == null) {
            this.f6612p = new File(context.getFilesDir(), "gecko_offline_res_x");
        } else {
            this.f6612p = aVar.f6631o;
        }
        String str2 = aVar.f6630n;
        this.f6609m = str2;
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
        if (aVar.f6621e == null) {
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
            this.f6598b = threadPoolExecutor;
        } else {
            this.f6598b = aVar.f6621e;
        }
        if (aVar.f6622f == null) {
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
            this.f6599c = threadPoolExecutor2;
        } else {
            this.f6599c = aVar.f6622f;
        }
        this.f6602f = aVar.f6617a;
        this.f6601e = aVar.f6624h;
        this.f6613q = aVar.f6625i;
    }

    /* renamed from: a */
    public static ThreadPoolExecutor m10961a() {
        if (f6596s == null) {
            synchronized (C2031b.class) {
                if (f6596s == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    f6596s = threadPoolExecutor;
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f6596s;
    }

    /* renamed from: a */
    public static void m10962a(ThreadPoolExecutor threadPoolExecutor) {
        f6596s = threadPoolExecutor;
    }

    /* compiled from: GeckoConfig.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.b$a */
    public static class a {

        /* renamed from: a */
        INetWork f6617a;

        /* renamed from: b */
        List<String> f6618b;

        /* renamed from: c */
        List<String> f6619c;

        /* renamed from: d */
        Context f6620d;

        /* renamed from: e */
        Executor f6621e;

        /* renamed from: f */
        Executor f6622f;

        /* renamed from: g */
        InterfaceC2084a f6623g;

        /* renamed from: h */
        IStatisticMonitor f6624h;

        /* renamed from: i */
        boolean f6625i = true;

        /* renamed from: j */
        C2023a f6626j;

        /* renamed from: k */
        Long f6627k;

        /* renamed from: l */
        String f6628l;

        /* renamed from: m */
        String f6629m;

        /* renamed from: n */
        String f6630n;

        /* renamed from: o */
        File f6631o;

        /* renamed from: p */
        String f6632p;

        /* renamed from: q */
        String f6633q;

        public a(Context context) {
            this.f6620d = context.getApplicationContext();
        }
    }
}
