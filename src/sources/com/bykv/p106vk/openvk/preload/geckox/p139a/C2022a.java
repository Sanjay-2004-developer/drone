package com.bykv.p106vk.openvk.preload.geckox.p139a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.SystemClock;
import com.amazon.device.ads.DtbConstants;
import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import com.bykv.p106vk.openvk.preload.geckox.model.Common;
import com.bykv.p106vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.p106vk.openvk.preload.geckox.net.Response;
import com.bykv.p106vk.openvk.preload.geckox.p143c.C2042b;
import com.bykv.p106vk.openvk.preload.geckox.p151e.AbstractC2070a;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2093a;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2095c;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2100h;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2102j;
import com.bykv.p106vk.openvk.preload.geckox.utils.ExecutorC2097e;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: AbandonChannelClenUtils.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.a.a */
/* loaded from: classes.dex */
public final class C2022a {
    /* renamed from: a */
    public static void m10949a(final Context context, Map<String, ComponentModel.C2087b> map, File file, final AbstractC2070a abstractC2070a) {
        final ArrayList arrayList;
        ComponentModel.C2087b value;
        Iterator<Map.Entry<String, ComponentModel.C2087b>> it;
        Iterator<ComponentModel.C2086a> it2;
        File file2;
        List<Long> m11070b;
        File file3;
        Iterator<Long> it3;
        List<Long> m11070b2;
        Iterator<Map.Entry<String, ComponentModel.C2087b>> it4;
        Iterator<ComponentModel.C2086a> it5;
        File file4;
        String str;
        File file5;
        List<Long> list;
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            arrayList = new ArrayList();
            Iterator<Map.Entry<String, ComponentModel.C2087b>> it6 = map.entrySet().iterator();
            while (it6.hasNext()) {
                Map.Entry<String, ComponentModel.C2087b> next = it6.next();
                String key = next.getKey();
                File file6 = new File(file, key);
                if (file6.isDirectory() && (value = next.getValue()) != null && value.f6723a != null && !value.f6723a.isEmpty()) {
                    List<ComponentModel.C2086a> list2 = value.f6723a;
                    HashSet hashSet = new HashSet();
                    Iterator<ComponentModel.C2086a> it7 = list2.iterator();
                    while (it7.hasNext()) {
                        ComponentModel.C2086a next2 = it7.next();
                        String str2 = next2.f6720a;
                        if (!hashSet.contains(str2)) {
                            hashSet.add(str2);
                            int i2 = next2.f6721b;
                            List<Long> list3 = next2.f6722c;
                            File file7 = new File(file6, str2);
                            String str3 = "--pending-delete";
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        File file8 = new File(file6, str2);
                                        File file9 = new File(file6, str2 + "--pending-delete");
                                        file8.renameTo(file9);
                                        arrayList.add(new a(key, str2, i2, 0L, file9));
                                    }
                                } else if (list3 != null && (m11070b2 = C2102j.m11070b(file7)) != null && !m11070b2.isEmpty()) {
                                    for (Long l2 : m11070b2) {
                                        if (list3.get(0).longValue() > l2.longValue()) {
                                            File file10 = new File(file7, l2 + str3);
                                            new File(file7, String.valueOf(l2)).renameTo(file10);
                                            it4 = it6;
                                            it5 = it7;
                                            file4 = file7;
                                            str = str3;
                                            file5 = file6;
                                            list = list3;
                                            arrayList.add(new a(key, str2, i2, l2.longValue(), file10));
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
                                if (list3 != null && (m11070b = C2102j.m11070b(file11)) != null && !m11070b.isEmpty()) {
                                    Iterator<Long> it8 = m11070b.iterator();
                                    while (it8.hasNext()) {
                                        Long next3 = it8.next();
                                        if (list3.contains(next3)) {
                                            File file12 = file11;
                                            File file13 = new File(file12, next3 + "--pending-delete");
                                            new File(file12, String.valueOf(next3)).renameTo(file13);
                                            it3 = it8;
                                            file3 = file12;
                                            arrayList.add(new a(key, str2, i2, next3.longValue(), file13));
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
        ExecutorC2097e.m11064a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Context context2 = context;
                    List<a> list4 = arrayList;
                    if (list4 != null && !list4.isEmpty()) {
                        for (a aVar : list4) {
                            File file14 = aVar.f6580e;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            boolean m11060a = C2095c.m11060a(file14);
                            long uptimeMillis2 = SystemClock.uptimeMillis();
                            if (m11060a) {
                                C2029b.m10953a(context2).m10955a(aVar.f6576a, aVar.f6577b, aVar.f6578c, 200, aVar.f6579d, 0, null, uptimeMillis2 - uptimeMillis);
                            } else {
                                C2029b.m10953a(context2).m10955a(aVar.f6576a, aVar.f6577b, aVar.f6578c, 201, aVar.f6579d, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "delete failed", uptimeMillis2 - uptimeMillis);
                            }
                        }
                    }
                } catch (Exception e3) {
                    C2081b.m11021a("clean-channel", "", e3);
                }
            }
        });
    }

    /* compiled from: AbandonChannelClenUtils.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.a.a$a */
    static class a {

        /* renamed from: a */
        String f6576a;

        /* renamed from: b */
        String f6577b;

        /* renamed from: c */
        int f6578c;

        /* renamed from: d */
        long f6579d;

        /* renamed from: e */
        File f6580e;

        a(String str, String str2, int i2, long j2, File file) {
            this.f6576a = str;
            this.f6577b = str2;
            this.f6578c = i2;
            this.f6579d = j2;
            this.f6580e = file;
        }
    }

    /* renamed from: a */
    public static void m10950a(C2031b c2031b) {
        if (c2031b.f6613q) {
            Common common = new Common(c2031b.f6606j.longValue(), c2031b.f6607k, c2031b.f6608l, C2093a.m11055b(c2031b.f6597a), C2100h.m11067a(c2031b.f6597a), c2031b.f6611o, c2031b.f6610n);
            StatisticModel statisticModel = new StatisticModel();
            statisticModel.common = common;
            statisticModel.packages.addAll(C2029b.m10953a(c2031b.f6597a).m10954a());
            if (statisticModel.packages.isEmpty()) {
                return;
            }
            String str = DtbConstants.HTTPS + c2031b.f6609m + "/gecko/server/packages/stats";
            try {
                Response doPost = c2031b.f6602f.doPost(str, C2042b.m10991a().f6653a.m10896a(statisticModel));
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
