package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.C7636b;
import com.mbridge.msdk.foundation.same.net.InterfaceC7670m;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: CommonReportEvent.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.b */
/* loaded from: classes3.dex */
public final class C7679b implements Serializable {

    /* renamed from: a */
    private final String f20874a;

    /* renamed from: b */
    private final String f20875b;

    /* renamed from: c */
    private final String f20876c;

    /* renamed from: d */
    private final Executor f20877d;

    /* renamed from: e */
    private final InterfaceC7686d f20878e;

    /* renamed from: f */
    private final InterfaceC7699o f20879f;

    /* renamed from: g */
    private final long f20880g;

    /* renamed from: h */
    private final boolean f20881h;

    /* renamed from: i */
    private final ConcurrentHashMap<String, Object> f20882i;

    /* renamed from: j */
    private final ConcurrentHashMap<String, String> f20883j;

    /* renamed from: k */
    private final Context f20884k;

    /* renamed from: l */
    private final a f20885l;

    /* renamed from: m */
    private final String f20886m;

    /* renamed from: n */
    private final String f20887n;

    /* renamed from: o */
    private final String f20888o;

    /* renamed from: p */
    private final String f20889p;

    /* renamed from: q */
    private final boolean f20890q;

    /* renamed from: r */
    private final InterfaceC7670m f20891r;

    /* renamed from: s */
    private String f20892s;

    /* renamed from: t */
    private final CampaignEx f20893t;

    /* renamed from: u */
    private final long f20894u;

    /* renamed from: v */
    private boolean f20895v;

    /* renamed from: w */
    private String f20896w;

    /* compiled from: CommonReportEvent.java */
    /* renamed from: com.mbridge.msdk.foundation.same.report.b$b */
    public interface b {
        /* renamed from: a */
        void m25981a(C7679b c7679b);

        /* renamed from: a */
        void m25982a(C7679b c7679b, int i2, String str);
    }

    public C7679b(a aVar) {
        this.f20895v = false;
        this.f20885l = aVar;
        this.f20874a = aVar.f20900a;
        this.f20875b = aVar.f20901b;
        this.f20876c = aVar.f20902c;
        this.f20877d = aVar.f20906g;
        this.f20882i = aVar.f20904e;
        this.f20883j = aVar.f20905f;
        this.f20878e = aVar.f20907h;
        this.f20879f = aVar.f20910k;
        this.f20880g = aVar.f20908i;
        this.f20881h = aVar.f20909j;
        this.f20884k = aVar.f20911l;
        this.f20886m = aVar.f20912m;
        this.f20887n = aVar.f20913n;
        this.f20888o = aVar.f20914o;
        this.f20889p = aVar.f20915p;
        this.f20890q = aVar.f20916q;
        this.f20891r = aVar.f20917r;
        this.f20893t = aVar.f20918s;
        this.f20894u = aVar.f20919t;
        this.f20895v = aVar.f20920u;
        this.f20896w = aVar.f20921v;
    }

    /* renamed from: a */
    public final a m25927a() {
        return this.f20885l;
    }

    /* renamed from: a */
    public static a m25923a(String str, String str2) {
        return new a(str, str2, "", 1, 1);
    }

    /* renamed from: c */
    public final Executor m25930c() {
        return this.f20877d;
    }

    /* renamed from: d */
    public final Context m25931d() {
        return this.f20884k;
    }

    /* renamed from: e */
    public final String m25932e() {
        return this.f20886m;
    }

    /* renamed from: f */
    public final String m25933f() {
        return this.f20896w;
    }

    /* renamed from: g */
    public final String m25934g() {
        return this.f20887n;
    }

    /* renamed from: h */
    public final String m25935h() {
        return this.f20889p;
    }

    /* renamed from: i */
    public final String m25936i() {
        return this.f20874a;
    }

    /* renamed from: j */
    public final boolean m25937j() {
        return this.f20895v;
    }

    /* renamed from: k */
    public final boolean m25938k() {
        return this.f20890q;
    }

    /* renamed from: l */
    public final InterfaceC7670m m25939l() {
        return this.f20891r;
    }

    public final int hashCode() {
        return this.f20885l.hashCode();
    }

    /* renamed from: m */
    public final ConcurrentHashMap<String, String> m25940m() {
        return this.f20883j;
    }

    /* renamed from: n */
    public final long m25941n() {
        return this.f20880g;
    }

    /* renamed from: o */
    public final boolean m25942o() {
        return this.f20881h;
    }

    /* renamed from: a */
    public final void m25928a(String str) {
        this.f20892s = str;
    }

    /* renamed from: p */
    public final String m25943p() {
        return this.f20892s;
    }

    /* renamed from: q */
    public final long m25944q() {
        return this.f20894u;
    }

    /* compiled from: CommonReportEvent.java */
    /* renamed from: com.mbridge.msdk.foundation.same.report.b$a */
    public static class a {

        /* renamed from: a */
        private String f20900a;

        /* renamed from: b */
        private final String f20901b;

        /* renamed from: c */
        private final String f20902c;

        /* renamed from: d */
        private final String f20903d;

        /* renamed from: e */
        private final ConcurrentHashMap<String, Object> f20904e;

        /* renamed from: f */
        private final ConcurrentHashMap<String, String> f20905f;

        /* renamed from: g */
        private Executor f20906g;

        /* renamed from: h */
        private InterfaceC7686d f20907h;

        /* renamed from: i */
        private long f20908i;

        /* renamed from: k */
        private InterfaceC7699o f20910k;

        /* renamed from: l */
        private Context f20911l;

        /* renamed from: r */
        private InterfaceC7670m f20917r;

        /* renamed from: s */
        private CampaignEx f20918s;

        /* renamed from: t */
        private long f20919t;

        /* renamed from: j */
        private boolean f20909j = false;

        /* renamed from: m */
        private String f20912m = "";

        /* renamed from: n */
        private String f20913n = "";

        /* renamed from: o */
        private String f20914o = "";

        /* renamed from: p */
        private String f20915p = "";

        /* renamed from: q */
        private boolean f20916q = false;

        /* renamed from: u */
        private boolean f20920u = false;

        /* renamed from: v */
        private String f20921v = "";

        public a(String str, String str2, String str3, int i2, int i3) {
            this.f20900a = str;
            this.f20901b = str2;
            if (TextUtils.isEmpty(str3)) {
                this.f20902c = UUID.randomUUID().toString();
            } else {
                this.f20902c = str3;
            }
            this.f20919t = System.currentTimeMillis();
            this.f20903d = UUID.randomUUID().toString();
            this.f20904e = new ConcurrentHashMap<>(C7706v.m26181a(i2));
            this.f20905f = new ConcurrentHashMap<>(C7706v.m26181a(i3));
        }

        /* renamed from: a */
        public final a m25968a(String str) {
            this.f20900a = str;
            return this;
        }

        /* renamed from: a */
        public final a m25969a(Map<String, String> map) {
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        if (entry.getKey().equals("b")) {
                            C7712aa.m26198d("CommonReport", entry.getValue());
                        }
                        this.f20905f.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            return this;
        }

        /* renamed from: a */
        public final a m25970a(Executor executor) {
            this.f20906g = executor;
            return this;
        }

        /* renamed from: a */
        public final a m25966a(long j2) {
            this.f20908i = j2;
            this.f20909j = true;
            return this;
        }

        /* renamed from: a */
        public final a m25967a(Context context) {
            this.f20911l = context;
            return this;
        }

        /* renamed from: b */
        public final a m25974b(String str) {
            this.f20912m = str;
            return this;
        }

        /* renamed from: c */
        public final a m25976c(String str) {
            this.f20921v = str;
            return this;
        }

        /* renamed from: d */
        public final a m25977d(String str) {
            this.f20913n = str;
            return this;
        }

        /* renamed from: e */
        public final a m25978e(String str) {
            this.f20915p = str;
            return this;
        }

        /* renamed from: a */
        public final a m25971a(boolean z) {
            this.f20916q = z;
            return this;
        }

        /* renamed from: b */
        public final a m25973b(long j2) {
            this.f20919t = j2;
            return this;
        }

        /* renamed from: b */
        public final a m25975b(boolean z) {
            this.f20920u = z;
            return this;
        }

        /* renamed from: a */
        public final C7679b m25972a() {
            if (this.f20906g == null) {
                this.f20906g = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.report.b.a.1
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        return new Thread(runnable, "mb-common-report-thread");
                    }
                });
            }
            if (this.f20911l == null) {
                this.f20911l = C7535b.m25216d().m25238g();
            }
            if (this.f20907h == null) {
                this.f20907h = new C7689e();
            }
            if (this.f20910k == null) {
                if (C7714ac.m26204a().m26214a("metrics", "e_t_l", C7714ac.m26204a().m26213a("e_t_l", 0)) == 1) {
                    this.f20910k = new C7694j();
                } else {
                    this.f20910k = new C7690f();
                }
            }
            if (this.f20917r == null) {
                this.f20917r = new C7636b(30000, 1);
            }
            return new C7679b(this);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                try {
                    a aVar = (a) obj;
                    if (Objects.equals(this.f20902c, aVar.f20902c)) {
                        if (Objects.equals(this.f20903d, aVar.f20903d)) {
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
            return Objects.hash(this.f20902c, this.f20903d);
        }
    }

    /* renamed from: b */
    public final void m25929b() {
        final b bVar = null;
        this.f20877d.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.b.1
            @Override // java.lang.Runnable
            public final void run() {
                C7679b c7679b = this;
                if (c7679b != null) {
                    InterfaceC7686d interfaceC7686d = c7679b.f20878e;
                    if (interfaceC7686d != null) {
                        InterfaceC7699o interfaceC7699o = this.f20879f;
                        if (interfaceC7699o == null) {
                            C7712aa.m26198d("CommonReport", "report is null !!!");
                            return;
                        }
                        try {
                            C7663d mo26020a = interfaceC7686d.mo26020a(this);
                            if (mo26020a != null) {
                                interfaceC7699o.mo26023a(this.f20884k, bVar, this, mo26020a);
                                return;
                            }
                            if (MBridgeConstans.DEBUG) {
                                C7712aa.m26198d("CommonReport", "requestParams is null !!!");
                            }
                            b bVar2 = bVar;
                            if (bVar2 != null) {
                                bVar2.m25982a(this, 0, "requestParams is null");
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                C7712aa.m26196b("CommonReport", "report error", e2);
                            }
                            b bVar3 = bVar;
                            if (bVar3 != null) {
                                bVar3.m25982a(this, 0, e2.getMessage());
                                return;
                            }
                            return;
                        }
                    }
                    C7712aa.m26198d("CommonReport", "decorate is null !!!");
                    return;
                }
                C7712aa.m26198d("CommonReport", "reportEvent is null !!!");
            }
        });
    }
}
