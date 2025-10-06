package com.bykv.p106vk.openvk.component.video.p107a.p111b.p117f;

import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1895d;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1897e;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1904f;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.C1884c;
import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import com.bytedance.sdk.component.utils.C2528l;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: VideoCachePreloader.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.f.a */
/* loaded from: classes.dex */
public class C1905a {

    /* renamed from: a */
    public static final boolean f5997a = C1935c.m10701c();

    /* renamed from: b */
    private HashMap<String, Boolean> f5998b;

    /* renamed from: c */
    private a f5999c;

    private C1905a() {
        this.f5998b = new HashMap<>();
        m10305b();
    }

    /* renamed from: a */
    public static C1905a m10301a() {
        return b.f6012a;
    }

    /* compiled from: VideoCachePreloader.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.f.a$b */
    private static class b {

        /* renamed from: a */
        private static final C1905a f6012a = new C1905a();
    }

    /* renamed from: b */
    public boolean m10305b() {
        if (this.f5999c != null) {
            return true;
        }
        C1884c m10302c = m10302c();
        if (m10302c == null) {
            return false;
        }
        C1897e.m10253a(true);
        C1897e.m10255b(true);
        C1897e.m10251a(1);
        C1904f.m10274a().m10297d();
        try {
            a aVar = new a();
            this.f5999c = aVar;
            aVar.setName("csj_video_cache_preloader");
            this.f5999c.start();
            C1897e.m10252a(m10302c, C1924c.m10523a());
            C1895d.m10235c().m10238a(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            C1895d.m10235c().m10237a(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m10303a(C1927c c1927c) {
        if (!m10305b()) {
            return false;
        }
        this.f5999c.m10313a(c1927c);
        return true;
    }

    /* renamed from: b */
    public String m10304b(C1927c c1927c) {
        if (c1927c == null) {
            return null;
        }
        boolean z = !TextUtils.isEmpty(c1927c.m10606n());
        return C1904f.m10274a().m10291a(false, z, z ? c1927c.m10606n() : c1927c.m10605m(), c1927c.m10605m());
    }

    /* renamed from: c */
    private static C1884c m10302c() {
        C1884c c1884c;
        File file = new File(C1924c.m10523a().getCacheDir(), "proxy_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        C1884c c1884c2 = null;
        try {
            c1884c = new C1884c(file);
        } catch (IOException e2) {
            e = e2;
        }
        try {
            c1884c.m10197a(104857600L);
            return c1884c;
        } catch (IOException e3) {
            e = e3;
            c1884c2 = c1884c;
            e.printStackTrace();
            return c1884c2;
        }
    }

    /* compiled from: VideoCachePreloader.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.f.a$a */
    class a extends Thread {

        /* renamed from: d */
        private final Queue<C9429a> f6003d = new ArrayBlockingQueue(10);

        /* renamed from: b */
        private Queue<C9429a> f6001b = new LinkedBlockingQueue();

        /* renamed from: c */
        private boolean f6002c = true;

        /* renamed from: e */
        private Queue<C9429a> f6004e = new LinkedBlockingQueue();

        /* renamed from: a */
        private void m10307a() {
        }

        /* renamed from: b */
        private void m10309b() {
        }

        public a() {
        }

        /* renamed from: a */
        private C9429a m10306a(int i2, C1927c c1927c) {
            m10309b();
            C2528l.m13477b("VideoCachePreloader", "pool: " + this.f6003d.size());
            C9429a poll = this.f6003d.poll();
            if (poll == null) {
                poll = new C9429a();
            }
            poll.f6005a = i2;
            poll.f6010f = c1927c;
            return poll;
        }

        /* renamed from: a */
        private void m10308a(C9429a c9429a) {
            m10307a();
            c9429a.f6007c = null;
            c9429a.f6006b = null;
            c9429a.f6005a = -1;
            c9429a.f6010f = null;
            this.f6003d.offer(c9429a);
        }

        /* renamed from: b */
        private synchronized void m10310b(C9429a c9429a) {
            m10309b();
            this.f6004e.add(c9429a);
            notify();
        }

        /* renamed from: c */
        private void m10312c(C9429a c9429a) {
            m10307a();
            if (c9429a == null) {
                return;
            }
            this.f6001b.offer(c9429a);
            notify();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f6002c) {
                synchronized (this) {
                    if (!this.f6004e.isEmpty()) {
                        m10311c();
                    }
                    while (!this.f6001b.isEmpty()) {
                        C9429a poll = this.f6001b.poll();
                        if (poll != null) {
                            int i2 = poll.f6005a;
                            if (i2 != 0) {
                                if (i2 == 1) {
                                    C1895d.m10235c().m10241a(poll.f6006b);
                                } else if (i2 == 2) {
                                    C1895d.m10235c().m10247d();
                                } else if (i2 == 3) {
                                    C1895d.m10235c().m10247d();
                                    if (C1897e.m10256c() != null) {
                                        C1897e.m10256c().m10186a();
                                    }
                                    if (C1897e.m10254b() != null) {
                                        C1897e.m10254b().m10196a();
                                    }
                                } else if (i2 == 4) {
                                    C1895d.m10235c().m10247d();
                                    this.f6002c = false;
                                }
                            } else if (poll.f6007c != null && poll.f6007c.length > 0) {
                                ArrayList arrayList = new ArrayList();
                                for (String str : poll.f6007c) {
                                    if (C1912a.m10368a(str)) {
                                        arrayList.add(str);
                                    }
                                }
                                C1895d.m10235c().m10244a(false, !TextUtils.isEmpty(poll.f6009e), poll.f6008d, poll.f6006b, (String[]) arrayList.toArray(new String[arrayList.size()]));
                            }
                            m10308a(poll);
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

        /* renamed from: c */
        private void m10311c() {
            m10307a();
            while (true) {
                C9429a poll = this.f6004e.poll();
                if (poll == null) {
                    return;
                }
                poll.f6006b = poll.f6010f.m10605m();
                poll.f6007c = new String[]{poll.f6010f.m10605m()};
                int m10578a = poll.f6010f.m10578a();
                if (m10578a <= 0) {
                    m10578a = poll.f6010f.m10587c();
                }
                poll.f6008d = m10578a;
                poll.f6009e = poll.f6010f.m10606n();
                if (!TextUtils.isEmpty(poll.f6010f.m10606n())) {
                    poll.f6006b = poll.f6010f.m10606n();
                }
                poll.f6010f = null;
                m10312c(poll);
            }
        }

        /* renamed from: a */
        public void m10313a(C1927c c1927c) {
            m10310b(m10306a(0, c1927c));
        }

        /* compiled from: VideoCachePreloader.java */
        /* renamed from: com.bykv.vk.openvk.component.video.a.b.f.a$a$a, reason: collision with other inner class name */
        private class C9429a {

            /* renamed from: a */
            public int f6005a;

            /* renamed from: b */
            public String f6006b;

            /* renamed from: c */
            public String[] f6007c;

            /* renamed from: d */
            public int f6008d;

            /* renamed from: e */
            public String f6009e;

            /* renamed from: f */
            public C1927c f6010f;

            public C9429a() {
            }
        }
    }
}
