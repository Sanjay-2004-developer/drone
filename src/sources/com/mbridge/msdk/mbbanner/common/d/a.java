package com.mbridge.msdk.mbbanner.common.d;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.w;
import java.net.URLEncoder;
import java.util.HashMap;

/* compiled from: BannerReport.java */
/* loaded from: classes3.dex */
public final class a {
    public static void a(String str, CampaignEx campaignEx, String str2) {
        try {
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(b.d().g());
            StringBuilder sb = new StringBuilder();
            if (campaignEx.isBidCampaign()) {
                sb.append("hb=1&");
            }
            sb.append("key=");
            sb.append(URLEncoder.encode("2000070", com.ironsource.sdk.constants.b.L));
            sb.append("&rid_n=");
            sb.append(URLEncoder.encode(campaignEx.getRequestIdNotice(), com.ironsource.sdk.constants.b.L));
            sb.append("&rid=");
            sb.append(URLEncoder.encode(campaignEx.getRequestId(), com.ironsource.sdk.constants.b.L));
            sb.append("&cid=");
            sb.append(URLEncoder.encode(campaignEx.getId(), com.ironsource.sdk.constants.b.L));
            sb.append("&unit_id=");
            sb.append(URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            sb.append("&click_url=");
            sb.append(URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L));
            sb.append("&network_type=");
            sb.append(URLEncoder.encode(String.valueOf(w.r(b.d().g())), com.ironsource.sdk.constants.b.L));
            if (k.a().c()) {
                k.a().a(sb.toString());
            } else {
                aVar.post(0, d.a().f13865a, q.a(sb.toString(), b.d().g(), str), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.mbbanner.common.d.a.1
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str3) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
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

    public static void a(com.mbridge.msdk.mbbanner.common.a.a aVar, String str) {
        if (aVar != null) {
            aVar.a("2000068");
            if (k.a().c()) {
                k.a().a(aVar.b());
            } else {
                n.a(aVar.b(), b.d().g(), str);
            }
        }
    }

    public static void a(String str, String str2, String str3, String str4, int i2) {
        m.a().a(str, str3, str4, str2, i2 + "", new HashMap());
    }
}
