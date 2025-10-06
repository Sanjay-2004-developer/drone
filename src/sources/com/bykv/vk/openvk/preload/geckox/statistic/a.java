package com.bykv.vk.openvk.preload.geckox.statistic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: StatisticDataManager.java */
/* loaded from: classes.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<Long, a> f2217a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> f2218b = new HashMap();

    a() {
    }

    static a a(long j2) {
        a aVar;
        Map<Long, a> map = f2217a;
        synchronized (map) {
            aVar = map.get(Long.valueOf(j2));
            if (aVar == null) {
                aVar = new a();
                map.put(Long.valueOf(j2), aVar);
            }
        }
        return aVar;
    }

    final com.bykv.vk.openvk.preload.geckox.statistic.model.a a(String str) {
        com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar;
        synchronized (this.f2218b) {
            aVar = this.f2218b.get(str);
            if (aVar == null) {
                aVar = new com.bykv.vk.openvk.preload.geckox.statistic.model.a();
                this.f2218b.put(str, aVar);
            }
        }
        return aVar;
    }

    final List<com.bykv.vk.openvk.preload.geckox.statistic.model.a> a() {
        ArrayList arrayList;
        synchronized (this.f2218b) {
            arrayList = new ArrayList(this.f2218b.values());
        }
        return arrayList;
    }
}
