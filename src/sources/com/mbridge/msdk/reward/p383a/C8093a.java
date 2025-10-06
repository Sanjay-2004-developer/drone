package com.mbridge.msdk.reward.p383a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7533a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p334b.C7526a;
import com.mbridge.msdk.foundation.p334b.C7527b;
import com.mbridge.msdk.foundation.p334b.C7528c;
import com.mbridge.msdk.foundation.p334b.C7529d;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.reward.adapter.C8098c;
import com.mbridge.msdk.videocommon.p420a.C8512a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RewardCandidateController.java */
/* renamed from: com.mbridge.msdk.reward.a.a */
/* loaded from: classes3.dex */
public final class C8093a {

    /* renamed from: a */
    private static String f22173a = "RewardCandidateController";

    /* renamed from: b */
    private C7529d f22174b;

    public C8093a(String str, boolean z) {
        try {
            this.f22174b = C7533a.m25182a().m25183a(str, C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), str, z).m28785H());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m27259a(List<CampaignEx> list, String str, C8098c c8098c, String str2) {
        try {
            if (this.f22174b == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f22174b.m25082a(C7526a.f20090b, 2, list, this.f22174b.m25079a(list, str) > 0, "", "", -1, str2);
            C7529d c7529d = this.f22174b;
            JSONObject e2 = c7529d.m25091e(c7529d.m25088b(str));
            if (e2 == null || this.f22174b.m25089c(str) <= 0.0d) {
                return;
            }
            m27252a(this.f22174b.m25081a(e2.optInt("max_usage_limit", 10)), e2, e2.optInt("max_cache_num", 20), -1.0d, c8098c, "", str, false, 0);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* renamed from: a */
    public final C7528c m27256a(String str, String str2, CampaignEx campaignEx, C7592e c7592e, int i2, C8098c c8098c) {
        String requestId;
        String str3;
        int i3;
        C7528c m27251a;
        C7528c c7528c = new C7528c();
        try {
            if (C7533a.m25182a().f20163a) {
                C7533a.m25182a().f20163a = false;
                if (campaignEx == null) {
                    requestId = "";
                } else {
                    try {
                        requestId = campaignEx.getRequestId();
                    } catch (Exception unused) {
                        c7528c.m25124e("getRewardCandidateCampaignList result exception");
                        c7528c.m25114a(C7528c.f20111d);
                        return c7528c;
                    }
                }
                if (c7592e != null) {
                    i3 = c7592e.m25469c();
                    str3 = c7592e.m25471d();
                } else {
                    str3 = null;
                    i3 = 0;
                }
                C7529d c7529d = this.f22174b;
                if (c7529d == null) {
                    m27251a = new C7528c();
                    m27251a.m25124e("can not get manager");
                    m27251a.m25114a(C7528c.f20111d);
                } else {
                    C7528c d2 = c7529d.m25090d(str);
                    if (d2.m25123e() > C7528c.f20108a) {
                        return d2;
                    }
                    String[] split = C7746u.m26415b(str.split("_")[3]).split("\\|");
                    double parseDouble = Double.parseDouble(split[0]);
                    m27251a = m27251a(parseDouble, split.length > 1 ? split[1] : "", c8098c, str2, str, i2);
                    this.f22174b.m25086a(m27251a.m25126g(), str2, requestId, i3, str3, i2, parseDouble);
                }
                return m27251a;
            }
            c7528c.m25124e("CandidateController.getInstance().canCandidate:false");
            c7528c.m25114a(C7528c.f20112e);
            return c7528c;
        } catch (Exception unused2) {
            c7528c.m25124e("getCandidateCampaignList result exception");
            c7528c.m25114a(C7528c.f20111d);
            return c7528c;
        }
    }

    /* renamed from: a */
    private C7528c m27251a(double d2, String str, C8098c c8098c, String str2, String str3, int i2) {
        C7528c a2 = this.f22174b.m25080a();
        try {
        } catch (Exception unused) {
            a2.m25124e("getHighestCampaigns exception");
            a2.m25114a(C7528c.f20111d);
        }
        if (a2.m25123e() > 0) {
            return a2;
        }
        JSONObject e2 = this.f22174b.m25091e(str);
        if (e2 != null) {
            int optInt = e2.optInt("max_usage_limit", 10);
            int optInt2 = e2.optInt("max_cache_num", 20);
            if (optInt2 > 0) {
                List<C7527b> a3 = this.f22174b.m25081a(optInt);
                if (a3 != null && a3.size() > 0) {
                    return m27252a(a3, e2, optInt2, d2, c8098c, str2, str3, true, i2);
                }
                a2.m25124e("no cache");
                a2.m25114a(C7528c.f20111d);
                m27258a(str2, str3, a2, (List<C7526a.a>) null, e2, 2);
            } else {
                a2.m25124e("max cache num error");
                a2.m25114a(C7528c.f20111d);
            }
        } else {
            a2.m25124e("setting config not mapping");
            a2.m25114a(C7528c.f20111d);
        }
        return a2;
    }

    /* renamed from: a */
    private C7528c m27252a(List<C7527b> list, JSONObject jSONObject, int i2, double d2, C8098c c8098c, String str, String str2, boolean z, int i3) {
        ArrayList arrayList;
        int i4;
        C7528c c7528c;
        C8093a c8093a = this;
        List<C7527b> list2 = list;
        C7528c c7528c2 = new C7528c();
        if (jSONObject == null) {
            c7528c2.m25124e("config is null");
            c7528c2.m25114a(C7528c.f20111d);
            return c7528c2;
        }
        if (list2 == null || list.size() == 0) {
            c7528c2.m25124e("candidate is null");
            c7528c2.m25114a(C7528c.f20111d);
            return c7528c2;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            C7527b c7527b = list2.get(i6);
            if (c7527b != null) {
                c7528c2.m25115a(c7527b.m25100b());
            }
        }
        if (list.size() > 0 && ((list2 = c8093a.m27253a(list2, c7528c2)) == null || list2.size() == 0)) {
            c7528c2.m25124e("existed");
            c7528c2.m25114a(C7528c.f20111d);
        }
        if (list2.size() > 0 && ((list2 = c8093a.m27254a(list2, c8098c, c7528c2)) == null || list2.size() == 0)) {
            c7528c2.m25124e("not ready");
            c7528c2.m25114a(C7528c.f20111d);
        }
        if (list2.size() > 0 && ((list2 = c8093a.m27255b(list2, c8098c, c7528c2)) == null || list2.size() == 0)) {
            c7528c2.m25124e("had in cache");
            c7528c2.m25114a(C7528c.f20111d);
        }
        C7527b c7527b2 = null;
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
                List<C7527b> list3 = list2;
                C7527b c7527b3 = list2.get(i5);
                if (c7527b3 != null) {
                    i4 = size;
                    c7528c = c7528c2;
                    double pow = Math.pow(optDouble2, c7527b3.m25111h()) * c7527b3.m25110g() * Math.pow(optDouble, (System.currentTimeMillis() - c7527b3.m25109f()) / (optInt * 1000.0d));
                    arrayList2.add(new C7526a.a(pow, c7527b3));
                    if (pow >= d2 - optDouble3 && pow > d3) {
                        c7527b2 = c7527b3;
                        d3 = pow;
                    }
                } else {
                    i4 = size;
                    c7528c = c7528c2;
                }
                i5++;
                c8093a = this;
                list2 = list3;
                size = i4;
                c7528c2 = c7528c;
            }
            C7528c c7528c3 = c7528c2;
            C7529d c7529d = c8093a.f22174b;
            if (c7529d != null) {
                c7529d.m25085a(arrayList2, i2);
            }
            if (c7527b2 != null) {
                c7528c2 = c7528c3;
                c7528c2.m25116a(c7527b2.m25108e());
                c7528c2.m25114a(C7528c.f20110c);
            } else {
                c7528c2 = c7528c3;
                c7528c2.m25124e("no match campaign");
                c7528c2.m25114a(C7528c.f20111d);
            }
            arrayList = arrayList2;
        }
        if (z) {
            m27258a(str, str2, c7528c2, arrayList, jSONObject, i3);
        }
        return c7528c2;
    }

    /* renamed from: a */
    private List<C7527b> m27253a(List<C7527b> list, C7528c c7528c) {
        CopyOnWriteArrayList<CampaignEx> m25108e;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C7527b c7527b = list.get(i2);
            if (c7527b != null && (m25108e = c7527b.m25108e()) != null && m25108e.size() != 0) {
                int i3 = 0;
                boolean z = false;
                while (true) {
                    if (i3 >= m25108e.size()) {
                        break;
                    }
                    CampaignEx campaignEx = m25108e.get(i3);
                    boolean m26282c = C7717af.m26282c(C7535b.m25216d().m25238g(), campaignEx.getPackageName());
                    if (m26282c) {
                        c7528c.m25120c(c7527b.m25100b());
                        C7529d c7529d = this.f22174b;
                        if (c7529d != null) {
                            c7529d.m25084a(c7527b.m25104c(), c7527b.m25100b(), 2, campaignEx.getEcppv());
                        }
                        z = m26282c;
                    } else {
                        i3++;
                        z = m26282c;
                    }
                }
                if (!z) {
                    arrayList.add(c7527b);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private List<C7527b> m27254a(List<C7527b> list, C8098c c8098c, C7528c c7528c) {
        CopyOnWriteArrayList<CampaignEx> m25108e;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C7527b c7527b = list.get(i2);
            if (c7527b != null && (m25108e = c7527b.m25108e()) != null && m25108e.size() != 0) {
                int i3 = 0;
                boolean z = false;
                while (true) {
                    if (i3 >= m25108e.size()) {
                        break;
                    }
                    CampaignEx campaignEx = m25108e.get(i3);
                    if (c8098c == null || (z = c8098c.m27374a((List<CampaignEx>) m25108e, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())))) {
                        i3++;
                    } else {
                        c7528c.m25118b(c7527b.m25100b());
                        C7529d c7529d = this.f22174b;
                        if (c7529d != null) {
                            c7529d.m25084a(c7527b.m25104c(), c7527b.m25100b(), 2, campaignEx.getEcppv());
                        }
                    }
                }
                if (z) {
                    arrayList.add(c7527b);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private List<C7527b> m27255b(List<C7527b> list, C8098c c8098c, C7528c c7528c) {
        CopyOnWriteArrayList<CampaignEx> m25108e;
        if (list == null || list.size() == 0) {
            return list;
        }
        List<String> m28715c = C8512a.m28696a().m28715c(list.get(0).m25106d());
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C7527b c7527b = list.get(i2);
            if (c7527b != null && (m25108e = c7527b.m25108e()) != null && m25108e.size() != 0) {
                if (m28715c != null && m28715c.size() > 0 && m28715c.contains(c7527b.m25100b())) {
                    c7528c.m25122d(c7527b.m25100b());
                } else {
                    arrayList.add(c7527b);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final boolean m27260a(String str) {
        JSONObject e2;
        try {
            C7529d c7529d = this.f22174b;
            if (c7529d != null && (e2 = c7529d.m25091e(c7529d.m25088b(str))) != null) {
                return e2.optInt("c_cb", 0) == 1;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return false;
    }

    /* renamed from: a */
    public final void m27257a(String str, String str2, int i2, String str3) {
        C7529d c7529d = this.f22174b;
        if (c7529d != null) {
            c7529d.m25084a(str, str2, i2, str3);
        }
    }

    /* renamed from: a */
    public final void m27258a(String str, String str2, C7528c c7528c, List<C7526a.a> list, JSONObject jSONObject, int i2) {
        try {
            if (TextUtils.isEmpty(str)) {
                C7712aa.m26198d(f22173a, "report lrid is null");
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("scene", (i2 != 1 ? i2 != 2 ? i2 != 3 ? "unknown" : "track" : "candidate" : "cb").concat(""));
            C7529d c7529d = this.f22174b;
            if (c7529d != null) {
                double c2 = c7529d.m25089c(str2);
                if (c2 >= 0.0d) {
                    hashMap.put("bp", C7746u.m26414a(c2 + ""));
                }
                hashMap.put("cb_state", m27260a(str2) ? MRAIDPresenter.OPEN : "close");
                try {
                    C7529d c7529d2 = this.f22174b;
                    JSONObject e2 = c7529d2.m25091e(c7529d2.m25088b(str2));
                    if (e2 != null) {
                        hashMap.put("config", e2.toString());
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            if (c7528c != null) {
                if (c7528c.m25123e() == C7528c.f20110c) {
                    hashMap.put("result", "1");
                } else {
                    hashMap.put("result", "2");
                    hashMap.put("reason", c7528c.m25125f());
                }
                hashMap.put("acr", c7528c.m25113a());
                hashMap.put("her", c7528c.m25119c());
                hashMap.put("nrr", c7528c.m25117b());
                hashMap.put("cer", c7528c.m25121d());
            } else {
                hashMap.put("result", "2");
                hashMap.put("reason", "candidate result is null");
            }
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i3 = 0; i3 < list.size(); i3++) {
                    C7527b m25094a = list.get(i3).m25094a();
                    if (m25094a != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ecppv", C7746u.m26414a(m25094a.m25110g() + ""));
                        jSONObject2.put("showCount", m25094a.m25111h());
                        jSONObject2.put("intervalTime", System.currentTimeMillis() - m25094a.m25109f());
                        jSONArray.put(jSONObject2);
                    }
                }
                hashMap.put("data", jSONArray.toString());
            }
            C7697m.m26065a().m26090a("m_candidate_data", str, hashMap);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
