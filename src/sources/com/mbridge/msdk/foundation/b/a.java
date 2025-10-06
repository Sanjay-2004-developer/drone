package com.mbridge.msdk.foundation.b;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.foundation.tools.u;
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
/* loaded from: classes3.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public static int f13281b = 4;

    /* renamed from: c, reason: collision with root package name */
    private static String f13282c = "BaseCandidateCache";

    /* renamed from: a, reason: collision with root package name */
    protected com.mbridge.msdk.foundation.db.c f13283a;

    /* renamed from: d, reason: collision with root package name */
    private String f13284d;

    /* renamed from: e, reason: collision with root package name */
    private JSONArray f13285e;

    /* renamed from: f, reason: collision with root package name */
    private JSONObject f13286f;

    public final void a(JSONArray jSONArray) {
        this.f13285e = jSONArray;
    }

    public final void a(String str) {
        this.f13284d = str;
    }

    public final long a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return 0L;
        }
        String ecppv = list.get(0).getEcppv();
        if (TextUtils.isEmpty(ecppv)) {
            return 0L;
        }
        String b2 = u.b(ecppv);
        if (TextUtils.isEmpty(b2)) {
            return 0L;
        }
        try {
            if (Double.parseDouble(b2) <= 0.0d) {
                return 0L;
            }
            JSONObject e2 = e(b(str));
            int optInt = e2 != null ? e2.optInt("max_cache_num", 20) : 20;
            com.mbridge.msdk.foundation.db.c cVar = this.f13283a;
            if (cVar == null || optInt <= 0) {
                return -1L;
            }
            return cVar.a(list, this.f13284d);
        } catch (Exception e3) {
            e3.printStackTrace();
            return -1L;
        }
    }

    public final void a(String str, String str2, int i2, String str3) {
        try {
            if (this.f13283a == null || TextUtils.isEmpty(str3)) {
                return;
            }
            if (i2 == 1) {
                this.f13283a.a(str2, str, this.f13284d, i2);
                a(f13281b, 3, null, true, str2, str, -1, this.f13284d);
            } else if (i2 == 2) {
                this.f13283a.a(this.f13284d, str2, str);
                a(f13281b, 1, null, true, str2, str, -1, this.f13284d);
            } else if (i2 == 3) {
                this.f13283a.b(str2, str, this.f13284d);
                a(f13281b, 4, null, true, str2, str, -1, this.f13284d);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String b(String str) {
        c d2 = d(str);
        if (d2 != null && d2.e() != c.f13302d && d2.e() != c.f13300b) {
            String[] split = u.b(str.split("_")[3]).split("\\|");
            if (split.length > 1) {
                return split[1];
            }
        }
        return "";
    }

    public final double c(String str) {
        c d2 = d(str);
        if (d2 != null && d2.e() != c.f13302d && d2.e() != c.f13300b) {
            try {
                String[] split = u.b(str.split("_")[3]).split("\\|");
                if (split.length > 0) {
                    return Double.parseDouble(split[0]);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return -1.0d;
    }

    public final c d(String str) {
        c cVar = new c();
        if (TextUtils.isEmpty(str) || str.split("_").length <= 3 || TextUtils.isEmpty(str.split("_")[3])) {
            cVar.e("bid token exception");
            cVar.a(c.f13300b);
            return cVar;
        }
        JSONArray jSONArray = this.f13285e;
        if (jSONArray == null || jSONArray.length() == 0) {
            cVar.e("config is empty");
            cVar.a(c.f13300b);
            return cVar;
        }
        String b2 = u.b(str.split("_")[3]);
        if (TextUtils.isEmpty(b2)) {
            cVar.e("bid token exception:decode error");
            cVar.a(c.f13300b);
            return cVar;
        }
        String[] split = b2.split("\\|");
        if (split.length == 0) {
            cVar.e("bid token can not get bid price");
            cVar.a(c.f13300b);
            return cVar;
        }
        if (split.length > 0) {
            try {
                Double.parseDouble(split[0]);
            } catch (Exception unused) {
                cVar.e("bid token can not cast bid price");
                cVar.a(c.f13300b);
                return cVar;
            }
        }
        if (TextUtils.isEmpty(this.f13284d)) {
            cVar.e("unitId is empty");
            cVar.a(c.f13302d);
        }
        return cVar;
    }

    public final void a(List<CampaignEx> list, String str, String str2, int i2, String str3, int i3, double d2) {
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
                        String a2 = u.a(d2 + "");
                        campaignEx.setNoticeUrl(a(campaignEx.getNoticeUrl(), i3, str2, a2));
                        campaignEx.setClickURL(a(campaignEx.getClickURL(), i3, str2, a2));
                        campaignEx.setImpressionURL(a(campaignEx.getImpressionURL(), i3, str2, a2));
                        campaignEx.setOnlyImpressionURL(a(campaignEx.getOnlyImpressionURL(), i3, str2, a2));
                        campaignEx.setAdvImp(a(campaignEx.getAdvImpList(), i3, str2, a2));
                        j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                        if (nativeVideoTracking != null) {
                            nativeVideoTracking.k(a(nativeVideoTracking.l(), i3, str2, a2));
                            nativeVideoTracking.c(a(nativeVideoTracking.c(), i3, str2, a2));
                            nativeVideoTracking.o(a(nativeVideoTracking.p(), i3, str2, a2));
                            nativeVideoTracking.s(a(nativeVideoTracking.t(), i3, str2, a2));
                            nativeVideoTracking.a(a(nativeVideoTracking.a(), i3, str2, a2));
                            nativeVideoTracking.b(a(nativeVideoTracking.b(), i3, str2, a2));
                            nativeVideoTracking.r(a(nativeVideoTracking.s(), i3, str2, a2));
                            nativeVideoTracking.u(a(nativeVideoTracking.v(), i3, str2, a2));
                            nativeVideoTracking.t(a(nativeVideoTracking.v(), i3, str2, a2));
                            nativeVideoTracking.v(a(nativeVideoTracking.w(), i3, str2, a2));
                            nativeVideoTracking.h(a(nativeVideoTracking.h(), i3, str2, a2));
                            nativeVideoTracking.p(a(nativeVideoTracking.q(), i3, str2, a2));
                            nativeVideoTracking.q(a(nativeVideoTracking.r(), i3, str2, a2));
                            nativeVideoTracking.n(a(nativeVideoTracking.o(), i3, str2, a2));
                            nativeVideoTracking.e(a(nativeVideoTracking.e(), i3, str2, a2));
                            nativeVideoTracking.f(a(nativeVideoTracking.f(), i3, str2, a2));
                            nativeVideoTracking.g(a(nativeVideoTracking.g(), i3, str2, a2));
                            nativeVideoTracking.i(a(nativeVideoTracking.j(), i3, str2, a2));
                            nativeVideoTracking.j(a(nativeVideoTracking.k(), i3, str2, a2));
                            nativeVideoTracking.l(a(nativeVideoTracking.m(), i3, str2, a2));
                            nativeVideoTracking.a(a(nativeVideoTracking.i(), i3, str2, a2));
                            nativeVideoTracking.d(a(nativeVideoTracking.d(), i3, str2, a2));
                            nativeVideoTracking.m(a(nativeVideoTracking.n(), i3, str2, a2));
                            campaignEx.setNativeVideoTracking(nativeVideoTracking);
                            campaignEx.setNativeVideoTrackingString(CampaignEx.object2TrackingStr(nativeVideoTracking));
                        }
                        campaignEx.setPv_urls(b(campaignEx.getPv_urls(), i3, str2, a2));
                    }
                    if (list.size() == 1) {
                        m.a().a(list.get(0));
                    } else {
                        m.a().b(list);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private String a(Map<Integer, String> map, int i2, String str, String str2) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String value = entry.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CampaignEx.JSON_AD_IMP_KEY, entry.getKey());
                jSONObject.put("url", a(value, i2, str, str2));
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

    private List<Map<Integer, String>> a(List<Map<Integer, String>> list, int i2, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            Map<Integer, String> map = list.get(i3);
            if (map != null && map.size() > 0) {
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    map.put(entry.getKey(), a(entry.getValue(), i2, str, str2));
                }
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    private List<String> b(List<String> list, int i2, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            arrayList.add(a(list.get(i3), i2, str, str2));
        }
        return arrayList;
    }

    private String[] a(String[] strArr, int i2, String str, String str2) {
        if (strArr == null || strArr.length == 0) {
            return strArr;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            strArr2[i3] = a(strArr[i3], i2, str, str2);
        }
        return strArr2;
    }

    private String a(String str, int i2, String str2, String str3) {
        if (TextUtils.isEmpty(str) || str.contains("ca_sce") || str.contains("real_rid") || str.contains("real_bp")) {
            return str;
        }
        if (al.c(str) > 0) {
            return str + "&ca_sce=" + i2 + "&real_rid=" + str2 + "&real_bp=" + str3;
        }
        return str + "?ca_sce=" + i2 + "&real_rid=" + str2 + "&real_bp=" + str3;
    }

    public final c a() {
        JSONArray jSONArray;
        c cVar = new c();
        try {
            jSONArray = this.f13285e;
        } catch (Exception unused) {
            cVar.e("checkConfigAndDB exception");
            cVar.a(c.f13302d);
        }
        if (jSONArray != null && jSONArray.length() != 0) {
            if (this.f13283a == null) {
                cVar.e("db error");
                cVar.a(c.f13302d);
                return cVar;
            }
            return cVar;
        }
        cVar.e("setting config is null");
        cVar.a(c.f13300b);
        return cVar;
    }

    public final JSONObject e(String str) {
        JSONArray jSONArray = this.f13285e;
        if (jSONArray == null) {
            return null;
        }
        if (jSONArray.length() > 1) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            for (int i2 = 0; i2 < this.f13285e.length(); i2++) {
                try {
                    JSONObject optJSONObject = this.f13285e.optJSONObject(i2);
                    if (optJSONObject != null && str.equals(optJSONObject.getString("g"))) {
                        this.f13286f = optJSONObject;
                        return optJSONObject;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return null;
        }
        return this.f13285e.optJSONObject(0);
    }

    public final void a(List<C0259a> list, int i2) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Collections.sort(list, new Comparator<C0259a>() { // from class: com.mbridge.msdk.foundation.b.a.1
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(C0259a c0259a, C0259a c0259a2) {
                            return Double.compare(c0259a.f13288a, c0259a2.f13288a);
                        }
                    });
                    int size = list.size() - i2;
                    if (size > 0) {
                        List<C0259a> subList = list.subList(0, size);
                        if (this.f13283a == null || subList.size() <= 0) {
                            return;
                        }
                        for (int i3 = 0; i3 < subList.size(); i3++) {
                            b bVar = subList.get(i3).f13289b;
                            this.f13283a.a(this.f13284d, bVar.b(), bVar.c());
                            a(f13281b, 1, null, true, bVar.b(), bVar.c(), -1, this.f13284d);
                        }
                    }
                }
            } catch (Exception e2) {
                aa.a(f13282c, e2);
            }
        }
    }

    public final void a(int i2, int i3, List<CampaignEx> list, boolean z, String str, String str2, int i4, String str3) {
        String str4;
        String str5;
        String str6;
        com.mbridge.msdk.foundation.db.c cVar;
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("type", i3 + "");
            hashMap.put("result", z ? "1" : "2");
            hashMap.put("max_usage_limit", i4 + "");
            hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, str3 + "");
            hashMap.put("scene", "db");
            JSONObject jSONObject = this.f13286f;
            if (jSONObject != null) {
                hashMap.put("config", jSONObject.toString());
            }
            String str7 = "rid";
            if (i3 == 1 && TextUtils.isEmpty(str2) && (cVar = this.f13283a) != null) {
                try {
                    List<b> b2 = cVar.b(str3, -1);
                    JSONArray jSONArray = new JSONArray();
                    if (b2 != null && b2.size() > 0) {
                        int i5 = 0;
                        while (i5 < b2.size()) {
                            b bVar = b2.get(i5);
                            if (bVar != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put(str7, bVar.b());
                                jSONObject2.put("ts", bVar.f());
                                jSONObject2.put("lrid", bVar.c());
                                StringBuilder sb = new StringBuilder();
                                str4 = str7;
                                try {
                                    sb.append(bVar.g());
                                    sb.append("");
                                    jSONObject2.put("ecppv", u.a(sb.toString()));
                                    jSONObject2.put("state", bVar.i());
                                    jSONObject2.put("showCount", bVar.h());
                                    jSONObject2.put("interval_ts", bVar.a());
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
                                    m.a().a("m_candidate_db", "report candidate db opt", str3, "", hashMap);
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
                                    m.a().a("m_candidate_db", "report candidate db opt", str3, "", hashMap);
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
            m.a().a("m_candidate_db", "report candidate db opt", str3, "", hashMap);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* compiled from: BaseCandidateCache.java */
    /* renamed from: com.mbridge.msdk.foundation.b.a$a, reason: collision with other inner class name */
    public static class C0259a {

        /* renamed from: a, reason: collision with root package name */
        private double f13288a;

        /* renamed from: b, reason: collision with root package name */
        private b f13289b;

        public C0259a(double d2, b bVar) {
            this.f13288a = d2;
            this.f13289b = bVar;
        }

        public final b a() {
            return this.f13289b;
        }
    }

    public final List<b> a(int i2) {
        com.mbridge.msdk.foundation.db.c cVar;
        if (i2 >= 0 && (cVar = this.f13283a) != null) {
            cVar.a(this.f13284d, i2);
            a(f13281b, 1, null, true, "", "", i2, this.f13284d);
        }
        com.mbridge.msdk.foundation.db.c cVar2 = this.f13283a;
        if (cVar2 != null) {
            return cVar2.b(this.f13284d, 0);
        }
        return null;
    }
}
