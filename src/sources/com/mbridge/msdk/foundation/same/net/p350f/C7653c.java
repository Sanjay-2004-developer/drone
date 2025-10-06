package com.mbridge.msdk.foundation.same.net.p350f;

import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: NetworkResponse.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.f.c */
/* loaded from: classes3.dex */
public final class C7653c {

    /* renamed from: a */
    public final int f20715a;

    /* renamed from: b */
    public final byte[] f20716b;

    /* renamed from: c */
    public final Map<String, String> f20717c;

    /* renamed from: d */
    public final List<C7642b> f20718d;

    public C7653c(int i2, byte[] bArr, List<C7642b> list) {
        this(i2, bArr, m25814a(list), list);
    }

    private C7653c(int i2, byte[] bArr, Map<String, String> map, List<C7642b> list) {
        this.f20715a = i2;
        this.f20716b = bArr;
        this.f20717c = map;
        if (list == null) {
            this.f20718d = null;
        } else {
            this.f20718d = Collections.unmodifiableList(list);
        }
    }

    /* renamed from: a */
    private static Map<String, String> m25814a(List<C7642b> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (C7642b c7642b : list) {
            treeMap.put(c7642b.m25795a(), c7642b.m25796b());
        }
        return treeMap;
    }
}
