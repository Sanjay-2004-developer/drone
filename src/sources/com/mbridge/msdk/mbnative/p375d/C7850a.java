package com.mbridge.msdk.mbnative.p375d;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7599l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7552n;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.out.Campaign;
import java.util.List;

/* compiled from: NativeReport.java */
/* renamed from: com.mbridge.msdk.mbnative.d.a */
/* loaded from: classes3.dex */
public final class C7850a {
    /* renamed from: a */
    public static void m26978a(final Context context, List<Campaign> list, String str) {
        if (context == null || list == null) {
            return;
        }
        try {
            if (list.size() <= 0 || TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000048&");
            append.append("st=" + System.currentTimeMillis() + C7198a.i.f17665c);
            if (list != null && list.size() > 0) {
                append = append.append("cid=" + list.get(0).getId() + C7198a.i.f17665c);
            }
            append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
            append.append("unit_id=" + str + C7198a.i.f17665c);
            if (list != null && list.size() > 1) {
                CampaignEx campaignEx = (CampaignEx) list.get(0);
                if (campaignEx.isBidCampaign()) {
                    append.append("hb=1&");
                }
                if (C7717af.m26274b(campaignEx)) {
                    append.append("rtins_type=").append(campaignEx.getRtinsType()).append(C7198a.i.f17665c);
                }
                append = append.append("rid=" + campaignEx.getRequestId() + C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice());
            } else if (list.size() == 1) {
                CampaignEx campaignEx2 = (CampaignEx) list.get(0);
                if (campaignEx2.isBidCampaign()) {
                    append.append("hb=1&");
                }
                if (C7717af.m26274b(campaignEx2)) {
                    append.append("rtins_type=").append(campaignEx2.getRtinsType()).append(C7198a.i.f17665c);
                }
                append = append.append("rid=" + campaignEx2.getRequestId() + C7198a.i.f17665c).append("rid_n=" + campaignEx2.getRequestIdNotice());
            }
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(append.toString());
                return;
            }
            final String stringBuffer = append.toString();
            if (context == null || TextUtils.isEmpty(stringBuffer) || TextUtils.isEmpty(str)) {
                return;
            }
            try {
                new C7687a(context).post(0, C7658d.m25828a().f20754a, C7701q.m26126a(stringBuffer, context, str), new AbstractC7688b() { // from class: com.mbridge.msdk.mbnative.d.a.1
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onSuccess(String str2) {
                        C7712aa.m26198d("NativeReport", str2);
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str2) {
                        C7599l c7599l = new C7599l();
                        c7599l.m25569c(stringBuffer);
                        c7599l.m25564a(System.currentTimeMillis());
                        c7599l.m25563a(0);
                        c7599l.m25567b("POST");
                        c7599l.m25565a(C7658d.m25828a().f20754a);
                        C7552n.m25368a(C7546h.m25341a(context)).m25373a(c7599l);
                        C7712aa.m26198d("NativeReport", str2);
                    }
                });
            } catch (Exception e2) {
                e2.printStackTrace();
                C7712aa.m26198d("NativeReport", e2.getMessage());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26977a(final Context context, String str, String str2, boolean z, CampaignEx campaignEx) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                StringBuffer append = new StringBuffer().append("key=2000047&");
                append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                append.append("unit_id=" + str2 + C7198a.i.f17665c);
                append.append("st=" + System.currentTimeMillis() + C7198a.i.f17665c);
                if (campaignEx != null) {
                    append.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
                    append.append("adtp=" + campaignEx.getAdType() + C7198a.i.f17665c);
                    append = append.append("rid=" + campaignEx.getRequestId()).append(C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice() + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = C7535b.f20180c.get(str2);
                    StringBuilder sb = new StringBuilder("u_stid=");
                    if (str3 == null) {
                        str3 = "";
                    }
                    sb.append(str3);
                    sb.append(C7198a.i.f17665c);
                    append.append(sb.toString());
                }
                if (!TextUtils.isEmpty(C7604a.f20488l)) {
                    append.append("b=" + C7604a.f20488l + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(C7604a.f20489m)) {
                    append.append("c=" + C7604a.f20489m + C7198a.i.f17665c);
                }
                if (z) {
                    append.append("hb=1&");
                }
                append.append("reason=" + str);
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(append.toString());
                    return;
                }
                final String stringBuffer = append.toString();
                if (context == null || TextUtils.isEmpty(stringBuffer)) {
                    return;
                }
                try {
                    new C7687a(context).post(0, C7658d.m25828a().f20754a, C7701q.m26125a(stringBuffer, context), new AbstractC7688b() { // from class: com.mbridge.msdk.mbnative.d.a.2
                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onSuccess(String str4) {
                            C7712aa.m26198d("NativeReport", str4);
                        }

                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onFailed(String str4) {
                            C7599l c7599l = new C7599l();
                            c7599l.m25569c(stringBuffer);
                            c7599l.m25564a(System.currentTimeMillis());
                            c7599l.m25563a(0);
                            c7599l.m25567b("POST");
                            c7599l.m25565a(C7658d.m25828a().f20754a);
                            C7552n.m25368a(C7546h.m25341a(context)).m25373a(c7599l);
                            C7712aa.m26198d("NativeReport", str4);
                        }
                    });
                } catch (Exception e2) {
                    e2.printStackTrace();
                    C7712aa.m26198d("NativeReport", e2.getMessage());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
