package com.bykv.p106vk.openvk.preload.geckox.statistic;

import com.bykv.p106vk.openvk.preload.geckox.statistic.model.C2091a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: StatisticDataManager.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.statistic.a */
/* loaded from: classes.dex */
final class C2088a {

    /* renamed from: a */
    private static final Map<Long, C2088a> f6725a = new HashMap();

    /* renamed from: b */
    private final Map<String, C2091a> f6726b = new HashMap();

    C2088a() {
    }

    /* renamed from: a */
    static C2088a m11029a(long j2) {
        C2088a c2088a;
        Map<Long, C2088a> map = f6725a;
        synchronized (map) {
            c2088a = map.get(Long.valueOf(j2));
            if (c2088a == null) {
                c2088a = new C2088a();
                map.put(Long.valueOf(j2), c2088a);
            }
        }
        return c2088a;
    }

    /* renamed from: a */
    final C2091a m11030a(String str) {
        C2091a c2091a;
        synchronized (this.f6726b) {
            c2091a = this.f6726b.get(str);
            if (c2091a == null) {
                c2091a = new C2091a();
                this.f6726b.put(str, c2091a);
            }
        }
        return c2091a;
    }

    /* renamed from: a */
    final List<C2091a> m11031a() {
        ArrayList arrayList;
        synchronized (this.f6726b) {
            arrayList = new ArrayList(this.f6726b.values());
        }
        return arrayList;
    }
}
