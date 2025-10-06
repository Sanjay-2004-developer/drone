package com.ironsource.mediationsdk.utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Integer> f10694a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private Map<String, Integer> f10695b = new HashMap();

    public interface a {
        int b();

        String c();
    }

    public p(List<a> list) {
        for (a aVar : list) {
            this.f10694a.put(aVar.c(), 0);
            this.f10695b.put(aVar.c(), Integer.valueOf(aVar.b()));
        }
    }

    public void a(a aVar) {
        synchronized (this) {
            String c2 = aVar.c();
            if (this.f10694a.containsKey(c2)) {
                Map<String, Integer> map = this.f10694a;
                map.put(c2, Integer.valueOf(map.get(c2).intValue() + 1));
            }
        }
    }

    public boolean a() {
        for (String str : this.f10695b.keySet()) {
            if (this.f10694a.get(str).intValue() < this.f10695b.get(str).intValue()) {
                return false;
            }
        }
        return true;
    }

    public boolean b(a aVar) {
        synchronized (this) {
            String c2 = aVar.c();
            if (this.f10694a.containsKey(c2)) {
                return this.f10694a.get(c2).intValue() >= aVar.b();
            }
            return false;
        }
    }
}
