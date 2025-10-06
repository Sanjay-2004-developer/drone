package com.bytedance.sdk.openadsdk.b.d.b;

import com.bytedance.sdk.openadsdk.core.model.q;

/* compiled from: VideoLogHelperModel.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private long f4815a;

    /* renamed from: b, reason: collision with root package name */
    private String f4816b;

    /* renamed from: c, reason: collision with root package name */
    private int f4817c;

    /* renamed from: d, reason: collision with root package name */
    private com.bykv.vk.openvk.component.video.api.c.c f4818d;

    /* renamed from: e, reason: collision with root package name */
    private q f4819e;

    public o(long j2, String str, int i2, com.bykv.vk.openvk.component.video.api.c.c cVar, q qVar) {
        this.f4815a = j2;
        this.f4816b = str;
        this.f4817c = i2;
        this.f4818d = cVar;
        this.f4819e = qVar;
    }

    public long a() {
        return this.f4815a;
    }

    public String b() {
        return this.f4816b;
    }

    public int c() {
        return this.f4817c;
    }

    public com.bykv.vk.openvk.component.video.api.c.c d() {
        return this.f4818d;
    }

    public q e() {
        return this.f4819e;
    }

    /* compiled from: VideoLogHelperModel.java */
    public static class a {

        /* renamed from: e, reason: collision with root package name */
        private int f4824e;

        /* renamed from: f, reason: collision with root package name */
        private int f4825f;

        /* renamed from: g, reason: collision with root package name */
        private int f4826g;

        /* renamed from: h, reason: collision with root package name */
        private int f4827h;

        /* renamed from: i, reason: collision with root package name */
        private int f4828i;

        /* renamed from: k, reason: collision with root package name */
        private com.bykv.vk.openvk.component.video.api.c.a f4830k;

        /* renamed from: a, reason: collision with root package name */
        private long f4820a = 0;

        /* renamed from: b, reason: collision with root package name */
        private long f4821b = 0;

        /* renamed from: c, reason: collision with root package name */
        private long f4822c = 0;

        /* renamed from: d, reason: collision with root package name */
        private boolean f4823d = false;

        /* renamed from: j, reason: collision with root package name */
        private boolean f4829j = false;

        public long a() {
            return this.f4820a;
        }

        public void a(long j2) {
            this.f4820a = j2;
            m();
        }

        private void m() {
            long j2 = this.f4822c;
            if (j2 > 0) {
                long j3 = this.f4820a;
                if (j3 > j2) {
                    this.f4820a = j3 % j2;
                }
            }
        }

        public long b() {
            return this.f4821b;
        }

        public void b(long j2) {
            this.f4821b = j2;
        }

        public long c() {
            return this.f4822c;
        }

        public void c(long j2) {
            this.f4822c = j2;
            m();
        }

        public int d() {
            return this.f4824e;
        }

        public void a(int i2) {
            this.f4824e = i2;
        }

        public int e() {
            return this.f4825f;
        }

        public void b(int i2) {
            this.f4825f = i2;
        }

        public int f() {
            long j2 = this.f4822c;
            if (j2 <= 0) {
                return 0;
            }
            return Math.min((int) ((this.f4820a * 100) / j2), 100);
        }

        public int g() {
            return this.f4826g;
        }

        public void c(int i2) {
            this.f4826g = i2;
        }

        public int h() {
            return this.f4827h;
        }

        public int i() {
            return this.f4828i;
        }

        public void d(int i2) {
            this.f4828i = i2;
        }

        public boolean j() {
            return this.f4829j;
        }

        public boolean k() {
            return this.f4823d;
        }

        public void a(boolean z) {
            this.f4823d = z;
        }

        public void a(com.bykv.vk.openvk.component.video.api.c.a aVar) {
            this.f4830k = aVar;
        }

        public com.bykv.vk.openvk.component.video.api.c.a l() {
            return this.f4830k;
        }
    }
}
