package com.mbridge.msdk.mbnative.d;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.Campaign;
import java.util.List;

/* compiled from: NativeReport.java */
/* loaded from: classes3.dex */
public final class a {
    public static void a(final Context context, List<Campaign> list, String str) {
        if (context == null || list == null) {
            return;
        }
        try {
            if (list.size() <= 0 || TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000048&");
            append.append("st=" + System.currentTimeMillis() + a.i.f11174c);
            if (list != null && list.size() > 0) {
                append = append.append("cid=" + list.get(0).getId() + a.i.f11174c);
            }
            append.append("network_type=" + w.r(context) + a.i.f11174c);
            append.append("unit_id=" + str + a.i.f11174c);
            if (list != null && list.size() > 1) {
                CampaignEx campaignEx = (CampaignEx) list.get(0);
                if (campaignEx.isBidCampaign()) {
                    append.append("hb=1&");
                }
                if (af.b(campaignEx)) {
                    append.append("rtins_type=").append(campaignEx.getRtinsType()).append(a.i.f11174c);
                }
                append = append.append("rid=" + campaignEx.getRequestId() + a.i.f11174c).append("rid_n=" + campaignEx.getRequestIdNotice());
            } else if (list.size() == 1) {
                CampaignEx campaignEx2 = (CampaignEx) list.get(0);
                if (campaignEx2.isBidCampaign()) {
                    append.append("hb=1&");
                }
                if (af.b(campaignEx2)) {
                    append.append("rtins_type=").append(campaignEx2.getRtinsType()).append(a.i.f11174c);
                }
                append = append.append("rid=" + campaignEx2.getRequestId() + a.i.f11174c).append("rid_n=" + campaignEx2.getRequestIdNotice());
            }
            if (k.a().c()) {
                k.a().a(append.toString());
                return;
            }
            final String stringBuffer = append.toString();
            if (context == null || TextUtils.isEmpty(stringBuffer) || TextUtils.isEmpty(str)) {
                return;
            }
            try {
                new com.mbridge.msdk.foundation.same.report.d.a(context).post(0, d.a().f13865a, q.a(stringBuffer, context, str), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.mbnative.d.a.1
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str2) {
                        aa.d("NativeReport", str2);
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str2) {
                        l lVar = new l();
                        lVar.c(stringBuffer);
                        lVar.a(System.currentTimeMillis());
                        lVar.a(0);
                        lVar.b("POST");
                        lVar.a(d.a().f13865a);
                        n.a(h.a(context)).a(lVar);
                        aa.d("NativeReport", str2);
                    }
                });
            } catch (Exception e2) {
                e2.printStackTrace();
                aa.d("NativeReport", e2.getMessage());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(final Context context, String str, String str2, boolean z, CampaignEx campaignEx) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                StringBuffer append = new StringBuffer().append("key=2000047&");
                append.append("network_type=" + w.r(context) + a.i.f11174c);
                append.append("unit_id=" + str2 + a.i.f11174c);
                append.append("st=" + System.currentTimeMillis() + a.i.f11174c);
                if (campaignEx != null) {
                    append.append("cid=" + campaignEx.getId() + a.i.f11174c);
                    append.append("adtp=" + campaignEx.getAdType() + a.i.f11174c);
                    append = append.append("rid=" + campaignEx.getRequestId()).append(a.i.f11174c).append("rid_n=" + campaignEx.getRequestIdNotice() + a.i.f11174c);
                }
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = com.mbridge.msdk.foundation.controller.b.f13362c.get(str2);
                    StringBuilder sb = new StringBuilder("u_stid=");
                    if (str3 == null) {
                        str3 = "";
                    }
                    sb.append(str3);
                    sb.append(a.i.f11174c);
                    append.append(sb.toString());
                }
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13632l)) {
                    append.append("b=" + com.mbridge.msdk.foundation.same.a.f13632l + a.i.f11174c);
                }
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f13633m)) {
                    append.append("c=" + com.mbridge.msdk.foundation.same.a.f13633m + a.i.f11174c);
                }
                if (z) {
                    append.append("hb=1&");
                }
                append.append("reason=" + str);
                if (k.a().c()) {
                    k.a().a(append.toString());
                    return;
                }
                final String stringBuffer = append.toString();
                if (context == null || TextUtils.isEmpty(stringBuffer)) {
                    return;
                }
                try {
                    new com.mbridge.msdk.foundation.same.report.d.a(context).post(0, d.a().f13865a, q.a(stringBuffer, context), new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.mbnative.d.a.2
                        @Override // com.mbridge.msdk.foundation.same.report.d.b
                        public final void onSuccess(String str4) {
                            aa.d("NativeReport", str4);
                        }

                        @Override // com.mbridge.msdk.foundation.same.report.d.b
                        public final void onFailed(String str4) {
                            l lVar = new l();
                            lVar.c(stringBuffer);
                            lVar.a(System.currentTimeMillis());
                            lVar.a(0);
                            lVar.b("POST");
                            lVar.a(d.a().f13865a);
                            n.a(h.a(context)).a(lVar);
                            aa.d("NativeReport", str4);
                        }
                    });
                } catch (Exception e2) {
                    e2.printStackTrace();
                    aa.d("NativeReport", e2.getMessage());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
