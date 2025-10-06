package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a;
import com.bykv.p106vk.openvk.component.video.api.p122b.InterfaceC1923a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bykv.p106vk.openvk.component.video.p107a.p120e.C1917a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p225d.p226a.C2711a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2726o;
import java.util.Map;

/* compiled from: FakeVideoController.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.c */
/* loaded from: classes2.dex */
public class C2808c implements InterfaceC1930c {

    /* renamed from: a */
    private final a f10385a;

    /* renamed from: b */
    private boolean f10386b = true;

    /* renamed from: c */
    private long f10387c = 0;

    /* renamed from: d */
    private boolean f10388d = false;

    /* renamed from: e */
    private boolean f10389e;

    /* renamed from: f */
    private final AbstractC2944q f10390f;

    /* renamed from: g */
    private final InterfaceC1923a f10391g;

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10638a(InterfaceC1930c.b bVar) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10639a(InterfaceC1930c.d dVar) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10640a(Map<String, Object> map) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: b */
    public void mo10646b(C1927c c1927c) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: c */
    public void mo10649c(long j2) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: d */
    public void mo10652d(boolean z) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: e */
    public void mo10654e(boolean z) {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: f */
    public long mo10655f() {
        return 0L;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: g */
    public int mo10656g() {
        return 0;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: k */
    public boolean mo10660k() {
        return false;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: m */
    public InterfaceC1929b mo10662m() {
        return null;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: p */
    public boolean mo10665p() {
        return false;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: q */
    public boolean mo10666q() {
        return false;
    }

    public C2808c(AbstractC2944q abstractC2944q, C2729g c2729g) {
        InterfaceC1923a interfaceC1923a = new InterfaceC1923a() { // from class: com.bytedance.sdk.openadsdk.component.reward.c.1
        };
        this.f10391g = interfaceC1923a;
        this.f10390f = abstractC2944q;
        C1926b mo16236K = abstractC2944q.mo16236K();
        long j2 = 10;
        long m10554f = mo16236K != null ? (long) mo16236K.m10554f() : 10L;
        if (m10554f <= 0) {
            mo16236K.m10538a(10L);
        } else {
            j2 = m10554f;
        }
        this.f10385a = new a(j2 * 1000, interfaceC1923a, c2729g);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10635a() {
        this.f10385a.m15150j();
        C2726o.a aVar = new C2726o.a();
        aVar.m14353a(mo10653e());
        aVar.m14361c(mo10657h());
        aVar.m14358b(mo10655f());
        C2711a.m14285a(this.f10391g, aVar);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: b */
    public void mo10644b() {
        this.f10385a.m15149i();
        C2726o.a aVar = new C2726o.a();
        aVar.m14353a(mo10653e());
        aVar.m14361c(mo10657h());
        aVar.m14358b(mo10655f());
        C2711a.m14295b(this.f10391g, aVar);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: c */
    public void mo10648c() {
        this.f10385a.m15151k();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10642a(boolean z, int i2) {
        mo10648c();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: d */
    public void mo10651d() {
        mo10648c();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public boolean mo10643a(C1927c c1927c) {
        this.f10388d = c1927c.m10600h();
        if (c1927c.m10598g() > 0) {
            this.f10385a.m15147a(c1927c.m10598g());
        }
        C2711a.m14292a(this.f10390f, this.f10391g, c1927c);
        this.f10385a.m15149i();
        return true;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: e */
    public long mo10653e() {
        return this.f10385a.m15155o();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10636a(long j2) {
        this.f10385a.m15147a(j2);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10641a(boolean z) {
        this.f10386b = z;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: h */
    public long mo10657h() {
        return this.f10385a.m15154n();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: i */
    public long mo10658i() {
        return mo10653e();
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: j */
    public int mo10659j() {
        return C1917a.m10499a(this.f10385a.f10398f, this.f10385a.f10393a);
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: b */
    public void mo10645b(long j2) {
        this.f10387c = j2;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: l */
    public InterfaceC1919a mo10661l() {
        return this.f10385a;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: n */
    public boolean mo10663n() {
        return this.f10388d;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: b */
    public void mo10647b(boolean z) {
        this.f10388d = z;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: o */
    public boolean mo10664o() {
        return this.f10389e;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: c */
    public void mo10650c(boolean z) {
        this.f10389e = z;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c
    /* renamed from: a */
    public void mo10637a(InterfaceC1930c.a aVar) {
        this.f10385a.m15148a(aVar);
    }

    /* renamed from: r */
    public InterfaceC1923a m15138r() {
        return this.f10391g;
    }

    /* compiled from: FakeVideoController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.c$a */
    private static class a implements InterfaceC1919a {

        /* renamed from: a */
        private final long f10393a;

        /* renamed from: b */
        private long f10394b;

        /* renamed from: c */
        private int f10395c = 0;

        /* renamed from: d */
        private CountDownTimer f10396d;

        /* renamed from: e */
        private InterfaceC1930c.a f10397e;

        /* renamed from: f */
        private long f10398f;

        /* renamed from: g */
        private final InterfaceC1923a f10399g;

        /* renamed from: h */
        private final C2729g f10400h;

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
        /* renamed from: a */
        public boolean mo10476a() {
            return false;
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
        /* renamed from: b */
        public boolean mo10479b() {
            return false;
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
        /* renamed from: c */
        public boolean mo10480c() {
            return false;
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
        /* renamed from: d */
        public int mo10481d() {
            return 0;
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
        /* renamed from: e */
        public int mo10482e() {
            return 0;
        }

        /* renamed from: l */
        public long m15152l() {
            return 0L;
        }

        /* renamed from: m */
        public int m15153m() {
            return 0;
        }

        public a(long j2, InterfaceC1923a interfaceC1923a, C2729g c2729g) {
            this.f10393a = j2;
            this.f10399g = interfaceC1923a;
            this.f10400h = c2729g;
        }

        /* renamed from: i */
        public void m15149i() {
            if (this.f10395c == 1) {
                return;
            }
            this.f10395c = 1;
            final long m15154n = m15154n();
            final long j2 = m15154n - this.f10394b;
            CountDownTimer countDownTimer = new CountDownTimer(j2, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.c.a.1
                @Override // android.os.CountDownTimer
                public void onTick(long j3) {
                    long j4 = (j2 - j3) + a.this.f10394b;
                    a.this.f10398f = j4;
                    if (a.this.f10397e != null) {
                        a.this.f10397e.mo10669a(j4, m15154n);
                    }
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    a.this.f10395c = 4;
                    if (a.this.f10397e != null) {
                        a.this.f10397e.mo10668a(a.this.m15155o(), 100);
                    }
                    C2726o.a aVar = new C2726o.a();
                    aVar.m14353a(m15154n);
                    aVar.m14361c(m15154n);
                    aVar.m14358b(a.this.m15152l());
                    aVar.m14363d(a.this.m15153m());
                    C2711a.m14296b(a.this.f10399g, aVar, a.this.f10400h);
                }
            };
            this.f10396d = countDownTimer;
            countDownTimer.start();
        }

        /* renamed from: j */
        public void m15150j() {
            this.f10395c = 2;
            this.f10394b = this.f10398f;
            CountDownTimer countDownTimer = this.f10396d;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.f10396d = null;
            }
        }

        /* renamed from: k */
        public void m15151k() {
            this.f10395c = 0;
            CountDownTimer countDownTimer = this.f10396d;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.f10396d = null;
            }
            if (this.f10397e != null) {
                this.f10397e = null;
            }
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
        /* renamed from: f */
        public boolean mo10483f() {
            return this.f10395c == 1;
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
        /* renamed from: g */
        public boolean mo10484g() {
            return this.f10395c == 2;
        }

        @Override // com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a
        /* renamed from: h */
        public boolean mo10485h() {
            return this.f10395c == 0;
        }

        /* renamed from: n */
        public long m15154n() {
            return this.f10393a;
        }

        /* renamed from: o */
        public long m15155o() {
            return this.f10398f;
        }

        /* renamed from: a */
        public void m15147a(long j2) {
            this.f10394b = j2;
        }

        /* renamed from: a */
        public void m15148a(InterfaceC1930c.a aVar) {
            this.f10397e = aVar;
        }
    }
}
