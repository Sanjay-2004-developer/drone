package com.mbridge.msdk.mbbanner.common.p366d;

import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbbanner.common.p363a.C7788a;
import java.net.URLEncoder;
import java.util.HashMap;

/* compiled from: BannerReport.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.d.a */
/* loaded from: classes3.dex */
public final class C7807a {
    /* renamed from: a */
    public static void m26791a(String str, CampaignEx campaignEx, String str2) {
        try {
            C7687a c7687a = new C7687a(C7535b.m25216d().m25238g());
            StringBuilder sb = new StringBuilder();
            if (campaignEx.isBidCampaign()) {
                sb.append("hb=1&");
            }
            sb.append("key=");
            sb.append(URLEncoder.encode("2000070", C7199b.f17716L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(campaignEx.getRequestIdNotice(), C7199b.f17716L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(campaignEx.getRequestId(), C7199b.f17716L));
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
                c7687a.post(0, C7658d.m25828a().f20754a, C7701q.m26126a(sb.toString(), C7535b.m25216d().m25238g(), str), new AbstractC7688b() { // from class: com.mbridge.msdk.mbbanner.common.d.a.1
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
    public static void m26790a(C7788a c7788a, String str) {
        if (c7788a != null) {
            c7788a.m26669a("2000068");
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(c7788a.m26672b());
            } else {
                C7698n.m26105a(c7788a.m26672b(), C7535b.m25216d().m25238g(), str);
            }
        }
    }

    /* renamed from: a */
    public static void m26792a(String str, String str2, String str3, String str4, int i2) {
        C7697m.m26065a().m26087a(str, str3, str4, str2, i2 + "", new HashMap());
    }
}
