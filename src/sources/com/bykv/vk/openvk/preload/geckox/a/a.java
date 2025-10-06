package com.bykv.vk.openvk.preload.geckox.a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.SystemClock;
import com.amazon.device.ads.DtbConstants;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.bykv.vk.openvk.preload.geckox.utils.h;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: AbandonChannelClenUtils.java */
/* loaded from: classes.dex */
public final class a {
    public static void a(final Context context, Map<String, ComponentModel.b> map, File file, final com.bykv.vk.openvk.preload.geckox.e.a aVar) {
        final ArrayList arrayList;
        ComponentModel.b value;
        Iterator<Map.Entry<String, ComponentModel.b>> it;
        Iterator<ComponentModel.a> it2;
        File file2;
        List<Long> b2;
        File file3;
        Iterator<Long> it3;
        List<Long> b3;
        Iterator<Map.Entry<String, ComponentModel.b>> it4;
        Iterator<ComponentModel.a> it5;
        File file4;
        String str;
        File file5;
        List<Long> list;
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            arrayList = new ArrayList();
            Iterator<Map.Entry<String, ComponentModel.b>> it6 = map.entrySet().iterator();
            while (it6.hasNext()) {
                Map.Entry<String, ComponentModel.b> next = it6.next();
                String key = next.getKey();
                File file6 = new File(file, key);
                if (file6.isDirectory() && (value = next.getValue()) != null && value.f2216a != null && !value.f2216a.isEmpty()) {
                    List<ComponentModel.a> list2 = value.f2216a;
                    HashSet hashSet = new HashSet();
                    Iterator<ComponentModel.a> it7 = list2.iterator();
                    while (it7.hasNext()) {
                        ComponentModel.a next2 = it7.next();
                        String str2 = next2.f2213a;
                        if (!hashSet.contains(str2)) {
                            hashSet.add(str2);
                            int i2 = next2.f2214b;
                            List<Long> list3 = next2.f2215c;
                            File file7 = new File(file6, str2);
                            String str3 = "--pending-delete";
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        File file8 = new File(file6, str2);
                                        File file9 = new File(file6, str2 + "--pending-delete");
                                        file8.renameTo(file9);
                                        arrayList.add(new C0102a(key, str2, i2, 0L, file9));
                                    }
                                } else if (list3 != null && (b3 = j.b(file7)) != null && !b3.isEmpty()) {
                                    for (Long l2 : b3) {
                                        if (list3.get(0).longValue() > l2.longValue()) {
                                            File file10 = new File(file7, l2 + str3);
                                            new File(file7, String.valueOf(l2)).renameTo(file10);
                                            it4 = it6;
                                            it5 = it7;
                                            file4 = file7;
                                            str = str3;
                                            file5 = file6;
                                            list = list3;
                                            arrayList.add(new C0102a(key, str2, i2, l2.longValue(), file10));
                                        } else {
                                            it4 = it6;
                                            it5 = it7;
                                            file4 = file7;
                                            str = str3;
                                            file5 = file6;
                                            list = list3;
                                        }
                                        it6 = it4;
                                        str3 = str;
                                        list3 = list;
                                        file6 = file5;
                                        file7 = file4;
                                        it7 = it5;
                                    }
                                }
                                it = it6;
                                it2 = it7;
                                file2 = file6;
                            } else {
                                it = it6;
                                it2 = it7;
                                File file11 = file7;
                                file2 = file6;
                                if (list3 != null && (b2 = j.b(file11)) != null && !b2.isEmpty()) {
                                    Iterator<Long> it8 = b2.iterator();
                                    while (it8.hasNext()) {
                                        Long next3 = it8.next();
                                        if (list3.contains(next3)) {
                                            File file12 = file11;
                                            File file13 = new File(file12, next3 + "--pending-delete");
                                            new File(file12, String.valueOf(next3)).renameTo(file13);
                                            it3 = it8;
                                            file3 = file12;
                                            arrayList.add(new C0102a(key, str2, i2, next3.longValue(), file13));
                                        } else {
                                            file3 = file11;
                                            it3 = it8;
                                        }
                                        it8 = it3;
                                        file11 = file3;
                                    }
                                }
                            }
                            it6 = it;
                            file6 = file2;
                            it7 = it2;
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            arrayList = null;
        }
        if (arrayList == null) {
            return;
        }
        e.a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Context context2 = context;
                    List<C0102a> list4 = arrayList;
                    if (list4 != null && !list4.isEmpty()) {
                        for (C0102a c0102a : list4) {
                            File file14 = c0102a.f2075e;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            boolean a2 = com.bykv.vk.openvk.preload.geckox.utils.c.a(file14);
                            long uptimeMillis2 = SystemClock.uptimeMillis();
                            if (a2) {
                                b.a(context2).a(c0102a.f2071a, c0102a.f2072b, c0102a.f2073c, 200, c0102a.f2074d, 0, null, uptimeMillis2 - uptimeMillis);
                            } else {
                                b.a(context2).a(c0102a.f2071a, c0102a.f2072b, c0102a.f2073c, 201, c0102a.f2074d, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "delete failed", uptimeMillis2 - uptimeMillis);
                            }
                        }
                    }
                } catch (Exception e3) {
                    com.bykv.vk.openvk.preload.geckox.h.b.a("clean-channel", "", e3);
                }
            }
        });
    }

    /* compiled from: AbandonChannelClenUtils.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.a.a$a, reason: collision with other inner class name */
    static class C0102a {

        /* renamed from: a, reason: collision with root package name */
        String f2071a;

        /* renamed from: b, reason: collision with root package name */
        String f2072b;

        /* renamed from: c, reason: collision with root package name */
        int f2073c;

        /* renamed from: d, reason: collision with root package name */
        long f2074d;

        /* renamed from: e, reason: collision with root package name */
        File f2075e;

        C0102a(String str, String str2, int i2, long j2, File file) {
            this.f2071a = str;
            this.f2072b = str2;
            this.f2073c = i2;
            this.f2074d = j2;
            this.f2075e = file;
        }
    }

    public static void a(com.bykv.vk.openvk.preload.geckox.b bVar) {
        if (bVar.f2108q) {
            Common common = new Common(bVar.f2101j.longValue(), bVar.f2102k, bVar.f2103l, com.bykv.vk.openvk.preload.geckox.utils.a.b(bVar.f2092a), h.a(bVar.f2092a), bVar.f2106o, bVar.f2105n);
            StatisticModel statisticModel = new StatisticModel();
            statisticModel.common = common;
            statisticModel.packages.addAll(b.a(bVar.f2092a).a());
            if (statisticModel.packages.isEmpty()) {
                return;
            }
            String str = DtbConstants.HTTPS + bVar.f2104m + "/gecko/server/packages/stats";
            try {
                Response doPost = bVar.f2097f.doPost(str, com.bykv.vk.openvk.preload.geckox.c.b.a().f2148a.a(statisticModel));
                if (doPost.code != 200) {
                    throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str);
                }
                if (new JSONObject(doPost.body).getInt("status") != 0) {
                    throw new RuntimeException("upload failed");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
