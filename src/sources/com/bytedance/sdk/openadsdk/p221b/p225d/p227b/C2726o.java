package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bykv.p106vk.openvk.component.video.api.p123c.C1925a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;

/* compiled from: VideoLogHelperModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.o */
/* loaded from: classes2.dex */
public class C2726o {

    /* renamed from: a */
    private long f9640a;

    /* renamed from: b */
    private String f9641b;

    /* renamed from: c */
    private int f9642c;

    /* renamed from: d */
    private C1927c f9643d;

    /* renamed from: e */
    private AbstractC2944q f9644e;

    public C2726o(long j2, String str, int i2, C1927c c1927c, AbstractC2944q abstractC2944q) {
        this.f9640a = j2;
        this.f9641b = str;
        this.f9642c = i2;
        this.f9643d = c1927c;
        this.f9644e = abstractC2944q;
    }

    /* renamed from: a */
    public long m14345a() {
        return this.f9640a;
    }

    /* renamed from: b */
    public String m14346b() {
        return this.f9641b;
    }

    /* renamed from: c */
    public int m14347c() {
        return this.f9642c;
    }

    /* renamed from: d */
    public C1927c m14348d() {
        return this.f9643d;
    }

    /* renamed from: e */
    public AbstractC2944q m14349e() {
        return this.f9644e;
    }

    /* compiled from: VideoLogHelperModel.java */
    /* renamed from: com.bytedance.sdk.openadsdk.b.d.b.o$a */
    public static class a {

        /* renamed from: e */
        private int f9649e;

        /* renamed from: f */
        private int f9650f;

        /* renamed from: g */
        private int f9651g;

        /* renamed from: h */
        private int f9652h;

        /* renamed from: i */
        private int f9653i;

        /* renamed from: k */
        private C1925a f9655k;

        /* renamed from: a */
        private long f9645a = 0;

        /* renamed from: b */
        private long f9646b = 0;

        /* renamed from: c */
        private long f9647c = 0;

        /* renamed from: d */
        private boolean f9648d = false;

        /* renamed from: j */
        private boolean f9654j = false;

        /* renamed from: a */
        public long m14351a() {
            return this.f9645a;
        }

        /* renamed from: a */
        public void m14353a(long j2) {
            this.f9645a = j2;
            m14350m();
        }

        /* renamed from: m */
        private void m14350m() {
            long j2 = this.f9647c;
            if (j2 > 0) {
                long j3 = this.f9645a;
                if (j3 > j2) {
                    this.f9645a = j3 % j2;
                }
            }
        }

        /* renamed from: b */
        public long m14356b() {
            return this.f9646b;
        }

        /* renamed from: b */
        public void m14358b(long j2) {
            this.f9646b = j2;
        }

        /* renamed from: c */
        public long m14359c() {
            return this.f9647c;
        }

        /* renamed from: c */
        public void m14361c(long j2) {
            this.f9647c = j2;
            m14350m();
        }

        /* renamed from: d */
        public int m14362d() {
            return this.f9649e;
        }

        /* renamed from: a */
        public void m14352a(int i2) {
            this.f9649e = i2;
        }

        /* renamed from: e */
        public int m14364e() {
            return this.f9650f;
        }

        /* renamed from: b */
        public void m14357b(int i2) {
            this.f9650f = i2;
        }

        /* renamed from: f */
        public int m14365f() {
            long j2 = this.f9647c;
            if (j2 <= 0) {
                return 0;
            }
            return Math.min((int) ((this.f9645a * 100) / j2), 100);
        }

        /* renamed from: g */
        public int m14366g() {
            return this.f9651g;
        }

        /* renamed from: c */
        public void m14360c(int i2) {
            this.f9651g = i2;
        }

        /* renamed from: h */
        public int m14367h() {
            return this.f9652h;
        }

        /* renamed from: i */
        public int m14368i() {
            return this.f9653i;
        }

        /* renamed from: d */
        public void m14363d(int i2) {
            this.f9653i = i2;
        }

        /* renamed from: j */
        public boolean m14369j() {
            return this.f9654j;
        }

        /* renamed from: k */
        public boolean m14370k() {
            return this.f9648d;
        }

        /* renamed from: a */
        public void m14355a(boolean z) {
            this.f9648d = z;
        }

        /* renamed from: a */
        public void m14354a(C1925a c1925a) {
            this.f9655k = c1925a;
        }

        /* renamed from: l */
        public C1925a m14371l() {
            return this.f9655k;
        }
    }
}
