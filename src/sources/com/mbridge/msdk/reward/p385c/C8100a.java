package com.mbridge.msdk.reward.p385c;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.C7599l;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7552n;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.C7615c;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import java.util.HashMap;
import java.util.List;

/* compiled from: RewardReport.java */
/* renamed from: com.mbridge.msdk.reward.c.a */
/* loaded from: classes3.dex */
public class C8100a {

    /* renamed from: a */
    private static final String f22604a = "com.mbridge.msdk.reward.c.a";

    /* renamed from: b */
    private static String f22605b = "";

    /* renamed from: a */
    public static void m27498a(Context context, String str) {
        if (context != null) {
            try {
                C7555q m25390a = C7555q.m25390a(C7546h.m25341a(context));
                if (TextUtils.isEmpty(str) || m25390a == null || m25390a.m25391a() <= 0) {
                    return;
                }
                List<C7601n> m25393a = m25390a.m25393a("2000022");
                List<C7601n> m25393a2 = m25390a.m25393a("2000021");
                List<C7601n> m25393a3 = m25390a.m25393a("2000039");
                List<C7601n> m25393a4 = m25390a.m25393a("2000043");
                List<C7601n> m25393a5 = m25390a.m25393a("2000045");
                List<C7601n> m25393a6 = m25390a.m25393a("2000044");
                String m25585a = C7601n.m25585a(m25393a2);
                String m25587b = C7601n.m25587b(m25393a);
                String m25595f = C7601n.m25595f(m25393a3);
                String m25589c = C7601n.m25589c(m25393a4);
                String m25591d = C7601n.m25591d(m25393a5);
                String m25593e = C7601n.m25593e(m25393a6);
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(m25585a)) {
                    sb.append(m25585a);
                }
                if (!TextUtils.isEmpty(m25587b)) {
                    sb.append(m25587b);
                }
                if (!TextUtils.isEmpty(m25595f)) {
                    sb.append(m25595f);
                }
                if (!TextUtils.isEmpty(m25589c)) {
                    sb.append(m25589c);
                }
                if (!TextUtils.isEmpty(m25591d)) {
                    sb.append(m25591d);
                }
                if (!TextUtils.isEmpty(m25593e)) {
                    sb.append(m25593e);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    return;
                }
                String sb2 = sb.toString();
                if (context == null || TextUtils.isEmpty(sb2) || TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    C7687a c7687a = new C7687a(context);
                    C7663d m26126a = C7701q.m26126a(sb2, context, str);
                    m26126a.m25843a("r_stid", C8520b.m28756a().m28768b().m28740b());
                    c7687a.post(0, C7658d.m25828a().f20754a, m26126a, new AbstractC7688b() { // from class: com.mbridge.msdk.reward.c.a.1
                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onSuccess(String str2) {
                            C7712aa.m26198d(C8100a.f22604a, str2);
                        }

                        @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                        public final void onFailed(String str2) {
                            C7712aa.m26198d(C8100a.f22604a, str2);
                        }
                    });
                } catch (Exception e2) {
                    e2.printStackTrace();
                    C7712aa.m26198d(f22604a, e2.getMessage());
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static void m27499a(final Context context, final String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            C7687a c7687a = new C7687a(context);
            C7663d m26126a = C7701q.m26126a(str, context, str2);
            m26126a.m25843a("r_stid", C8520b.m28756a().m28768b().m28740b());
            c7687a.post(0, C7658d.m25828a().f20754a, m26126a, new AbstractC7688b() { // from class: com.mbridge.msdk.reward.c.a.2
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str3) {
                    C7712aa.m26198d(C8100a.f22604a, str3);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(final String str3) {
                    C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.c.a.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7599l c7599l = new C7599l();
                            c7599l.m25569c(str);
                            c7599l.m25564a(System.currentTimeMillis());
                            c7599l.m25563a(0);
                            c7599l.m25567b("POST");
                            c7599l.m25565a(C7658d.m25828a().f20754a);
                            C7552n.m25368a(C7546h.m25341a(context)).m25373a(c7599l);
                            C7712aa.m26198d(C8100a.f22604a, str3);
                        }
                    });
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f22604a, e2.getMessage());
        }
    }

    /* renamed from: b */
    private static void m27504b(final Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C7687a c7687a = new C7687a(context);
            C7663d m26125a = C7701q.m26125a(str, context);
            m26125a.m25843a("r_stid", C8520b.m28756a().m28768b().m28740b());
            c7687a.post(0, C7658d.m25828a().f20754a, m26125a, new AbstractC7688b() { // from class: com.mbridge.msdk.reward.c.a.3
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str2) {
                    C7712aa.m26198d(C8100a.f22604a, str2);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(final String str2) {
                    C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.c.a.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7599l c7599l = new C7599l();
                            c7599l.m25569c(str);
                            c7599l.m25564a(System.currentTimeMillis());
                            c7599l.m25563a(0);
                            c7599l.m25567b("POST");
                            c7599l.m25565a(C7658d.m25828a().f20754a);
                            C7552n.m25368a(C7546h.m25341a(context)).m25373a(c7599l);
                            C7712aa.m26198d(C8100a.f22604a, str2);
                        }
                    });
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f22604a, e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m27500a(Context context, List<CampaignEx> list, String str, long j2) {
        int m25689a;
        C7712aa.m26192a("test_load_time", "time: " + j2);
        if (context == null || list == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (list.size() > 0) {
                String requestId = list.get(0).getRequestId();
                if (!TextUtils.isEmpty(f22605b) && requestId.equals(f22605b)) {
                    return;
                } else {
                    f22605b = requestId;
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=").append("2000048").append(C7198a.i.f17665c);
            stringBuffer.append("st=" + System.currentTimeMillis() + C7198a.i.f17665c);
            stringBuffer.append("network_type=").append(C7748w.m26456r(context)).append(C7198a.i.f17665c);
            stringBuffer.append("unit_id=").append(str).append(C7198a.i.f17665c);
            stringBuffer.append("load_time=").append(j2).append(C7198a.i.f17665c);
            if (list == null || list.size() <= 0) {
                return;
            }
            stringBuffer.append("cid=");
            StringBuilder sb = new StringBuilder("rtins_type=");
            for (int i2 = 0; i2 < list.size(); i2++) {
                CampaignEx campaignEx = list.get(i2);
                if (i2 < list.size() - 1) {
                    stringBuffer.append(campaignEx.getId()).append(",");
                    sb.append(campaignEx.getRtinsType());
                    sb.append(",");
                } else {
                    stringBuffer.append(campaignEx.getId()).append(C7198a.i.f17665c);
                    sb.append(campaignEx.getRtinsType());
                    sb.append(C7198a.i.f17665c);
                    if (campaignEx.isBidCampaign()) {
                        stringBuffer.append("hb=1&");
                    } else {
                        stringBuffer.append("hb=0&");
                    }
                }
            }
            stringBuffer.append((CharSequence) sb);
            CampaignEx campaignEx2 = list.get(0);
            if (campaignEx2 != null) {
                stringBuffer.append("rid=").append(campaignEx2.getRequestId()).append(C7198a.i.f17665c);
                if (campaignEx2.getRewardTemplateMode() != null && (m25689a = C7615c.m25689a(campaignEx2, campaignEx2.getRewardTemplateMode().m25412e())) != -1) {
                    stringBuffer.append("dyview=").append(m25689a).append(C7198a.i.f17665c);
                }
            }
            String str2 = "";
            String str3 = "";
            for (int i3 = 0; i3 < list.size(); i3++) {
                str2 = str2 + list.get(i3).getRequestIdNotice();
                str3 = str3 + list.get(i3).getAdSpaceT();
                if (i3 < list.size() - 1) {
                    str2 = str2 + ",";
                    str3 = str3 + ",";
                }
            }
            stringBuffer.append("rid_n=").append(str2).append(C7198a.i.f17665c);
            stringBuffer.append("adspace_t=").append(str3);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(stringBuffer.toString());
            } else {
                m27499a(context, stringBuffer.toString(), str);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m27501a(CampaignEx campaignEx, Context context, C7592e c7592e, String str, boolean z, String str2, String str3) {
        String str4;
        int m25689a;
        try {
            if (C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true)) {
                C7697m.m26065a().m26084a(str, c7592e);
                return;
            }
            String m25471d = c7592e != null ? c7592e.m25471d() : "";
            if (context == null || TextUtils.isEmpty(m25471d) || TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000047&");
            try {
                str4 = "";
                try {
                    append = append.append("network_available=" + String.valueOf(C7717af.m26286d(context)) + C7198a.i.f17665c);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                str4 = "";
            }
            append.append("st=" + System.currentTimeMillis() + C7198a.i.f17665c);
            if (campaignEx != null) {
                append.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
                append.append("adtp=" + campaignEx.getAdType() + C7198a.i.f17665c);
            }
            append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
            append.append("unit_id=" + str + C7198a.i.f17665c);
            if (!TextUtils.isEmpty(str)) {
                String str5 = C7535b.f20180c.get(str);
                StringBuilder sb = new StringBuilder("u_stid=");
                if (str5 == null) {
                    str5 = str4;
                }
                sb.append(str5);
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
            } else {
                append.append("hb=0&");
            }
            if (!TextUtils.isEmpty(str2)) {
                append.append("rid=").append(str2).append(C7198a.i.f17665c);
            }
            if (!TextUtils.isEmpty(str2)) {
                append.append("rid_n=").append(str3).append(C7198a.i.f17665c);
            }
            append.append("reason=" + m25471d);
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && (m25689a = C7615c.m25689a(campaignEx, campaignEx.getRewardTemplateMode().m25412e())) != -1) {
                append.append("&dyview=").append(m25689a);
            }
            if (campaignEx != null) {
                append.append("&adspace_t=").append(campaignEx.getAdSpaceT());
            }
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(append.toString());
            } else {
                m27504b(context, append.toString());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m27497a(Context context, CampaignEx campaignEx, String str) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuffer append = new StringBuffer().append("key=2000048&");
            append.append("st=" + System.currentTimeMillis() + C7198a.i.f17665c);
            if (campaignEx != null) {
                append = append.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
            }
            append.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
            append.append("unit_id=" + str + C7198a.i.f17665c);
            if (C7717af.m26274b(campaignEx)) {
                append.append("rtins_type=").append(campaignEx.getRtinsType()).append(C7198a.i.f17665c);
            }
            if (campaignEx.isBidCampaign()) {
                append.append("hb=1&");
            } else {
                append.append("hb=0&");
            }
            if (campaignEx != null) {
                StringBuffer append2 = append.append("rid=" + campaignEx.getRequestId() + C7198a.i.f17665c).append("rid_n=" + campaignEx.getRequestIdNotice() + C7198a.i.f17665c);
                StringBuilder sb = new StringBuilder("adspace_t=");
                sb.append(campaignEx.getAdSpaceT());
                append = append2.append(sb.toString());
            }
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
                try {
                    int m25689a = C7615c.m25689a(campaignEx, campaignEx.getRewardTemplateMode().m25412e());
                    if (m25689a != -1) {
                        append.append("&dyview=").append(m25689a);
                    }
                } catch (Exception unused) {
                }
            }
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(append.toString());
            } else {
                m27499a(context, append.toString(), str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m27502a(CampaignEx campaignEx, Context context, String str, String str2, boolean z, String str3, String str4, long j2) {
        if (C7714ac.m26204a().m26214a("metrics", "e_t_l", C7714ac.m26204a().m26213a("e_t_l", 0)) == 1) {
            C8519a m28768b = C8520b.m28756a().m28768b();
            C7697m.m26065a().m26081a(campaignEx, context, str, str2, z, str3, str4, j2, m28768b != null ? m28768b.m28740b() : null);
            return;
        }
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer("key=2000078&");
                stringBuffer.append("network_type=" + C7748w.m26456r(context) + C7198a.i.f17665c);
                stringBuffer.append("unit_id=" + str2 + C7198a.i.f17665c);
                if (campaignEx != null) {
                    stringBuffer.append("cid=" + campaignEx.getId() + C7198a.i.f17665c);
                    stringBuffer.append("adtp=" + campaignEx.getAdType() + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(str2)) {
                    String str5 = C7535b.f20180c.get(str2);
                    StringBuilder sb = new StringBuilder("u_stid=");
                    if (str5 == null) {
                        str5 = "";
                    }
                    sb.append(str5);
                    sb.append(C7198a.i.f17665c);
                    stringBuffer.append(sb.toString());
                }
                if (!TextUtils.isEmpty(C7604a.f20488l)) {
                    stringBuffer.append("b=" + C7604a.f20488l + C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(C7604a.f20489m)) {
                    stringBuffer.append("c=" + C7604a.f20489m + C7198a.i.f17665c);
                }
                if (z) {
                    stringBuffer.append("hb=1&");
                } else {
                    stringBuffer.append("hb=0&");
                }
                if (!TextUtils.isEmpty(str3)) {
                    stringBuffer.append("rid=").append(str3).append(C7198a.i.f17665c);
                } else if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getRequestId())) {
                    stringBuffer.append("rid=").append(campaignEx.getRequestId()).append(C7198a.i.f17665c);
                }
                if (!TextUtils.isEmpty(str4)) {
                    stringBuffer.append("rid_n=").append(str4).append(C7198a.i.f17665c);
                } else if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getRequestIdNotice())) {
                    stringBuffer.append("rid_n=").append(campaignEx.getRequestIdNotice()).append(C7198a.i.f17665c);
                }
                stringBuffer.append("during=").append(j2);
                stringBuffer.append("&reason=" + str);
                if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
                    try {
                        int m25689a = C7615c.m25689a(campaignEx, campaignEx.getRewardTemplateMode().m25412e());
                        if (m25689a != -1) {
                            stringBuffer.append("&dyview=").append(m25689a);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(stringBuffer.toString());
                } else {
                    m27504b(context, stringBuffer.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m27503a(String str, String str2, String str3, String str4, int i2, boolean z) {
        if (TextUtils.isEmpty(str3)) {
            str3 = SameMD5.getMD5(C7717af.m26279c());
        }
        String str5 = str3;
        HashMap hashMap = new HashMap();
        if (z) {
            hashMap.put("auto_load", "2");
        } else {
            hashMap.put("auto_load", "1");
        }
        C7697m.m26065a().m26087a(str, str5, str4, str2, i2 + "", hashMap);
    }
}
