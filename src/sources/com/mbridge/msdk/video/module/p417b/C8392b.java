package com.mbridge.msdk.video.module.p417b;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.video.module.p418c.C8393a;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: VideoViewReport.java */
/* renamed from: com.mbridge.msdk.video.module.b.b */
/* loaded from: classes4.dex */
public final class C8392b {

    /* renamed from: a */
    public static HashMap<String, ArrayList<String>> f23974a = new HashMap<>();

    /* renamed from: a */
    public static void m28490a(String str) {
        f23974a.remove(str);
    }

    /* renamed from: a */
    public static void m28491a(String str, String str2) {
        try {
            if (C7535b.m25216d().m25238g() == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            C7687a c7687a = new C7687a(C7535b.m25216d().m25238g());
            C7663d m26126a = C7701q.m26126a(str, C7535b.m25216d().m25238g(), str2);
            m26126a.m25843a("r_stid", C8520b.m28756a().m28768b().m28740b());
            c7687a.post(0, C7658d.m25828a().f20754a, m26126a, new AbstractC7688b() { // from class: com.mbridge.msdk.video.module.b.b.1
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str3) {
                    C7712aa.m26198d("VideoViewReport", str3);
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str3) {
                    C7712aa.m26198d("VideoViewReport", str3);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d("VideoViewReport", e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m28484a(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25544p() == null) {
            return;
        }
        C7697m.m26065a().m26083a("2000141", campaignEx, new HashMap());
        C7357a.m24459a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25544p(), false, false);
    }

    /* renamed from: b */
    public static void m28492b(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25532j() == null) {
            return;
        }
        C7357a.m24459a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25532j(), false, false);
    }

    /* renamed from: c */
    public static void m28493c(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25534k() == null) {
            return;
        }
        C7357a.m24459a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25534k(), false, false);
    }

    /* renamed from: d */
    public static void m28494d(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25536l() == null) {
            return;
        }
        String campaignUnitId = campaignEx.getCampaignUnitId();
        ArrayList<String> arrayList = f23974a.get(campaignUnitId);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            f23974a.put(campaignUnitId, arrayList);
        }
        if (arrayList.contains(campaignEx.getId())) {
            return;
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("update", "1");
            C7697m.m26065a().m26083a("2000142", campaignEx, hashMap);
        } catch (Exception unused) {
        }
        C7357a.m24459a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25536l(), false, false);
        arrayList.add(campaignEx.getId());
    }

    /* renamed from: a */
    public static void m28485a(Context context, CampaignEx campaignEx, int i2, int i3) {
        try {
            String[] m25548r = campaignEx.getNativeVideoTracking().m25548r();
            if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || m25548r == null) {
                return;
            }
            String[] strArr = new String[m25548r.length];
            for (int i4 = 0; i4 < m25548r.length; i4++) {
                String str = m25548r[i4];
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("endscreen_type", i2);
                String jSONObject2 = jSONObject.toString();
                if (!TextUtils.isEmpty(jSONObject2)) {
                    jSONObject2 = C7746u.m26414a(jSONObject2);
                }
                if (!TextUtils.isEmpty(jSONObject2)) {
                    str = str + "&value=" + URLEncoder.encode(jSONObject2);
                }
                strArr[i4] = campaignEx.getSpareOfferFlag() == 1 ? str + "&to=1&cbt=" + campaignEx.getCbt() + "&tmorl=" + i3 : str + "&to=0&cbt=" + campaignEx.getCbt() + "&tmorl=" + i3;
            }
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("type", i2 + "");
                hashMap.put("update", "1");
                C7697m.m26065a().m26083a("2000144", campaignEx, hashMap);
                C7697m.m26065a().m26083a("2000147", campaignEx, hashMap);
            } catch (Exception unused) {
            }
            C7357a.m24459a(context, campaignEx, campaignEx.getCampaignUnitId(), strArr, false, true);
        } catch (Throwable unused2) {
            C7712aa.m26198d("VideoViewReport", "reportEndcardshowData error");
        }
    }

    /* renamed from: e */
    public static void m28495e(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25550s() == null) {
            return;
        }
        C7697m.m26065a().m26083a("2000143", campaignEx, new HashMap());
        C7357a.m24459a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25550s(), false, false);
    }

    /* renamed from: f */
    public static void m28496f(Context context, CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m25538m() == null) {
            return;
        }
        C7357a.m24459a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m25538m(), false, false);
    }

    /* renamed from: a */
    public static void m28486a(Context context, CampaignEx campaignEx, int i2, int i3, int i4) {
        String str;
        if (i3 == 0 || context == null || campaignEx == null) {
            return;
        }
        try {
            List<Map<Integer, String>> m25529i = campaignEx.getNativeVideoTracking().m25529i();
            int i5 = ((i2 + 1) * 100) / i3;
            if (m25529i != null) {
                int i6 = 0;
                int i7 = 0;
                while (i6 < m25529i.size()) {
                    Map<Integer, String> map = m25529i.get(i6);
                    if (map != null && map.size() > 0) {
                        Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                        int i8 = i6;
                        while (it.hasNext()) {
                            Map.Entry<Integer, String> next = it.next();
                            int intValue = next.getKey().intValue();
                            String value = next.getValue();
                            if (campaignEx.getSpareOfferFlag() == 1) {
                                str = value + "&to=1&cbt=" + campaignEx.getCbt() + "&tmorl=" + i4;
                            } else {
                                str = value + "&to=0&cbt=" + campaignEx.getCbt() + "&tmorl=" + i4;
                            }
                            if (intValue <= i5 && !TextUtils.isEmpty(str)) {
                                String[] strArr = {str};
                                if (i7 < 1) {
                                    i7++;
                                    try {
                                        HashMap hashMap = new HashMap();
                                        hashMap.put("percent", intValue + "");
                                        C7697m.m26065a().m26083a("2000140", campaignEx, hashMap);
                                    } catch (Exception unused) {
                                    }
                                }
                                int i9 = i7;
                                C7357a.m24459a(context, campaignEx, campaignEx.getCampaignUnitId(), strArr, false, true);
                                it.remove();
                                m25529i.remove(i8);
                                i8--;
                                i7 = i9;
                            }
                        }
                        i6 = i8;
                    }
                    i6++;
                }
            }
        } catch (Throwable unused2) {
            C7712aa.m26198d("VideoViewReport", "reportPlayPercentageData error");
        }
    }

    /* renamed from: a */
    public static void m28489a(CampaignEx campaignEx, Map<Integer, String> map, String str, int i2) {
        if (campaignEx == null || map == null) {
            return;
        }
        try {
            if (map.size() > 0) {
                Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, String> next = it.next();
                    Integer key = next.getKey();
                    String value = next.getValue();
                    if (i2 == key.intValue() && !TextUtils.isEmpty(value)) {
                        C7357a.m24457a(C7535b.m25216d().m25238g(), campaignEx, str, value, false, false);
                        it.remove();
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m28488a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAdUrlList() == null || campaignEx.getAdUrlList().size() <= 0) {
                    return;
                }
                for (String str2 : campaignEx.getAdUrlList()) {
                    if (!TextUtils.isEmpty(str2)) {
                        C7357a.m24457a(C7535b.m25216d().m25238g(), campaignEx, str, str2, false, false);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m28487a(CampaignEx campaignEx, C8515c c8515c, String str, String str2, String str3) {
        String str4 = C7198a.i.f17665c;
        String str5 = "";
        if (campaignEx == null || c8515c == null) {
            return;
        }
        try {
            C8393a c8393a = new C8393a(C7535b.m25216d().m25238g());
            C7663d c7663d = new C7663d();
            c7663d.m25843a("user_id", C7746u.m26414a(str2));
            c7663d.m25843a("cb_type", "1");
            c7663d.m25843a(CampaignEx.JSON_KEY_REWARD_NAME, c8515c.m28727a());
            c7663d.m25843a(CampaignEx.JSON_KEY_REWARD_AMOUNT, c8515c.m28730b() + "");
            c7663d.m25843a(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            c7663d.m25843a("click_id", campaignEx.getRequestIdNotice());
            if (!TextUtils.isEmpty(str3)) {
                c7663d.m25843a("extra", str3);
            }
            c8393a.addExtraParams("", c7663d);
            String str6 = campaignEx.getHost() + "/addReward?";
            String trim = c7663d.m25841a().trim();
            if (!TextUtils.isEmpty(trim)) {
                if (!str6.endsWith("?") && !str6.endsWith(C7198a.i.f17665c)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str6);
                    if (!str6.contains("?")) {
                        str4 = "?";
                    }
                    sb.append(str4);
                    str6 = sb.toString();
                }
                str5 = str6 + trim;
            }
            String str7 = str5;
            C7712aa.m26198d("VideoViewReport", "rewardUrl:" + str7);
            C7357a.m24457a(C7535b.m25216d().m25238g(), campaignEx, campaignEx.getCampaignUnitId(), str7, false, false);
        } catch (Throwable th) {
            C7712aa.m26196b("VideoViewReport", th.getMessage(), th);
        }
    }
}
