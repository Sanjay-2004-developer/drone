package com.mbridge.msdk.foundation.p334b;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.C7597j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7541c;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.foundation.tools.C7746u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseCandidateCache.java */
/* renamed from: com.mbridge.msdk.foundation.b.a */
/* loaded from: classes3.dex */
public class C7526a {

    /* renamed from: b */
    public static int f20090b = 4;

    /* renamed from: c */
    private static String f20091c = "BaseCandidateCache";

    /* renamed from: a */
    protected C7541c f20092a;

    /* renamed from: d */
    private String f20093d;

    /* renamed from: e */
    private JSONArray f20094e;

    /* renamed from: f */
    private JSONObject f20095f;

    /* renamed from: a */
    public final void m25087a(JSONArray jSONArray) {
        this.f20094e = jSONArray;
    }

    /* renamed from: a */
    public final void m25083a(String str) {
        this.f20093d = str;
    }

    /* renamed from: a */
    public final long m25079a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return 0L;
        }
        String ecppv = list.get(0).getEcppv();
        if (TextUtils.isEmpty(ecppv)) {
            return 0L;
        }
        String m26415b = C7746u.m26415b(ecppv);
        if (TextUtils.isEmpty(m26415b)) {
            return 0L;
        }
        try {
            if (Double.parseDouble(m26415b) <= 0.0d) {
                return 0L;
            }
            JSONObject m25091e = m25091e(m25088b(str));
            int optInt = m25091e != null ? m25091e.optInt("max_cache_num", 20) : 20;
            C7541c c7541c = this.f20092a;
            if (c7541c == null || optInt <= 0) {
                return -1L;
            }
            return c7541c.m25279a(list, this.f20093d);
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: a */
    public final void m25084a(String str, String str2, int i2, String str3) {
        try {
            if (this.f20092a == null || TextUtils.isEmpty(str3)) {
                return;
            }
            if (i2 == 1) {
                this.f20092a.m25278a(str2, str, this.f20093d, i2);
                m25082a(f20090b, 3, null, true, str2, str, -1, this.f20093d);
            } else if (i2 == 2) {
                this.f20092a.m25281a(this.f20093d, str2, str);
                m25082a(f20090b, 1, null, true, str2, str, -1, this.f20093d);
            } else if (i2 == 3) {
                this.f20092a.m25283b(str2, str, this.f20093d);
                m25082a(f20090b, 4, null, true, str2, str, -1, this.f20093d);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public final String m25088b(String str) {
        C7528c m25090d = m25090d(str);
        if (m25090d != null && m25090d.m25123e() != C7528c.f20111d && m25090d.m25123e() != C7528c.f20109b) {
            String[] split = C7746u.m26415b(str.split("_")[3]).split("\\|");
            if (split.length > 1) {
                return split[1];
            }
        }
        return "";
    }

    /* renamed from: c */
    public final double m25089c(String str) {
        C7528c m25090d = m25090d(str);
        if (m25090d != null && m25090d.m25123e() != C7528c.f20111d && m25090d.m25123e() != C7528c.f20109b) {
            try {
                String[] split = C7746u.m26415b(str.split("_")[3]).split("\\|");
                if (split.length > 0) {
                    return Double.parseDouble(split[0]);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return -1.0d;
    }

    /* renamed from: d */
    public final C7528c m25090d(String str) {
        C7528c c7528c = new C7528c();
        if (TextUtils.isEmpty(str) || str.split("_").length <= 3 || TextUtils.isEmpty(str.split("_")[3])) {
            c7528c.m25124e("bid token exception");
            c7528c.m25114a(C7528c.f20109b);
            return c7528c;
        }
        JSONArray jSONArray = this.f20094e;
        if (jSONArray == null || jSONArray.length() == 0) {
            c7528c.m25124e("config is empty");
            c7528c.m25114a(C7528c.f20109b);
            return c7528c;
        }
        String m26415b = C7746u.m26415b(str.split("_")[3]);
        if (TextUtils.isEmpty(m26415b)) {
            c7528c.m25124e("bid token exception:decode error");
            c7528c.m25114a(C7528c.f20109b);
            return c7528c;
        }
        String[] split = m26415b.split("\\|");
        if (split.length == 0) {
            c7528c.m25124e("bid token can not get bid price");
            c7528c.m25114a(C7528c.f20109b);
            return c7528c;
        }
        if (split.length > 0) {
            try {
                Double.parseDouble(split[0]);
            } catch (Exception unused) {
                c7528c.m25124e("bid token can not cast bid price");
                c7528c.m25114a(C7528c.f20109b);
                return c7528c;
            }
        }
        if (TextUtils.isEmpty(this.f20093d)) {
            c7528c.m25124e("unitId is empty");
            c7528c.m25114a(C7528c.f20111d);
        }
        return c7528c;
    }

    /* renamed from: a */
    public final void m25086a(List<CampaignEx> list, String str, String str2, int i2, String str3, int i3, double d2) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        CampaignEx campaignEx = list.get(i4);
                        campaignEx.setReadyState(0);
                        campaignEx.setNLRid(str);
                        campaignEx.setNRid(str2);
                        campaignEx.setErrReasonByDefaultAd(str3);
                        campaignEx.setErrTypeByDefaultAd(i2);
                        String m26414a = C7746u.m26414a(d2 + "");
                        campaignEx.setNoticeUrl(m25074a(campaignEx.getNoticeUrl(), i3, str2, m26414a));
                        campaignEx.setClickURL(m25074a(campaignEx.getClickURL(), i3, str2, m26414a));
                        campaignEx.setImpressionURL(m25074a(campaignEx.getImpressionURL(), i3, str2, m26414a));
                        campaignEx.setOnlyImpressionURL(m25074a(campaignEx.getOnlyImpressionURL(), i3, str2, m26414a));
                        campaignEx.setAdvImp(m25075a(campaignEx.getAdvImpList(), i3, str2, m26414a));
                        C7597j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                        if (nativeVideoTracking != null) {
                            nativeVideoTracking.m25533k(m25077a(nativeVideoTracking.m25536l(), i3, str2, m26414a));
                            nativeVideoTracking.m25517c(m25077a(nativeVideoTracking.m25518c(), i3, str2, m26414a));
                            nativeVideoTracking.m25541o(m25077a(nativeVideoTracking.m25544p(), i3, str2, m26414a));
                            nativeVideoTracking.m25549s(m25077a(nativeVideoTracking.m25552t(), i3, str2, m26414a));
                            nativeVideoTracking.m25513a(m25077a(nativeVideoTracking.m25514a(), i3, str2, m26414a));
                            nativeVideoTracking.m25515b(m25077a(nativeVideoTracking.m25516b(), i3, str2, m26414a));
                            nativeVideoTracking.m25547r(m25077a(nativeVideoTracking.m25550s(), i3, str2, m26414a));
                            nativeVideoTracking.m25553u(m25077a(nativeVideoTracking.m25556v(), i3, str2, m26414a));
                            nativeVideoTracking.m25551t(m25077a(nativeVideoTracking.m25556v(), i3, str2, m26414a));
                            nativeVideoTracking.m25555v(m25077a(nativeVideoTracking.m25557w(), i3, str2, m26414a));
                            nativeVideoTracking.m25527h(m25077a(nativeVideoTracking.m25528h(), i3, str2, m26414a));
                            nativeVideoTracking.m25543p(m25077a(nativeVideoTracking.m25546q(), i3, str2, m26414a));
                            nativeVideoTracking.m25545q(m25077a(nativeVideoTracking.m25548r(), i3, str2, m26414a));
                            nativeVideoTracking.m25539n(m25077a(nativeVideoTracking.m25542o(), i3, str2, m26414a));
                            nativeVideoTracking.m25521e(m25077a(nativeVideoTracking.m25522e(), i3, str2, m26414a));
                            nativeVideoTracking.m25523f(m25077a(nativeVideoTracking.m25524f(), i3, str2, m26414a));
                            nativeVideoTracking.m25525g(m25077a(nativeVideoTracking.m25526g(), i3, str2, m26414a));
                            nativeVideoTracking.m25530i(m25077a(nativeVideoTracking.m25532j(), i3, str2, m26414a));
                            nativeVideoTracking.m25531j(m25077a(nativeVideoTracking.m25534k(), i3, str2, m26414a));
                            nativeVideoTracking.m25535l(m25077a(nativeVideoTracking.m25538m(), i3, str2, m26414a));
                            nativeVideoTracking.m25512a(m25076a(nativeVideoTracking.m25529i(), i3, str2, m26414a));
                            nativeVideoTracking.m25519d(m25077a(nativeVideoTracking.m25520d(), i3, str2, m26414a));
                            nativeVideoTracking.m25537m(m25077a(nativeVideoTracking.m25540n(), i3, str2, m26414a));
                            campaignEx.setNativeVideoTracking(nativeVideoTracking);
                            campaignEx.setNativeVideoTrackingString(CampaignEx.object2TrackingStr(nativeVideoTracking));
                        }
                        campaignEx.setPv_urls(m25078b(campaignEx.getPv_urls(), i3, str2, m26414a));
                    }
                    if (list.size() == 1) {
                        C7697m.m26065a().m26080a(list.get(0));
                    } else {
                        C7697m.m26065a().m26097b(list);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private String m25075a(Map<Integer, String> map, int i2, String str, String str2) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String value = entry.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CampaignEx.JSON_AD_IMP_KEY, entry.getKey());
                jSONObject.put("url", m25074a(value, i2, str, str2));
                jSONArray.put(jSONObject);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray.toString();
    }

    /* renamed from: a */
    private List<Map<Integer, String>> m25076a(List<Map<Integer, String>> list, int i2, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            Map<Integer, String> map = list.get(i3);
            if (map != null && map.size() > 0) {
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    map.put(entry.getKey(), m25074a(entry.getValue(), i2, str, str2));
                }
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private List<String> m25078b(List<String> list, int i2, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            arrayList.add(m25074a(list.get(i3), i2, str, str2));
        }
        return arrayList;
    }

    /* renamed from: a */
    private String[] m25077a(String[] strArr, int i2, String str, String str2) {
        if (strArr == null || strArr.length == 0) {
            return strArr;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            strArr2[i3] = m25074a(strArr[i3], i2, str, str2);
        }
        return strArr2;
    }

    /* renamed from: a */
    private String m25074a(String str, int i2, String str2, String str3) {
        if (TextUtils.isEmpty(str) || str.contains("ca_sce") || str.contains("real_rid") || str.contains("real_bp")) {
            return str;
        }
        if (C7723al.m26322c(str) > 0) {
            return str + "&ca_sce=" + i2 + "&real_rid=" + str2 + "&real_bp=" + str3;
        }
        return str + "?ca_sce=" + i2 + "&real_rid=" + str2 + "&real_bp=" + str3;
    }

    /* renamed from: a */
    public final C7528c m25080a() {
        JSONArray jSONArray;
        C7528c c7528c = new C7528c();
        try {
            jSONArray = this.f20094e;
        } catch (Exception unused) {
            c7528c.m25124e("checkConfigAndDB exception");
            c7528c.m25114a(C7528c.f20111d);
        }
        if (jSONArray != null && jSONArray.length() != 0) {
            if (this.f20092a == null) {
                c7528c.m25124e("db error");
                c7528c.m25114a(C7528c.f20111d);
                return c7528c;
            }
            return c7528c;
        }
        c7528c.m25124e("setting config is null");
        c7528c.m25114a(C7528c.f20109b);
        return c7528c;
    }

    /* renamed from: e */
    public final JSONObject m25091e(String str) {
        JSONArray jSONArray = this.f20094e;
        if (jSONArray == null) {
            return null;
        }
        if (jSONArray.length() > 1) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            for (int i2 = 0; i2 < this.f20094e.length(); i2++) {
                try {
                    JSONObject optJSONObject = this.f20094e.optJSONObject(i2);
                    if (optJSONObject != null && str.equals(optJSONObject.getString("g"))) {
                        this.f20095f = optJSONObject;
                        return optJSONObject;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return null;
        }
        return this.f20094e.optJSONObject(0);
    }

    /* renamed from: a */
    public final void m25085a(List<a> list, int i2) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Collections.sort(list, new Comparator<a>() { // from class: com.mbridge.msdk.foundation.b.a.1
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(a aVar, a aVar2) {
                            return Double.compare(aVar.f20097a, aVar2.f20097a);
                        }
                    });
                    int size = list.size() - i2;
                    if (size > 0) {
                        List<a> subList = list.subList(0, size);
                        if (this.f20092a == null || subList.size() <= 0) {
                            return;
                        }
                        for (int i3 = 0; i3 < subList.size(); i3++) {
                            C7527b c7527b = subList.get(i3).f20098b;
                            this.f20092a.m25281a(this.f20093d, c7527b.m25100b(), c7527b.m25104c());
                            m25082a(f20090b, 1, null, true, c7527b.m25100b(), c7527b.m25104c(), -1, this.f20093d);
                        }
                    }
                }
            } catch (Exception e2) {
                C7712aa.m26194a(f20091c, e2);
            }
        }
    }

    /* renamed from: a */
    public final void m25082a(int i2, int i3, List<CampaignEx> list, boolean z, String str, String str2, int i4, String str3) {
        String str4;
        String str5;
        String str6;
        C7541c c7541c;
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("type", i3 + "");
            hashMap.put("result", z ? "1" : "2");
            hashMap.put("max_usage_limit", i4 + "");
            hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, str3 + "");
            hashMap.put("scene", "db");
            JSONObject jSONObject = this.f20095f;
            if (jSONObject != null) {
                hashMap.put("config", jSONObject.toString());
            }
            String str7 = "rid";
            if (i3 == 1 && TextUtils.isEmpty(str2) && (c7541c = this.f20092a) != null) {
                try {
                    List<C7527b> m25282b = c7541c.m25282b(str3, -1);
                    JSONArray jSONArray = new JSONArray();
                    if (m25282b != null && m25282b.size() > 0) {
                        int i5 = 0;
                        while (i5 < m25282b.size()) {
                            C7527b c7527b = m25282b.get(i5);
                            if (c7527b != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put(str7, c7527b.m25100b());
                                jSONObject2.put("ts", c7527b.m25109f());
                                jSONObject2.put("lrid", c7527b.m25104c());
                                StringBuilder sb = new StringBuilder();
                                str4 = str7;
                                try {
                                    sb.append(c7527b.m25110g());
                                    sb.append("");
                                    jSONObject2.put("ecppv", C7746u.m26414a(sb.toString()));
                                    jSONObject2.put("state", c7527b.m25112i());
                                    jSONObject2.put("showCount", c7527b.m25111h());
                                    jSONObject2.put("interval_ts", c7527b.m25095a());
                                    jSONArray.put(jSONObject2);
                                } catch (JSONException e2) {
                                    e = e2;
                                    e.printStackTrace();
                                    if (list != null) {
                                    }
                                    str5 = str4;
                                    str6 = str2;
                                    hashMap.put(str5, str);
                                    hashMap.put("lrid", str6);
                                    C7697m.m26065a().m26088a("m_candidate_db", "report candidate db opt", str3, "", hashMap);
                                }
                            } else {
                                str4 = str7;
                            }
                            i5++;
                            str7 = str4;
                        }
                    }
                    str4 = str7;
                    hashMap.put("cache", jSONArray.toString());
                } catch (JSONException e3) {
                    e = e3;
                    str4 = str7;
                }
            } else {
                str4 = "rid";
            }
            if (list != null || list.size() <= 0) {
                str5 = str4;
                str6 = str2;
            } else {
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    int i6 = 0;
                    CampaignEx campaignEx = list.get(0);
                    str6 = campaignEx != null ? campaignEx.getLocalRequestId() : str2;
                    while (i6 < list.size()) {
                        try {
                            CampaignEx campaignEx2 = list.get(i6);
                            if (campaignEx2 != null) {
                                JSONObject jSONObject3 = new JSONObject();
                                str5 = str4;
                                try {
                                    jSONObject3.put(str5, campaignEx2.getRequestId());
                                    jSONObject3.put("rid_n", campaignEx2.getRequestIdNotice());
                                    jSONArray2.put(jSONObject3);
                                } catch (JSONException e4) {
                                    e = e4;
                                    e.printStackTrace();
                                    hashMap.put(str5, str);
                                    hashMap.put("lrid", str6);
                                    C7697m.m26065a().m26088a("m_candidate_db", "report candidate db opt", str3, "", hashMap);
                                }
                            } else {
                                str5 = str4;
                            }
                            i6++;
                            str4 = str5;
                        } catch (JSONException e5) {
                            e = e5;
                            str5 = str4;
                        }
                    }
                    str5 = str4;
                    hashMap.put("c_info", jSONArray2.toString());
                } catch (JSONException e6) {
                    e = e6;
                    str5 = str4;
                    str6 = str2;
                }
            }
            hashMap.put(str5, str);
            hashMap.put("lrid", str6);
            C7697m.m26065a().m26088a("m_candidate_db", "report candidate db opt", str3, "", hashMap);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* compiled from: BaseCandidateCache.java */
    /* renamed from: com.mbridge.msdk.foundation.b.a$a */
    public static class a {

        /* renamed from: a */
        private double f20097a;

        /* renamed from: b */
        private C7527b f20098b;

        public a(double d2, C7527b c7527b) {
            this.f20097a = d2;
            this.f20098b = c7527b;
        }

        /* renamed from: a */
        public final C7527b m25094a() {
            return this.f20098b;
        }
    }

    /* renamed from: a */
    public final List<C7527b> m25081a(int i2) {
        C7541c c7541c;
        if (i2 >= 0 && (c7541c = this.f20092a) != null) {
            c7541c.m25280a(this.f20093d, i2);
            m25082a(f20090b, 1, null, true, "", "", i2, this.f20093d);
        }
        C7541c c7541c2 = this.f20092a;
        if (c7541c2 != null) {
            return c7541c2.m25282b(this.f20093d, 0);
        }
        return null;
    }
}
