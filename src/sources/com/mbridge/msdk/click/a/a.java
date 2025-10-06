package com.mbridge.msdk.click.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.al;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RetryReportControl.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f12389a = "mtg_retry_report=1";

    /* renamed from: b, reason: collision with root package name */
    public static int f12390b = 10000;

    /* renamed from: c, reason: collision with root package name */
    public static int f12391c = 3;

    /* renamed from: d, reason: collision with root package name */
    public static int f12392d = 50;

    /* renamed from: e, reason: collision with root package name */
    public static int f12393e = 600000;

    /* renamed from: f, reason: collision with root package name */
    public static int f12394f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f12395g = 1;

    /* renamed from: h, reason: collision with root package name */
    public static int f12396h = 2;

    /* renamed from: i, reason: collision with root package name */
    public static int f12397i = 3;

    /* renamed from: j, reason: collision with root package name */
    public static int f12398j = 4;

    /* renamed from: k, reason: collision with root package name */
    public static int f12399k = 5;

    /* renamed from: l, reason: collision with root package name */
    private static String f12400l = "RetryReportControl";

    /* renamed from: o, reason: collision with root package name */
    private static int f12401o;

    /* renamed from: p, reason: collision with root package name */
    private static int f12402p;

    /* renamed from: m, reason: collision with root package name */
    private ConcurrentHashMap<String, com.mbridge.msdk.click.a.b> f12403m;

    /* renamed from: n, reason: collision with root package name */
    private c f12404n;

    /* renamed from: q, reason: collision with root package name */
    private BroadcastReceiver f12405q;

    /* renamed from: r, reason: collision with root package name */
    private final Handler f12406r;

    private a() {
        this.f12403m = new ConcurrentHashMap<>();
        this.f12404n = new c(f12392d);
        this.f12406r = new b(Looper.getMainLooper());
        e g2 = f.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
        f12391c = g2.s();
        f12390b = g2.u() * 1000;
        f12393e = g2.t() * 1000;
        f12401o = g2.r();
        f12402p = g2.q();
        try {
            if (this.f12405q == null) {
                this.f12405q = new BroadcastReceiver() { // from class: com.mbridge.msdk.click.a.a.2
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                            a.this.f12406r.sendEmptyMessage(2);
                        }
                    }
                };
                Context g3 = com.mbridge.msdk.foundation.controller.b.d().g();
                if (g3 != null) {
                    g3.registerReceiver(this.f12405q, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* compiled from: RetryReportControl.java */
    /* renamed from: com.mbridge.msdk.click.a.a$a, reason: collision with other inner class name */
    private static class C0252a {

        /* renamed from: a, reason: collision with root package name */
        private static a f12410a = new a();
    }

    public static a a() {
        return C0252a.f12410a;
    }

    /* compiled from: RetryReportControl.java */
    private static class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 != 1) {
                if (i2 != 2) {
                    return;
                }
                a.a(a.a());
            } else {
                Object obj = message.obj;
                if (obj instanceof String) {
                    a.a().a((String) obj, com.mbridge.msdk.click.a.b.f12411a);
                }
            }
        }
    }

    private void a(com.mbridge.msdk.click.a.b bVar) {
        String str;
        String str2;
        try {
            CampaignEx f2 = bVar.f();
            if (f2 != null) {
                String requestId = f2.getRequestId();
                str2 = f2.getRequestIdNotice();
                str = requestId;
            } else {
                str = "";
                str2 = str;
            }
            a(com.mbridge.msdk.foundation.controller.b.d().g(), bVar.i().toString(), bVar.g(), str, str2, bVar.d());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static void a(Context context, String str, String str2, String str3, String str4, int i2) {
        if (ac.a().a("metrics", "e_t_l", ac.a().a("e_t_l", 0)) == 1) {
            m.a().a(context, str, str2, str3, str4, i2);
            return;
        }
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer("key=2000105&");
                stringBuffer.append("url=" + URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L) + a.i.f11174c);
                stringBuffer.append("type=" + i2 + a.i.f11174c);
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l)) {
                    stringBuffer.append("b=" + com.mbridge.msdk.foundation.same.a.f13632l + a.i.f11174c);
                }
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                    stringBuffer.append("c=" + com.mbridge.msdk.foundation.same.a.f13633m + a.i.f11174c);
                }
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid=").append(str3).append(a.i.f11174c);
                }
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid_n=").append(str4).append(a.i.f11174c);
                }
                stringBuffer.append("reason=" + URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
                if (k.a().c()) {
                    k.a().a(stringBuffer.toString());
                } else {
                    a(context, stringBuffer.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static void a(final Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new com.mbridge.msdk.foundation.same.report.d.a(context).post(0, d.a().f13865a, q.a(str, context), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.click.a.a.1
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str2) {
                    aa.d(a.f12400l, str2);
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(String str2) {
                    l lVar = new l();
                    lVar.c(str);
                    lVar.a(System.currentTimeMillis());
                    lVar.a(0);
                    lVar.b("POST");
                    lVar.a(d.a().f13865a);
                    n.a(h.a(context)).a(lVar);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d(f12400l, e2.getMessage());
        }
    }

    private void a(String str) {
        Message obtainMessage = this.f12406r.obtainMessage();
        obtainMessage.what = 1;
        obtainMessage.obj = str;
        this.f12406r.sendMessageDelayed(obtainMessage, f12390b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i2) {
        String str2;
        c cVar = this.f12404n;
        if (cVar != null) {
            com.mbridge.msdk.click.a.b b2 = cVar.b(str);
            this.f12404n.a(str);
            if (b2 == null) {
                com.mbridge.msdk.click.a.b bVar = this.f12403m.get(str);
                if (bVar == null || System.currentTimeMillis() > bVar.j() + f12393e || bVar.h() >= f12391c || i2 == com.mbridge.msdk.click.a.b.f12412b) {
                    return;
                }
                a(str);
                return;
            }
            if (System.currentTimeMillis() <= b2.j() + f12393e) {
                b2.a(i2);
                this.f12403m.put(str, b2);
                if (al.c(str) == 0) {
                    str2 = str + "?" + f12389a;
                } else {
                    str2 = str + a.i.f11174c + f12389a;
                }
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), b2.f(), b2.e(), str2, b2.a(), b2.b(), b2.d());
                return;
            }
            if (i2 != com.mbridge.msdk.click.a.b.f12412b) {
                a(b2);
            }
        }
    }

    private boolean a(int i2) {
        return i2 == f12398j || i2 == f12397i;
    }

    private boolean b(int i2) {
        return i2 == f12395g || i2 == f12396h;
    }

    public final void a(String str, String str2, CampaignEx campaignEx, String str3, boolean z, boolean z2, int i2) {
        if (!(a(i2) || b(i2) || i2 == f12399k) || TextUtils.isEmpty(str)) {
            return;
        }
        String replace = str.replace("?" + f12389a, "").replace(a.i.f11174c + f12389a, "");
        if (this.f12403m == null) {
            this.f12403m = new ConcurrentHashMap<>();
        }
        com.mbridge.msdk.click.a.b remove = this.f12403m.remove(replace);
        if (remove == null) {
            remove = new com.mbridge.msdk.click.a.b(str, str2);
            remove.b(i2);
            remove.a(z);
            remove.b(z2);
            remove.a(campaignEx);
            remove.a(str3);
        } else if (remove.c() != com.mbridge.msdk.click.a.b.f12412b) {
            remove.b(str2);
        }
        if (!((a(i2) && f12401o != 0) || (b(i2) && f12402p != 0) || i2 == f12399k)) {
            a(remove);
            return;
        }
        if (System.currentTimeMillis() >= remove.j() + f12393e) {
            if (remove.c() == com.mbridge.msdk.click.a.b.f12411a) {
                a(remove);
                return;
            }
            return;
        }
        if (this.f12404n == null) {
            this.f12404n = new c(f12392d);
        }
        this.f12404n.a(replace, remove);
        if (remove.c() == com.mbridge.msdk.click.a.b.f12411a) {
            if (remove.h() <= f12391c) {
                a(replace);
            } else {
                a(remove);
            }
        }
    }

    static /* synthetic */ void a(a aVar) {
        c cVar = aVar.f12404n;
        if (cVar != null) {
            Iterator<String> it = cVar.a().iterator();
            while (it.hasNext()) {
                aVar.a(it.next(), com.mbridge.msdk.click.a.b.f12412b);
            }
        }
    }
}
