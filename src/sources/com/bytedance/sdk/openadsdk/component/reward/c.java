package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.Map;

/* compiled from: FakeVideoController.java */
/* loaded from: classes2.dex */
public class c implements com.bykv.vk.openvk.component.video.api.d.c {

    /* renamed from: a, reason: collision with root package name */
    private final a f5454a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5455b = true;

    /* renamed from: c, reason: collision with root package name */
    private long f5456c = 0;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5457d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5458e;

    /* renamed from: f, reason: collision with root package name */
    private final q f5459f;

    /* renamed from: g, reason: collision with root package name */
    private final com.bykv.vk.openvk.component.video.api.b.a f5460g;

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(c.b bVar) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(c.d dVar) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(Map<String, Object> map) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void b(com.bykv.vk.openvk.component.video.api.c.c cVar) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void c(long j2) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void d(boolean z) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void e(boolean z) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public long f() {
        return 0L;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public int g() {
        return 0;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean k() {
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public com.bykv.vk.openvk.component.video.api.d.b m() {
        return null;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean p() {
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean q() {
        return false;
    }

    public c(q qVar, com.bytedance.sdk.openadsdk.b.g gVar) {
        com.bykv.vk.openvk.component.video.api.b.a aVar = new com.bykv.vk.openvk.component.video.api.b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.1
        };
        this.f5460g = aVar;
        this.f5459f = qVar;
        com.bykv.vk.openvk.component.video.api.c.b K = qVar.K();
        long j2 = 10;
        long f2 = K != null ? (long) K.f() : 10L;
        if (f2 <= 0) {
            K.a(10L);
        } else {
            j2 = f2;
        }
        this.f5454a = new a(j2 * 1000, aVar, gVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a() {
        this.f5454a.j();
        o.a aVar = new o.a();
        aVar.a(e());
        aVar.c(h());
        aVar.b(f());
        com.bytedance.sdk.openadsdk.b.d.a.a.a(this.f5460g, aVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void b() {
        this.f5454a.i();
        o.a aVar = new o.a();
        aVar.a(e());
        aVar.c(h());
        aVar.b(f());
        com.bytedance.sdk.openadsdk.b.d.a.a.b(this.f5460g, aVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void c() {
        this.f5454a.k();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(boolean z, int i2) {
        c();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void d() {
        c();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean a(com.bykv.vk.openvk.component.video.api.c.c cVar) {
        this.f5457d = cVar.h();
        if (cVar.g() > 0) {
            this.f5454a.a(cVar.g());
        }
        com.bytedance.sdk.openadsdk.b.d.a.a.a(this.f5459f, this.f5460g, cVar);
        this.f5454a.i();
        return true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public long e() {
        return this.f5454a.o();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(long j2) {
        this.f5454a.a(j2);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(boolean z) {
        this.f5455b = z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public long h() {
        return this.f5454a.n();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public long i() {
        return e();
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public int j() {
        return com.bykv.vk.openvk.component.video.a.e.a.a(this.f5454a.f5467f, this.f5454a.f5462a);
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void b(long j2) {
        this.f5456c = j2;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public com.bykv.vk.openvk.component.video.api.a l() {
        return this.f5454a;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean n() {
        return this.f5457d;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void b(boolean z) {
        this.f5457d = z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public boolean o() {
        return this.f5458e;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void c(boolean z) {
        this.f5458e = z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.d.c
    public void a(c.a aVar) {
        this.f5454a.a(aVar);
    }

    public com.bykv.vk.openvk.component.video.api.b.a r() {
        return this.f5460g;
    }

    /* compiled from: FakeVideoController.java */
    private static class a implements com.bykv.vk.openvk.component.video.api.a {

        /* renamed from: a, reason: collision with root package name */
        private final long f5462a;

        /* renamed from: b, reason: collision with root package name */
        private long f5463b;

        /* renamed from: c, reason: collision with root package name */
        private int f5464c = 0;

        /* renamed from: d, reason: collision with root package name */
        private CountDownTimer f5465d;

        /* renamed from: e, reason: collision with root package name */
        private c.a f5466e;

        /* renamed from: f, reason: collision with root package name */
        private long f5467f;

        /* renamed from: g, reason: collision with root package name */
        private final com.bykv.vk.openvk.component.video.api.b.a f5468g;

        /* renamed from: h, reason: collision with root package name */
        private final com.bytedance.sdk.openadsdk.b.g f5469h;

        @Override // com.bykv.vk.openvk.component.video.api.a
        public boolean a() {
            return false;
        }

        @Override // com.bykv.vk.openvk.component.video.api.a
        public boolean b() {
            return false;
        }

        @Override // com.bykv.vk.openvk.component.video.api.a
        public boolean c() {
            return false;
        }

        @Override // com.bykv.vk.openvk.component.video.api.a
        public int d() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.component.video.api.a
        public int e() {
            return 0;
        }

        public long l() {
            return 0L;
        }

        public int m() {
            return 0;
        }

        public a(long j2, com.bykv.vk.openvk.component.video.api.b.a aVar, com.bytedance.sdk.openadsdk.b.g gVar) {
            this.f5462a = j2;
            this.f5468g = aVar;
            this.f5469h = gVar;
        }

        public void i() {
            if (this.f5464c == 1) {
                return;
            }
            this.f5464c = 1;
            final long n2 = n();
            final long j2 = n2 - this.f5463b;
            CountDownTimer countDownTimer = new CountDownTimer(j2, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.c.a.1
                @Override // android.os.CountDownTimer
                public void onTick(long j3) {
                    long j4 = (j2 - j3) + a.this.f5463b;
                    a.this.f5467f = j4;
                    if (a.this.f5466e != null) {
                        a.this.f5466e.a(j4, n2);
                    }
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    a.this.f5464c = 4;
                    if (a.this.f5466e != null) {
                        a.this.f5466e.a(a.this.o(), 100);
                    }
                    o.a aVar = new o.a();
                    aVar.a(n2);
                    aVar.c(n2);
                    aVar.b(a.this.l());
                    aVar.d(a.this.m());
                    com.bytedance.sdk.openadsdk.b.d.a.a.b(a.this.f5468g, aVar, a.this.f5469h);
                }
            };
            this.f5465d = countDownTimer;
            countDownTimer.start();
        }

        public void j() {
            this.f5464c = 2;
            this.f5463b = this.f5467f;
            CountDownTimer countDownTimer = this.f5465d;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.f5465d = null;
            }
        }

        public void k() {
            this.f5464c = 0;
            CountDownTimer countDownTimer = this.f5465d;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.f5465d = null;
            }
            if (this.f5466e != null) {
                this.f5466e = null;
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.a
        public boolean f() {
            return this.f5464c == 1;
        }

        @Override // com.bykv.vk.openvk.component.video.api.a
        public boolean g() {
            return this.f5464c == 2;
        }

        @Override // com.bykv.vk.openvk.component.video.api.a
        public boolean h() {
            return this.f5464c == 0;
        }

        public long n() {
            return this.f5462a;
        }

        public long o() {
            return this.f5467f;
        }

        public void a(long j2) {
            this.f5463b = j2;
        }

        public void a(c.a aVar) {
            this.f5466e = aVar;
        }
    }
}
