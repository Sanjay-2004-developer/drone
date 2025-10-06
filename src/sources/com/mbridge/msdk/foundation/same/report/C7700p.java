package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.entity.C7591d;
import com.mbridge.msdk.foundation.entity.C7599l;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7552n;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.vungle.ads.internal.p424ui.AdActivity;
import java.io.File;
import java.net.URLEncoder;

/* compiled from: ReportController.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.p */
/* loaded from: classes3.dex */
public class C7700p {

    /* renamed from: a */
    public static final String f21008a = "p";

    /* renamed from: b */
    private final Context f21009b;

    /* renamed from: c */
    private int f21010c;

    public C7700p(Context context, int i2) {
        this.f21009b = context;
        this.f21010c = i2;
    }

    public C7700p(Context context) {
        this.f21010c = 0;
        this.f21009b = context.getApplicationContext();
    }

    /* renamed from: a */
    public final void m26114a(int i2, String str) {
        new C7687a(this.f21009b).post(0, C7658d.m25828a().f20754a, C7701q.m26127a(NotificationCompat.CATEGORY_EVENT, C7701q.m26128a((Campaign) null, i2, AdActivity.REQUEST_KEY_EXTRA), this.f21009b, str), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.1
            @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
            public final void onFailed(String str2) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
            public final void onSuccess(String str2) {
            }
        });
    }

    /* renamed from: a */
    public final void m26115a(final C7599l c7599l, final Boolean bool) {
        if (c7599l != null) {
            if (c7599l.m25568c().equals("GET")) {
                new C7687a(this.f21009b).get(0, c7599l.m25566b(), null, new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.12
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onSuccess(String str) {
                        C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.p.12.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    if (C7700p.this.f21009b != null && c7599l != null) {
                                        C7552n.m25368a(C7546h.m25341a(C7700p.this.f21009b)).m25372a(c7599l.m25566b());
                                        if (!bool.booleanValue() || C7552n.m25368a(C7546h.m25341a(C7700p.this.f21009b)).m25376b() <= 20) {
                                            return;
                                        }
                                        C7536c.m25244a().m25253c();
                                    }
                                } catch (Exception e2) {
                                    if (MBridgeConstans.DEBUG) {
                                        C7712aa.m26196b(C7700p.f21008a, "reportNetError", e2);
                                    }
                                }
                            }
                        });
                    }
                });
                return;
            }
            if (c7599l.m25568c().equals("POST")) {
                C7687a c7687a = new C7687a(this.f21009b);
                if (TextUtils.isEmpty(c7599l.m25570d())) {
                    return;
                }
                C7663d m26126a = C7701q.m26126a(c7599l.m25570d(), this.f21009b, c7599l.m25562a());
                if (c7599l.m25571e() > 0) {
                    m26126a.m25843a("retry", c7599l.m25571e() + "");
                }
                c7687a.post(0, c7599l.m25566b(), m26126a, new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.13
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onSuccess(String str) {
                        C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.p.13.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (C7700p.this.f21009b == null || c7599l == null) {
                                    return;
                                }
                                try {
                                    C7552n.m25368a(C7546h.m25341a(C7700p.this.f21009b)).m25375a(c7599l.m25570d(), c7599l.m25566b(), c7599l.m25572f());
                                    if (!bool.booleanValue() || C7552n.m25368a(C7546h.m25341a(C7700p.this.f21009b)).m25371a() <= 0) {
                                        return;
                                    }
                                    C7536c.m25244a().m25253c();
                                } catch (Exception e2) {
                                    if (MBridgeConstans.DEBUG) {
                                        C7712aa.m26196b(C7700p.f21008a, "reportNetError", e2);
                                    }
                                }
                            }
                        });
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str) {
                        C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.p.13.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (C7700p.this.f21009b == null || c7599l == null) {
                                    return;
                                }
                                C7552n.m25368a(C7546h.m25341a(C7700p.this.f21009b)).m25373a(c7599l);
                            }
                        });
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public final void m26118a(String str, String str2, String str3) {
        try {
            C7687a c7687a = new C7687a(this.f21009b);
            String str4 = "click_type=" + URLEncoder.encode("1", C7199b.f17716L) + "&cid=" + URLEncoder.encode(str, C7199b.f17716L) + "&unit_id=" + URLEncoder.encode(str2, C7199b.f17716L) + "&key=" + URLEncoder.encode("2000027", C7199b.f17716L) + "&http_url=" + URLEncoder.encode(str3, C7199b.f17716L);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(str4);
            } else {
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(str4, this.f21009b, str2), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.2
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str5) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onSuccess(String str5) {
                    }
                });
            }
        } catch (Exception e2) {
            C7712aa.m26198d(f21008a, e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m26117a(String str, final File file) {
        new C7687a(this.f21009b).post(0, C7658d.m25828a().f20754a, C7701q.m26124a(this.f21009b, str), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.3
            @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
            public final void onFailed(String str2) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
            public final void onSuccess(String str2) {
                File file2 = file;
                if (file2 != null) {
                    file2.delete();
                }
            }
        });
    }

    /* renamed from: a */
    public final void m26119a(final String str, String str2, String str3, Frame frame) {
        C7687a c7687a = new C7687a(this.f21009b);
        C7663d m26126a = C7701q.m26126a(str2, this.f21009b, str3);
        if (frame != null) {
            m26126a.m25843a("session_id", frame.getSessionId());
            m26126a.m25843a(CampaignUnit.JSON_KEY_PARENT_SESSION_ID, frame.getParentSessionId());
        }
        c7687a.post(0, C7658d.m25828a().f20754a, m26126a, new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.4
            @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
            public final void onFailed(String str4) {
            }

            @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
            public final void onSuccess(String str4) {
                if ("click_duration".equals(str) || "load_duration".equals(str)) {
                    C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.p.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7536c.m25244a().m25253c();
                        }
                    });
                }
            }
        });
    }

    /* renamed from: a */
    public final void m26116a(String str, C7591d c7591d, String str2) {
        C7687a c7687a = new C7687a(this.f21009b);
        String m25443a = C7591d.m25443a(c7591d);
        if (TextUtils.isEmpty(m25443a)) {
            return;
        }
        if (C7695k.m26035a().m26047c()) {
            C7695k.m26035a().m26045a(m25443a);
        } else {
            c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(m25443a, this.f21009b, str2), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.5
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str3) {
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str3) {
                }
            });
        }
    }

    /* renamed from: a */
    public final void m26111a() {
        try {
            if (C7701q.m26148a()) {
                C7687a c7687a = new C7687a(this.f21009b);
                String m25239h = C7535b.m25216d().m25239h();
                C7353e m24393b = C7354f.m24384a().m24393b(m25239h);
                if (m24393b == null) {
                    m24393b = C7354f.m24384a().m24392b();
                }
                int m24252L = m24393b.m24252L();
                String str = "key=2000053&Appid=" + m25239h + "&uptips2=" + m24393b.m24251K() + "&info_status=" + C7534a.m25189a().m25208c() + "&iseu=" + m24252L;
                String a2 = C7748w.m26348a();
                if (!TextUtils.isEmpty(a2)) {
                    str = str + "&gaid=" + a2;
                }
                String str2 = str + "&GDPR_area=" + m24393b.m24273aB() + "&GDPR_consent=" + C7534a.m25189a().m25211f();
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(str2);
                    return;
                }
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(str2, this.f21009b, ""), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.6
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str3) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onSuccess(String str3) {
                    }
                });
                C7701q.m26149b();
            }
        } catch (Throwable th) {
            C7712aa.m26198d(f21008a, th.getMessage());
        }
    }

    /* renamed from: a */
    public final void m26113a(int i2, int i3, String str, String str2, String str3) {
        try {
            C7687a c7687a = new C7687a(this.f21009b);
            StringBuilder sb = new StringBuilder("key=");
            sb.append(URLEncoder.encode("2000058", C7199b.f17716L));
            sb.append("&appid=");
            sb.append(URLEncoder.encode(C7535b.m25216d().m25239h(), C7199b.f17716L));
            sb.append("&dl_type=");
            sb.append(URLEncoder.encode(i2 + "", C7199b.f17716L));
            sb.append("&dl_link_type=");
            sb.append(URLEncoder.encode(i3 + "", C7199b.f17716L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(str, C7199b.f17716L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(str2, C7199b.f17716L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(str3, C7199b.f17716L));
            sb.append("&tgt_v=");
            sb.append(URLEncoder.encode(C7748w.m26442k(this.f21009b) + "", C7199b.f17716L));
            sb.append("&app_v_n=");
            sb.append(URLEncoder.encode(C7748w.m26441j(this.f21009b) + "", C7199b.f17716L));
            sb.append("&app_v_c=");
            sb.append(URLEncoder.encode(C7748w.m26438i(this.f21009b) + "", C7199b.f17716L));
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(sb.toString());
            } else {
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), this.f21009b, ""), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.7
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str4) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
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

    /* renamed from: a */
    public final void m26121a(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            if (TextUtils.isEmpty(str5)) {
                return;
            }
            C7687a c7687a = new C7687a(this.f21009b);
            StringBuilder sb = new StringBuilder();
            if (z) {
                sb.append("hb=1&");
            }
            sb.append("key=");
            sb.append(URLEncoder.encode("2000066", C7199b.f17716L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(str, C7199b.f17716L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(str2, C7199b.f17716L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(str3, C7199b.f17716L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str4, C7199b.f17716L));
            sb.append("&err_method=");
            sb.append(str5);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(sb.toString());
            } else {
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), this.f21009b, str4), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.8
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str6) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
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

    /* renamed from: b */
    public final void m26122b(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            C7687a c7687a = new C7687a(this.f21009b);
            StringBuilder sb = new StringBuilder();
            if (z) {
                sb.append("hb=1&");
            }
            sb.append("key=");
            sb.append(URLEncoder.encode("2000065", C7199b.f17716L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(str, C7199b.f17716L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(str2, C7199b.f17716L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(str3, C7199b.f17716L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str4, C7199b.f17716L));
            sb.append("&click_url=");
            sb.append(URLEncoder.encode(str5, C7199b.f17716L));
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(sb.toString());
            } else {
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), this.f21009b, str4), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.9
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str6) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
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

    /* renamed from: a */
    public final void m26120a(String str, String str2, String str3, String str4, String str5) {
        try {
            C7687a c7687a = new C7687a(this.f21009b);
            StringBuilder sb = new StringBuilder("key=");
            int m26456r = C7748w.m26456r(this.f21009b);
            sb.append(URLEncoder.encode("2000071", C7199b.f17716L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(str, C7199b.f17716L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(str2, C7199b.f17716L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(str3, C7199b.f17716L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str4, C7199b.f17716L));
            sb.append("&reason=");
            sb.append(URLEncoder.encode(str5, C7199b.f17716L));
            sb.append("&network_type=");
            sb.append(URLEncoder.encode(m26456r + "", C7199b.f17716L));
            sb.append("&result=");
            sb.append(URLEncoder.encode("0", C7199b.f17716L));
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(sb.toString());
            } else {
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), this.f21009b, str4), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.10
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str6) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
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

    /* renamed from: a */
    public final void m26112a(int i2, int i3, int i4, String str, String str2) {
        try {
            C7687a c7687a = new C7687a(this.f21009b);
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
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(sb.toString());
            } else {
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), this.f21009b, ""), new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.p.11
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onSuccess(String str3) {
                        C7712aa.m26192a("", "reportSettingLoadFailed onSuccess");
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str3) {
                        C7712aa.m26192a("", "reportSettingLoadFailed onFailed:" + str3);
                    }
                });
            }
        } catch (Throwable unused) {
            C7712aa.m26198d(f21008a, "reportSettingLoadFailed onFailed");
        }
    }
}
