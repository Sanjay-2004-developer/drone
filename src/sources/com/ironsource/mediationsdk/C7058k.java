package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.mediationsdk.k */
/* loaded from: classes3.dex */
public class C7058k {

    /* renamed from: c */
    public static final int f16063c = -1;

    /* renamed from: d */
    public static final int f16064d = 0;

    /* renamed from: a */
    private ConcurrentHashMap<String, ArrayList<a>> f16065a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private int f16066b;

    /* renamed from: com.ironsource.mediationsdk.k$a */
    public enum a {
        ISAuctionPerformanceDidntAttemptToLoad,
        ISAuctionPerformanceFailedToLoad,
        ISAuctionPerformanceLoadedSuccessfully,
        ISAuctionPerformanceFailedToShow,
        ISAuctionPerformanceShowedSuccessfully,
        ISAuctionPerformanceNotPartOfWaterfall
    }

    public C7058k(List<NetworkSettings> list, int i2) {
        this.f16066b = i2;
        for (NetworkSettings networkSettings : list) {
            this.f16065a.put(networkSettings.getProviderName(), new ArrayList<>());
        }
    }

    /* renamed from: a */
    public String m21832a(String str) {
        ArrayList<a> arrayList = this.f16065a.get(str);
        String str2 = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<a> it = arrayList.iterator();
            StringBuilder sb = new StringBuilder("");
            while (true) {
                sb.append(it.next().ordinal());
                str2 = sb.toString();
                if (!it.hasNext()) {
                    break;
                }
                sb = new StringBuilder();
                sb.append(str2 + ",");
            }
        }
        return str2;
    }

    /* renamed from: a */
    public void m21833a(ConcurrentHashMap<String, a> concurrentHashMap) {
        if (this.f16066b == 0) {
            return;
        }
        for (String str : this.f16065a.keySet()) {
            a aVar = a.ISAuctionPerformanceNotPartOfWaterfall;
            if (concurrentHashMap.containsKey(str)) {
                aVar = concurrentHashMap.get(str);
            }
            ArrayList<a> arrayList = this.f16065a.get(str);
            if (this.f16066b != -1 && arrayList.size() == this.f16066b) {
                arrayList.remove(0);
            }
            arrayList.add(aVar);
        }
    }
}
