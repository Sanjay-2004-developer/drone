package com.mbridge.msdk.click.p315a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7599l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7552n;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RetryReportControl.java */
/* renamed from: com.mbridge.msdk.click.a.a */
/* loaded from: classes3.dex */
public final class C7358a {

    /* renamed from: a */
    public static String f19146a = "mtg_retry_report=1";

    /* renamed from: b */
    public static int f19147b = 10000;

    /* renamed from: c */
    public static int f19148c = 3;

    /* renamed from: d */
    public static int f19149d = 50;

    /* renamed from: e */
    public static int f19150e = 600000;

    /* renamed from: f */
    public static int f19151f = 0;

    /* renamed from: g */
    public static int f19152g = 1;

    /* renamed from: h */
    public static int f19153h = 2;

    /* renamed from: i */
    public static int f19154i = 3;

    /* renamed from: j */
    public static int f19155j = 4;

    /* renamed from: k */
    public static int f19156k = 5;

    /* renamed from: l */
    private static String f19157l = "RetryReportControl";

    /* renamed from: o */
    private static int f19158o;

    /* renamed from: p */
    private static int f19159p;

    /* renamed from: m */
    private ConcurrentHashMap<String, C7359b> f19160m;

    /* renamed from: n */
    private C7360c f19161n;

    /* renamed from: q */
    private BroadcastReceiver f19162q;

    /* renamed from: r */
    private final Handler f19163r;

    private C7358a() {
        this.f19160m = new ConcurrentHashMap<>();
        this.f19161n = new C7360c(f19149d);
        this.f19163r = new b(Looper.getMainLooper());
        C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
        f19148c = m24403g.m24357s();
        f19147b = m24403g.m24361u() * 1000;
        f19150e = m24403g.m24359t() * 1000;
        f19158o = m24403g.m24355r();
        f19159p = m24403g.m24353q();
        try {
            if (this.f19162q == null) {
                this.f19162q = new BroadcastReceiver() { // from class: com.mbridge.msdk.click.a.a.2
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                            C7358a.this.f19163r.sendEmptyMessage(2);
                        }
                    }
                };
                Context m25238g = C7535b.m25216d().m25238g();
                if (m25238g != null) {
                    m25238g.registerReceiver(this.f19162q, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* compiled from: RetryReportControl.java */
    /* renamed from: com.mbridge.msdk.click.a.a$a */
    private static class a {

        /* renamed from: a */
        private static C7358a f19167a = new C7358a();
    }

    /* renamed from: a */
    public static C7358a m24492a() {
        return a.f19167a;
    }

    /* compiled from: RetryReportControl.java */
    /* renamed from: com.mbridge.msdk.click.a.a$b */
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
                C7358a.m24495a(C7358a.m24492a());
            } else {
                Object obj = message.obj;
                if (obj instanceof String) {
                    C7358a.m24492a().m24499a((String) obj, C7359b.f19168a);
                }
            }
        }
    }

    /* renamed from: a */
    private void m24497a(C7359b c7359b) {
        String str;
        String str2;
        try {
            CampaignEx m24518f = c7359b.m24518f();
            if (m24518f != null) {
                String requestId = m24518f.getRequestId();
                str2 = m24518f.getRequestIdNotice();
                str = requestId;
            } else {
                str = "";
                str2 = str;
            }
            m24494a(C7535b.m25216d().m25238g(), c7359b.m24521i().toString(), c7359b.m24519g(), str, str2, c7359b.m24516d());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static void m24494a(Context context, String str, String str2, String str3, String str4, int i2) {
        if (C7714ac.m26204a().m26214a("metrics", "e_t_l", C7714ac.m26204a().m26213a("e_t_l", 0)) == 1) {
            C7697m.m26065a().m26079a(context, str, str2, str3, str4, i2);
            return;
        }
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer("key=2000105&");
                stringBuffer.append("url=" + URLEncoder.encode(str2, C7199b.f17716L) + C7198a.i.f17665c);
                stringBuffer.append("type=" + i2 + C7198a.i.f17665c);
                if (!TextUtils.isEmpty(C7604a.f20488l)) {
                    stringBuffer.append("b=" + C7604a.f20488l + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(C7604a.f20489m)) {
                    stringBuffer.append("c=" + C7604a.f20489m + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid=").append(str3).append(C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid_n=").append(str4).append(C7198a.i.f17665c);
                }
                stringBuffer.append("reason=" + URLEncoder.encode(str, C7199b.f17716L));
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(stringBuffer.toString());
                } else {
                    m24493a(context, stringBuffer.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static void m24493a(final Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            new C7687a(context).post(0, C7658d.m25828a().f20754a, C7701q.m26125a(str, context), new AbstractC7688b() { // from class: com.mbridge.msdk.click.a.a.1
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str2) {
                    C7712aa.m26198d(C7358a.f19157l, str2);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str2) {
                    C7599l c7599l = new C7599l();
                    c7599l.m25569c(str);
                    c7599l.m25564a(System.currentTimeMillis());
                    c7599l.m25563a(0);
                    c7599l.m25567b("POST");
                    c7599l.m25565a(C7658d.m25828a().f20754a);
                    C7552n.m25368a(C7546h.m25341a(context)).m25373a(c7599l);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f19157l, e2.getMessage());
        }
    }

    /* renamed from: a */
    private void m24498a(String str) {
        Message obtainMessage = this.f19163r.obtainMessage();
        obtainMessage.what = 1;
        obtainMessage.obj = str;
        this.f19163r.sendMessageDelayed(obtainMessage, f19147b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24499a(String str, int i2) {
        String str2;
        C7360c c7360c = this.f19161n;
        if (c7360c != null) {
            C7359b mo24527b = c7360c.mo24527b(str);
            this.f19161n.mo24525a(str);
            if (mo24527b == null) {
                C7359b c7359b = this.f19160m.get(str);
                if (c7359b == null || System.currentTimeMillis() > c7359b.m24522j() + f19150e || c7359b.m24520h() >= f19148c || i2 == C7359b.f19169b) {
                    return;
                }
                m24498a(str);
                return;
            }
            if (System.currentTimeMillis() <= mo24527b.m24522j() + f19150e) {
                mo24527b.m24506a(i2);
                this.f19160m.put(str, mo24527b);
                if (C7723al.m26322c(str) == 0) {
                    str2 = str + "?" + f19146a;
                } else {
                    str2 = str + C7198a.i.f17665c + f19146a;
                }
                C7357a.m24458a(C7535b.m25216d().m25238g(), mo24527b.m24518f(), mo24527b.m24517e(), str2, mo24527b.m24510a(), mo24527b.m24514b(), mo24527b.m24516d());
                return;
            }
            if (i2 != C7359b.f19169b) {
                m24497a(mo24527b);
            }
        }
    }

    /* renamed from: a */
    private boolean m24500a(int i2) {
        return i2 == f19155j || i2 == f19154i;
    }

    /* renamed from: b */
    private boolean m24503b(int i2) {
        return i2 == f19152g || i2 == f19153h;
    }

    /* renamed from: a */
    public final void m24504a(String str, String str2, CampaignEx campaignEx, String str3, boolean z, boolean z2, int i2) {
        if (!(m24500a(i2) || m24503b(i2) || i2 == f19156k) || TextUtils.isEmpty(str)) {
            return;
        }
        String replace = str.replace("?" + f19146a, "").replace(C7198a.i.f17665c + f19146a, "");
        if (this.f19160m == null) {
            this.f19160m = new ConcurrentHashMap<>();
        }
        C7359b remove = this.f19160m.remove(replace);
        if (remove == null) {
            remove = new C7359b(str, str2);
            remove.m24511b(i2);
            remove.m24509a(z);
            remove.m24513b(z2);
            remove.m24507a(campaignEx);
            remove.m24508a(str3);
        } else if (remove.m24515c() != C7359b.f19169b) {
            remove.m24512b(str2);
        }
        if (!((m24500a(i2) && f19158o != 0) || (m24503b(i2) && f19159p != 0) || i2 == f19156k)) {
            m24497a(remove);
            return;
        }
        if (System.currentTimeMillis() >= remove.m24522j() + f19150e) {
            if (remove.m24515c() == C7359b.f19168a) {
                m24497a(remove);
                return;
            }
            return;
        }
        if (this.f19161n == null) {
            this.f19161n = new C7360c(f19149d);
        }
        this.f19161n.mo24526a(replace, remove);
        if (remove.m24515c() == C7359b.f19168a) {
            if (remove.m24520h() <= f19148c) {
                m24498a(replace);
            } else {
                m24497a(remove);
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m24495a(C7358a c7358a) {
        C7360c c7360c = c7358a.f19161n;
        if (c7360c != null) {
            Iterator<String> it = c7360c.mo24524a().iterator();
            while (it.hasNext()) {
                c7358a.m24499a(it.next(), C7359b.f19169b);
            }
        }
    }
}
