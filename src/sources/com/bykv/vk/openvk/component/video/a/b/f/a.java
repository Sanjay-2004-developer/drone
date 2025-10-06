package com.bykv.vk.openvk.component.video.a.b.f;

import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.bykv.vk.openvk.component.video.a.b.d;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bykv.vk.openvk.component.video.a.b.f;
import com.bykv.vk.openvk.component.video.api.f.c;
import com.bytedance.sdk.component.utils.l;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: VideoCachePreloader.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f1554a = c.c();

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, Boolean> f1555b;

    /* renamed from: c, reason: collision with root package name */
    private C0094a f1556c;

    private a() {
        this.f1555b = new HashMap<>();
        b();
    }

    public static a a() {
        return b.f1569a;
    }

    /* compiled from: VideoCachePreloader.java */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final a f1569a = new a();
    }

    public boolean b() {
        if (this.f1556c != null) {
            return true;
        }
        com.bykv.vk.openvk.component.video.a.b.a.c c2 = c();
        if (c2 == null) {
            return false;
        }
        e.a(true);
        e.b(true);
        e.a(1);
        f.a().d();
        try {
            C0094a c0094a = new C0094a();
            this.f1556c = c0094a;
            c0094a.setName("csj_video_cache_preloader");
            this.f1556c.start();
            e.a(c2, com.bykv.vk.openvk.component.video.api.c.a());
            d.c().a(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            d.c().a(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean a(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        if (!b()) {
            return false;
        }
        this.f1556c.a(cVar);
        return true;
    }

    public String b(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        if (cVar == null) {
            return null;
        }
        boolean z = !TextUtils.isEmpty(cVar.n());
        return f.a().a(false, z, z ? cVar.n() : cVar.m(), cVar.m());
    }

    private static com.bykv.vk.openvk.component.video.a.b.a.c c() {
        com.bykv.vk.openvk.component.video.a.b.a.c cVar;
        File file = new File(com.bykv.vk.openvk.component.video.api.c.a().getCacheDir(), "proxy_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        com.bykv.vk.openvk.component.video.a.b.a.c cVar2 = null;
        try {
            cVar = new com.bykv.vk.openvk.component.video.a.b.a.c(file);
        } catch (IOException e2) {
            e = e2;
        }
        try {
            cVar.a(104857600L);
            return cVar;
        } catch (IOException e3) {
            e = e3;
            cVar2 = cVar;
            e.printStackTrace();
            return cVar2;
        }
    }

    /* compiled from: VideoCachePreloader.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.f.a$a, reason: collision with other inner class name */
    class C0094a extends Thread {

        /* renamed from: d, reason: collision with root package name */
        private final Queue<C0095a> f1560d = new ArrayBlockingQueue(10);

        /* renamed from: b, reason: collision with root package name */
        private Queue<C0095a> f1558b = new LinkedBlockingQueue();

        /* renamed from: c, reason: collision with root package name */
        private boolean f1559c = true;

        /* renamed from: e, reason: collision with root package name */
        private Queue<C0095a> f1561e = new LinkedBlockingQueue();

        private void a() {
        }

        private void b() {
        }

        public C0094a() {
        }

        private C0095a a(int i2, com.bykv.vk.openvk.component.video.api.c.c cVar) {
            b();
            l.b("VideoCachePreloader", "pool: " + this.f1560d.size());
            C0095a poll = this.f1560d.poll();
            if (poll == null) {
                poll = new C0095a();
            }
            poll.f1562a = i2;
            poll.f1567f = cVar;
            return poll;
        }

        private void a(C0095a c0095a) {
            a();
            c0095a.f1564c = null;
            c0095a.f1563b = null;
            c0095a.f1562a = -1;
            c0095a.f1567f = null;
            this.f1560d.offer(c0095a);
        }

        private synchronized void b(C0095a c0095a) {
            b();
            this.f1561e.add(c0095a);
            notify();
        }

        private void c(C0095a c0095a) {
            a();
            if (c0095a == null) {
                return;
            }
            this.f1558b.offer(c0095a);
            notify();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f1559c) {
                synchronized (this) {
                    if (!this.f1561e.isEmpty()) {
                        c();
                    }
                    while (!this.f1558b.isEmpty()) {
                        C0095a poll = this.f1558b.poll();
                        if (poll != null) {
                            int i2 = poll.f1562a;
                            if (i2 != 0) {
                                if (i2 == 1) {
                                    d.c().a(poll.f1563b);
                                } else if (i2 == 2) {
                                    d.c().d();
                                } else if (i2 == 3) {
                                    d.c().d();
                                    if (e.c() != null) {
                                        e.c().a();
                                    }
                                    if (e.b() != null) {
                                        e.b().a();
                                    }
                                } else if (i2 == 4) {
                                    d.c().d();
                                    this.f1559c = false;
                                }
                            } else if (poll.f1564c != null && poll.f1564c.length > 0) {
                                ArrayList arrayList = new ArrayList();
                                for (String str : poll.f1564c) {
                                    if (com.bykv.vk.openvk.component.video.a.c.a.a(str)) {
                                        arrayList.add(str);
                                    }
                                }
                                d.c().a(false, !TextUtils.isEmpty(poll.f1566e), poll.f1565d, poll.f1563b, (String[]) arrayList.toArray(new String[arrayList.size()]));
                            }
                            a(poll);
                        }
                    }
                    try {
                        wait();
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }

        private void c() {
            a();
            while (true) {
                C0095a poll = this.f1561e.poll();
                if (poll == null) {
                    return;
                }
                poll.f1563b = poll.f1567f.m();
                poll.f1564c = new String[]{poll.f1567f.m()};
                int a2 = poll.f1567f.a();
                if (a2 <= 0) {
                    a2 = poll.f1567f.c();
                }
                poll.f1565d = a2;
                poll.f1566e = poll.f1567f.n();
                if (!TextUtils.isEmpty(poll.f1567f.n())) {
                    poll.f1563b = poll.f1567f.n();
                }
                poll.f1567f = null;
                c(poll);
            }
        }

        public void a(com.bykv.vk.openvk.component.video.api.c.c cVar) {
            b(a(0, cVar));
        }

        /* compiled from: VideoCachePreloader.java */
        /* renamed from: com.bykv.vk.openvk.component.video.a.b.f.a$a$a, reason: collision with other inner class name */
        private class C0095a {

            /* renamed from: a, reason: collision with root package name */
            public int f1562a;

            /* renamed from: b, reason: collision with root package name */
            public String f1563b;

            /* renamed from: c, reason: collision with root package name */
            public String[] f1564c;

            /* renamed from: d, reason: collision with root package name */
            public int f1565d;

            /* renamed from: e, reason: collision with root package name */
            public String f1566e;

            /* renamed from: f, reason: collision with root package name */
            public com.bykv.vk.openvk.component.video.api.c.c f1567f;

            public C0095a() {
            }
        }
    }
}
