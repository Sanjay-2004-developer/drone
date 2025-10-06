package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.C7599l;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7552n;
import com.mbridge.msdk.foundation.same.net.C7636b;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.report.C7679b;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;

/* compiled from: DefaultReport.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.f */
/* loaded from: classes3.dex */
public final class C7690f implements InterfaceC7699o {
    @Override // com.mbridge.msdk.foundation.same.report.InterfaceC7699o
    /* renamed from: a */
    public final void mo26023a(Context context, C7679b.b bVar, C7679b c7679b, C7663d c7663d) throws Exception {
        if (c7679b == null || c7663d == null) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("CommonReport", "reportEvent or params or reportEvent is null");
                return;
            }
            return;
        }
        C7687a c7687a = new C7687a(context);
        if (c7679b.m25939l() == null) {
            new C7636b();
        }
        if (c7679b.m25937j()) {
            if (C7695k.m26035a().m26047c() && !TextUtils.isEmpty(c7679b.m25943p())) {
                C7695k.m26035a().m26045a(c7679b.m25943p());
            } else {
                c7687a.postFocusReport(0, C7658d.m25828a().f20754a, c7663d, new a(context, bVar, c7679b, c7663d));
            }
        } else if (C7695k.m26035a().m26047c() && !TextUtils.isEmpty(c7679b.m25943p())) {
            C7695k.m26035a().m26045a(c7679b.m25943p());
        } else {
            c7687a.post(0, C7658d.m25828a().f20754a, c7663d, new a(context, bVar, c7679b, c7663d));
        }
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a("CommonReport", "report: key = " + c7679b.m25936i() + " retry = " + c7679b.m25938k() + " isFocusReport = " + c7679b.m25937j() + " isTimer = " + c7679b.m25942o() + "\ndata = " + c7679b.m25943p());
        }
    }

    /* compiled from: DefaultReport.java */
    /* renamed from: com.mbridge.msdk.foundation.same.report.f$a */
    private static final class a extends AbstractC7688b {

        /* renamed from: a */
        private final Context f20947a;

        /* renamed from: b */
        private final C7679b.b f20948b;

        /* renamed from: c */
        private final C7679b f20949c;

        /* renamed from: d */
        private final C7663d f20950d;

        /* renamed from: e */
        private final boolean f20951e;

        private a(Context context, C7679b.b bVar, C7679b c7679b, C7663d c7663d) {
            this.f20947a = context;
            this.f20948b = bVar;
            this.f20949c = c7679b;
            this.f20950d = c7663d;
            this.f20951e = c7679b.m25938k();
        }

        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
        public final void onSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("CommonReport", "report success: " + str);
            }
        }

        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
        public final void onFailed(String str) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("CommonReport", "report failed: " + str + " and isRetry = " + this.f20951e);
            }
            C7679b c7679b = this.f20949c;
            if (c7679b == null || !this.f20951e || this.f20947a == null) {
                return;
            }
            final String m25943p = c7679b.m25943p();
            if (TextUtils.isEmpty(m25943p)) {
                return;
            }
            final long m25944q = this.f20949c.m25944q();
            if (m25944q <= 0) {
                m25944q = System.currentTimeMillis();
            }
            final Context context = this.f20947a;
            this.f20949c.m25930c().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.f.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (TextUtils.isEmpty(m25943p) || context == null) {
                        return;
                    }
                    try {
                        C7599l c7599l = new C7599l();
                        c7599l.m25569c(m25943p);
                        c7599l.m25564a(m25944q);
                        c7599l.m25563a(0);
                        c7599l.m25567b("POST");
                        c7599l.m25565a(C7658d.m25828a().f20754a);
                        C7552n.m25368a(C7546h.m25341a(context)).m25373a(c7599l);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("CommonReport", "createReportDataThread error: " + e2.getMessage());
                        }
                    }
                }
            });
        }
    }
}
