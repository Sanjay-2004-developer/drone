package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.File;
import java.net.URLEncoder;

/* compiled from: ReportController.java */
/* loaded from: classes3.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public static final String f14099a = "p";

    /* renamed from: b, reason: collision with root package name */
    private final Context f14100b;

    /* renamed from: c, reason: collision with root package name */
    private int f14101c;

    public p(Context context, int i2) {
        this.f14100b = context;
        this.f14101c = i2;
    }

    public p(Context context) {
        this.f14101c = 0;
        this.f14100b = context.getApplicationContext();
    }

    public final void a(int i2, String str) {
        new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b).post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(NotificationCompat.CATEGORY_EVENT, q.a((Campaign) null, i2, AdActivity.REQUEST_KEY_EXTRA), this.f14100b, str), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.1
            @Override // com.mbridge.msdk.foundation.same.report.d.b
            public final void onFailed(String str2) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.d.b
            public final void onSuccess(String str2) {
            }
        });
    }

    public final void a(final com.mbridge.msdk.foundation.entity.l lVar, final Boolean bool) {
        if (lVar != null) {
            if (lVar.c().equals("GET")) {
                new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b).get(0, lVar.b(), null, new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.12
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str) {
                        com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.p.12.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    if (p.this.f14100b != null && lVar != null) {
                                        com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(p.this.f14100b)).a(lVar.b());
                                        if (!bool.booleanValue() || com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(p.this.f14100b)).b() <= 20) {
                                            return;
                                        }
                                        com.mbridge.msdk.foundation.controller.c.a().c();
                                    }
                                } catch (Exception e2) {
                                    if (MBridgeConstans.DEBUG) {
                                        aa.b(p.f14099a, "reportNetError", e2);
                                    }
                                }
                            }
                        });
                    }
                });
                return;
            }
            if (lVar.c().equals("POST")) {
                com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
                if (TextUtils.isEmpty(lVar.d())) {
                    return;
                }
                com.mbridge.msdk.foundation.same.net.h.d a2 = q.a(lVar.d(), this.f14100b, lVar.a());
                if (lVar.e() > 0) {
                    a2.a("retry", lVar.e() + "");
                }
                aVar.post(0, lVar.b(), a2, new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.13
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str) {
                        com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.p.13.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (p.this.f14100b == null || lVar == null) {
                                    return;
                                }
                                try {
                                    com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(p.this.f14100b)).a(lVar.d(), lVar.b(), lVar.f());
                                    if (!bool.booleanValue() || com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(p.this.f14100b)).a() <= 0) {
                                        return;
                                    }
                                    com.mbridge.msdk.foundation.controller.c.a().c();
                                } catch (Exception e2) {
                                    if (MBridgeConstans.DEBUG) {
                                        aa.b(p.f14099a, "reportNetError", e2);
                                    }
                                }
                            }
                        });
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str) {
                        com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.p.13.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (p.this.f14100b == null || lVar == null) {
                                    return;
                                }
                                com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.h.a(p.this.f14100b)).a(lVar);
                            }
                        });
                    }
                });
            }
        }
    }

    public final void a(String str, String str2, String str3) {
        try {
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
            String str4 = "click_type=" + URLEncoder.encode("1", com.ironsource.sdk.constants.b.L) + "&cid=" + URLEncoder.encode(str, com.ironsource.sdk.constants.b.L) + "&unit_id=" + URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L) + "&key=" + URLEncoder.encode("2000027", com.ironsource.sdk.constants.b.L) + "&http_url=" + URLEncoder.encode(str3, com.ironsource.sdk.constants.b.L);
            if (k.a().c()) {
                k.a().a(str4);
            } else {
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(str4, this.f14100b, str2), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.2
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str5) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str5) {
                    }
                });
            }
        } catch (Exception e2) {
            aa.d(f14099a, e2.getMessage());
        }
    }

    public final void a(String str, final File file) {
        new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b).post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(this.f14100b, str), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.3
            @Override // com.mbridge.msdk.foundation.same.report.d.b
            public final void onFailed(String str2) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.d.b
            public final void onSuccess(String str2) {
                File file2 = file;
                if (file2 != null) {
                    file2.delete();
                }
            }
        });
    }

    public final void a(final String str, String str2, String str3, Frame frame) {
        com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
        com.mbridge.msdk.foundation.same.net.h.d a2 = q.a(str2, this.f14100b, str3);
        if (frame != null) {
            a2.a("session_id", frame.getSessionId());
            a2.a(CampaignUnit.JSON_KEY_PARENT_SESSION_ID, frame.getParentSessionId());
        }
        aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a2, new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.4
            @Override // com.mbridge.msdk.foundation.same.report.d.b
            public final void onFailed(String str4) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.d.b
            public final void onSuccess(String str4) {
                if ("click_duration".equals(str) || "load_duration".equals(str)) {
                    com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.p.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.mbridge.msdk.foundation.controller.c.a().c();
                        }
                    });
                }
            }
        });
    }

    public final void a(String str, com.mbridge.msdk.foundation.entity.d dVar, String str2) {
        com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
        String a2 = com.mbridge.msdk.foundation.entity.d.a(dVar);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        if (k.a().c()) {
            k.a().a(a2);
        } else {
            aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(a2, this.f14100b, str2), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.5
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(String str3) {
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str3) {
                }
            });
        }
    }

    public final void a() {
        try {
            if (q.a()) {
                com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
                String h2 = com.mbridge.msdk.foundation.controller.b.d().h();
                com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(h2);
                if (b2 == null) {
                    b2 = com.mbridge.msdk.c.f.a().b();
                }
                int L = b2.L();
                String str = "key=2000053&Appid=" + h2 + "&uptips2=" + b2.K() + "&info_status=" + com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().c() + "&iseu=" + L;
                String a2 = w.a();
                if (!TextUtils.isEmpty(a2)) {
                    str = str + "&gaid=" + a2;
                }
                String str2 = str + "&GDPR_area=" + b2.aB() + "&GDPR_consent=" + com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().f();
                if (k.a().c()) {
                    k.a().a(str2);
                    return;
                }
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(str2, this.f14100b, ""), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.6
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str3) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str3) {
                    }
                });
                q.b();
            }
        } catch (Throwable th) {
            aa.d(f14099a, th.getMessage());
        }
    }

    public final void a(int i2, int i3, String str, String str2, String str3) {
        try {
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
            StringBuilder sb = new StringBuilder("key=");
            sb.append(URLEncoder.encode("2000058", com.ironsource.sdk.constants.b.L));
            sb.append("&appid=");
            sb.append(URLEncoder.encode(com.mbridge.msdk.foundation.controller.b.d().h(), com.ironsource.sdk.constants.b.L));
            sb.append("&dl_type=");
            sb.append(URLEncoder.encode(i2 + "", com.ironsource.sdk.constants.b.L));
            sb.append("&dl_link_type=");
            sb.append(URLEncoder.encode(i3 + "", com.ironsource.sdk.constants.b.L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(str3, com.ironsource.sdk.constants.b.L));
            sb.append("&tgt_v=");
            sb.append(URLEncoder.encode(w.k(this.f14100b) + "", com.ironsource.sdk.constants.b.L));
            sb.append("&app_v_n=");
            sb.append(URLEncoder.encode(w.j(this.f14100b) + "", com.ironsource.sdk.constants.b.L));
            sb.append("&app_v_c=");
            sb.append(URLEncoder.encode(w.i(this.f14100b) + "", com.ironsource.sdk.constants.b.L));
            if (k.a().c()) {
                k.a().a(sb.toString());
            } else {
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(sb.toString(), this.f14100b, ""), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.7
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str4) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str4) {
                    }
                });
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            if (TextUtils.isEmpty(str5)) {
                return;
            }
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
            StringBuilder sb = new StringBuilder();
            if (z) {
                sb.append("hb=1&");
            }
            sb.append("key=");
            sb.append(URLEncoder.encode("2000066", com.ironsource.sdk.constants.b.L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(str3, com.ironsource.sdk.constants.b.L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str4, com.ironsource.sdk.constants.b.L));
            sb.append("&err_method=");
            sb.append(str5);
            if (k.a().c()) {
                k.a().a(sb.toString());
            } else {
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(sb.toString(), this.f14100b, str4), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.8
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str6) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str6) {
                    }
                });
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public final void b(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
            StringBuilder sb = new StringBuilder();
            if (z) {
                sb.append("hb=1&");
            }
            sb.append("key=");
            sb.append(URLEncoder.encode("2000065", com.ironsource.sdk.constants.b.L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(str3, com.ironsource.sdk.constants.b.L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str4, com.ironsource.sdk.constants.b.L));
            sb.append("&click_url=");
            sb.append(URLEncoder.encode(str5, com.ironsource.sdk.constants.b.L));
            if (k.a().c()) {
                k.a().a(sb.toString());
            } else {
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(sb.toString(), this.f14100b, str4), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.9
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str6) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str6) {
                    }
                });
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5) {
        try {
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
            StringBuilder sb = new StringBuilder("key=");
            int r2 = w.r(this.f14100b);
            sb.append(URLEncoder.encode("2000071", com.ironsource.sdk.constants.b.L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(str3, com.ironsource.sdk.constants.b.L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str4, com.ironsource.sdk.constants.b.L));
            sb.append("&reason=");
            sb.append(URLEncoder.encode(str5, com.ironsource.sdk.constants.b.L));
            sb.append("&network_type=");
            sb.append(URLEncoder.encode(r2 + "", com.ironsource.sdk.constants.b.L));
            sb.append("&result=");
            sb.append(URLEncoder.encode("0", com.ironsource.sdk.constants.b.L));
            if (k.a().c()) {
                k.a().a(sb.toString());
            } else {
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(sb.toString(), this.f14100b, str4), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.10
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str6) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str6) {
                    }
                });
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(int i2, int i3, int i4, String str, String str2) {
        try {
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(this.f14100b);
            StringBuilder sb = new StringBuilder("key=2000112&st_net=");
            sb.append(i3);
            sb.append("&result=");
            sb.append(i2);
            sb.append("&type=");
            sb.append(i4);
            sb.append("&url=");
            sb.append(str2);
            sb.append("&reason=");
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            sb.append(str);
            if (k.a().c()) {
                k.a().a(sb.toString());
            } else {
                aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, q.a(sb.toString(), this.f14100b, ""), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.p.11
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str3) {
                        aa.a("", "reportSettingLoadFailed onSuccess");
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str3) {
                        aa.a("", "reportSettingLoadFailed onFailed:" + str3);
                    }
                });
            }
        } catch (Throwable unused) {
            aa.d(f14099a, "reportSettingLoadFailed onFailed");
        }
    }
}
