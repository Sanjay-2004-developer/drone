package com.mbridge.msdk.mbnative.p372a;

import com.mbridge.msdk.out.Campaign;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: NativeCacheFactory.java */
/* renamed from: com.mbridge.msdk.mbnative.a.c */
/* loaded from: classes3.dex */
public final class C7824c {

    /* renamed from: a */
    public static Map<Integer, AbstractC7823b<String, List<Campaign>>> f21641a = new HashMap();

    /* renamed from: a */
    public static AbstractC7823b<String, List<Campaign>> m26836a(int i2) {
        if (f21641a.containsKey(Integer.valueOf(i2))) {
            return f21641a.get(Integer.valueOf(i2));
        }
        C7822a c7822a = new C7822a(i2);
        f21641a.put(Integer.valueOf(i2), c7822a);
        return c7822a;
    }
}
