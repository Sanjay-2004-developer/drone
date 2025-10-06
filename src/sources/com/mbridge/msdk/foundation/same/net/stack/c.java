package com.mbridge.msdk.foundation.same.net.stack;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.same.net.dns.MBDns;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.thrid.okhttp.ConnectionPool;
import com.mbridge.msdk.thrid.okhttp.Dispatcher;
import com.mbridge.msdk.thrid.okhttp.EventListener;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;

/* compiled from: OKHTTPClientManager.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private OkHttpClient f13947a;

    /* renamed from: b, reason: collision with root package name */
    private e f13948b;

    /* renamed from: c, reason: collision with root package name */
    private String f13949c;

    private c() {
        this.f13947a = null;
        this.f13949c = "";
    }

    public static c a() {
        return a.f13954a;
    }

    public final synchronized OkHttpClient b() {
        if (this.f13947a == null) {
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
            this.f13947a = builder.build();
        }
        return this.f13947a;
    }

    public final b c() {
        b bVar = new b();
        bVar.f13960f = this.f13949c;
        return bVar;
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (this.f13948b == null) {
                this.f13948b = f.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
            }
            e eVar = this.f13948b;
            if (eVar == null) {
                return false;
            }
            String y = eVar.y();
            String str2 = d.a().f13865a;
            if (TextUtils.isEmpty(y) || !str.startsWith(y) || TextUtils.equals(y, str2)) {
                return false;
            }
            this.f13949c = y;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void a(b bVar) {
        if (bVar == null) {
            return;
        }
        final b a2 = b.a(bVar);
        com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.stack.c.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    StringBuilder sb = new StringBuilder("key=2000102&app_id=");
                    sb.append(com.mbridge.msdk.foundation.controller.b.d().h());
                    sb.append("&status=");
                    sb.append(a2.f13955a);
                    sb.append("&domain=");
                    sb.append(a2.f13960f);
                    sb.append("&method=");
                    sb.append(a2.f13958d);
                    sb.append(a.i.f11174c);
                    if (TextUtils.isEmpty(a2.f13962h)) {
                        if (!TextUtils.isEmpty(a2.f13957c)) {
                            sb.append("connect_e=");
                            sb.append(a2.f13957c);
                        } else if (!TextUtils.isEmpty(a2.f13964j)) {
                            sb.append("connect_e=");
                            sb.append(a2.f13964j);
                        }
                    } else {
                        sb.append("dns_r=");
                        sb.append(a2.f13962h);
                        sb.append("&dns_d=");
                        sb.append(a2.f13961g);
                        sb.append("&host=");
                        sb.append(a2.f13959e);
                        sb.append(a.i.f11174c);
                        if (TextUtils.isEmpty(a2.f13964j)) {
                            if (TextUtils.isEmpty(a2.f13957c)) {
                                sb.append("call_d=");
                                sb.append(a2.f13956b);
                                sb.append("&connect_d=");
                                sb.append(a2.f13963i);
                                sb.append("&connection_d=");
                                sb.append(a2.f13965k);
                            } else {
                                sb.append("connect_d=");
                                sb.append(a2.f13963i);
                                sb.append("&connection_e=");
                                sb.append(a2.f13957c);
                            }
                        } else if (!TextUtils.isEmpty(a2.f13964j)) {
                            sb.append("connect_e=");
                            sb.append(a2.f13964j);
                        } else if (!TextUtils.isEmpty(a2.f13957c)) {
                            sb.append("connect_e=");
                            sb.append(a2.f13957c);
                        }
                    }
                    if (k.a().c()) {
                        k.a().a(sb.toString());
                        return;
                    }
                    final c cVar = c.this;
                    String sb2 = sb.toString();
                    Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                    com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(g2);
                    com.mbridge.msdk.foundation.same.net.h.d a3 = q.a(g2);
                    a3.a("data", URLEncoder.encode(sb2, com.ironsource.sdk.constants.b.L));
                    a3.a("m_sdk", "msdk");
                    aVar.post(0, d.a().f13865a, a3, new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.net.stack.c.3
                        @Override // com.mbridge.msdk.foundation.same.report.d.b
                        public final void onSuccess(String str) {
                            aa.a("OKHTTPClientManager", "report success");
                        }

                        @Override // com.mbridge.msdk.foundation.same.report.d.b
                        public final void onFailed(String str) {
                            aa.a("OKHTTPClientManager", "report failed");
                        }
                    });
                } catch (Exception e2) {
                    aa.d("OKHTTPClientManager", e2.getMessage());
                }
            }
        });
    }

    /* compiled from: OKHTTPClientManager.java */
    public static class b implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public int f13955a;

        /* renamed from: b, reason: collision with root package name */
        public long f13956b = 0;

        /* renamed from: c, reason: collision with root package name */
        public String f13957c = "";

        /* renamed from: d, reason: collision with root package name */
        public String f13958d = "";

        /* renamed from: e, reason: collision with root package name */
        public String f13959e = "";

        /* renamed from: f, reason: collision with root package name */
        public String f13960f = "";

        /* renamed from: g, reason: collision with root package name */
        public long f13961g = 0;

        /* renamed from: h, reason: collision with root package name */
        public String f13962h = "";

        /* renamed from: i, reason: collision with root package name */
        public long f13963i = 0;

        /* renamed from: j, reason: collision with root package name */
        public String f13964j = "";

        /* renamed from: k, reason: collision with root package name */
        public long f13965k = 0;

        public static b a(b bVar) {
            b bVar2 = new b();
            bVar2.f13955a = bVar.f13955a;
            bVar2.f13958d = bVar.f13958d;
            bVar2.f13960f = bVar.f13960f;
            bVar2.f13956b = bVar.f13956b;
            bVar2.f13963i = bVar.f13963i;
            bVar2.f13957c = bVar.f13957c;
            bVar2.f13962h = bVar.f13962h;
            bVar2.f13961g = bVar.f13961g;
            bVar2.f13959e = bVar.f13959e;
            bVar2.f13964j = bVar.f13964j;
            bVar2.f13965k = bVar.f13965k;
            return bVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OKHTTPClientManager.java */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f13954a = new c();
    }
}
