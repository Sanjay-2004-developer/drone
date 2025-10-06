package com.mbridge.msdk.advanced.p307c;

import android.content.Context;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.advanced.common.C7327c;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7748w;
import java.net.URLEncoder;

/* compiled from: NativeAdvancedReport.java */
/* renamed from: com.mbridge.msdk.advanced.c.a */
/* loaded from: classes3.dex */
public final class C7324a {
    /* renamed from: a */
    public static void m24129a(Context context, CampaignEx campaignEx, String str, String str2, long j2, int i2) {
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
                    c7601n.m25622h("8");
                    c7601n.m25606b(C7601n.f20431a);
                    C7698n.m26107b(c7601n, str, campaignEx);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m24131a(String str, CampaignEx campaignEx, String str2) {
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
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), C7535b.m25216d().m25238g(), str), new AbstractC7688b() { // from class: com.mbridge.msdk.advanced.c.a.1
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
    public static void m24130a(C7327c c7327c, String str) {
        if (c7327c != null) {
            c7327c.m24140a("2000067");
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(c7327c.m24145b());
            } else {
                C7698n.m26105a(c7327c.m24145b(), C7535b.m25216d().m25238g(), str);
            }
        }
    }

    /* renamed from: b */
    public static void m24132b(C7327c c7327c, String str) {
        if (c7327c != null) {
            c7327c.m24140a("2000068");
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(c7327c.m24145b());
            } else {
                C7698n.m26105a(c7327c.m24145b(), C7535b.m25216d().m25238g(), str);
            }
        }
    }
}
