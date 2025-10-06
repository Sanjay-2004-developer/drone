package com.mbridge.msdk.e.a;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: NetworkResponse.java */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f13088a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f13089b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, String> f13090c;

    /* renamed from: d, reason: collision with root package name */
    public final List<g> f13091d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13092e;

    /* renamed from: f, reason: collision with root package name */
    public final long f13093f;

    public k(int i2, byte[] bArr, boolean z, long j2, List<g> list) {
        this(i2, bArr, a(list), list, z, j2);
    }

    private k(int i2, byte[] bArr, Map<String, String> map, List<g> list, boolean z, long j2) {
        this.f13088a = i2;
        this.f13089b = bArr;
        this.f13090c = map;
        if (list == null) {
            this.f13091d = null;
        } else {
            this.f13091d = Collections.unmodifiableList(list);
        }
        this.f13092e = z;
        this.f13093f = j2;
    }

    private static Map<String, String> a(List<g> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (g gVar : list) {
            treeMap.put(gVar.a(), gVar.b());
        }
        return treeMap;
    }
}
