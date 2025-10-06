package com.bykv.vk.openvk.component.video.a.b;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.a.b.h;
import com.bykv.vk.openvk.component.video.a.b.i;
import com.bykv.vk.openvk.component.video.a.b.l;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;

/* compiled from: DownloadTask.java */
/* loaded from: classes.dex */
class b extends com.bykv.vk.openvk.component.video.a.b.a {

    /* renamed from: m, reason: collision with root package name */
    final Object f1452m;

    /* renamed from: n, reason: collision with root package name */
    final Object f1453n;

    /* renamed from: o, reason: collision with root package name */
    private final int f1454o;

    /* renamed from: p, reason: collision with root package name */
    private final InterfaceC0093b f1455p;

    /* renamed from: q, reason: collision with root package name */
    private volatile h.a f1456q;

    /* renamed from: r, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.component.video.a.b.c.b f1457r;

    /* compiled from: DownloadTask.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.b$b, reason: collision with other inner class name */
    public interface InterfaceC0093b {
        void a(b bVar);
    }

    b(a aVar) {
        super(aVar.f1461d, aVar.f1462e);
        this.f1454o = aVar.f1464g;
        this.f1455p = aVar.f1466i;
        this.f1452m = this;
        this.f1421g = aVar.f1458a;
        this.f1422h = aVar.f1459b;
        this.f1420f = aVar.f1463f;
        this.f1424j = aVar.f1460c;
        this.f1423i = aVar.f1465h;
        this.f1453n = aVar.f1467j;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1415a.a(this.f1422h);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            j();
        } catch (Throwable unused) {
        }
        this.f1418d.set(SystemClock.elapsedRealtime() - elapsedRealtime);
        this.f1415a.b(this.f1422h);
        InterfaceC0093b interfaceC0093b = this.f1455p;
        if (interfaceC0093b != null) {
            interfaceC0093b.a(this);
        }
    }

    h.a h() {
        return this.f1456q;
    }

    com.bykv.vk.openvk.component.video.a.b.c.b i() {
        return this.f1457r;
    }

    private boolean j() throws com.bykv.vk.openvk.component.video.a.b.c.a {
        while (this.f1424j.a()) {
            e();
            l.a b2 = this.f1424j.b();
            try {
                a(b2);
                return true;
            } catch (com.bykv.vk.openvk.component.video.a.b.c.b e2) {
                this.f1457r = e2;
                return false;
            } catch (com.bykv.vk.openvk.component.video.a.b.c.c e3) {
                b2.a();
                a(Boolean.valueOf(g()), this.f1421g, e3);
            } catch (h.a e4) {
                this.f1456q = e4;
                a(Boolean.valueOf(g()), this.f1421g, e4);
                return false;
            } catch (IOException e5) {
                if (e5 instanceof SocketTimeoutException) {
                    b2.b();
                }
                if (!b()) {
                    a(Boolean.valueOf(g()), this.f1421g, e5);
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c0, code lost:
    
        c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c5, code lost:
    
        if (com.bykv.vk.openvk.component.video.a.b.e.f1516c == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c7, code lost:
    
        android.util.Log.i("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ce, code lost:
    
        com.bykv.vk.openvk.component.video.a.c.a.a(r11.d());
        r4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d8, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e0 A[Catch: all -> 0x0204, TRY_ENTER, TryCatch #0 {all -> 0x0204, blocks: (B:25:0x008b, B:29:0x009d, B:31:0x00a3, B:33:0x00a9, B:35:0x00ad, B:37:0x00b1, B:38:0x00d6, B:39:0x010d, B:40:0x010e, B:43:0x0123, B:46:0x0132, B:105:0x0121, B:106:0x01e0, B:107:0x0203), top: B:24:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3 A[Catch: all -> 0x0204, TryCatch #0 {all -> 0x0204, blocks: (B:25:0x008b, B:29:0x009d, B:31:0x00a3, B:33:0x00a9, B:35:0x00ad, B:37:0x00b1, B:38:0x00d6, B:39:0x010d, B:40:0x010e, B:43:0x0123, B:46:0x0132, B:105:0x0121, B:106:0x01e0, B:107:0x0203), top: B:24:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.bykv.vk.openvk.component.video.a.b.l.a r17) throws java.io.IOException, com.bykv.vk.openvk.component.video.a.b.h.a, com.bykv.vk.openvk.component.video.a.b.c.a, com.bykv.vk.openvk.component.video.a.b.c.b {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.component.video.a.b.b.a(com.bykv.vk.openvk.component.video.a.b.l$a):void");
    }

    /* compiled from: DownloadTask.java */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        String f1458a;

        /* renamed from: b, reason: collision with root package name */
        String f1459b;

        /* renamed from: c, reason: collision with root package name */
        l f1460c;

        /* renamed from: d, reason: collision with root package name */
        com.bykv.vk.openvk.component.video.a.b.a.a f1461d;

        /* renamed from: e, reason: collision with root package name */
        com.bykv.vk.openvk.component.video.a.b.b.c f1462e;

        /* renamed from: f, reason: collision with root package name */
        List<i.b> f1463f;

        /* renamed from: g, reason: collision with root package name */
        int f1464g;

        /* renamed from: h, reason: collision with root package name */
        i f1465h;

        /* renamed from: i, reason: collision with root package name */
        InterfaceC0093b f1466i;

        /* renamed from: j, reason: collision with root package name */
        Object f1467j;

        a() {
        }

        a a(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("rawKey == null");
            }
            this.f1458a = str;
            return this;
        }

        a b(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("key == null");
            }
            this.f1459b = str;
            return this;
        }

        a a(l lVar) {
            if (lVar == null) {
                throw new IllegalArgumentException("urls is empty");
            }
            this.f1460c = lVar;
            return this;
        }

        a a(com.bykv.vk.openvk.component.video.a.b.a.a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("cache == null");
            }
            this.f1461d = aVar;
            return this;
        }

        a a(com.bykv.vk.openvk.component.video.a.b.b.c cVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.f1462e = cVar;
            return this;
        }

        a a(List<i.b> list) {
            this.f1463f = list;
            return this;
        }

        a a(int i2) {
            this.f1464g = i2;
            return this;
        }

        a a(InterfaceC0093b interfaceC0093b) {
            this.f1466i = interfaceC0093b;
            return this;
        }

        a a(i iVar) {
            this.f1465h = iVar;
            return this;
        }

        a a(Object obj) {
            this.f1467j = obj;
            return this;
        }

        b a() {
            if (this.f1461d == null || this.f1462e == null || TextUtils.isEmpty(this.f1458a) || TextUtils.isEmpty(this.f1459b) || this.f1460c == null) {
                throw new IllegalArgumentException();
            }
            return new b(this);
        }
    }
}
