package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1907h;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1908i;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1911l;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p112a.AbstractC1882a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b.C1888c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1891a;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1892b;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1893c;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;

/* compiled from: DownloadTask.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.b */
/* loaded from: classes.dex */
class C1885b extends AbstractC1881a {

    /* renamed from: m */
    final Object f5895m;

    /* renamed from: n */
    final Object f5896n;

    /* renamed from: o */
    private final int f5897o;

    /* renamed from: p */
    private final b f5898p;

    /* renamed from: q */
    private volatile C1907h.a f5899q;

    /* renamed from: r */
    private volatile C1892b f5900r;

    /* compiled from: DownloadTask.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.b$b */
    public interface b {
        /* renamed from: a */
        void mo10220a(C1885b c1885b);
    }

    C1885b(a aVar) {
        super(aVar.f5904d, aVar.f5905e);
        this.f5897o = aVar.f5907g;
        this.f5898p = aVar.f5909i;
        this.f5895m = this;
        this.f5864g = aVar.f5901a;
        this.f5865h = aVar.f5902b;
        this.f5863f = aVar.f5906f;
        this.f5867j = aVar.f5903c;
        this.f5866i = aVar.f5908h;
        this.f5896n = aVar.f5910j;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5858a.mo10182a(this.f5865h);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            m10206j();
        } catch (Throwable unused) {
        }
        this.f5861d.set(SystemClock.elapsedRealtime() - elapsedRealtime);
        this.f5858a.mo10183b(this.f5865h);
        b bVar = this.f5898p;
        if (bVar != null) {
            bVar.mo10220a(this);
        }
    }

    /* renamed from: h */
    C1907h.a m10207h() {
        return this.f5899q;
    }

    /* renamed from: i */
    C1892b m10208i() {
        return this.f5900r;
    }

    /* renamed from: j */
    private boolean m10206j() throws C1891a {
        while (this.f5867j.m10347a()) {
            m10179e();
            C1911l.a m10348b = this.f5867j.m10348b();
            try {
                m10205a(m10348b);
                return true;
            } catch (C1892b e2) {
                this.f5900r = e2;
                return false;
            } catch (C1893c e3) {
                m10348b.m10349a();
                m10175a(Boolean.valueOf(m10181g()), this.f5864g, e3);
            } catch (C1907h.a e4) {
                this.f5899q = e4;
                m10175a(Boolean.valueOf(m10181g()), this.f5864g, e4);
                return false;
            } catch (IOException e5) {
                if (e5 instanceof SocketTimeoutException) {
                    m10348b.m10350b();
                }
                if (!m10176b()) {
                    m10175a(Boolean.valueOf(m10181g()), this.f5864g, e5);
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c0, code lost:
    
        m10177c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c5, code lost:
    
        if (com.bykv.p106vk.openvk.component.video.p107a.p111b.C1897e.f5959c == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c7, code lost:
    
        android.util.Log.i("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ce, code lost:
    
        com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a.m10363a(r11.mo10264d());
        r4.m10335a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d8, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e0 A[Catch: all -> 0x0204, TRY_ENTER, TryCatch #0 {all -> 0x0204, blocks: (B:25:0x008b, B:29:0x009d, B:31:0x00a3, B:33:0x00a9, B:35:0x00ad, B:37:0x00b1, B:38:0x00d6, B:39:0x010d, B:40:0x010e, B:43:0x0123, B:46:0x0132, B:105:0x0121, B:106:0x01e0, B:107:0x0203), top: B:24:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3 A[Catch: all -> 0x0204, TryCatch #0 {all -> 0x0204, blocks: (B:25:0x008b, B:29:0x009d, B:31:0x00a3, B:33:0x00a9, B:35:0x00ad, B:37:0x00b1, B:38:0x00d6, B:39:0x010d, B:40:0x010e, B:43:0x0123, B:46:0x0132, B:105:0x0121, B:106:0x01e0, B:107:0x0203), top: B:24:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0214  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m10205a(com.bykv.p106vk.openvk.component.video.p107a.p111b.C1911l.a r17) throws java.io.IOException, com.bykv.p106vk.openvk.component.video.p107a.p111b.C1907h.a, com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1891a, com.bykv.p106vk.openvk.component.video.p107a.p111b.p114c.C1892b {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.component.video.p107a.p111b.C1885b.m10205a(com.bykv.vk.openvk.component.video.a.b.l$a):void");
    }

    /* compiled from: DownloadTask.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.b$a */
    static final class a {

        /* renamed from: a */
        String f5901a;

        /* renamed from: b */
        String f5902b;

        /* renamed from: c */
        C1911l f5903c;

        /* renamed from: d */
        AbstractC1882a f5904d;

        /* renamed from: e */
        C1888c f5905e;

        /* renamed from: f */
        List<C1908i.b> f5906f;

        /* renamed from: g */
        int f5907g;

        /* renamed from: h */
        C1908i f5908h;

        /* renamed from: i */
        b f5909i;

        /* renamed from: j */
        Object f5910j;

        a() {
        }

        /* renamed from: a */
        a m10216a(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("rawKey == null");
            }
            this.f5901a = str;
            return this;
        }

        /* renamed from: b */
        a m10219b(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("key == null");
            }
            this.f5902b = str;
            return this;
        }

        /* renamed from: a */
        a m10214a(C1911l c1911l) {
            if (c1911l == null) {
                throw new IllegalArgumentException("urls is empty");
            }
            this.f5903c = c1911l;
            return this;
        }

        /* renamed from: a */
        a m10210a(AbstractC1882a abstractC1882a) {
            if (abstractC1882a == null) {
                throw new IllegalArgumentException("cache == null");
            }
            this.f5904d = abstractC1882a;
            return this;
        }

        /* renamed from: a */
        a m10212a(C1888c c1888c) {
            if (c1888c == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.f5905e = c1888c;
            return this;
        }

        /* renamed from: a */
        a m10217a(List<C1908i.b> list) {
            this.f5906f = list;
            return this;
        }

        /* renamed from: a */
        a m10209a(int i2) {
            this.f5907g = i2;
            return this;
        }

        /* renamed from: a */
        a m10211a(b bVar) {
            this.f5909i = bVar;
            return this;
        }

        /* renamed from: a */
        a m10213a(C1908i c1908i) {
            this.f5908h = c1908i;
            return this;
        }

        /* renamed from: a */
        a m10215a(Object obj) {
            this.f5910j = obj;
            return this;
        }

        /* renamed from: a */
        C1885b m10218a() {
            if (this.f5904d == null || this.f5905e == null || TextUtils.isEmpty(this.f5901a) || TextUtils.isEmpty(this.f5902b) || this.f5903c == null) {
                throw new IllegalArgumentException();
            }
            return new C1885b(this);
        }
    }
}
