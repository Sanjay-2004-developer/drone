package com.mbridge.msdk.splash.p392e;

import android.content.Context;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.splash.p387a.C8117b;
import java.net.URLEncoder;

/* compiled from: SplashReport.java */
/* renamed from: com.mbridge.msdk.splash.e.a */
/* loaded from: classes3.dex */
public final class C8129a {
    /* renamed from: a */
    public static void m27791a(Context context, CampaignEx campaignEx, String str, String str2, long j2, int i2) {
        if (campaignEx != null) {
            try {
                if (campaignEx.isMraid()) {
                    C7601n c7601n = new C7601n();
                    c7601n.m25634n(campaignEx.getRequestId());
                    c7601n.m25638p(campaignEx.getRequestIdNotice());
                    c7601n.m25642r(campaignEx.getId());
                    c7601n.m25615e(i2);
                    c7601n.m25648u(String.valueOf(System.currentTimeMillis() - j2));
                    c7601n.m25618f("");
                    c7601n.m25646t(str2);
                    c7601n.m25622h("6");
                    c7601n.m25606b(C7601n.f20431a);
                    C7698n.m26107b(c7601n, str, campaignEx);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m27797a(String str, CampaignEx campaignEx) {
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        C7601n c7601n = new C7601n("2000061", campaignEx.getId(), campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), str, C7748w.m26456r(C7535b.m25216d().m25238g()));
        c7601n.m25606b(C7601n.f20431a);
        C7698n.m26106b(c7601n, C7535b.m25216d().m25238g(), str);
    }

    /* renamed from: a */
    public static void m27798a(String str, CampaignEx campaignEx, String str2) {
        try {
            C7687a c7687a = new C7687a(C7535b.m25216d().m25238g());
            StringBuilder sb = new StringBuilder();
            if (campaignEx.isBidCampaign()) {
                sb.append("hb=1&");
            }
            sb.append("key=");
            sb.append(URLEncoder.encode("2000070", C7199b.f17716L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(campaignEx.getRequestId(), C7199b.f17716L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(campaignEx.getRequestIdNotice(), C7199b.f17716L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(campaignEx.getId(), C7199b.f17716L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str, C7199b.f17716L));
            sb.append("&click_url=");
            sb.append(URLEncoder.encode(str2, C7199b.f17716L));
            sb.append("&network_type=");
            sb.append(URLEncoder.encode(String.valueOf(C7748w.m26456r(C7535b.m25216d().m25238g())), C7199b.f17716L));
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(sb.toString());
            } else {
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), C7535b.m25216d().m25238g(), str), new AbstractC7688b() { // from class: com.mbridge.msdk.splash.e.a.1
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str3) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onSuccess(String str3) {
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
    public static void m27794a(CampaignEx campaignEx, String str, String str2) {
        m27793a(campaignEx, str, 2, str2);
    }

    /* renamed from: a */
    public static void m27792a(CampaignEx campaignEx, String str) {
        m27793a(campaignEx, "", 1, str);
    }

    /* renamed from: a */
    private static void m27793a(CampaignEx campaignEx, String str, int i2, String str2) {
        m27795a(C8117b.m27559a().m27566c(campaignEx.getId()).m27564b(str2).m27567d(campaignEx.getRequestId()).m27570g(campaignEx.getRequestIdNotice()).m27569f(str).m27563b(i2).m27561a(campaignEx.isBidCampaign()), str2);
    }

    /* renamed from: a */
    private static void m27795a(C8117b c8117b, String str) {
        if (c8117b != null) {
            c8117b.m27560a("2000068");
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(c8117b.m27565b());
            } else {
                C7698n.m26105a(c8117b.m27565b(), C7535b.m25216d().m25238g(), str);
            }
        }
    }

    /* renamed from: a */
    public static void m27796a(C8117b c8117b, String str, int i2) {
        if (c8117b != null) {
            c8117b.m27560a("2000069");
            c8117b.m27562a(i2);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(c8117b.m27565b());
            } else {
                C7698n.m26105a(c8117b.m27565b(), C7535b.m25216d().m25238g(), str);
            }
        }
    }

    /* renamed from: a */
    public static void m27790a(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25536l() == null) {
            return;
        }
        C7357a.m24459a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25536l(), false, false);
    }

    /* renamed from: b */
    public static void m27799b(CampaignEx campaignEx, String str) {
        try {
            C7687a c7687a = new C7687a(C7535b.m25216d().m25238g());
            StringBuilder sb = new StringBuilder("key=");
            sb.append(URLEncoder.encode("2000092", C7199b.f17716L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(campaignEx.getRequestId(), C7199b.f17716L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(campaignEx.getRequestIdNotice(), C7199b.f17716L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(campaignEx.getId(), C7199b.f17716L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str, C7199b.f17716L));
            sb.append("&network_type=");
            sb.append(URLEncoder.encode(String.valueOf(C7748w.m26456r(C7535b.m25216d().m25238g())), C7199b.f17716L));
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(sb.toString());
            } else {
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), C7535b.m25216d().m25238g(), str), new AbstractC7688b() { // from class: com.mbridge.msdk.splash.e.a.2
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onSuccess(String str2) {
                        C7712aa.m26192a("", "FLBClick REPORT SUCCESS");
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str2) {
                        C7712aa.m26192a("", "FLBClick REPORT FAILED");
                    }
                });
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }
}
