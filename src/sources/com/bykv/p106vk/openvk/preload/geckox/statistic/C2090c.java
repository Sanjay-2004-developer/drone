package com.bykv.p106vk.openvk.preload.geckox.statistic;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import com.bykv.p106vk.openvk.preload.geckox.model.Common;
import com.bykv.p106vk.openvk.preload.geckox.net.Response;
import com.bykv.p106vk.openvk.preload.geckox.p139a.C2029b;
import com.bykv.p106vk.openvk.preload.geckox.p143c.C2042b;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.statistic.model.C2091a;
import com.bykv.p106vk.openvk.preload.geckox.statistic.model.C2092b;
import com.bykv.p106vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2093a;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2100h;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: UploadStatistic.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.statistic.c */
/* loaded from: classes.dex */
public final class C2090c {
    /* renamed from: a */
    public static void m11037a(C2031b c2031b, C2088a c2088a) {
        StatisticModel m11041b = m11041b(c2031b, c2088a);
        if (m11041b == null || m11041b.packages == null) {
            return;
        }
        IStatisticMonitor iStatisticMonitor = c2031b.f6601e;
        if (iStatisticMonitor != null) {
            try {
                Iterator<StatisticModel.PackageStatisticModel> it = m11041b.packages.iterator();
                while (it.hasNext()) {
                    iStatisticMonitor.upload("geckosdk_update_stats", m11036a(it.next(), m11041b.common));
                }
            } catch (Throwable th) {
                C2081b.m11021a("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
        if (c2031b.f6613q) {
            try {
                String m10896a = C2042b.m10991a().f6653a.m10896a(m11041b);
                if (TextUtils.isEmpty(m10896a)) {
                    return;
                }
                m11039a(c2031b, m10896a);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m11039a(final C2031b c2031b, final String str) {
        final String str2 = DtbConstants.HTTPS + c2031b.f6609m + "/gecko/server/packages/stats";
        c2031b.f6598b.execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.c.1
            @Override // java.lang.Runnable
            public final void run() {
                Response doPost;
                for (int i2 = 0; i2 < 3; i2++) {
                    try {
                        doPost = C2031b.this.f6602f.doPost(str2, str);
                    } catch (Exception e2) {
                        C2081b.m11021a("gecko-debug-tag", "upload statistic:", e2);
                    }
                    if (doPost.code != 200) {
                        throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str2);
                    }
                    if (new JSONObject(doPost.body).getInt("status") == 0) {
                        return;
                    }
                }
            }
        });
    }

    /* renamed from: a */
    private static JSONObject m11036a(StatisticModel.PackageStatisticModel packageStatisticModel, Common common) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", "gecko");
        jSONObject.put(TtmlNode.TAG_REGION, common.region);
        jSONObject.put("err_code", packageStatisticModel.errCode);
        jSONObject.put("err_msg", packageStatisticModel.errMsg);
        jSONObject.put("sdk_version", common.sdkVersion);
        jSONObject.put("access_key", packageStatisticModel.accessKey);
        jSONObject.put("stats_type", packageStatisticModel.statsType);
        jSONObject.put("device_id", common.deviceId);
        jSONObject.put("patch_id", packageStatisticModel.patchId == null ? 0L : packageStatisticModel.patchId.longValue());
        jSONObject.put("group_name", packageStatisticModel.groupName);
        jSONObject.put("os", common.f6719os);
        jSONObject.put("app_version", common.appVersion);
        jSONObject.put("device_model", common.deviceModel);
        jSONObject.put("channel", packageStatisticModel.channel);
        jSONObject.put("id", packageStatisticModel.f6734id == null ? 0L : packageStatisticModel.f6734id.longValue());
        jSONObject.put("ac", common.f6718ac);
        jSONObject.put("download_retry_times", packageStatisticModel.downloadRetryTimes == null ? 0 : packageStatisticModel.downloadRetryTimes.intValue());
        jSONObject.put(DownloadModel.DOWNLOAD_URL, packageStatisticModel.downloadUrl == null ? "" : packageStatisticModel.downloadUrl);
        jSONObject.put("download_duration", packageStatisticModel.downloadDuration);
        jSONObject.put("download_fail_records", packageStatisticModel.downloadFailRecords != null ? packageStatisticModel.downloadFailRecords : "");
        jSONObject.put("log_id", packageStatisticModel.logId);
        jSONObject.put("active_check_duration", packageStatisticModel.activeCheckDuration == null ? 0L : packageStatisticModel.activeCheckDuration.longValue());
        jSONObject.put("apply_duration", packageStatisticModel.applyDuration != null ? packageStatisticModel.applyDuration.longValue() : 0L);
        return jSONObject;
    }

    /* renamed from: b */
    private static JSONObject m11043b(C2031b c2031b, C2092b c2092b) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", "gecko");
        jSONObject.put("device_id", c2031b.f6608l);
        jSONObject.put("os", 0);
        jSONObject.put("app_version", c2031b.f6607k);
        jSONObject.put("api_version", "v3");
        jSONObject.put("aid", c2031b.f6606j.longValue());
        jSONObject.put("x_tt_logid", c2092b.f6771e);
        jSONObject.put("http_status", c2092b.f6773g);
        jSONObject.put("err_msg", c2092b.f6770d);
        if (TextUtils.isEmpty(c2092b.f6771e)) {
            jSONObject.put("deployments_info", c2092b.f6768b);
            jSONObject.put("local_info", c2092b.f6767a);
            jSONObject.put("custom_info", c2092b.f6769c);
        } else {
            jSONObject.put("deployments_info", "");
            jSONObject.put("local_info", "");
            jSONObject.put("custom_info", "");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        jSONObject.put("os_version", sb.toString());
        jSONObject.put("device_platform", DtbConstants.NATIVE_OS_NAME);
        jSONObject.put("device_model", Build.MODEL);
        jSONObject.put("ac", c2092b.f6772f);
        return jSONObject;
    }

    /* renamed from: b */
    private static StatisticModel m11041b(C2031b c2031b, C2088a c2088a) {
        ArrayList arrayList = new ArrayList();
        for (C2091a c2091a : c2088a.m11031a()) {
            if (c2091a.f6744d != null || c2091a.f6746f != 0) {
                if (c2091a.f6748h && c2091a.f6749i) {
                    StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel);
                    packageStatisticModel.statsType = 100;
                    packageStatisticModel.groupName = c2091a.f6742b;
                    packageStatisticModel.accessKey = c2091a.f6741a;
                    packageStatisticModel.channel = c2091a.f6743c;
                    packageStatisticModel.f6733ac = c2091a.f6756p;
                    packageStatisticModel.f6734id = c2091a.f6758r;
                    packageStatisticModel.patchId = c2091a.f6757q;
                    packageStatisticModel.downloadRetryTimes = m11035a(c2091a.f6745e);
                    packageStatisticModel.downloadUrl = c2091a.f6744d;
                    packageStatisticModel.downloadFailRecords = m11042b(c2091a.f6745e);
                    packageStatisticModel.downloadDuration = Long.valueOf(c2091a.f6747g - c2091a.f6746f);
                    if (!c2091a.f6750j) {
                        StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel2);
                        packageStatisticModel2.statsType = 100;
                        packageStatisticModel2.channel = c2091a.f6743c;
                        packageStatisticModel2.errCode = "403";
                        packageStatisticModel2.errMsg = c2091a.f6760t;
                        packageStatisticModel2.f6733ac = c2091a.f6756p;
                        packageStatisticModel2.patchId = c2091a.f6757q;
                        packageStatisticModel2.f6734id = c2091a.f6758r;
                        packageStatisticModel2.downloadRetryTimes = m11035a(c2091a.f6745e);
                        packageStatisticModel2.downloadUrl = c2091a.f6744d;
                        packageStatisticModel2.downloadFailRecords = m11042b(c2091a.f6745e);
                    } else if (c2091a.f6751k) {
                        StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel3);
                        packageStatisticModel3.accessKey = c2091a.f6741a;
                        packageStatisticModel3.groupName = c2091a.f6742b;
                        packageStatisticModel3.statsType = 102;
                        packageStatisticModel3.patchId = c2091a.f6757q;
                        packageStatisticModel3.f6734id = c2091a.f6758r;
                        packageStatisticModel3.channel = c2091a.f6743c;
                        packageStatisticModel3.activeCheckDuration = Long.valueOf(c2091a.f6754n - c2091a.f6747g);
                        packageStatisticModel3.applyDuration = Long.valueOf(c2091a.f6755o - c2091a.f6754n);
                    } else {
                        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel4);
                        packageStatisticModel4.accessKey = c2091a.f6741a;
                        packageStatisticModel4.groupName = c2091a.f6742b;
                        packageStatisticModel4.statsType = 103;
                        packageStatisticModel4.errCode = "501";
                        packageStatisticModel4.channel = c2091a.f6743c;
                        packageStatisticModel4.patchId = c2091a.f6757q;
                        packageStatisticModel4.f6734id = c2091a.f6758r;
                        packageStatisticModel4.errMsg = c2091a.f6761u;
                        m11040a(c2091a, arrayList);
                    }
                } else {
                    StatisticModel.PackageStatisticModel packageStatisticModel5 = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel5);
                    packageStatisticModel5.statsType = 101;
                    packageStatisticModel5.accessKey = c2091a.f6741a;
                    packageStatisticModel5.groupName = c2091a.f6742b;
                    packageStatisticModel5.channel = c2091a.f6743c;
                    packageStatisticModel5.f6733ac = c2091a.f6756p;
                    packageStatisticModel5.patchId = c2091a.f6757q;
                    packageStatisticModel5.f6734id = c2091a.f6758r;
                    packageStatisticModel5.downloadRetryTimes = m11035a(c2091a.f6745e);
                    packageStatisticModel5.downloadUrl = c2091a.f6744d;
                    packageStatisticModel5.downloadFailRecords = m11042b(c2091a.f6745e);
                    if (!c2091a.f6748h) {
                        packageStatisticModel5.errCode = "301";
                        if (c2091a.f6745e != null && !c2091a.f6745e.isEmpty()) {
                            packageStatisticModel5.errMsg = c2091a.f6745e.get(0).reason;
                        }
                    } else if (!c2091a.f6749i) {
                        packageStatisticModel5.errCode = "402";
                        packageStatisticModel5.errMsg = c2091a.f6759s;
                    }
                    m11040a(c2091a, arrayList);
                }
            }
            m11040a(c2091a, arrayList);
        }
        Context context = c2031b.f6597a;
        arrayList.addAll(C2029b.m10953a(context).m10954a());
        if (arrayList.isEmpty()) {
            return null;
        }
        Common common = new Common(c2031b.f6606j.longValue(), c2031b.f6607k, c2031b.f6608l, C2093a.m11055b(context), C2100h.m11067a(context), c2031b.f6611o, c2031b.f6610n);
        StatisticModel statisticModel = new StatisticModel();
        statisticModel.common = common;
        statisticModel.packages = arrayList;
        String uuid = UUID.randomUUID().toString();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((StatisticModel.PackageStatisticModel) it.next()).logId = uuid;
        }
        return statisticModel;
    }

    /* renamed from: a */
    private static Integer m11035a(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return Integer.valueOf(list.size());
    }

    /* renamed from: a */
    private static void m11040a(C2091a c2091a, List<StatisticModel.PackageStatisticModel> list) {
        if (c2091a.f6736B && c2091a.f6737C) {
            StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel);
            packageStatisticModel.statsType = 0;
            packageStatisticModel.accessKey = c2091a.f6741a;
            packageStatisticModel.groupName = c2091a.f6742b;
            packageStatisticModel.channel = c2091a.f6743c;
            packageStatisticModel.f6733ac = c2091a.f6756p;
            packageStatisticModel.f6734id = c2091a.f6758r;
            packageStatisticModel.downloadRetryTimes = m11035a(c2091a.f6763w);
            packageStatisticModel.downloadUrl = c2091a.f6762v;
            packageStatisticModel.downloadFailRecords = m11042b(c2091a.f6763w);
            packageStatisticModel.downloadDuration = Long.valueOf(c2091a.f6765y - c2091a.f6764x);
            if (c2091a.f6738D) {
                StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                list.add(packageStatisticModel2);
                packageStatisticModel2.accessKey = c2091a.f6741a;
                packageStatisticModel2.groupName = c2091a.f6742b;
                packageStatisticModel2.statsType = 2;
                packageStatisticModel2.f6734id = c2091a.f6758r;
                packageStatisticModel2.channel = c2091a.f6743c;
                packageStatisticModel2.activeCheckDuration = Long.valueOf(c2091a.f6766z - c2091a.f6765y);
                packageStatisticModel2.applyDuration = Long.valueOf(c2091a.f6735A - c2091a.f6766z);
                return;
            }
            StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel3);
            packageStatisticModel3.statsType = 3;
            packageStatisticModel3.accessKey = c2091a.f6741a;
            packageStatisticModel3.groupName = c2091a.f6742b;
            packageStatisticModel3.errCode = "500";
            packageStatisticModel3.f6734id = c2091a.f6758r;
            packageStatisticModel3.channel = c2091a.f6743c;
            packageStatisticModel3.errMsg = c2091a.f6740F;
            return;
        }
        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
        list.add(packageStatisticModel4);
        packageStatisticModel4.statsType = 1;
        packageStatisticModel4.accessKey = c2091a.f6741a;
        packageStatisticModel4.groupName = c2091a.f6742b;
        packageStatisticModel4.channel = c2091a.f6743c;
        packageStatisticModel4.f6733ac = c2091a.f6756p;
        packageStatisticModel4.f6734id = c2091a.f6758r;
        packageStatisticModel4.downloadRetryTimes = m11035a(c2091a.f6763w);
        packageStatisticModel4.downloadUrl = c2091a.f6762v;
        packageStatisticModel4.downloadFailRecords = m11042b(c2091a.f6763w);
        if (!c2091a.f6736B) {
            packageStatisticModel4.errCode = "300";
            if (c2091a.f6763w == null || c2091a.f6763w.isEmpty()) {
                return;
            }
            packageStatisticModel4.errMsg = c2091a.f6763w.get(0).reason;
            return;
        }
        if (c2091a.f6737C) {
            return;
        }
        packageStatisticModel4.errCode = "450";
        packageStatisticModel4.errMsg = c2091a.f6739E;
    }

    /* renamed from: b */
    private static List<StatisticModel.PackageStatisticModel.DownloadFailRecords> m11042b(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    /* renamed from: a */
    public static void m11038a(C2031b c2031b, C2092b c2092b) {
        IStatisticMonitor iStatisticMonitor = c2031b.f6601e;
        if (iStatisticMonitor != null) {
            try {
                iStatisticMonitor.upload("geckosdk_query_pkgs", m11043b(c2031b, c2092b));
            } catch (Throwable th) {
                C2081b.m11021a("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
    }
}
