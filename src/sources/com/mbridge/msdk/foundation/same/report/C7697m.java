package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C7615c;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7679b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.p327e.C7462a;
import com.mbridge.msdk.p327e.C7500e;
import com.mbridge.msdk.p327e.C7508m;
import com.mbridge.msdk.p327e.C7510o;
import com.mbridge.msdk.p327e.C7518w;
import com.mbridge.msdk.p327e.p328a.p329a.C7470g;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import org.json.JSONObject;

/* compiled from: MetricsReportUtil.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.m */
/* loaded from: classes3.dex */
public class C7697m {

    /* renamed from: a */
    private static volatile C7697m f20995a;

    /* renamed from: b */
    private String f20996b = "";

    /* renamed from: c */
    private ConcurrentHashMap<String, Map<String, String>> f20997c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private ConcurrentHashMap<String, C7684c> f20998d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private ConcurrentHashMap<String, Map<String, String>> f20999e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private ConcurrentHashMap<String, Map<String, Map<String, String>>> f21000f = new ConcurrentHashMap<>();

    /* renamed from: g */
    private ConcurrentHashMap<String, Map<String, String>> f21001g = new ConcurrentHashMap<>();

    /* renamed from: h */
    private ConcurrentHashMap<String, Map<String, C7592e>> f21002h = new ConcurrentHashMap<>();

    /* renamed from: i */
    private ConcurrentHashMap<String, String> f21003i = new ConcurrentHashMap<>();

    /* renamed from: j */
    private Executor f21004j = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.report.m.1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("mb-common-report-thread");
            return newThread;
        }
    });

    /* renamed from: k */
    private volatile C7508m f21005k;

    /* renamed from: c */
    private C7679b.a m26074c(String str, String str2) {
        String str3;
        String str4;
        HashMap hashMap = new HashMap();
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = this.f20997c;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str2)) {
            return null;
        }
        Map<String, String> map = this.f20997c.get(str2);
        if (map != null) {
            String str5 = map.get("unitId");
            String str6 = map.get("adtp");
            hashMap.putAll(map);
            str3 = str5;
            str4 = str6;
        } else {
            str3 = null;
            str4 = null;
        }
        return m26070b(str, str2, "", str3, str4, hashMap);
    }

    /* renamed from: b */
    private C7679b.a m26070b(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap;
        C7679b.a m25969a;
        Context m25238g = C7535b.m25216d().m25238g();
        C7679b.a aVar = null;
        if (!TextUtils.isEmpty(str) && m25238g != null) {
            try {
                String m25239h = C7535b.m25216d().m25239h();
                HashMap hashMap = new HashMap();
                long currentTimeMillis = System.currentTimeMillis();
                hashMap.put("ts", String.valueOf(currentTimeMillis));
                Map<String, String> hashMap2 = new HashMap<>();
                ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = this.f20999e;
                if (concurrentHashMap2 != null) {
                    hashMap2 = concurrentHashMap2.get(str2);
                }
                if ((hashMap2 == null || hashMap2.size() == 0) && (concurrentHashMap = this.f21001g) != null) {
                    hashMap2 = concurrentHashMap.get(str2);
                }
                String str6 = "";
                if (hashMap2 != null && hashMap2.size() > 0 && hashMap2.containsKey("lrid")) {
                    str6 = hashMap2.get("lrid");
                }
                if (TextUtils.isEmpty(str6)) {
                    hashMap.put("lrid", str2);
                } else {
                    if (!str.equals("2000125") && !str.equals("2000126")) {
                        hashMap.put("lrid", str6);
                    }
                    hashMap.put("lrid", str2);
                }
                m25969a = C7679b.m25923a(str, str3).m25967a(m25238g).m25977d(str4).m25974b(m25239h).m25978e(str5).m25968a(str).m25976c(this.f20996b).m25973b(currentTimeMillis).m25970a(this.f21004j).m25969a(hashMap).m25969a(map);
            } catch (Exception e2) {
                C7712aa.m26192a("MetricsReportUtil", e2.getMessage());
            }
            if (m25969a == null) {
                return null;
            }
            aVar = m25969a;
            if (aVar != null) {
                aVar.m25969a(map);
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private void m26067a(String str, String str2, Map<String, String> map, boolean z) {
        m26068a(str, str2, map, z, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045 A[Catch: Exception -> 0x01e0, TRY_ENTER, TryCatch #0 {Exception -> 0x01e0, blocks: (B:11:0x001a, B:13:0x001e, B:15:0x0024, B:18:0x0045, B:20:0x004b, B:21:0x004e, B:23:0x008e, B:26:0x009a, B:28:0x00a4, B:30:0x00aa, B:32:0x00b0, B:34:0x00c3, B:36:0x00cd, B:38:0x00d3, B:39:0x00b8, B:41:0x00c0, B:42:0x00d6, B:45:0x00dd, B:47:0x00e6, B:49:0x00ee, B:51:0x00f6, B:53:0x00fe, B:55:0x011d, B:57:0x0126, B:59:0x012f, B:62:0x0136, B:64:0x013c, B:65:0x013f, B:67:0x0143, B:69:0x0149, B:71:0x0153, B:74:0x015c, B:75:0x0165, B:77:0x016b, B:78:0x0173, B:80:0x0179, B:81:0x0181, B:84:0x018b, B:85:0x0193, B:87:0x0199, B:88:0x01a1, B:90:0x01a7, B:91:0x01af, B:93:0x01b5, B:94:0x01bd, B:96:0x01c5, B:97:0x01cd, B:98:0x01d4, B:100:0x01dc, B:104:0x01d1, B:105:0x012c, B:106:0x0106, B:108:0x010e, B:111:0x011a, B:121:0x008b, B:123:0x002d, B:125:0x0031, B:127:0x0037, B:113:0x0054, B:116:0x005c, B:117:0x0064), top: B:9:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009a A[Catch: Exception -> 0x01e0, TRY_ENTER, TryCatch #0 {Exception -> 0x01e0, blocks: (B:11:0x001a, B:13:0x001e, B:15:0x0024, B:18:0x0045, B:20:0x004b, B:21:0x004e, B:23:0x008e, B:26:0x009a, B:28:0x00a4, B:30:0x00aa, B:32:0x00b0, B:34:0x00c3, B:36:0x00cd, B:38:0x00d3, B:39:0x00b8, B:41:0x00c0, B:42:0x00d6, B:45:0x00dd, B:47:0x00e6, B:49:0x00ee, B:51:0x00f6, B:53:0x00fe, B:55:0x011d, B:57:0x0126, B:59:0x012f, B:62:0x0136, B:64:0x013c, B:65:0x013f, B:67:0x0143, B:69:0x0149, B:71:0x0153, B:74:0x015c, B:75:0x0165, B:77:0x016b, B:78:0x0173, B:80:0x0179, B:81:0x0181, B:84:0x018b, B:85:0x0193, B:87:0x0199, B:88:0x01a1, B:90:0x01a7, B:91:0x01af, B:93:0x01b5, B:94:0x01bd, B:96:0x01c5, B:97:0x01cd, B:98:0x01d4, B:100:0x01dc, B:104:0x01d1, B:105:0x012c, B:106:0x0106, B:108:0x010e, B:111:0x011a, B:121:0x008b, B:123:0x002d, B:125:0x0031, B:127:0x0037, B:113:0x0054, B:116:0x005c, B:117:0x0064), top: B:9:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd A[Catch: Exception -> 0x01e0, TryCatch #0 {Exception -> 0x01e0, blocks: (B:11:0x001a, B:13:0x001e, B:15:0x0024, B:18:0x0045, B:20:0x004b, B:21:0x004e, B:23:0x008e, B:26:0x009a, B:28:0x00a4, B:30:0x00aa, B:32:0x00b0, B:34:0x00c3, B:36:0x00cd, B:38:0x00d3, B:39:0x00b8, B:41:0x00c0, B:42:0x00d6, B:45:0x00dd, B:47:0x00e6, B:49:0x00ee, B:51:0x00f6, B:53:0x00fe, B:55:0x011d, B:57:0x0126, B:59:0x012f, B:62:0x0136, B:64:0x013c, B:65:0x013f, B:67:0x0143, B:69:0x0149, B:71:0x0153, B:74:0x015c, B:75:0x0165, B:77:0x016b, B:78:0x0173, B:80:0x0179, B:81:0x0181, B:84:0x018b, B:85:0x0193, B:87:0x0199, B:88:0x01a1, B:90:0x01a7, B:91:0x01af, B:93:0x01b5, B:94:0x01bd, B:96:0x01c5, B:97:0x01cd, B:98:0x01d4, B:100:0x01dc, B:104:0x01d1, B:105:0x012c, B:106:0x0106, B:108:0x010e, B:111:0x011a, B:121:0x008b, B:123:0x002d, B:125:0x0031, B:127:0x0037, B:113:0x0054, B:116:0x005c, B:117:0x0064), top: B:9:0x0018, inners: #1 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m26068a(java.lang.String r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, boolean r12, int r13) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.C7697m.m26068a(java.lang.String, java.lang.String, java.util.Map, boolean, int):void");
    }

    /* renamed from: b */
    private void m26073b(String str, Map<String, String> map) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (map != null) {
            try {
                if (map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
                    String str2 = map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
                    String str3 = (TextUtils.isEmpty(str2) || (concurrentHashMap = this.f21003i) == null || !concurrentHashMap.containsKey(str2)) ? "" : this.f21003i.get(str2);
                    if (m26075d(str3, "")) {
                        map.remove(MBridgeConstans.PROPERTIES_UNIT_ID);
                        m26095b(str, "", str2, str3, map);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private boolean m26069a(String str) {
        String str2;
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap;
        try {
            concurrentHashMap = this.f20997c;
        } catch (Exception e2) {
            C7712aa.m26198d("MetricsReportUtil", e2.getMessage());
        }
        if (concurrentHashMap != null && concurrentHashMap.containsKey(str)) {
            Map<String, String> map = this.f20997c.get(str);
            if (map != null) {
                str2 = map.get("adtp");
                return m26075d(str2, "");
            }
            str2 = "";
            return m26075d(str2, "");
        }
        return false;
    }

    /* renamed from: d */
    private boolean m26075d(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2) && (str2.equals("bid") || str2.equals("buyer_id") || str2.equals("roas") || str2.equals("InitSDK") || str2.equals("CronetEnv"))) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            int parseInt = Integer.parseInt(str);
            if (parseInt == 94 || parseInt == 279 || parseInt == 287 || parseInt == 288 || parseInt == 295) {
                return C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true);
            }
            if (parseInt != 296) {
                return false;
            }
            return C7714ac.m26204a().m26215a("r_l_b_m_t_b", false);
        } catch (Exception e2) {
            C7712aa.m26198d("MetricsReportUtil", e2.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static C7697m m26065a() {
        if (f20995a == null) {
            synchronized (C7697m.class) {
                if (f20995a == null) {
                    f20995a = new C7697m();
                }
            }
        }
        return f20995a;
    }

    /* renamed from: a */
    public final void m26086a(String str, String str2, String str3, String str4, String str5) {
        HashMap hashMap = new HashMap();
        hashMap.put("unitId", str2);
        hashMap.put("adtp", str3);
        hashMap.put(CampaignEx.JSON_KEY_HB, str4);
        hashMap.put("bid_tk", str5);
        if (this.f20997c == null) {
            this.f20997c = new ConcurrentHashMap<>();
        }
        this.f20997c.put(str, hashMap);
    }

    /* renamed from: a */
    public final void m26087a(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        Map<String, String> map2;
        ConcurrentHashMap<String, String> concurrentHashMap = this.f21003i;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(str4, str5);
        }
        if (TextUtils.isEmpty(str2)) {
            m26095b(str, str3, str4, str5, map);
            return;
        }
        if (m26075d(str5, str3)) {
            Map<String, String> hashMap = map == null ? new HashMap() : map;
            if (this.f20997c == null) {
                this.f20997c = new ConcurrentHashMap<>();
            }
            try {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("unitId", str4);
                hashMap2.put("adtp", str5);
                if (hashMap != null) {
                    if (hashMap.containsKey(CampaignEx.JSON_KEY_HB) && hashMap.get(CampaignEx.JSON_KEY_HB) != null) {
                        hashMap2.put(CampaignEx.JSON_KEY_HB, hashMap.get(CampaignEx.JSON_KEY_HB));
                    } else {
                        hashMap2.put(CampaignEx.JSON_KEY_HB, "0");
                    }
                    if (hashMap.containsKey("bid_tk") && hashMap.get("bid_tk") != null) {
                        hashMap2.put("bid_tk", hashMap.get("bid_tk"));
                    }
                }
                this.f20997c.put(str2, hashMap2);
                C7679b.a m26070b = m26070b(str, str2, str3, str4, str5, hashMap);
                if (m26070b != null && !TextUtils.isEmpty(str2)) {
                    ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = this.f21001g;
                    if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0 && this.f21001g.containsKey(str2) && hashMap != null && (map2 = this.f21001g.get(str2)) != null) {
                        hashMap.putAll(map2);
                    }
                    if (hashMap != null && hashMap.size() > 0) {
                        m26070b.m25969a(hashMap);
                    }
                    if (str.equals("2000123")) {
                        m26070b.m25971a(true);
                    }
                    C7679b m25972a = m26070b.m25972a();
                    if (m25972a == null) {
                        return;
                    }
                    if (str.equals("2000123") && !TextUtils.isEmpty(str3)) {
                        m26066a(str2, m25972a);
                        if (str3.equals("auto_load") || str3.equals("self_load")) {
                            return;
                        }
                    }
                    m25972a.m25929b();
                }
            } catch (Exception e2) {
                C7712aa.m26192a("MetricsReportUtil", e2.getMessage());
            }
        }
    }

    /* renamed from: a */
    public final void m26088a(String str, String str2, String str3, String str4, Map<String, String> map) {
        Context m25238g = C7535b.m25216d().m25238g();
        if (TextUtils.isEmpty(str) || m25238g == null) {
            return;
        }
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Exception e2) {
                C7712aa.m26192a("MetricsReportUtil", e2.getMessage());
                return;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        map.put("ts", String.valueOf(currentTimeMillis));
        C7679b.a m25970a = C7679b.m25923a(str, str2).m25967a(m25238g).m25977d(str3).m25974b(C7535b.m25216d().m25239h()).m25978e(str4).m25971a(false).m25973b(currentTimeMillis).m25970a(this.f21004j);
        if (m25970a == null) {
            return;
        }
        m25970a.m25969a(map);
        C7679b m25972a = m25970a.m25972a();
        if (m25972a == null) {
            return;
        }
        m25972a.m25929b();
    }

    /* renamed from: b */
    public final void m26095b(String str, String str2, String str3, String str4, Map<String, String> map) {
        Context m25238g = C7535b.m25216d().m25238g();
        if (TextUtils.isEmpty(str) || m25238g == null || !m26075d(str4, str2)) {
            return;
        }
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Exception e2) {
                C7712aa.m26192a("MetricsReportUtil", e2.getMessage());
                return;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        map.put("ts", String.valueOf(currentTimeMillis));
        C7679b.a m25970a = C7679b.m25923a(str, str2).m25967a(m25238g).m25977d(str3).m25974b(C7535b.m25216d().m25239h()).m25978e(str4).m25971a(false).m25973b(currentTimeMillis).m25970a(this.f21004j);
        if (m25970a == null) {
            return;
        }
        m25970a.m25969a(map);
        C7679b m25972a = m25970a.m25972a();
        if (m25972a == null) {
            return;
        }
        m25972a.m25929b();
    }

    /* renamed from: a */
    public final void m26090a(String str, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str2)) {
            m26073b(str, map);
        } else if (m26069a(str2)) {
            m26067a(str, str2, map, false);
        }
    }

    /* renamed from: a */
    public final void m26091a(String str, List<CampaignEx> list, Map<String, String> map) {
        CampaignEx campaignEx;
        if (list == null || list.size() == 0 || (campaignEx = list.get(0)) == null) {
            return;
        }
        if (m26075d(campaignEx.getAdType() + "", "")) {
            try {
                Map<String, String> m26078a = m26078a(list);
                if (list.size() > 1) {
                    this.f20999e.put(campaignEx.getCurrentLRid(), m26078a);
                } else {
                    this.f21001g.put(campaignEx.getCurrentLRid(), m26078a);
                }
                if (m26078a != null) {
                    map.putAll(m26078a);
                }
                if (TextUtils.isEmpty(campaignEx.getCurrentLRid())) {
                    m26095b(str, "", campaignEx.getCampaignUnitId(), campaignEx.getAdType() + "", map);
                    return;
                }
                m26068a(str, campaignEx.getCurrentLRid(), map, false, 1);
            } catch (Exception e2) {
                C7712aa.m26192a("MetricsReportUtil", e2.getMessage());
            }
        }
    }

    /* renamed from: a */
    public final void m26083a(String str, CampaignEx campaignEx, Map<String, String> map) {
        if (campaignEx == null) {
            return;
        }
        if (m26075d(campaignEx.getAdType() + "", "")) {
            if (map != null) {
                try {
                    if (map.containsKey("update")) {
                        m26080a(campaignEx);
                        map.remove("update");
                    }
                } catch (Exception e2) {
                    C7712aa.m26192a("MetricsReportUtil", e2.getMessage());
                    return;
                }
            }
            if (TextUtils.isEmpty(campaignEx.getCurrentLRid())) {
                m26095b(str, "", campaignEx.getCampaignUnitId(), campaignEx.getAdType() + "", map);
                return;
            }
            m26067a(str, campaignEx.getCurrentLRid(), map, false);
        }
    }

    /* renamed from: b */
    public final void m26096b(String str, String str2, Map<String, String> map) {
        try {
            if (TextUtils.isEmpty(str2)) {
                m26073b(str, map);
            } else if (m26069a(str2)) {
                m26068a(str, str2, map, false, 1);
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MetricsReportUtil", e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m26085a(String str, MBridgeIds mBridgeIds, Map<String, String> map) {
        if (mBridgeIds == null || TextUtils.isEmpty(mBridgeIds.getLocalRequestId())) {
            m26073b(str, map);
        } else if (m26069a(mBridgeIds.getLocalRequestId())) {
            m26067a(str, mBridgeIds.getLocalRequestId(), map, false);
        }
    }

    /* renamed from: a */
    public final Map<String, String> m26078a(List<CampaignEx> list) {
        String str = CampaignEx.JSON_KEY_EC_TEMP_ID;
        String str2 = "endcard_crid";
        String str3 = "video_crid";
        String str4 = "vtid";
        String str5 = "crid";
        HashMap hashMap = new HashMap();
        try {
            for (CampaignEx campaignEx : list) {
                if (campaignEx != null) {
                    hashMap.put("rid", campaignEx.getRequestId() + "");
                    if (campaignEx.getMof_tplid() != 0) {
                        hashMap.put("stid", campaignEx.getMof_tplid() + "");
                    }
                    CampaignEx.C7587c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                    if (rewardTemplateMode != null && rewardTemplateMode.m25409b() != 0) {
                        if (hashMap.containsKey(str4)) {
                            hashMap.put(str4, ((String) hashMap.get(str4)) + "," + rewardTemplateMode.m25409b());
                        } else {
                            hashMap.put(str4, rewardTemplateMode.m25409b() + "");
                        }
                    }
                    if (campaignEx.getCreativeId() != 0) {
                        if (hashMap.containsKey(str5)) {
                            hashMap.put(str5, ((String) hashMap.get(str5)) + "," + campaignEx.getCreativeId());
                        } else {
                            hashMap.put(str5, campaignEx.getCreativeId() + "");
                        }
                    }
                    if (campaignEx.getVidCrtvId() != 0) {
                        if (hashMap.containsKey(str3)) {
                            hashMap.put(str3, ((String) hashMap.get(str3)) + "," + campaignEx.getVidCrtvId());
                        } else {
                            hashMap.put(str3, campaignEx.getVidCrtvId() + "");
                        }
                    }
                    if (campaignEx.getEcCrtvId() != 0) {
                        if (hashMap.containsKey(str2)) {
                            hashMap.put(str2, ((String) hashMap.get(str2)) + "," + campaignEx.getEcCrtvId());
                        } else {
                            hashMap.put(str2, campaignEx.getEcCrtvId() + "");
                        }
                    }
                    if (campaignEx.getEcTemplateId() != 0) {
                        if (hashMap.containsKey(str)) {
                            hashMap.put(str, ((String) hashMap.get(str)) + "," + campaignEx.getEcTemplateId());
                        } else {
                            hashMap.put(str, campaignEx.getEcTemplateId() + "");
                        }
                    }
                    String str6 = str;
                    String str7 = str2;
                    String str8 = "1";
                    String str9 = str3;
                    String str10 = str4;
                    String str11 = str5;
                    if (campaignEx.isDynamicView()) {
                        if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                            hashMap.put("sdyv", "1");
                        }
                        if (hashMap.containsKey("vdyv")) {
                            hashMap.put("vdyv", ((String) hashMap.get("vdyv")) + ",1");
                        } else {
                            hashMap.put("vdyv", "1");
                        }
                        boolean m26303j = C7717af.m26303j(campaignEx.getendcard_url());
                        if (hashMap.containsKey("edyv")) {
                            if (m26303j) {
                                hashMap.put("edyv", ((String) hashMap.get("edyv")) + ",2");
                            } else {
                                hashMap.put("edyv", ((String) hashMap.get("edyv")) + ",1");
                            }
                        } else if (m26303j) {
                            hashMap.put("edyv", "2");
                        } else {
                            hashMap.put("edyv", "1");
                        }
                    } else {
                        if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                            hashMap.put("sdyv", "2");
                        }
                        if (hashMap.containsKey("vdyv")) {
                            hashMap.put("vdyv", ((String) hashMap.get("vdyv")) + ",2");
                        } else {
                            hashMap.put("vdyv", "2");
                        }
                        if (hashMap.containsKey("edyv")) {
                            hashMap.put("edyv", ((String) hashMap.get("edyv")) + ",2");
                        } else {
                            hashMap.put("edyv", "2");
                        }
                    }
                    if (!TextUtils.isEmpty(campaignEx.getExt_data())) {
                        JSONObject jSONObject = new JSONObject(campaignEx.getExt_data());
                        if (hashMap.containsKey("dspid")) {
                            hashMap.put("dspid", ((String) hashMap.get("dspid")) + "," + jSONObject.optString("par_dspid"));
                        } else {
                            hashMap.put("dspid", jSONObject.optString("par_dspid"));
                        }
                    }
                    if (campaignEx.getPlayable_ads_without_video() == 2) {
                        if (hashMap.containsKey("only_ec")) {
                            hashMap.put("only_ec", ((String) hashMap.get("only_ec")) + ",2");
                        } else {
                            hashMap.put("only_ec", "2");
                        }
                    } else if (hashMap.containsKey("only_ec")) {
                        hashMap.put("only_ec", ((String) hashMap.get("only_ec")) + ",1");
                    } else {
                        hashMap.put("only_ec", "1");
                    }
                    if (!TextUtils.isEmpty(campaignEx.getExpIds())) {
                        hashMap.put(CampaignEx.URL_KEY_EXP_IDS, campaignEx.getExpIds());
                    }
                    if (hashMap.containsKey(BidResponsedEx.KEY_CID)) {
                        hashMap.put(BidResponsedEx.KEY_CID, ((String) hashMap.get(BidResponsedEx.KEY_CID)) + "," + campaignEx.getId());
                    } else {
                        hashMap.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                    }
                    if (hashMap.containsKey("rid_n")) {
                        hashMap.put("rid_n", ((String) hashMap.get("rid_n")) + "," + campaignEx.getRequestIdNotice());
                    } else {
                        hashMap.put("rid_n", campaignEx.getRequestIdNotice());
                    }
                    hashMap.put("bid_tk", campaignEx.getBidToken() + "");
                    if (!campaignEx.isBidCampaign()) {
                        str8 = "0";
                    }
                    hashMap.put(CampaignEx.JSON_KEY_HB, str8);
                    hashMap.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT() + "");
                    hashMap.put("n_rid", campaignEx.getNRid());
                    hashMap.put("n_lrid", campaignEx.getNLRid());
                    hashMap.put("lrid", campaignEx.getLocalRequestId());
                    if (C7535b.f20180c != null) {
                        String str12 = C7535b.f20180c.get(campaignEx.getCampaignUnitId());
                        if (!TextUtils.isEmpty(str12)) {
                            hashMap.put("u_stid", str12);
                        }
                    }
                    str = str6;
                    str2 = str7;
                    str3 = str9;
                    str4 = str10;
                    str5 = str11;
                }
            }
        } catch (Exception e2) {
            C7712aa.m26192a("MetricsReportUtil", e2.getMessage());
        }
        return hashMap;
    }

    /* renamed from: a */
    public final void m26092a(String str, Map<String, String> map) {
        if (map != null && map.containsKey("r_stid")) {
            this.f20996b = map.get("r_stid");
            map.remove("r_stid");
        }
        m26099c(str, "0", map);
    }

    /* renamed from: c */
    public final void m26099c(String str, String str2, Map<String, String> map) {
        Map<String, Map<String, String>> hashMap;
        if (m26069a(str) && !TextUtils.isEmpty(str)) {
            try {
                ConcurrentHashMap<String, Map<String, Map<String, String>>> concurrentHashMap = this.f21000f;
                if (concurrentHashMap != null) {
                    if (concurrentHashMap.containsKey(str)) {
                        hashMap = this.f21000f.get(str);
                        if (hashMap == null) {
                            hashMap = new HashMap<>();
                        }
                    } else {
                        hashMap = new HashMap<>();
                    }
                    hashMap.put(str2, map);
                    this.f21000f.put(str, hashMap);
                }
            } catch (Exception e2) {
                C7712aa.m26192a("MetricsReportUtil", e2.getMessage());
            }
        }
    }

    /* renamed from: a */
    public final void m26080a(CampaignEx campaignEx) {
        Map<String, String> map;
        if (campaignEx == null) {
            return;
        }
        try {
            m26071b(campaignEx);
            if (m26075d(campaignEx.getAdType() + "", "")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(campaignEx);
                Map<String, String> m26078a = m26078a(arrayList);
                if (this.f21001g.containsKey(campaignEx.getCurrentLRid()) && (map = this.f21001g.get(campaignEx.getCurrentLRid())) != null && map.size() > 0) {
                    map.putAll(m26078a);
                    this.f21001g.put(campaignEx.getCurrentLRid(), map);
                } else {
                    this.f21001g.put(campaignEx.getCurrentLRid(), m26078a);
                }
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MetricsReportUtil", e2.getMessage());
        }
    }

    /* renamed from: b */
    public final void m26097b(List<CampaignEx> list) {
        Map<String, String> map;
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            CampaignEx campaignEx = list.get(0);
            String currentLRid = campaignEx != null ? campaignEx.getCurrentLRid() : "";
            m26071b(campaignEx);
            if (m26069a(currentLRid)) {
                Map<String, String> m26078a = m26078a(list);
                if (this.f20999e.containsKey(currentLRid) && (map = this.f20999e.get(currentLRid)) != null && map.size() > 0) {
                    map.putAll(m26078a);
                    this.f20999e.put(currentLRid, map);
                } else {
                    this.f20999e.put(currentLRid, m26078a);
                }
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MetricsReportUtil", e2.getMessage());
        }
    }

    /* renamed from: b */
    private void m26071b(CampaignEx campaignEx) {
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap;
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getCurrentLRid()) || (concurrentHashMap = this.f20997c) == null || concurrentHashMap.containsKey(campaignEx.getCurrentLRid())) {
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("unitId", campaignEx.getCampaignUnitId());
                hashMap.put("adtp", campaignEx.getAdType() + "");
                hashMap.put(CampaignEx.JSON_KEY_HB, campaignEx.isBidCampaign() ? "1" : "0");
                if (!TextUtils.isEmpty(campaignEx.getBidToken())) {
                    hashMap.put("bid_tk", campaignEx.getBidToken());
                }
                this.f20997c.put(campaignEx.getCurrentLRid(), hashMap);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m26082a(C7601n c7601n, CampaignEx campaignEx) {
        C7679b m25972a;
        if (c7601n == null) {
            return;
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("result", c7601n.m25601D() + "");
            if (!TextUtils.isEmpty(c7601n.m25653y()) && !c7601n.m25653y().equals("0")) {
                hashMap.put(IronSourceConstants.EVENTS_DURATION, c7601n.m25653y() + "");
            }
            if (!TextUtils.isEmpty(c7601n.m25633n())) {
                hashMap.put("rus_rid", c7601n.m25633n() + "");
            }
            if (!TextUtils.isEmpty(c7601n.m25631m())) {
                hashMap.put("rs_rid", c7601n.m25631m() + "");
            }
            hashMap.put("reason", c7601n.m25652x() + "");
            hashMap.put(CampaignEx.ENDCARD_URL, c7601n.m25619g());
            hashMap.put("network_type", c7601n.m25598A() + "");
            hashMap.put("network_str", c7601n.m25599B());
            hashMap.put("rid_n", c7601n.m25639q());
            hashMap.put(BidResponsedEx.KEY_CID, c7601n.m25643s() + "");
            if (c7601n.m25645t().equals("2000022")) {
                hashMap.put(CampaignEx.JSON_KEY_IMAGE_URL, c7601n.m25614e());
                hashMap.put("template_url", c7601n.m25625j());
                hashMap.put(CampaignEx.JSON_KEY_VIDEO_LENGTHL, c7601n.m25649v() + "");
                hashMap.put(CampaignEx.JSON_KEY_VIDEO_SIZE, c7601n.m25654z() + "");
                hashMap.put(CampaignEx.JSON_KEY_VIDEO_URL, c7601n.m25617f());
            } else if (c7601n.m25645t().equals("2000043")) {
                hashMap.put("mraid_type", c7601n.m25627k() + "");
                hashMap.put("type", c7601n.m25621h() + "");
            } else if (c7601n.m25645t().equals("2000045")) {
                hashMap.put("type", c7601n.m25611d() + "");
                if (c7601n.m25611d() == 1 || c7601n.m25611d() == 2) {
                    hashMap.remove(IronSourceConstants.EVENTS_DURATION);
                }
            }
            if (!TextUtils.isEmpty(c7601n.m25635o())) {
                hashMap.put("response_header_info", URLEncoder.encode(c7601n.m25635o(), C7199b.f17716L));
            }
            String m25645t = c7601n.m25645t();
            try {
                String currentLRid = campaignEx.getCurrentLRid();
                String campaignUnitId = campaignEx.getCampaignUnitId();
                int adType = campaignEx.getAdType();
                hashMap.put(CampaignEx.JSON_KEY_HB, campaignEx.isBidCampaign() ? "1" : "0");
                hashMap.put("bid_tk", campaignEx.getBidToken());
                ArrayList arrayList = new ArrayList();
                arrayList.add(campaignEx);
                Map<String, String> m26078a = m26078a(arrayList);
                if (m26078a != null) {
                    hashMap.putAll(m26078a);
                }
                C7679b.a m26070b = m26070b(m25645t, currentLRid, "", campaignUnitId, adType + "", hashMap);
                if (m26070b == null || (m25972a = m26070b.m25972a()) == null) {
                    return;
                }
                m25972a.m25929b();
            } catch (Exception e2) {
                C7712aa.m26198d("MetricsReportUtil", e2.getMessage());
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final C7592e m26077a(String str, String str2) {
        Map<String, C7592e> map;
        if (TextUtils.isEmpty(str)) {
            str = "unknown_unit_id";
        }
        ConcurrentHashMap<String, Map<String, C7592e>> concurrentHashMap = this.f21002h;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str) || (map = this.f21002h.get(str)) == null || !map.containsKey(str2)) {
            return null;
        }
        return map.get(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x039b A[Catch: Exception -> 0x04a0, TryCatch #0 {Exception -> 0x04a0, blocks: (B:110:0x039b, B:112:0x03a5, B:114:0x03b1, B:116:0x03bd, B:118:0x03c9, B:131:0x03e6, B:153:0x0396, B:193:0x03f7, B:196:0x0406, B:225:0x0498, B:199:0x040e, B:201:0x042b, B:203:0x0431, B:205:0x043c, B:208:0x044b, B:210:0x0454, B:212:0x045e, B:214:0x0475, B:215:0x0467, B:218:0x0488, B:220:0x048f, B:222:0x0493, B:121:0x03d4, B:123:0x03d8, B:125:0x03de), top: B:39:0x015b, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m26089a(java.lang.String r22, java.lang.String r23, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r24, java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 1197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.C7697m.m26089a(java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String):void");
    }

    /* renamed from: b */
    public final C7592e m26093b(String str, String str2) {
        Map<String, C7592e> map;
        ConcurrentHashMap<String, Map<String, C7592e>> concurrentHashMap = this.f21002h;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str) || (map = this.f21002h.get(str)) == null || !map.containsKey(str2)) {
            return null;
        }
        return map.get(str2);
    }

    /* renamed from: a */
    public final void m26084a(String str, C7592e c7592e) {
        if (c7592e == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown_unit_id";
        }
        if (this.f21002h == null) {
            this.f21002h = new ConcurrentHashMap<>();
        }
        String m25471d = c7592e.m25471d();
        if (TextUtils.isEmpty(m25471d)) {
            return;
        }
        if (!this.f21002h.containsKey(str)) {
            HashMap hashMap = new HashMap();
            hashMap.put(m25471d, c7592e);
            this.f21002h.put(str, hashMap);
        } else {
            Map<String, C7592e> map = this.f21002h.get(str);
            if (map == null) {
                map = new HashMap<>();
            }
            if (map.size() >= 200) {
                map.clear();
            }
            map.put(m25471d, c7592e);
        }
    }

    /* renamed from: a */
    private void m26066a(String str, C7679b c7679b) {
        if (this.f20998d.containsKey(str)) {
            C7684c c7684c = this.f20998d.get(str);
            if (c7684c != null) {
                c7684c.m26017a(c7679b);
                return;
            }
            return;
        }
        C7684c c7684c2 = new C7684c();
        c7684c2.m26017a(c7679b);
        this.f20998d.put(str, c7684c2);
    }

    /* renamed from: b */
    private void m26072b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ConcurrentHashMap<String, Map<String, Map<String, String>>> concurrentHashMap = this.f21000f;
            if (concurrentHashMap != null && concurrentHashMap.containsKey(str)) {
                this.f21000f.remove(str);
            }
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = this.f20997c;
            if (concurrentHashMap2 != null && concurrentHashMap2.containsKey(str)) {
                this.f20997c.remove(str);
            }
            ConcurrentHashMap<String, C7684c> concurrentHashMap3 = this.f20998d;
            if (concurrentHashMap3 != null && concurrentHashMap3.containsKey(str)) {
                this.f20998d.remove(str);
            }
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap4 = this.f20999e;
            if (concurrentHashMap4 != null && concurrentHashMap4.containsKey(str)) {
                this.f20999e.remove(str);
            }
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap5 = this.f21001g;
            if (concurrentHashMap5 == null || !concurrentHashMap5.containsKey(str)) {
                return;
            }
            this.f21001g.remove(str);
        } catch (Exception e2) {
            C7712aa.m26198d("MetricsReportUtil", e2.getMessage());
        }
    }

    /* renamed from: b */
    public final void m26094b() {
        if (this.f21005k != null) {
            this.f21005k.m24981e();
        }
    }

    /* renamed from: c */
    public final void m26098c() {
        if (C7714ac.m26204a().m26214a("metrics", "e_t_l", C7714ac.m26204a().m26213a("e_t_l", 0)) == 1) {
            m26100d().m24981e();
        }
    }

    /* renamed from: d */
    public final C7508m m26100d() {
        if (this.f21005k == null) {
            this.f21005k = C7508m.m24970a("mtg_sdk", C7535b.m25216d().m25238g(), m26076e());
            this.f21005k.m24977a(C7692h.m26029c());
            this.f21005k.m24975a();
        }
        return this.f21005k;
    }

    /* renamed from: e */
    private C7518w m26076e() {
        C7510o c7510o;
        int m26214a = C7714ac.m26204a().m26214a("metrics", "t_m_e_t", C7714ac.m26204a().m26213a("t_m_e_t", 604800000));
        int m26214a2 = C7714ac.m26204a().m26214a("metrics", "t_m_e_s", C7714ac.m26204a().m26213a("t_m_e_s", 50));
        int m26214a3 = C7714ac.m26204a().m26214a("metrics", "t_m_r_c", C7714ac.m26204a().m26213a("t_m_r_c", 50));
        int m26214a4 = C7714ac.m26204a().m26214a("metrics", "t_m_t", C7714ac.m26204a().m26213a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS));
        int m26214a5 = C7714ac.m26204a().m26214a("metrics", "t_m_r_t_s", C7714ac.m26204a().m26213a("t_m_r_t_s", 2));
        int m26214a6 = C7714ac.m26204a().m26214a("metrics", "t_r_t", C7714ac.m26204a().m26213a("t_r_t", 0));
        if (m26214a6 != 0 && m26214a6 != 1) {
            m26214a6 = 0;
        }
        try {
            C7518w.a m25039a = new C7518w.a().m25044e(m26214a).m25035a(m26214a2).m25043d(m26214a3).m25041b(m26214a4).m25042c(m26214a5).m25037a(new C7693i()).m25038a(C7692h.m26025a()).m25039a(new C7705u());
            if (m26214a6 == 1) {
                c7510o = new C7510o(new C7704t((byte) 2), C7658d.m25828a().f20767h, C7658d.m25828a().f20771l);
            } else {
                c7510o = new C7510o(new C7470g(), DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS, 0);
            }
            C7518w.a m25036a = m25039a.m25036a(m26214a6, c7510o);
            C7462a.f19844a = MBridgeConstans.DEBUG;
            return m25036a.m25040a();
        } catch (Exception e2) {
            C7712aa.m26198d("EventLibraryReport", "configTrackManager error: " + e2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public final void m26079a(Context context, String str, String str2, String str3, String str4, int i2) {
        C7508m m26100d = m26065a().m26100d();
        if (m26100d == null) {
            return;
        }
        if (!m26100d.m24978a("2000105")) {
            C7712aa.m26192a("MetricsReportUtil", "reportClickImpException can not track");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str2)) {
                jSONObject.put("url", "");
            } else {
                jSONObject.put("url", URLEncoder.encode(str2, C7199b.f17716L));
            }
            jSONObject.put("type", i2);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("rid", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("rid_n", str4);
            }
            try {
                long[] m24982f = m26100d.m24982f();
                jSONObject.put("track_time", m24982f[0]);
                jSONObject.put("track_count", m24982f[1]);
                jSONObject.put("session_id", m26100d.m24979b());
            } catch (Exception unused) {
            }
            jSONObject.put("reason", URLEncoder.encode(str, C7199b.f17716L));
            C7500e c7500e = new C7500e("2000105");
            c7500e.m24911a(jSONObject);
            c7500e.m24914b(0);
            c7500e.m24907a(0);
            c7500e.m24909a(C7692h.m26028b());
            m26100d.m24976a(c7500e);
        } catch (Exception e2) {
            C7712aa.m26198d("MetricsReportUtil", e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m26081a(CampaignEx campaignEx, Context context, String str, String str2, boolean z, String str3, String str4, long j2, String str5) {
        int m25689a;
        C7508m m26100d = m26065a().m26100d();
        if (m26100d == null) {
            return;
        }
        if (!m26100d.m24978a("2000078")) {
            C7712aa.m26192a("MetricsReportUtil", "report78ByTrackManager can not track");
            return;
        }
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            if (campaignEx != null) {
                jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                jSONObject.put("adtp", campaignEx.getAdType());
            }
            if (z) {
                jSONObject.put(CampaignEx.JSON_KEY_HB, 1);
            } else {
                jSONObject.put(CampaignEx.JSON_KEY_HB, 0);
            }
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("rid", str3);
            } else if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getRequestId())) {
                jSONObject.put("rid", campaignEx.getRequestId());
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("rid_n", str4);
            } else if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getRequestIdNotice())) {
                jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            }
            jSONObject.put("during", j2);
            jSONObject.put("reason", str);
            jSONObject.put("r_stid", str5);
            try {
                long[] m24982f = m26100d.m24982f();
                jSONObject.put("track_time", m24982f[0]);
                jSONObject.put("track_count", m24982f[1]);
                jSONObject.put("session_id", m26100d.m24979b());
            } catch (Exception unused) {
            }
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && (m25689a = C7615c.m25689a(campaignEx, campaignEx.getRewardTemplateMode().m25412e())) != -1) {
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, m25689a);
            }
            C7500e c7500e = new C7500e("2000078");
            c7500e.m24911a(jSONObject);
            c7500e.m24907a(0);
            c7500e.m24914b(0);
            c7500e.m24909a(C7692h.m26028b());
            m26100d.m24976a(c7500e);
        } catch (Exception e2) {
            C7712aa.m26198d("MetricsReportUtil", "reportEntryLoadFailedMessage error:" + e2.getMessage());
        }
    }
}
