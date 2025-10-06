package com.mbridge.msdk.video.bt.module.b;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RewardReport.java */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static final String f16028a = "com.mbridge.msdk.video.bt.module.b.f";

    private static void a(final Context context, final String str, String str2) {
        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
            context = com.mbridge.msdk.foundation.controller.b.d().g();
        }
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(context);
            com.mbridge.msdk.foundation.same.net.h.d a2 = q.a(str, context, str2);
            a2.a("r_stid", com.mbridge.msdk.videocommon.d.b.a().b().b());
            aVar.post(0, com.mbridge.msdk.foundation.same.net.g.d.a().f13865a, a2, new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.video.bt.module.b.f.1
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str3) {
                    aa.d(f.f16028a, str3);
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(final String str3) {
                    com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.b.f.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            l lVar = new l();
                            lVar.c(str);
                            lVar.a(System.currentTimeMillis());
                            lVar.a(0);
                            lVar.b("POST");
                            lVar.a(com.mbridge.msdk.foundation.same.net.g.d.a().f13865a);
                            n.a(com.mbridge.msdk.foundation.db.h.a(context)).a(lVar);
                            aa.d(f.f16028a, str3);
                        }
                    });
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d(f16028a, e2.getMessage());
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, int i2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000054&");
            append.append("network_type=" + w.r(context) + a.i.f11174c);
            append.append("unit_id=" + str + a.i.f11174c);
            append.append("cid=" + campaignEx.getId() + a.i.f11174c);
            append.append("reason=&");
            append.append("templateshowtype=" + i2 + " offer show success&");
            append.append("result=2&");
            if (campaignEx != null && campaignEx.getAdType() == 287) {
                append.append("ad_type=3&");
            } else if (campaignEx != null && campaignEx.getAdType() == 94) {
                append.append("ad_type=1&");
            } else {
                append.append("ad_type=1&");
            }
            String str2 = campaignEx.getendcard_url();
            if (!TextUtils.isEmpty(str2)) {
                append.append("creative=" + URLEncoder.encode(str2) + a.i.f11174c);
            }
            append.append("devid=" + w.a() + a.i.f11174c);
            if (campaignEx != null) {
                append = append.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c).append("rid_n=" + campaignEx.getRequestIdNotice()).append("&adspace_t=");
                append.append(campaignEx.getAdSpaceT());
            }
            if (k.a().c()) {
                k.a().a(append.toString());
            } else {
                a(context, append.toString(), str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, int i2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if ((!TextUtils.isEmpty(str)) && (true ^ TextUtils.isEmpty(str2))) {
                StringBuffer append = new StringBuffer().append("key=2000054&");
                append.append("network_type=" + w.r(context) + a.i.f11174c);
                append.append("unit_id=" + str + a.i.f11174c);
                append.append("cid=" + campaignEx.getId() + a.i.f11174c);
                append.append("reason=" + str2 + a.i.f11174c);
                append.append("templateshowtype=" + i2 + a.i.f11174c);
                append.append("reason=" + str2 + a.i.f11174c);
                append.append("result=1&");
                if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                    append.append("creative=" + URLEncoder.encode(campaignEx.getendcard_url()) + a.i.f11174c);
                }
                append.append("devid=" + w.a() + a.i.f11174c);
                if (campaignEx != null && campaignEx.getAdType() == 287) {
                    append.append("ad_type=3&");
                } else if (campaignEx != null && campaignEx.getAdType() == 94) {
                    append.append("ad_type=1&");
                } else {
                    append.append("ad_type=1&");
                }
                if (campaignEx != null) {
                    append = append.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c).append("rid_n=" + campaignEx.getRequestIdNotice()).append(a.i.f11174c).append("adspace_t=" + campaignEx.getAdSpaceT());
                }
                if (k.a().c()) {
                    k.a().a(append.toString());
                } else {
                    a(context, append.toString(), str);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, List<CampaignEx> list, String str) {
        if (context == null || list == null) {
            return;
        }
        try {
            if (list.size() <= 0 || TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000054&");
            append.append("network_type=" + w.r(context) + a.i.f11174c);
            append.append("unit_id=" + str + a.i.f11174c);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                arrayList.add(list.get(i2).getId());
            }
            append.append("cid=" + arrayList.toString() + a.i.f11174c);
            append.append("result=2&");
            if (list.get(0) != null) {
                CampaignEx campaignEx = list.get(0);
                append.append("reason=&");
                append.append("templateshowtype=two offer ec show success&");
                append.append("ad_type=" + campaignEx.getAdType() + a.i.f11174c);
                append.append("devid=" + w.a() + a.i.f11174c);
                append = append.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c).append("rid_n=" + campaignEx.getRequestIdNotice()).append(a.i.f11174c);
                append.append("&adspace_t=").append(campaignEx.getAdSpaceT());
            }
            if (k.a().c()) {
                k.a().a(append.toString());
            } else {
                a(context, append.toString(), str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, List<CampaignEx> list, String str, String str2) {
        if (context == null || list == null) {
            return;
        }
        try {
            if ((!TextUtils.isEmpty(str)) && (true ^ TextUtils.isEmpty(str2))) {
                StringBuffer append = new StringBuffer().append("key=2000054&");
                append.append("network_type=" + w.r(context) + a.i.f11174c);
                append.append("unit_id=" + str + a.i.f11174c);
                String[] strArr = new String[list.size()];
                for (int i2 = 0; i2 < list.size(); i2++) {
                    strArr[i2] = list.get(i2).getId();
                }
                append.append("cid=" + strArr + a.i.f11174c);
                append.append("reason=" + str2 + a.i.f11174c);
                append.append("result=1&");
                append.append("devid=" + w.a() + a.i.f11174c);
                if (list.get(0) != null) {
                    CampaignEx campaignEx = list.get(0);
                    append.append("ad_type=" + campaignEx.getAdType() + a.i.f11174c);
                    append = append.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c).append("rid_n=" + campaignEx.getRequestIdNotice()).append(a.i.f11174c).append("templateshowtype=" + campaignEx.getMof_tplid()).append(a.i.f11174c).append("adspace_t=" + campaignEx.getAdSpaceT());
                }
                if (k.a().c()) {
                    k.a().a(append.toString());
                } else {
                    a(context, append.toString(), str);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(CampaignEx campaignEx, String str, int i2) {
        try {
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            if (g2 != null && campaignEx != null && !TextUtils.isEmpty(str)) {
                StringBuffer stringBuffer = new StringBuffer("key=2000115&");
                stringBuffer.append("network_type=" + w.r(g2) + a.i.f11174c);
                stringBuffer.append("unit_id=" + str + a.i.f11174c);
                stringBuffer.append("cid=" + campaignEx.getId() + a.i.f11174c);
                stringBuffer.append("play_cur_time=" + i2 + a.i.f11174c);
                stringBuffer.append("reason=close ad in advance " + campaignEx.getMof_tplid() + a.i.f11174c);
                stringBuffer.append("result=1&");
                stringBuffer.append("devid=" + w.a() + a.i.f11174c);
                stringBuffer.append("ad_type=" + campaignEx.getAdType() + a.i.f11174c);
                StringBuffer append = stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(a.i.f11174c).append("rid_n=" + campaignEx.getRequestIdNotice()).append(a.i.f11174c).append("adspace_t=" + campaignEx.getAdSpaceT());
                if (k.a().c()) {
                    k.a().a(append.toString());
                } else {
                    a(g2, append.toString(), str);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
