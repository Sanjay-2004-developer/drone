package com.mbridge.msdk.p327e.p328a;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: NetworkResponse.java */
/* renamed from: com.mbridge.msdk.e.a.k */
/* loaded from: classes3.dex */
public final class C7484k {

    /* renamed from: a */
    public final int f19896a;

    /* renamed from: b */
    public final byte[] f19897b;

    /* renamed from: c */
    public final Map<String, String> f19898c;

    /* renamed from: d */
    public final List<C7480g> f19899d;

    /* renamed from: e */
    public final boolean f19900e;

    /* renamed from: f */
    public final long f19901f;

    public C7484k(int i2, byte[] bArr, boolean z, long j2, List<C7480g> list) {
        this(i2, bArr, m24835a(list), list, z, j2);
    }

    private C7484k(int i2, byte[] bArr, Map<String, String> map, List<C7480g> list, boolean z, long j2) {
        this.f19896a = i2;
        this.f19897b = bArr;
        this.f19898c = map;
        if (list == null) {
            this.f19899d = null;
        } else {
            this.f19899d = Collections.unmodifiableList(list);
        }
        this.f19900e = z;
        this.f19901f = j2;
    }

    /* renamed from: a */
    private static Map<String, String> m24835a(List<C7480g> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (C7480g c7480g : list) {
            treeMap.put(c7480g.m24832a(), c7480g.m24833b());
        }
        return treeMap;
    }
}
