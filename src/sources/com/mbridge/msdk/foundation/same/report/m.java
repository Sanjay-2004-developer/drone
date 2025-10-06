package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.b;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.out.MBridgeIds;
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
/* loaded from: classes3.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static volatile m f14086a;

    /* renamed from: b, reason: collision with root package name */
    private String f14087b = "";

    /* renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, Map<String, String>> f14088c = new ConcurrentHashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap<String, c> f14089d = new ConcurrentHashMap<>();

    /* renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap<String, Map<String, String>> f14090e = new ConcurrentHashMap<>();

    /* renamed from: f, reason: collision with root package name */
    private ConcurrentHashMap<String, Map<String, Map<String, String>>> f14091f = new ConcurrentHashMap<>();

    /* renamed from: g, reason: collision with root package name */
    private ConcurrentHashMap<String, Map<String, String>> f14092g = new ConcurrentHashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private ConcurrentHashMap<String, Map<String, com.mbridge.msdk.foundation.entity.e>> f14093h = new ConcurrentHashMap<>();

    /* renamed from: i, reason: collision with root package name */
    private ConcurrentHashMap<String, String> f14094i = new ConcurrentHashMap<>();

    /* renamed from: j, reason: collision with root package name */
    private Executor f14095j = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.report.m.1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("mb-common-report-thread");
            return newThread;
        }
    });

    /* renamed from: k, reason: collision with root package name */
    private volatile com.mbridge.msdk.e.m f14096k;

    private b.a c(String str, String str2) {
        String str3;
        String str4;
        HashMap hashMap = new HashMap();
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = this.f14088c;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str2)) {
            return null;
        }
        Map<String, String> map = this.f14088c.get(str2);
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
        return b(str, str2, "", str3, str4, hashMap);
    }

    private b.a b(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap;
        b.a a2;
        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
        b.a aVar = null;
        if (!TextUtils.isEmpty(str) && g2 != null) {
            try {
                String h2 = com.mbridge.msdk.foundation.controller.b.d().h();
                HashMap hashMap = new HashMap();
                long currentTimeMillis = System.currentTimeMillis();
                hashMap.put("ts", String.valueOf(currentTimeMillis));
                Map<String, String> hashMap2 = new HashMap<>();
                ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = this.f14090e;
                if (concurrentHashMap2 != null) {
                    hashMap2 = concurrentHashMap2.get(str2);
                }
                if ((hashMap2 == null || hashMap2.size() == 0) && (concurrentHashMap = this.f14092g) != null) {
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
                a2 = b.a(str, str3).a(g2).d(str4).b(h2).e(str5).a(str).c(this.f14087b).b(currentTimeMillis).a(this.f14095j).a(hashMap).a(map);
            } catch (Exception e2) {
                aa.a("MetricsReportUtil", e2.getMessage());
            }
            if (a2 == null) {
                return null;
            }
            aVar = a2;
            if (aVar != null) {
                aVar.a(map);
            }
        }
        return aVar;
    }

    private void a(String str, String str2, Map<String, String> map, boolean z) {
        a(str, str2, map, z, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045 A[Catch: Exception -> 0x01e0, TRY_ENTER, TryCatch #0 {Exception -> 0x01e0, blocks: (B:11:0x001a, B:13:0x001e, B:15:0x0024, B:18:0x0045, B:20:0x004b, B:21:0x004e, B:23:0x008e, B:26:0x009a, B:28:0x00a4, B:30:0x00aa, B:32:0x00b0, B:34:0x00c3, B:36:0x00cd, B:38:0x00d3, B:39:0x00b8, B:41:0x00c0, B:42:0x00d6, B:45:0x00dd, B:47:0x00e6, B:49:0x00ee, B:51:0x00f6, B:53:0x00fe, B:55:0x011d, B:57:0x0126, B:59:0x012f, B:62:0x0136, B:64:0x013c, B:65:0x013f, B:67:0x0143, B:69:0x0149, B:71:0x0153, B:74:0x015c, B:75:0x0165, B:77:0x016b, B:78:0x0173, B:80:0x0179, B:81:0x0181, B:84:0x018b, B:85:0x0193, B:87:0x0199, B:88:0x01a1, B:90:0x01a7, B:91:0x01af, B:93:0x01b5, B:94:0x01bd, B:96:0x01c5, B:97:0x01cd, B:98:0x01d4, B:100:0x01dc, B:104:0x01d1, B:105:0x012c, B:106:0x0106, B:108:0x010e, B:111:0x011a, B:121:0x008b, B:123:0x002d, B:125:0x0031, B:127:0x0037, B:113:0x0054, B:116:0x005c, B:117:0x0064), top: B:9:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009a A[Catch: Exception -> 0x01e0, TRY_ENTER, TryCatch #0 {Exception -> 0x01e0, blocks: (B:11:0x001a, B:13:0x001e, B:15:0x0024, B:18:0x0045, B:20:0x004b, B:21:0x004e, B:23:0x008e, B:26:0x009a, B:28:0x00a4, B:30:0x00aa, B:32:0x00b0, B:34:0x00c3, B:36:0x00cd, B:38:0x00d3, B:39:0x00b8, B:41:0x00c0, B:42:0x00d6, B:45:0x00dd, B:47:0x00e6, B:49:0x00ee, B:51:0x00f6, B:53:0x00fe, B:55:0x011d, B:57:0x0126, B:59:0x012f, B:62:0x0136, B:64:0x013c, B:65:0x013f, B:67:0x0143, B:69:0x0149, B:71:0x0153, B:74:0x015c, B:75:0x0165, B:77:0x016b, B:78:0x0173, B:80:0x0179, B:81:0x0181, B:84:0x018b, B:85:0x0193, B:87:0x0199, B:88:0x01a1, B:90:0x01a7, B:91:0x01af, B:93:0x01b5, B:94:0x01bd, B:96:0x01c5, B:97:0x01cd, B:98:0x01d4, B:100:0x01dc, B:104:0x01d1, B:105:0x012c, B:106:0x0106, B:108:0x010e, B:111:0x011a, B:121:0x008b, B:123:0x002d, B:125:0x0031, B:127:0x0037, B:113:0x0054, B:116:0x005c, B:117:0x0064), top: B:9:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd A[Catch: Exception -> 0x01e0, TryCatch #0 {Exception -> 0x01e0, blocks: (B:11:0x001a, B:13:0x001e, B:15:0x0024, B:18:0x0045, B:20:0x004b, B:21:0x004e, B:23:0x008e, B:26:0x009a, B:28:0x00a4, B:30:0x00aa, B:32:0x00b0, B:34:0x00c3, B:36:0x00cd, B:38:0x00d3, B:39:0x00b8, B:41:0x00c0, B:42:0x00d6, B:45:0x00dd, B:47:0x00e6, B:49:0x00ee, B:51:0x00f6, B:53:0x00fe, B:55:0x011d, B:57:0x0126, B:59:0x012f, B:62:0x0136, B:64:0x013c, B:65:0x013f, B:67:0x0143, B:69:0x0149, B:71:0x0153, B:74:0x015c, B:75:0x0165, B:77:0x016b, B:78:0x0173, B:80:0x0179, B:81:0x0181, B:84:0x018b, B:85:0x0193, B:87:0x0199, B:88:0x01a1, B:90:0x01a7, B:91:0x01af, B:93:0x01b5, B:94:0x01bd, B:96:0x01c5, B:97:0x01cd, B:98:0x01d4, B:100:0x01dc, B:104:0x01d1, B:105:0x012c, B:106:0x0106, B:108:0x010e, B:111:0x011a, B:121:0x008b, B:123:0x002d, B:125:0x0031, B:127:0x0037, B:113:0x0054, B:116:0x005c, B:117:0x0064), top: B:9:0x0018, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, boolean r12, int r13) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.m.a(java.lang.String, java.lang.String, java.util.Map, boolean, int):void");
    }

    private void b(String str, Map<String, String> map) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (map != null) {
            try {
                if (map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
                    String str2 = map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
                    String str3 = (TextUtils.isEmpty(str2) || (concurrentHashMap = this.f14094i) == null || !concurrentHashMap.containsKey(str2)) ? "" : this.f14094i.get(str2);
                    if (d(str3, "")) {
                        map.remove(MBridgeConstans.PROPERTIES_UNIT_ID);
                        b(str, "", str2, str3, map);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private boolean a(String str) {
        String str2;
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap;
        try {
            concurrentHashMap = this.f14088c;
        } catch (Exception e2) {
            aa.d("MetricsReportUtil", e2.getMessage());
        }
        if (concurrentHashMap != null && concurrentHashMap.containsKey(str)) {
            Map<String, String> map = this.f14088c.get(str);
            if (map != null) {
                str2 = map.get("adtp");
                return d(str2, "");
            }
            str2 = "";
            return d(str2, "");
        }
        return false;
    }

    private boolean d(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2) && (str2.equals("bid") || str2.equals("buyer_id") || str2.equals("roas") || str2.equals("InitSDK") || str2.equals("CronetEnv"))) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            int parseInt = Integer.parseInt(str);
            if (parseInt == 94 || parseInt == 279 || parseInt == 287 || parseInt == 288 || parseInt == 295) {
                return ac.a().a("r_l_b_m_t_r_i", true);
            }
            if (parseInt != 296) {
                return false;
            }
            return ac.a().a("r_l_b_m_t_b", false);
        } catch (Exception e2) {
            aa.d("MetricsReportUtil", e2.getMessage());
            return false;
        }
    }

    public static m a() {
        if (f14086a == null) {
            synchronized (m.class) {
                if (f14086a == null) {
                    f14086a = new m();
                }
            }
        }
        return f14086a;
    }

    public final void a(String str, String str2, String str3, String str4, String str5) {
        HashMap hashMap = new HashMap();
        hashMap.put("unitId", str2);
        hashMap.put("adtp", str3);
        hashMap.put(CampaignEx.JSON_KEY_HB, str4);
        hashMap.put("bid_tk", str5);
        if (this.f14088c == null) {
            this.f14088c = new ConcurrentHashMap<>();
        }
        this.f14088c.put(str, hashMap);
    }

    public final void a(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        Map<String, String> map2;
        ConcurrentHashMap<String, String> concurrentHashMap = this.f14094i;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(str4, str5);
        }
        if (TextUtils.isEmpty(str2)) {
            b(str, str3, str4, str5, map);
            return;
        }
        if (d(str5, str3)) {
            Map<String, String> hashMap = map == null ? new HashMap() : map;
            if (this.f14088c == null) {
                this.f14088c = new ConcurrentHashMap<>();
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
                this.f14088c.put(str2, hashMap2);
                b.a b2 = b(str, str2, str3, str4, str5, hashMap);
                if (b2 != null && !TextUtils.isEmpty(str2)) {
                    ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = this.f14092g;
                    if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0 && this.f14092g.containsKey(str2) && hashMap != null && (map2 = this.f14092g.get(str2)) != null) {
                        hashMap.putAll(map2);
                    }
                    if (hashMap != null && hashMap.size() > 0) {
                        b2.a(hashMap);
                    }
                    if (str.equals("2000123")) {
                        b2.a(true);
                    }
                    b a2 = b2.a();
                    if (a2 == null) {
                        return;
                    }
                    if (str.equals("2000123") && !TextUtils.isEmpty(str3)) {
                        a(str2, a2);
                        if (str3.equals("auto_load") || str3.equals("self_load")) {
                            return;
                        }
                    }
                    a2.b();
                }
            } catch (Exception e2) {
                aa.a("MetricsReportUtil", e2.getMessage());
            }
        }
    }

    public final void a(String str, String str2, String str3, String str4, Map<String, String> map) {
        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
        if (TextUtils.isEmpty(str) || g2 == null) {
            return;
        }
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Exception e2) {
                aa.a("MetricsReportUtil", e2.getMessage());
                return;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        map.put("ts", String.valueOf(currentTimeMillis));
        b.a a2 = b.a(str, str2).a(g2).d(str3).b(com.mbridge.msdk.foundation.controller.b.d().h()).e(str4).a(false).b(currentTimeMillis).a(this.f14095j);
        if (a2 == null) {
            return;
        }
        a2.a(map);
        b a3 = a2.a();
        if (a3 == null) {
            return;
        }
        a3.b();
    }

    public final void b(String str, String str2, String str3, String str4, Map<String, String> map) {
        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
        if (TextUtils.isEmpty(str) || g2 == null || !d(str4, str2)) {
            return;
        }
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Exception e2) {
                aa.a("MetricsReportUtil", e2.getMessage());
                return;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        map.put("ts", String.valueOf(currentTimeMillis));
        b.a a2 = b.a(str, str2).a(g2).d(str3).b(com.mbridge.msdk.foundation.controller.b.d().h()).e(str4).a(false).b(currentTimeMillis).a(this.f14095j);
        if (a2 == null) {
            return;
        }
        a2.a(map);
        b a3 = a2.a();
        if (a3 == null) {
            return;
        }
        a3.b();
    }

    public final void a(String str, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str2)) {
            b(str, map);
        } else if (a(str2)) {
            a(str, str2, map, false);
        }
    }

    public final void a(String str, List<CampaignEx> list, Map<String, String> map) {
        CampaignEx campaignEx;
        if (list == null || list.size() == 0 || (campaignEx = list.get(0)) == null) {
            return;
        }
        if (d(campaignEx.getAdType() + "", "")) {
            try {
                Map<String, String> a2 = a(list);
                if (list.size() > 1) {
                    this.f14090e.put(campaignEx.getCurrentLRid(), a2);
                } else {
                    this.f14092g.put(campaignEx.getCurrentLRid(), a2);
                }
                if (a2 != null) {
                    map.putAll(a2);
                }
                if (TextUtils.isEmpty(campaignEx.getCurrentLRid())) {
                    b(str, "", campaignEx.getCampaignUnitId(), campaignEx.getAdType() + "", map);
                    return;
                }
                a(str, campaignEx.getCurrentLRid(), map, false, 1);
            } catch (Exception e2) {
                aa.a("MetricsReportUtil", e2.getMessage());
            }
        }
    }

    public final void a(String str, CampaignEx campaignEx, Map<String, String> map) {
        if (campaignEx == null) {
            return;
        }
        if (d(campaignEx.getAdType() + "", "")) {
            if (map != null) {
                try {
                    if (map.containsKey("update")) {
                        a(campaignEx);
                        map.remove("update");
                    }
                } catch (Exception e2) {
                    aa.a("MetricsReportUtil", e2.getMessage());
                    return;
                }
            }
            if (TextUtils.isEmpty(campaignEx.getCurrentLRid())) {
                b(str, "", campaignEx.getCampaignUnitId(), campaignEx.getAdType() + "", map);
                return;
            }
            a(str, campaignEx.getCurrentLRid(), map, false);
        }
    }

    public final void b(String str, String str2, Map<String, String> map) {
        try {
            if (TextUtils.isEmpty(str2)) {
                b(str, map);
            } else if (a(str2)) {
                a(str, str2, map, false, 1);
            }
        } catch (Exception e2) {
            aa.d("MetricsReportUtil", e2.getMessage());
        }
    }

    public final void a(String str, MBridgeIds mBridgeIds, Map<String, String> map) {
        if (mBridgeIds == null || TextUtils.isEmpty(mBridgeIds.getLocalRequestId())) {
            b(str, map);
        } else if (a(mBridgeIds.getLocalRequestId())) {
            a(str, mBridgeIds.getLocalRequestId(), map, false);
        }
    }

    public final Map<String, String> a(List<CampaignEx> list) {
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
                    CampaignEx.c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                    if (rewardTemplateMode != null && rewardTemplateMode.b() != 0) {
                        if (hashMap.containsKey(str4)) {
                            hashMap.put(str4, ((String) hashMap.get(str4)) + "," + rewardTemplateMode.b());
                        } else {
                            hashMap.put(str4, rewardTemplateMode.b() + "");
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
                        boolean j2 = af.j(campaignEx.getendcard_url());
                        if (hashMap.containsKey("edyv")) {
                            if (j2) {
                                hashMap.put("edyv", ((String) hashMap.get("edyv")) + ",2");
                            } else {
                                hashMap.put("edyv", ((String) hashMap.get("edyv")) + ",1");
                            }
                        } else if (j2) {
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
                    if (com.mbridge.msdk.foundation.controller.b.f13362c != null) {
                        String str12 = com.mbridge.msdk.foundation.controller.b.f13362c.get(campaignEx.getCampaignUnitId());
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
            aa.a("MetricsReportUtil", e2.getMessage());
        }
        return hashMap;
    }

    public final void a(String str, Map<String, String> map) {
        if (map != null && map.containsKey("r_stid")) {
            this.f14087b = map.get("r_stid");
            map.remove("r_stid");
        }
        c(str, "0", map);
    }

    public final void c(String str, String str2, Map<String, String> map) {
        Map<String, Map<String, String>> hashMap;
        if (a(str) && !TextUtils.isEmpty(str)) {
            try {
                ConcurrentHashMap<String, Map<String, Map<String, String>>> concurrentHashMap = this.f14091f;
                if (concurrentHashMap != null) {
                    if (concurrentHashMap.containsKey(str)) {
                        hashMap = this.f14091f.get(str);
                        if (hashMap == null) {
                            hashMap = new HashMap<>();
                        }
                    } else {
                        hashMap = new HashMap<>();
                    }
                    hashMap.put(str2, map);
                    this.f14091f.put(str, hashMap);
                }
            } catch (Exception e2) {
                aa.a("MetricsReportUtil", e2.getMessage());
            }
        }
    }

    public final void a(CampaignEx campaignEx) {
        Map<String, String> map;
        if (campaignEx == null) {
            return;
        }
        try {
            b(campaignEx);
            if (d(campaignEx.getAdType() + "", "")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(campaignEx);
                Map<String, String> a2 = a(arrayList);
                if (this.f14092g.containsKey(campaignEx.getCurrentLRid()) && (map = this.f14092g.get(campaignEx.getCurrentLRid())) != null && map.size() > 0) {
                    map.putAll(a2);
                    this.f14092g.put(campaignEx.getCurrentLRid(), map);
                } else {
                    this.f14092g.put(campaignEx.getCurrentLRid(), a2);
                }
            }
        } catch (Exception e2) {
            aa.d("MetricsReportUtil", e2.getMessage());
        }
    }

    public final void b(List<CampaignEx> list) {
        Map<String, String> map;
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            CampaignEx campaignEx = list.get(0);
            String currentLRid = campaignEx != null ? campaignEx.getCurrentLRid() : "";
            b(campaignEx);
            if (a(currentLRid)) {
                Map<String, String> a2 = a(list);
                if (this.f14090e.containsKey(currentLRid) && (map = this.f14090e.get(currentLRid)) != null && map.size() > 0) {
                    map.putAll(a2);
                    this.f14090e.put(currentLRid, map);
                } else {
                    this.f14090e.put(currentLRid, a2);
                }
            }
        } catch (Exception e2) {
            aa.d("MetricsReportUtil", e2.getMessage());
        }
    }

    private void b(CampaignEx campaignEx) {
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap;
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getCurrentLRid()) || (concurrentHashMap = this.f14088c) == null || concurrentHashMap.containsKey(campaignEx.getCurrentLRid())) {
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("unitId", campaignEx.getCampaignUnitId());
                hashMap.put("adtp", campaignEx.getAdType() + "");
                hashMap.put(CampaignEx.JSON_KEY_HB, campaignEx.isBidCampaign() ? "1" : "0");
                if (!TextUtils.isEmpty(campaignEx.getBidToken())) {
                    hashMap.put("bid_tk", campaignEx.getBidToken());
                }
                this.f14088c.put(campaignEx.getCurrentLRid(), hashMap);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public final void a(com.mbridge.msdk.foundation.entity.n nVar, CampaignEx campaignEx) {
        b a2;
        if (nVar == null) {
            return;
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("result", nVar.D() + "");
            if (!TextUtils.isEmpty(nVar.y()) && !nVar.y().equals("0")) {
                hashMap.put(IronSourceConstants.EVENTS_DURATION, nVar.y() + "");
            }
            if (!TextUtils.isEmpty(nVar.n())) {
                hashMap.put("rus_rid", nVar.n() + "");
            }
            if (!TextUtils.isEmpty(nVar.m())) {
                hashMap.put("rs_rid", nVar.m() + "");
            }
            hashMap.put("reason", nVar.x() + "");
            hashMap.put(CampaignEx.ENDCARD_URL, nVar.g());
            hashMap.put("network_type", nVar.A() + "");
            hashMap.put("network_str", nVar.B());
            hashMap.put("rid_n", nVar.q());
            hashMap.put(BidResponsedEx.KEY_CID, nVar.s() + "");
            if (nVar.t().equals("2000022")) {
                hashMap.put(CampaignEx.JSON_KEY_IMAGE_URL, nVar.e());
                hashMap.put("template_url", nVar.j());
                hashMap.put(CampaignEx.JSON_KEY_VIDEO_LENGTHL, nVar.v() + "");
                hashMap.put(CampaignEx.JSON_KEY_VIDEO_SIZE, nVar.z() + "");
                hashMap.put(CampaignEx.JSON_KEY_VIDEO_URL, nVar.f());
            } else if (nVar.t().equals("2000043")) {
                hashMap.put("mraid_type", nVar.k() + "");
                hashMap.put("type", nVar.h() + "");
            } else if (nVar.t().equals("2000045")) {
                hashMap.put("type", nVar.d() + "");
                if (nVar.d() == 1 || nVar.d() == 2) {
                    hashMap.remove(IronSourceConstants.EVENTS_DURATION);
                }
            }
            if (!TextUtils.isEmpty(nVar.o())) {
                hashMap.put("response_header_info", URLEncoder.encode(nVar.o(), com.ironsource.sdk.constants.b.L));
            }
            String t = nVar.t();
            try {
                String currentLRid = campaignEx.getCurrentLRid();
                String campaignUnitId = campaignEx.getCampaignUnitId();
                int adType = campaignEx.getAdType();
                hashMap.put(CampaignEx.JSON_KEY_HB, campaignEx.isBidCampaign() ? "1" : "0");
                hashMap.put("bid_tk", campaignEx.getBidToken());
                ArrayList arrayList = new ArrayList();
                arrayList.add(campaignEx);
                Map<String, String> a3 = a(arrayList);
                if (a3 != null) {
                    hashMap.putAll(a3);
                }
                b.a b2 = b(t, currentLRid, "", campaignUnitId, adType + "", hashMap);
                if (b2 == null || (a2 = b2.a()) == null) {
                    return;
                }
                a2.b();
            } catch (Exception e2) {
                aa.d("MetricsReportUtil", e2.getMessage());
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    public final com.mbridge.msdk.foundation.entity.e a(String str, String str2) {
        Map<String, com.mbridge.msdk.foundation.entity.e> map;
        if (TextUtils.isEmpty(str)) {
            str = "unknown_unit_id";
        }
        ConcurrentHashMap<String, Map<String, com.mbridge.msdk.foundation.entity.e>> concurrentHashMap = this.f14093h;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str) || (map = this.f14093h.get(str)) == null || !map.containsKey(str2)) {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r22, java.lang.String r23, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r24, java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 1197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.m.a(java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String):void");
    }

    public final com.mbridge.msdk.foundation.entity.e b(String str, String str2) {
        Map<String, com.mbridge.msdk.foundation.entity.e> map;
        ConcurrentHashMap<String, Map<String, com.mbridge.msdk.foundation.entity.e>> concurrentHashMap = this.f14093h;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str) || (map = this.f14093h.get(str)) == null || !map.containsKey(str2)) {
            return null;
        }
        return map.get(str2);
    }

    public final void a(String str, com.mbridge.msdk.foundation.entity.e eVar) {
        if (eVar == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown_unit_id";
        }
        if (this.f14093h == null) {
            this.f14093h = new ConcurrentHashMap<>();
        }
        String d2 = eVar.d();
        if (TextUtils.isEmpty(d2)) {
            return;
        }
        if (!this.f14093h.containsKey(str)) {
            HashMap hashMap = new HashMap();
            hashMap.put(d2, eVar);
            this.f14093h.put(str, hashMap);
        } else {
            Map<String, com.mbridge.msdk.foundation.entity.e> map = this.f14093h.get(str);
            if (map == null) {
                map = new HashMap<>();
            }
            if (map.size() >= 200) {
                map.clear();
            }
            map.put(d2, eVar);
        }
    }

    private void a(String str, b bVar) {
        if (this.f14089d.containsKey(str)) {
            c cVar = this.f14089d.get(str);
            if (cVar != null) {
                cVar.a(bVar);
                return;
            }
            return;
        }
        c cVar2 = new c();
        cVar2.a(bVar);
        this.f14089d.put(str, cVar2);
    }

    private void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ConcurrentHashMap<String, Map<String, Map<String, String>>> concurrentHashMap = this.f14091f;
            if (concurrentHashMap != null && concurrentHashMap.containsKey(str)) {
                this.f14091f.remove(str);
            }
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = this.f14088c;
            if (concurrentHashMap2 != null && concurrentHashMap2.containsKey(str)) {
                this.f14088c.remove(str);
            }
            ConcurrentHashMap<String, c> concurrentHashMap3 = this.f14089d;
            if (concurrentHashMap3 != null && concurrentHashMap3.containsKey(str)) {
                this.f14089d.remove(str);
            }
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap4 = this.f14090e;
            if (concurrentHashMap4 != null && concurrentHashMap4.containsKey(str)) {
                this.f14090e.remove(str);
            }
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap5 = this.f14092g;
            if (concurrentHashMap5 == null || !concurrentHashMap5.containsKey(str)) {
                return;
            }
            this.f14092g.remove(str);
        } catch (Exception e2) {
            aa.d("MetricsReportUtil", e2.getMessage());
        }
    }

    public final void b() {
        if (this.f14096k != null) {
            this.f14096k.e();
        }
    }

    public final void c() {
        if (ac.a().a("metrics", "e_t_l", ac.a().a("e_t_l", 0)) == 1) {
            d().e();
        }
    }

    public final com.mbridge.msdk.e.m d() {
        if (this.f14096k == null) {
            this.f14096k = com.mbridge.msdk.e.m.a("mtg_sdk", com.mbridge.msdk.foundation.controller.b.d().g(), e());
            this.f14096k.a(h.c());
            this.f14096k.a();
        }
        return this.f14096k;
    }

    private w e() {
        com.mbridge.msdk.e.o oVar;
        int a2 = ac.a().a("metrics", "t_m_e_t", ac.a().a("t_m_e_t", 604800000));
        int a3 = ac.a().a("metrics", "t_m_e_s", ac.a().a("t_m_e_s", 50));
        int a4 = ac.a().a("metrics", "t_m_r_c", ac.a().a("t_m_r_c", 50));
        int a5 = ac.a().a("metrics", "t_m_t", ac.a().a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS));
        int a6 = ac.a().a("metrics", "t_m_r_t_s", ac.a().a("t_m_r_t_s", 2));
        int a7 = ac.a().a("metrics", "t_r_t", ac.a().a("t_r_t", 0));
        if (a7 != 0 && a7 != 1) {
            a7 = 0;
        }
        try {
            w.a a8 = new w.a().e(a2).a(a3).d(a4).b(a5).c(a6).a(new i()).a(h.a()).a(new u());
            if (a7 == 1) {
                oVar = new com.mbridge.msdk.e.o(new t((byte) 2), com.mbridge.msdk.foundation.same.net.g.d.a().f13872h, com.mbridge.msdk.foundation.same.net.g.d.a().f13876l);
            } else {
                oVar = new com.mbridge.msdk.e.o(new com.mbridge.msdk.e.a.a.g(), DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS, 0);
            }
            w.a a9 = a8.a(a7, oVar);
            com.mbridge.msdk.e.a.f13036a = MBridgeConstans.DEBUG;
            return a9.a();
        } catch (Exception e2) {
            aa.d("EventLibraryReport", "configTrackManager error: " + e2.getMessage());
            return null;
        }
    }

    public final void a(Context context, String str, String str2, String str3, String str4, int i2) {
        com.mbridge.msdk.e.m d2 = a().d();
        if (d2 == null) {
            return;
        }
        if (!d2.a("2000105")) {
            aa.a("MetricsReportUtil", "reportClickImpException can not track");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str2)) {
                jSONObject.put("url", "");
            } else {
                jSONObject.put("url", URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L));
            }
            jSONObject.put("type", i2);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("rid", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("rid_n", str4);
            }
            try {
                long[] f2 = d2.f();
                jSONObject.put("track_time", f2[0]);
                jSONObject.put("track_count", f2[1]);
                jSONObject.put("session_id", d2.b());
            } catch (Exception unused) {
            }
            jSONObject.put("reason", URLEncoder.encode(str, com.ironsource.sdk.constants.b.L));
            com.mbridge.msdk.e.e eVar = new com.mbridge.msdk.e.e("2000105");
            eVar.a(jSONObject);
            eVar.b(0);
            eVar.a(0);
            eVar.a(h.b());
            d2.a(eVar);
        } catch (Exception e2) {
            aa.d("MetricsReportUtil", e2.getMessage());
        }
    }

    public final void a(CampaignEx campaignEx, Context context, String str, String str2, boolean z, String str3, String str4, long j2, String str5) {
        int a2;
        com.mbridge.msdk.e.m d2 = a().d();
        if (d2 == null) {
            return;
        }
        if (!d2.a("2000078")) {
            aa.a("MetricsReportUtil", "report78ByTrackManager can not track");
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
                long[] f2 = d2.f();
                jSONObject.put("track_time", f2[0]);
                jSONObject.put("track_count", f2[1]);
                jSONObject.put("session_id", d2.b());
            } catch (Exception unused) {
            }
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && (a2 = com.mbridge.msdk.foundation.same.c.a(campaignEx, campaignEx.getRewardTemplateMode().e())) != -1) {
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, a2);
            }
            com.mbridge.msdk.e.e eVar = new com.mbridge.msdk.e.e("2000078");
            eVar.a(jSONObject);
            eVar.a(0);
            eVar.b(0);
            eVar.a(h.b());
            d2.a(eVar);
        } catch (Exception e2) {
            aa.d("MetricsReportUtil", "reportEntryLoadFailedMessage error:" + e2.getMessage());
        }
    }
}
