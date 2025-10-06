package com.ironsource.mediationsdk.utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.ironsource.mediationsdk.utils.p */
/* loaded from: classes3.dex */
public class C7154p {

    /* renamed from: a */
    private Map<String, Integer> f17010a = new HashMap();

    /* renamed from: b */
    private Map<String, Integer> f17011b = new HashMap();

    /* renamed from: com.ironsource.mediationsdk.utils.p$a */
    public interface a {
        /* renamed from: b */
        int mo21078b();

        /* renamed from: c */
        String mo21080c();
    }

    public C7154p(List<a> list) {
        for (a aVar : list) {
            this.f17010a.put(aVar.mo21080c(), 0);
            this.f17011b.put(aVar.mo21080c(), Integer.valueOf(aVar.mo21078b()));
        }
    }

    /* renamed from: a */
    public void m22718a(a aVar) {
        synchronized (this) {
            String mo21080c = aVar.mo21080c();
            if (this.f17010a.containsKey(mo21080c)) {
                Map<String, Integer> map = this.f17010a;
                map.put(mo21080c, Integer.valueOf(map.get(mo21080c).intValue() + 1));
            }
        }
    }

    /* renamed from: a */
    public boolean m22719a() {
        for (String str : this.f17011b.keySet()) {
            if (this.f17010a.get(str).intValue() < this.f17011b.get(str).intValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public boolean m22720b(a aVar) {
        synchronized (this) {
            String mo21080c = aVar.mo21080c();
            if (this.f17010a.containsKey(mo21080c)) {
                return this.f17010a.get(mo21080c).intValue() >= aVar.mo21078b();
            }
            return false;
        }
    }
}
