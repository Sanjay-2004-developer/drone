package com.mbridge.msdk.foundation.same.net.stack;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.dns.MBDns;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.thrid.okhttp.ConnectionPool;
import com.mbridge.msdk.thrid.okhttp.Dispatcher;
import com.mbridge.msdk.thrid.okhttp.EventListener;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;

/* compiled from: OKHTTPClientManager.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.stack.c */
/* loaded from: classes3.dex */
public final class C7675c {

    /* renamed from: a */
    private OkHttpClient f20849a;

    /* renamed from: b */
    private C7353e f20850b;

    /* renamed from: c */
    private String f20851c;

    private C7675c() {
        this.f20849a = null;
        this.f20851c = "";
    }

    /* renamed from: a */
    public static C7675c m25908a() {
        return a.f20856a;
    }

    /* renamed from: b */
    public final synchronized OkHttpClient m25911b() {
        if (this.f20849a == null) {
            Dispatcher dispatcher = new Dispatcher();
            dispatcher.setMaxRequestsPerHost(50);
            dispatcher.setMaxRequests(256);
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.readTimeout(100L, TimeUnit.SECONDS);
            builder.connectTimeout(60L, TimeUnit.SECONDS);
            builder.writeTimeout(60L, TimeUnit.SECONDS);
            builder.connectionPool(new ConnectionPool(32, 5L, TimeUnit.MINUTES));
            builder.dispatcher(dispatcher);
            builder.eventListener(new EventListener() { // from class: com.mbridge.msdk.foundation.same.net.stack.c.1
            });
            builder.dns(new MBDns());
            this.f20849a = builder.build();
        }
        return this.f20849a;
    }

    /* renamed from: c */
    public final b m25912c() {
        b bVar = new b();
        bVar.f20862f = this.f20851c;
        return bVar;
    }

    /* renamed from: a */
    public final boolean m25910a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (this.f20850b == null) {
                this.f20850b = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
            }
            C7353e c7353e = this.f20850b;
            if (c7353e == null) {
                return false;
            }
            String m24369y = c7353e.m24369y();
            String str2 = C7658d.m25828a().f20754a;
            if (TextUtils.isEmpty(m24369y) || !str.startsWith(m24369y) || TextUtils.equals(m24369y, str2)) {
                return false;
            }
            this.f20851c = m24369y;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final void m25909a(b bVar) {
        if (bVar == null) {
            return;
        }
        final b m25914a = b.m25914a(bVar);
        C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.stack.c.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    StringBuilder sb = new StringBuilder("key=2000102&app_id=");
                    sb.append(C7535b.m25216d().m25239h());
                    sb.append("&status=");
                    sb.append(m25914a.f20857a);
                    sb.append("&domain=");
                    sb.append(m25914a.f20862f);
                    sb.append("&method=");
                    sb.append(m25914a.f20860d);
                    sb.append(C7198a.i.f17665c);
                    if (TextUtils.isEmpty(m25914a.f20864h)) {
                        if (!TextUtils.isEmpty(m25914a.f20859c)) {
                            sb.append("connect_e=");
                            sb.append(m25914a.f20859c);
                        } else if (!TextUtils.isEmpty(m25914a.f20866j)) {
                            sb.append("connect_e=");
                            sb.append(m25914a.f20866j);
                        }
                    } else {
                        sb.append("dns_r=");
                        sb.append(m25914a.f20864h);
                        sb.append("&dns_d=");
                        sb.append(m25914a.f20863g);
                        sb.append("&host=");
                        sb.append(m25914a.f20861e);
                        sb.append(C7198a.i.f17665c);
                        if (TextUtils.isEmpty(m25914a.f20866j)) {
                            if (TextUtils.isEmpty(m25914a.f20859c)) {
                                sb.append("call_d=");
                                sb.append(m25914a.f20858b);
                                sb.append("&connect_d=");
                                sb.append(m25914a.f20865i);
                                sb.append("&connection_d=");
                                sb.append(m25914a.f20867k);
                            } else {
                                sb.append("connect_d=");
                                sb.append(m25914a.f20865i);
                                sb.append("&connection_e=");
                                sb.append(m25914a.f20859c);
                            }
                        } else if (!TextUtils.isEmpty(m25914a.f20866j)) {
                            sb.append("connect_e=");
                            sb.append(m25914a.f20866j);
                        } else if (!TextUtils.isEmpty(m25914a.f20859c)) {
                            sb.append("connect_e=");
                            sb.append(m25914a.f20859c);
                        }
                    }
                    if (C7695k.m26035a().m26047c()) {
                        C7695k.m26035a().m26045a(sb.toString());
                        return;
                    }
                    final C7675c c7675c = C7675c.this;
                    String sb2 = sb.toString();
                    Context m25238g = C7535b.m25216d().m25238g();
                    C7687a c7687a = new C7687a(m25238g);
                    C7663d m26123a = C7701q.m26123a(m25238g);
                    m26123a.m25843a("data", URLEncoder.encode(sb2, C7199b.f17716L));
                    m26123a.m25843a("m_sdk", "msdk");
                    c7687a.post(0, C7658d.m25828a().f20754a, m26123a, new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.net.stack.c.3
                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onSuccess(String str) {
                            C7712aa.m26192a("OKHTTPClientManager", "report success");
                        }

                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onFailed(String str) {
                            C7712aa.m26192a("OKHTTPClientManager", "report failed");
                        }
                    });
                } catch (Exception e2) {
                    C7712aa.m26198d("OKHTTPClientManager", e2.getMessage());
                }
            }
        });
    }

    /* compiled from: OKHTTPClientManager.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.stack.c$b */
    public static class b implements Serializable {

        /* renamed from: a */
        public int f20857a;

        /* renamed from: b */
        public long f20858b = 0;

        /* renamed from: c */
        public String f20859c = "";

        /* renamed from: d */
        public String f20860d = "";

        /* renamed from: e */
        public String f20861e = "";

        /* renamed from: f */
        public String f20862f = "";

        /* renamed from: g */
        public long f20863g = 0;

        /* renamed from: h */
        public String f20864h = "";

        /* renamed from: i */
        public long f20865i = 0;

        /* renamed from: j */
        public String f20866j = "";

        /* renamed from: k */
        public long f20867k = 0;

        /* renamed from: a */
        public static b m25914a(b bVar) {
            b bVar2 = new b();
            bVar2.f20857a = bVar.f20857a;
            bVar2.f20860d = bVar.f20860d;
            bVar2.f20862f = bVar.f20862f;
            bVar2.f20858b = bVar.f20858b;
            bVar2.f20865i = bVar.f20865i;
            bVar2.f20859c = bVar.f20859c;
            bVar2.f20864h = bVar.f20864h;
            bVar2.f20863g = bVar.f20863g;
            bVar2.f20861e = bVar.f20861e;
            bVar2.f20866j = bVar.f20866j;
            bVar2.f20867k = bVar.f20867k;
            return bVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OKHTTPClientManager.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.stack.c$a */
    static final class a {

        /* renamed from: a */
        private static final C7675c f20856a = new C7675c();
    }
}
