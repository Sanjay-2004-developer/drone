package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: CommonReportEvent.java */
/* loaded from: classes3.dex */
public final class b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final String f13972a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13973b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13974c;

    /* renamed from: d, reason: collision with root package name */
    private final Executor f13975d;

    /* renamed from: e, reason: collision with root package name */
    private final d f13976e;

    /* renamed from: f, reason: collision with root package name */
    private final o f13977f;

    /* renamed from: g, reason: collision with root package name */
    private final long f13978g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f13979h;

    /* renamed from: i, reason: collision with root package name */
    private final ConcurrentHashMap<String, Object> f13980i;

    /* renamed from: j, reason: collision with root package name */
    private final ConcurrentHashMap<String, String> f13981j;

    /* renamed from: k, reason: collision with root package name */
    private final Context f13982k;

    /* renamed from: l, reason: collision with root package name */
    private final a f13983l;

    /* renamed from: m, reason: collision with root package name */
    private final String f13984m;

    /* renamed from: n, reason: collision with root package name */
    private final String f13985n;

    /* renamed from: o, reason: collision with root package name */
    private final String f13986o;

    /* renamed from: p, reason: collision with root package name */
    private final String f13987p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f13988q;

    /* renamed from: r, reason: collision with root package name */
    private final com.mbridge.msdk.foundation.same.net.m f13989r;

    /* renamed from: s, reason: collision with root package name */
    private String f13990s;
    private final CampaignEx t;
    private final long u;
    private boolean v;
    private String w;

    /* compiled from: CommonReportEvent.java */
    /* renamed from: com.mbridge.msdk.foundation.same.report.b$b, reason: collision with other inner class name */
    public interface InterfaceC0268b {
        void a(b bVar);

        void a(b bVar, int i2, String str);
    }

    public b(a aVar) {
        this.v = false;
        this.f13983l = aVar;
        this.f13972a = aVar.f13994a;
        this.f13973b = aVar.f13995b;
        this.f13974c = aVar.f13996c;
        this.f13975d = aVar.f14000g;
        this.f13980i = aVar.f13998e;
        this.f13981j = aVar.f13999f;
        this.f13976e = aVar.f14001h;
        this.f13977f = aVar.f14004k;
        this.f13978g = aVar.f14002i;
        this.f13979h = aVar.f14003j;
        this.f13982k = aVar.f14005l;
        this.f13984m = aVar.f14006m;
        this.f13985n = aVar.f14007n;
        this.f13986o = aVar.f14008o;
        this.f13987p = aVar.f14009p;
        this.f13988q = aVar.f14010q;
        this.f13989r = aVar.f14011r;
        this.t = aVar.f14012s;
        this.u = aVar.t;
        this.v = aVar.u;
        this.w = aVar.v;
    }

    public final a a() {
        return this.f13983l;
    }

    public static a a(String str, String str2) {
        return new a(str, str2, "", 1, 1);
    }

    public final Executor c() {
        return this.f13975d;
    }

    public final Context d() {
        return this.f13982k;
    }

    public final String e() {
        return this.f13984m;
    }

    public final String f() {
        return this.w;
    }

    public final String g() {
        return this.f13985n;
    }

    public final String h() {
        return this.f13987p;
    }

    public final String i() {
        return this.f13972a;
    }

    public final boolean j() {
        return this.v;
    }

    public final boolean k() {
        return this.f13988q;
    }

    public final com.mbridge.msdk.foundation.same.net.m l() {
        return this.f13989r;
    }

    public final int hashCode() {
        return this.f13983l.hashCode();
    }

    public final ConcurrentHashMap<String, String> m() {
        return this.f13981j;
    }

    public final long n() {
        return this.f13978g;
    }

    public final boolean o() {
        return this.f13979h;
    }

    public final void a(String str) {
        this.f13990s = str;
    }

    public final String p() {
        return this.f13990s;
    }

    public final long q() {
        return this.u;
    }

    /* compiled from: CommonReportEvent.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f13994a;

        /* renamed from: b, reason: collision with root package name */
        private final String f13995b;

        /* renamed from: c, reason: collision with root package name */
        private final String f13996c;

        /* renamed from: d, reason: collision with root package name */
        private final String f13997d;

        /* renamed from: e, reason: collision with root package name */
        private final ConcurrentHashMap<String, Object> f13998e;

        /* renamed from: f, reason: collision with root package name */
        private final ConcurrentHashMap<String, String> f13999f;

        /* renamed from: g, reason: collision with root package name */
        private Executor f14000g;

        /* renamed from: h, reason: collision with root package name */
        private d f14001h;

        /* renamed from: i, reason: collision with root package name */
        private long f14002i;

        /* renamed from: k, reason: collision with root package name */
        private o f14004k;

        /* renamed from: l, reason: collision with root package name */
        private Context f14005l;

        /* renamed from: r, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.net.m f14011r;

        /* renamed from: s, reason: collision with root package name */
        private CampaignEx f14012s;
        private long t;

        /* renamed from: j, reason: collision with root package name */
        private boolean f14003j = false;

        /* renamed from: m, reason: collision with root package name */
        private String f14006m = "";

        /* renamed from: n, reason: collision with root package name */
        private String f14007n = "";

        /* renamed from: o, reason: collision with root package name */
        private String f14008o = "";

        /* renamed from: p, reason: collision with root package name */
        private String f14009p = "";

        /* renamed from: q, reason: collision with root package name */
        private boolean f14010q = false;
        private boolean u = false;
        private String v = "";

        public a(String str, String str2, String str3, int i2, int i3) {
            this.f13994a = str;
            this.f13995b = str2;
            if (TextUtils.isEmpty(str3)) {
                this.f13996c = UUID.randomUUID().toString();
            } else {
                this.f13996c = str3;
            }
            this.t = System.currentTimeMillis();
            this.f13997d = UUID.randomUUID().toString();
            this.f13998e = new ConcurrentHashMap<>(v.a(i2));
            this.f13999f = new ConcurrentHashMap<>(v.a(i3));
        }

        public final a a(String str) {
            this.f13994a = str;
            return this;
        }

        public final a a(Map<String, String> map) {
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        if (entry.getKey().equals("b")) {
                            aa.d("CommonReport", entry.getValue());
                        }
                        this.f13999f.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            return this;
        }

        public final a a(Executor executor) {
            this.f14000g = executor;
            return this;
        }

        public final a a(long j2) {
            this.f14002i = j2;
            this.f14003j = true;
            return this;
        }

        public final a a(Context context) {
            this.f14005l = context;
            return this;
        }

        public final a b(String str) {
            this.f14006m = str;
            return this;
        }

        public final a c(String str) {
            this.v = str;
            return this;
        }

        public final a d(String str) {
            this.f14007n = str;
            return this;
        }

        public final a e(String str) {
            this.f14009p = str;
            return this;
        }

        public final a a(boolean z) {
            this.f14010q = z;
            return this;
        }

        public final a b(long j2) {
            this.t = j2;
            return this;
        }

        public final a b(boolean z) {
            this.u = z;
            return this;
        }

        public final b a() {
            if (this.f14000g == null) {
                this.f14000g = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.report.b.a.1
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        return new Thread(runnable, "mb-common-report-thread");
                    }
                });
            }
            if (this.f14005l == null) {
                this.f14005l = com.mbridge.msdk.foundation.controller.b.d().g();
            }
            if (this.f14001h == null) {
                this.f14001h = new e();
            }
            if (this.f14004k == null) {
                if (ac.a().a("metrics", "e_t_l", ac.a().a("e_t_l", 0)) == 1) {
                    this.f14004k = new j();
                } else {
                    this.f14004k = new f();
                }
            }
            if (this.f14011r == null) {
                this.f14011r = new com.mbridge.msdk.foundation.same.net.b(30000, 1);
            }
            return new b(this);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                try {
                    a aVar = (a) obj;
                    if (Objects.equals(this.f13996c, aVar.f13996c)) {
                        if (Objects.equals(this.f13997d, aVar.f13997d)) {
                            return true;
                        }
                    }
                    return false;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.f13996c, this.f13997d);
        }
    }

    public final void b() {
        final InterfaceC0268b interfaceC0268b = null;
        this.f13975d.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.b.1
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = this;
                if (bVar != null) {
                    d dVar = bVar.f13976e;
                    if (dVar != null) {
                        o oVar = this.f13977f;
                        if (oVar == null) {
                            aa.d("CommonReport", "report is null !!!");
                            return;
                        }
                        try {
                            com.mbridge.msdk.foundation.same.net.h.d a2 = dVar.a(this);
                            if (a2 != null) {
                                oVar.a(this.f13982k, interfaceC0268b, this, a2);
                                return;
                            }
                            if (MBridgeConstans.DEBUG) {
                                aa.d("CommonReport", "requestParams is null !!!");
                            }
                            InterfaceC0268b interfaceC0268b2 = interfaceC0268b;
                            if (interfaceC0268b2 != null) {
                                interfaceC0268b2.a(this, 0, "requestParams is null");
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                aa.b("CommonReport", "report error", e2);
                            }
                            InterfaceC0268b interfaceC0268b3 = interfaceC0268b;
                            if (interfaceC0268b3 != null) {
                                interfaceC0268b3.a(this, 0, e2.getMessage());
                                return;
                            }
                            return;
                        }
                    }
                    aa.d("CommonReport", "decorate is null !!!");
                    return;
                }
                aa.d("CommonReport", "reportEvent is null !!!");
            }
        });
    }
}
