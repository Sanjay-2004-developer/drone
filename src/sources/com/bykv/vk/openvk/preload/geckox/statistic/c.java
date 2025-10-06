package com.bykv.vk.openvk.preload.geckox.statistic;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.h;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: UploadStatistic.java */
/* loaded from: classes.dex */
public final class c {
    public static void a(com.bykv.vk.openvk.preload.geckox.b bVar, a aVar) {
        StatisticModel b2 = b(bVar, aVar);
        if (b2 == null || b2.packages == null) {
            return;
        }
        IStatisticMonitor iStatisticMonitor = bVar.f2096e;
        if (iStatisticMonitor != null) {
            try {
                Iterator<StatisticModel.PackageStatisticModel> it = b2.packages.iterator();
                while (it.hasNext()) {
                    iStatisticMonitor.upload("geckosdk_update_stats", a(it.next(), b2.common));
                }
            } catch (Throwable th) {
                com.bykv.vk.openvk.preload.geckox.h.b.a("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
        if (bVar.f2108q) {
            try {
                String a2 = com.bykv.vk.openvk.preload.geckox.c.b.a().f2148a.a(b2);
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                a(bVar, a2);
            } catch (Throwable unused) {
            }
        }
    }

    private static void a(final com.bykv.vk.openvk.preload.geckox.b bVar, final String str) {
        final String str2 = DtbConstants.HTTPS + bVar.f2104m + "/gecko/server/packages/stats";
        bVar.f2093b.execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.c.1
            @Override // java.lang.Runnable
            public final void run() {
                Response doPost;
                for (int i2 = 0; i2 < 3; i2++) {
                    try {
                        doPost = com.bykv.vk.openvk.preload.geckox.b.this.f2097f.doPost(str2, str);
                    } catch (Exception e2) {
                        com.bykv.vk.openvk.preload.geckox.h.b.a("gecko-debug-tag", "upload statistic:", e2);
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

    private static JSONObject a(StatisticModel.PackageStatisticModel packageStatisticModel, Common common) throws Exception {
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
        jSONObject.put("os", common.os);
        jSONObject.put("app_version", common.appVersion);
        jSONObject.put("device_model", common.deviceModel);
        jSONObject.put("channel", packageStatisticModel.channel);
        jSONObject.put("id", packageStatisticModel.id == null ? 0L : packageStatisticModel.id.longValue());
        jSONObject.put("ac", common.ac);
        jSONObject.put("download_retry_times", packageStatisticModel.downloadRetryTimes == null ? 0 : packageStatisticModel.downloadRetryTimes.intValue());
        jSONObject.put(DownloadModel.DOWNLOAD_URL, packageStatisticModel.downloadUrl == null ? "" : packageStatisticModel.downloadUrl);
        jSONObject.put("download_duration", packageStatisticModel.downloadDuration);
        jSONObject.put("download_fail_records", packageStatisticModel.downloadFailRecords != null ? packageStatisticModel.downloadFailRecords : "");
        jSONObject.put("log_id", packageStatisticModel.logId);
        jSONObject.put("active_check_duration", packageStatisticModel.activeCheckDuration == null ? 0L : packageStatisticModel.activeCheckDuration.longValue());
        jSONObject.put("apply_duration", packageStatisticModel.applyDuration != null ? packageStatisticModel.applyDuration.longValue() : 0L);
        return jSONObject;
    }

    private static JSONObject b(com.bykv.vk.openvk.preload.geckox.b bVar, com.bykv.vk.openvk.preload.geckox.statistic.model.b bVar2) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", "gecko");
        jSONObject.put("device_id", bVar.f2103l);
        jSONObject.put("os", 0);
        jSONObject.put("app_version", bVar.f2102k);
        jSONObject.put("api_version", "v3");
        jSONObject.put("aid", bVar.f2101j.longValue());
        jSONObject.put("x_tt_logid", bVar2.f2248e);
        jSONObject.put("http_status", bVar2.f2250g);
        jSONObject.put("err_msg", bVar2.f2247d);
        if (TextUtils.isEmpty(bVar2.f2248e)) {
            jSONObject.put("deployments_info", bVar2.f2245b);
            jSONObject.put("local_info", bVar2.f2244a);
            jSONObject.put("custom_info", bVar2.f2246c);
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
        jSONObject.put("ac", bVar2.f2249f);
        return jSONObject;
    }

    private static StatisticModel b(com.bykv.vk.openvk.preload.geckox.b bVar, a aVar) {
        ArrayList arrayList = new ArrayList();
        for (com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar2 : aVar.a()) {
            if (aVar2.f2228d != null || aVar2.f2230f != 0) {
                if (aVar2.f2232h && aVar2.f2233i) {
                    StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel);
                    packageStatisticModel.statsType = 100;
                    packageStatisticModel.groupName = aVar2.f2226b;
                    packageStatisticModel.accessKey = aVar2.f2225a;
                    packageStatisticModel.channel = aVar2.f2227c;
                    packageStatisticModel.ac = aVar2.f2240p;
                    packageStatisticModel.id = aVar2.f2242r;
                    packageStatisticModel.patchId = aVar2.f2241q;
                    packageStatisticModel.downloadRetryTimes = a(aVar2.f2229e);
                    packageStatisticModel.downloadUrl = aVar2.f2228d;
                    packageStatisticModel.downloadFailRecords = b(aVar2.f2229e);
                    packageStatisticModel.downloadDuration = Long.valueOf(aVar2.f2231g - aVar2.f2230f);
                    if (!aVar2.f2234j) {
                        StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel2);
                        packageStatisticModel2.statsType = 100;
                        packageStatisticModel2.channel = aVar2.f2227c;
                        packageStatisticModel2.errCode = "403";
                        packageStatisticModel2.errMsg = aVar2.t;
                        packageStatisticModel2.ac = aVar2.f2240p;
                        packageStatisticModel2.patchId = aVar2.f2241q;
                        packageStatisticModel2.id = aVar2.f2242r;
                        packageStatisticModel2.downloadRetryTimes = a(aVar2.f2229e);
                        packageStatisticModel2.downloadUrl = aVar2.f2228d;
                        packageStatisticModel2.downloadFailRecords = b(aVar2.f2229e);
                    } else if (aVar2.f2235k) {
                        StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel3);
                        packageStatisticModel3.accessKey = aVar2.f2225a;
                        packageStatisticModel3.groupName = aVar2.f2226b;
                        packageStatisticModel3.statsType = 102;
                        packageStatisticModel3.patchId = aVar2.f2241q;
                        packageStatisticModel3.id = aVar2.f2242r;
                        packageStatisticModel3.channel = aVar2.f2227c;
                        packageStatisticModel3.activeCheckDuration = Long.valueOf(aVar2.f2238n - aVar2.f2231g);
                        packageStatisticModel3.applyDuration = Long.valueOf(aVar2.f2239o - aVar2.f2238n);
                    } else {
                        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel4);
                        packageStatisticModel4.accessKey = aVar2.f2225a;
                        packageStatisticModel4.groupName = aVar2.f2226b;
                        packageStatisticModel4.statsType = 103;
                        packageStatisticModel4.errCode = "501";
                        packageStatisticModel4.channel = aVar2.f2227c;
                        packageStatisticModel4.patchId = aVar2.f2241q;
                        packageStatisticModel4.id = aVar2.f2242r;
                        packageStatisticModel4.errMsg = aVar2.u;
                        a(aVar2, arrayList);
                    }
                } else {
                    StatisticModel.PackageStatisticModel packageStatisticModel5 = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel5);
                    packageStatisticModel5.statsType = 101;
                    packageStatisticModel5.accessKey = aVar2.f2225a;
                    packageStatisticModel5.groupName = aVar2.f2226b;
                    packageStatisticModel5.channel = aVar2.f2227c;
                    packageStatisticModel5.ac = aVar2.f2240p;
                    packageStatisticModel5.patchId = aVar2.f2241q;
                    packageStatisticModel5.id = aVar2.f2242r;
                    packageStatisticModel5.downloadRetryTimes = a(aVar2.f2229e);
                    packageStatisticModel5.downloadUrl = aVar2.f2228d;
                    packageStatisticModel5.downloadFailRecords = b(aVar2.f2229e);
                    if (!aVar2.f2232h) {
                        packageStatisticModel5.errCode = "301";
                        if (aVar2.f2229e != null && !aVar2.f2229e.isEmpty()) {
                            packageStatisticModel5.errMsg = aVar2.f2229e.get(0).reason;
                        }
                    } else if (!aVar2.f2233i) {
                        packageStatisticModel5.errCode = "402";
                        packageStatisticModel5.errMsg = aVar2.f2243s;
                    }
                    a(aVar2, arrayList);
                }
            }
            a(aVar2, arrayList);
        }
        Context context = bVar.f2092a;
        arrayList.addAll(com.bykv.vk.openvk.preload.geckox.a.b.a(context).a());
        if (arrayList.isEmpty()) {
            return null;
        }
        Common common = new Common(bVar.f2101j.longValue(), bVar.f2102k, bVar.f2103l, com.bykv.vk.openvk.preload.geckox.utils.a.b(context), h.a(context), bVar.f2106o, bVar.f2105n);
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

    private static Integer a(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return Integer.valueOf(list.size());
    }

    private static void a(com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar, List<StatisticModel.PackageStatisticModel> list) {
        if (aVar.B && aVar.C) {
            StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel);
            packageStatisticModel.statsType = 0;
            packageStatisticModel.accessKey = aVar.f2225a;
            packageStatisticModel.groupName = aVar.f2226b;
            packageStatisticModel.channel = aVar.f2227c;
            packageStatisticModel.ac = aVar.f2240p;
            packageStatisticModel.id = aVar.f2242r;
            packageStatisticModel.downloadRetryTimes = a(aVar.w);
            packageStatisticModel.downloadUrl = aVar.v;
            packageStatisticModel.downloadFailRecords = b(aVar.w);
            packageStatisticModel.downloadDuration = Long.valueOf(aVar.y - aVar.x);
            if (aVar.D) {
                StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                list.add(packageStatisticModel2);
                packageStatisticModel2.accessKey = aVar.f2225a;
                packageStatisticModel2.groupName = aVar.f2226b;
                packageStatisticModel2.statsType = 2;
                packageStatisticModel2.id = aVar.f2242r;
                packageStatisticModel2.channel = aVar.f2227c;
                packageStatisticModel2.activeCheckDuration = Long.valueOf(aVar.z - aVar.y);
                packageStatisticModel2.applyDuration = Long.valueOf(aVar.A - aVar.z);
                return;
            }
            StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel3);
            packageStatisticModel3.statsType = 3;
            packageStatisticModel3.accessKey = aVar.f2225a;
            packageStatisticModel3.groupName = aVar.f2226b;
            packageStatisticModel3.errCode = "500";
            packageStatisticModel3.id = aVar.f2242r;
            packageStatisticModel3.channel = aVar.f2227c;
            packageStatisticModel3.errMsg = aVar.F;
            return;
        }
        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
        list.add(packageStatisticModel4);
        packageStatisticModel4.statsType = 1;
        packageStatisticModel4.accessKey = aVar.f2225a;
        packageStatisticModel4.groupName = aVar.f2226b;
        packageStatisticModel4.channel = aVar.f2227c;
        packageStatisticModel4.ac = aVar.f2240p;
        packageStatisticModel4.id = aVar.f2242r;
        packageStatisticModel4.downloadRetryTimes = a(aVar.w);
        packageStatisticModel4.downloadUrl = aVar.v;
        packageStatisticModel4.downloadFailRecords = b(aVar.w);
        if (!aVar.B) {
            packageStatisticModel4.errCode = "300";
            if (aVar.w == null || aVar.w.isEmpty()) {
                return;
            }
            packageStatisticModel4.errMsg = aVar.w.get(0).reason;
            return;
        }
        if (aVar.C) {
            return;
        }
        packageStatisticModel4.errCode = "450";
        packageStatisticModel4.errMsg = aVar.E;
    }

    private static List<StatisticModel.PackageStatisticModel.DownloadFailRecords> b(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    public static void a(com.bykv.vk.openvk.preload.geckox.b bVar, com.bykv.vk.openvk.preload.geckox.statistic.model.b bVar2) {
        IStatisticMonitor iStatisticMonitor = bVar.f2096e;
        if (iStatisticMonitor != null) {
            try {
                iStatisticMonitor.upload("geckosdk_query_pkgs", b(bVar, bVar2));
            } catch (Throwable th) {
                com.bykv.vk.openvk.preload.geckox.h.b.a("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
    }
}
