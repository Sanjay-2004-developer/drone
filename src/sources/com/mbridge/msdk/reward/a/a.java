package com.mbridge.msdk.reward.a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.b.a;
import com.mbridge.msdk.foundation.b.d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.reward.adapter.c;
import com.mbridge.msdk.videocommon.d.b;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RewardCandidateController.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static String f15094a = "RewardCandidateController";

    /* renamed from: b, reason: collision with root package name */
    private d f15095b;

    public a(String str, boolean z) {
        try {
            this.f15095b = com.mbridge.msdk.foundation.controller.a.a().a(str, b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), str, z).H());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(List<CampaignEx> list, String str, c cVar, String str2) {
        try {
            if (this.f15095b == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f15095b.a(com.mbridge.msdk.foundation.b.a.f13281b, 2, list, this.f15095b.a(list, str) > 0, "", "", -1, str2);
            d dVar = this.f15095b;
            JSONObject e2 = dVar.e(dVar.b(str));
            if (e2 == null || this.f15095b.c(str) <= 0.0d) {
                return;
            }
            a(this.f15095b.a(e2.optInt("max_usage_limit", 10)), e2, e2.optInt("max_cache_num", 20), -1.0d, cVar, "", str, false, 0);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public final com.mbridge.msdk.foundation.b.c a(String str, String str2, CampaignEx campaignEx, e eVar, int i2, c cVar) {
        String requestId;
        String str3;
        int i3;
        com.mbridge.msdk.foundation.b.c a2;
        com.mbridge.msdk.foundation.b.c cVar2 = new com.mbridge.msdk.foundation.b.c();
        try {
            if (com.mbridge.msdk.foundation.controller.a.a().f13345a) {
                com.mbridge.msdk.foundation.controller.a.a().f13345a = false;
                if (campaignEx == null) {
                    requestId = "";
                } else {
                    try {
                        requestId = campaignEx.getRequestId();
                    } catch (Exception unused) {
                        cVar2.e("getRewardCandidateCampaignList result exception");
                        cVar2.a(com.mbridge.msdk.foundation.b.c.f13302d);
                        return cVar2;
                    }
                }
                if (eVar != null) {
                    i3 = eVar.c();
                    str3 = eVar.d();
                } else {
                    str3 = null;
                    i3 = 0;
                }
                d dVar = this.f15095b;
                if (dVar == null) {
                    a2 = new com.mbridge.msdk.foundation.b.c();
                    a2.e("can not get manager");
                    a2.a(com.mbridge.msdk.foundation.b.c.f13302d);
                } else {
                    com.mbridge.msdk.foundation.b.c d2 = dVar.d(str);
                    if (d2.e() > com.mbridge.msdk.foundation.b.c.f13299a) {
                        return d2;
                    }
                    String[] split = u.b(str.split("_")[3]).split("\\|");
                    double parseDouble = Double.parseDouble(split[0]);
                    a2 = a(parseDouble, split.length > 1 ? split[1] : "", cVar, str2, str, i2);
                    this.f15095b.a(a2.g(), str2, requestId, i3, str3, i2, parseDouble);
                }
                return a2;
            }
            cVar2.e("CandidateController.getInstance().canCandidate:false");
            cVar2.a(com.mbridge.msdk.foundation.b.c.f13303e);
            return cVar2;
        } catch (Exception unused2) {
            cVar2.e("getCandidateCampaignList result exception");
            cVar2.a(com.mbridge.msdk.foundation.b.c.f13302d);
            return cVar2;
        }
    }

    private com.mbridge.msdk.foundation.b.c a(double d2, String str, c cVar, String str2, String str3, int i2) {
        com.mbridge.msdk.foundation.b.c a2 = this.f15095b.a();
        try {
        } catch (Exception unused) {
            a2.e("getHighestCampaigns exception");
            a2.a(com.mbridge.msdk.foundation.b.c.f13302d);
        }
        if (a2.e() > 0) {
            return a2;
        }
        JSONObject e2 = this.f15095b.e(str);
        if (e2 != null) {
            int optInt = e2.optInt("max_usage_limit", 10);
            int optInt2 = e2.optInt("max_cache_num", 20);
            if (optInt2 > 0) {
                List<com.mbridge.msdk.foundation.b.b> a3 = this.f15095b.a(optInt);
                if (a3 != null && a3.size() > 0) {
                    return a(a3, e2, optInt2, d2, cVar, str2, str3, true, i2);
                }
                a2.e("no cache");
                a2.a(com.mbridge.msdk.foundation.b.c.f13302d);
                a(str2, str3, a2, (List<a.C0259a>) null, e2, 2);
            } else {
                a2.e("max cache num error");
                a2.a(com.mbridge.msdk.foundation.b.c.f13302d);
            }
        } else {
            a2.e("setting config not mapping");
            a2.a(com.mbridge.msdk.foundation.b.c.f13302d);
        }
        return a2;
    }

    private com.mbridge.msdk.foundation.b.c a(List<com.mbridge.msdk.foundation.b.b> list, JSONObject jSONObject, int i2, double d2, c cVar, String str, String str2, boolean z, int i3) {
        ArrayList arrayList;
        int i4;
        com.mbridge.msdk.foundation.b.c cVar2;
        a aVar = this;
        List<com.mbridge.msdk.foundation.b.b> list2 = list;
        com.mbridge.msdk.foundation.b.c cVar3 = new com.mbridge.msdk.foundation.b.c();
        if (jSONObject == null) {
            cVar3.e("config is null");
            cVar3.a(com.mbridge.msdk.foundation.b.c.f13302d);
            return cVar3;
        }
        if (list2 == null || list.size() == 0) {
            cVar3.e("candidate is null");
            cVar3.a(com.mbridge.msdk.foundation.b.c.f13302d);
            return cVar3;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            com.mbridge.msdk.foundation.b.b bVar = list2.get(i6);
            if (bVar != null) {
                cVar3.a(bVar.b());
            }
        }
        if (list.size() > 0 && ((list2 = aVar.a(list2, cVar3)) == null || list2.size() == 0)) {
            cVar3.e("existed");
            cVar3.a(com.mbridge.msdk.foundation.b.c.f13302d);
        }
        if (list2.size() > 0 && ((list2 = aVar.a(list2, cVar, cVar3)) == null || list2.size() == 0)) {
            cVar3.e("not ready");
            cVar3.a(com.mbridge.msdk.foundation.b.c.f13302d);
        }
        if (list2.size() > 0 && ((list2 = aVar.b(list2, cVar, cVar3)) == null || list2.size() == 0)) {
            cVar3.e("had in cache");
            cVar3.a(com.mbridge.msdk.foundation.b.c.f13302d);
        }
        com.mbridge.msdk.foundation.b.b bVar2 = null;
        if (list2 == null || list2.size() <= 0) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            double optDouble = jSONObject.optDouble("t_disc", 0.8d);
            double optDouble2 = jSONObject.optDouble("u_disc", 0.95d);
            double d3 = 0.0d;
            double optDouble3 = jSONObject.optDouble("max_ecppv_diff", 0.0d);
            int optInt = jSONObject.optInt("time_interval", 1800);
            int size = list2.size();
            while (i5 < size) {
                List<com.mbridge.msdk.foundation.b.b> list3 = list2;
                com.mbridge.msdk.foundation.b.b bVar3 = list2.get(i5);
                if (bVar3 != null) {
                    i4 = size;
                    cVar2 = cVar3;
                    double pow = Math.pow(optDouble2, bVar3.h()) * bVar3.g() * Math.pow(optDouble, (System.currentTimeMillis() - bVar3.f()) / (optInt * 1000.0d));
                    arrayList2.add(new a.C0259a(pow, bVar3));
                    if (pow >= d2 - optDouble3 && pow > d3) {
                        bVar2 = bVar3;
                        d3 = pow;
                    }
                } else {
                    i4 = size;
                    cVar2 = cVar3;
                }
                i5++;
                aVar = this;
                list2 = list3;
                size = i4;
                cVar3 = cVar2;
            }
            com.mbridge.msdk.foundation.b.c cVar4 = cVar3;
            d dVar = aVar.f15095b;
            if (dVar != null) {
                dVar.a(arrayList2, i2);
            }
            if (bVar2 != null) {
                cVar3 = cVar4;
                cVar3.a(bVar2.e());
                cVar3.a(com.mbridge.msdk.foundation.b.c.f13301c);
            } else {
                cVar3 = cVar4;
                cVar3.e("no match campaign");
                cVar3.a(com.mbridge.msdk.foundation.b.c.f13302d);
            }
            arrayList = arrayList2;
        }
        if (z) {
            a(str, str2, cVar3, arrayList, jSONObject, i3);
        }
        return cVar3;
    }

    private List<com.mbridge.msdk.foundation.b.b> a(List<com.mbridge.msdk.foundation.b.b> list, com.mbridge.msdk.foundation.b.c cVar) {
        CopyOnWriteArrayList<CampaignEx> e2;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.mbridge.msdk.foundation.b.b bVar = list.get(i2);
            if (bVar != null && (e2 = bVar.e()) != null && e2.size() != 0) {
                int i3 = 0;
                boolean z = false;
                while (true) {
                    if (i3 >= e2.size()) {
                        break;
                    }
                    CampaignEx campaignEx = e2.get(i3);
                    boolean c2 = af.c(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx.getPackageName());
                    if (c2) {
                        cVar.c(bVar.b());
                        d dVar = this.f15095b;
                        if (dVar != null) {
                            dVar.a(bVar.c(), bVar.b(), 2, campaignEx.getEcppv());
                        }
                        z = c2;
                    } else {
                        i3++;
                        z = c2;
                    }
                }
                if (!z) {
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    private List<com.mbridge.msdk.foundation.b.b> a(List<com.mbridge.msdk.foundation.b.b> list, c cVar, com.mbridge.msdk.foundation.b.c cVar2) {
        CopyOnWriteArrayList<CampaignEx> e2;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.mbridge.msdk.foundation.b.b bVar = list.get(i2);
            if (bVar != null && (e2 = bVar.e()) != null && e2.size() != 0) {
                int i3 = 0;
                boolean z = false;
                while (true) {
                    if (i3 >= e2.size()) {
                        break;
                    }
                    CampaignEx campaignEx = e2.get(i3);
                    if (cVar == null || (z = cVar.a((List<CampaignEx>) e2, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())))) {
                        i3++;
                    } else {
                        cVar2.b(bVar.b());
                        d dVar = this.f15095b;
                        if (dVar != null) {
                            dVar.a(bVar.c(), bVar.b(), 2, campaignEx.getEcppv());
                        }
                    }
                }
                if (z) {
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    private List<com.mbridge.msdk.foundation.b.b> b(List<com.mbridge.msdk.foundation.b.b> list, c cVar, com.mbridge.msdk.foundation.b.c cVar2) {
        CopyOnWriteArrayList<CampaignEx> e2;
        if (list == null || list.size() == 0) {
            return list;
        }
        List<String> c2 = com.mbridge.msdk.videocommon.a.a.a().c(list.get(0).d());
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.mbridge.msdk.foundation.b.b bVar = list.get(i2);
            if (bVar != null && (e2 = bVar.e()) != null && e2.size() != 0) {
                if (c2 != null && c2.size() > 0 && c2.contains(bVar.b())) {
                    cVar2.d(bVar.b());
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    public final boolean a(String str) {
        JSONObject e2;
        try {
            d dVar = this.f15095b;
            if (dVar != null && (e2 = dVar.e(dVar.b(str))) != null) {
                return e2.optInt("c_cb", 0) == 1;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return false;
    }

    public final void a(String str, String str2, int i2, String str3) {
        d dVar = this.f15095b;
        if (dVar != null) {
            dVar.a(str, str2, i2, str3);
        }
    }

    public final void a(String str, String str2, com.mbridge.msdk.foundation.b.c cVar, List<a.C0259a> list, JSONObject jSONObject, int i2) {
        try {
            if (TextUtils.isEmpty(str)) {
                aa.d(f15094a, "report lrid is null");
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("scene", (i2 != 1 ? i2 != 2 ? i2 != 3 ? "unknown" : "track" : "candidate" : "cb").concat(""));
            d dVar = this.f15095b;
            if (dVar != null) {
                double c2 = dVar.c(str2);
                if (c2 >= 0.0d) {
                    hashMap.put("bp", u.a(c2 + ""));
                }
                hashMap.put("cb_state", a(str2) ? MRAIDPresenter.OPEN : "close");
                try {
                    d dVar2 = this.f15095b;
                    JSONObject e2 = dVar2.e(dVar2.b(str2));
                    if (e2 != null) {
                        hashMap.put("config", e2.toString());
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            if (cVar != null) {
                if (cVar.e() == com.mbridge.msdk.foundation.b.c.f13301c) {
                    hashMap.put("result", "1");
                } else {
                    hashMap.put("result", "2");
                    hashMap.put("reason", cVar.f());
                }
                hashMap.put("acr", cVar.a());
                hashMap.put("her", cVar.c());
                hashMap.put("nrr", cVar.b());
                hashMap.put("cer", cVar.d());
            } else {
                hashMap.put("result", "2");
                hashMap.put("reason", "candidate result is null");
            }
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i3 = 0; i3 < list.size(); i3++) {
                    com.mbridge.msdk.foundation.b.b a2 = list.get(i3).a();
                    if (a2 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ecppv", u.a(a2.g() + ""));
                        jSONObject2.put("showCount", a2.h());
                        jSONObject2.put("intervalTime", System.currentTimeMillis() - a2.f());
                        jSONArray.put(jSONObject2);
                    }
                }
                hashMap.put("data", jSONArray.toString());
            }
            m.a().a("m_candidate_data", str, hashMap);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
