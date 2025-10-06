package com.mbridge.msdk.video.p396bt.module.p399b;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7599l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7552n;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RewardReport.java */
/* renamed from: com.mbridge.msdk.video.bt.module.b.f */
/* loaded from: classes4.dex */
public class C8263f {

    /* renamed from: a */
    private static final String f23350a = "com.mbridge.msdk.video.bt.module.b.f";

    /* renamed from: a */
    private static void m28118a(final Context context, final String str, String str2) {
        if (C7535b.m25216d().m25238g() != null) {
            context = C7535b.m25216d().m25238g();
        }
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            C7687a c7687a = new C7687a(context);
            C7663d m26126a = C7701q.m26126a(str, context, str2);
            m26126a.m25843a("r_stid", C8520b.m28756a().m28768b().m28740b());
            c7687a.post(0, C7658d.m25828a().f20754a, m26126a, new AbstractC7688b() { // from class: com.mbridge.msdk.video.bt.module.b.f.1
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str3) {
                    C7712aa.m26198d(C8263f.f23350a, str3);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(final String str3) {
                    C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.b.f.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7599l c7599l = new C7599l();
                            c7599l.m25569c(str);
                            c7599l.m25564a(System.currentTimeMillis());
                            c7599l.m25563a(0);
                            c7599l.m25567b("POST");
                            c7599l.m25565a(C7658d.m25828a().f20754a);
                            C7552n.m25368a(C7546h.m25341a(context)).m25373a(c7599l);
                            C7712aa.m26198d(C8263f.f23350a, str3);
                        }
                    });
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f23350a, e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m28116a(Context context, CampaignEx campaignEx, String str, int i2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000054&");
            append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
            append.append("unit_id=" + str + C7198a.i.f17665c);
            append.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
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
                append.append("creative=" + URLEncoder.encode(str2) + C7198a.i.f17665c);
            }
            append.append("devid=" + C7748w.m26348a() + C7198a.i.f17665c);
            if (campaignEx != null) {
                append = append.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice()).append("&adspace_t=");
                append.append(campaignEx.getAdSpaceT());
            }
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(append.toString());
            } else {
                m28118a(context, append.toString(), str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m28117a(Context context, CampaignEx campaignEx, String str, String str2, int i2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if ((!TextUtils.isEmpty(str)) && (true ^ TextUtils.isEmpty(str2))) {
                StringBuffer append = new StringBuffer().append("key=2000054&");
                append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                append.append("unit_id=" + str + C7198a.i.f17665c);
                append.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
                append.append("reason=" + str2 + C7198a.i.f17665c);
                append.append("templateshowtype=" + i2 + C7198a.i.f17665c);
                append.append("reason=" + str2 + C7198a.i.f17665c);
                append.append("result=1&");
                if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                    append.append("creative=" + URLEncoder.encode(campaignEx.getendcard_url()) + C7198a.i.f17665c);
                }
                append.append("devid=" + C7748w.m26348a() + C7198a.i.f17665c);
                if (campaignEx != null && campaignEx.getAdType() == 287) {
                    append.append("ad_type=3&");
                } else if (campaignEx != null && campaignEx.getAdType() == 94) {
                    append.append("ad_type=1&");
                } else {
                    append.append("ad_type=1&");
                }
                if (campaignEx != null) {
                    append = append.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice()).append(C7198a.i.f17665c).append("adspace_t=" + campaignEx.getAdSpaceT());
                }
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(append.toString());
                } else {
                    m28118a(context, append.toString(), str);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m28119a(Context context, List<CampaignEx> list, String str) {
        if (context == null || list == null) {
            return;
        }
        try {
            if (list.size() <= 0 || TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000054&");
            append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
            append.append("unit_id=" + str + C7198a.i.f17665c);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                arrayList.add(list.get(i2).getId());
            }
            append.append("cid=" + arrayList.toString() + C7198a.i.f17665c);
            append.append("result=2&");
            if (list.get(0) != null) {
                CampaignEx campaignEx = list.get(0);
                append.append("reason=&");
                append.append("templateshowtype=two offer ec show success&");
                append.append("ad_type=" + campaignEx.getAdType() + C7198a.i.f17665c);
                append.append("devid=" + C7748w.m26348a() + C7198a.i.f17665c);
                append = append.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice()).append(C7198a.i.f17665c);
                append.append("&adspace_t=").append(campaignEx.getAdSpaceT());
            }
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(append.toString());
            } else {
                m28118a(context, append.toString(), str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m28120a(Context context, List<CampaignEx> list, String str, String str2) {
        if (context == null || list == null) {
            return;
        }
        try {
            if ((!TextUtils.isEmpty(str)) && (true ^ TextUtils.isEmpty(str2))) {
                StringBuffer append = new StringBuffer().append("key=2000054&");
                append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                append.append("unit_id=" + str + C7198a.i.f17665c);
                String[] strArr = new String[list.size()];
                for (int i2 = 0; i2 < list.size(); i2++) {
                    strArr[i2] = list.get(i2).getId();
                }
                append.append("cid=" + strArr + C7198a.i.f17665c);
                append.append("reason=" + str2 + C7198a.i.f17665c);
                append.append("result=1&");
                append.append("devid=" + C7748w.m26348a() + C7198a.i.f17665c);
                if (list.get(0) != null) {
                    CampaignEx campaignEx = list.get(0);
                    append.append("ad_type=" + campaignEx.getAdType() + C7198a.i.f17665c);
                    append = append.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice()).append(C7198a.i.f17665c).append("templateshowtype=" + campaignEx.getMof_tplid()).append(C7198a.i.f17665c).append("adspace_t=" + campaignEx.getAdSpaceT());
                }
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(append.toString());
                } else {
                    m28118a(context, append.toString(), str);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m28121a(CampaignEx campaignEx, String str, int i2) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g != null && campaignEx != null && !TextUtils.isEmpty(str)) {
                StringBuffer stringBuffer = new StringBuffer("key=2000115&");
                stringBuffer.append("network_type=" + C7748w.m26456r(m25238g) + C7198a.i.f17665c);
                stringBuffer.append("unit_id=" + str + C7198a.i.f17665c);
                stringBuffer.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
                stringBuffer.append("play_cur_time=" + i2 + C7198a.i.f17665c);
                stringBuffer.append("reason=close ad in advance " + campaignEx.getMof_tplid() + C7198a.i.f17665c);
                stringBuffer.append("result=1&");
                stringBuffer.append("devid=" + C7748w.m26348a() + C7198a.i.f17665c);
                stringBuffer.append("ad_type=" + campaignEx.getAdType() + C7198a.i.f17665c);
                StringBuffer append = stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice()).append(C7198a.i.f17665c).append("adspace_t=" + campaignEx.getAdSpaceT());
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(append.toString());
                } else {
                    m28118a(m25238g, append.toString(), str);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
