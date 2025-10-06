package com.mbridge.msdk.mbnative.a;

import com.mbridge.msdk.out.Campaign;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: NativeCacheFactory.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static Map<Integer, b<String, List<Campaign>>> f14697a = new HashMap();

    public static b<String, List<Campaign>> a(int i2) {
        if (f14697a.containsKey(Integer.valueOf(i2))) {
            return f14697a.get(Integer.valueOf(i2));
        }
        a aVar = new a(i2);
        f14697a.put(Integer.valueOf(i2), aVar);
        return aVar;
    }
}
