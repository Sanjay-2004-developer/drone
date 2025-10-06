package com.mbridge.msdk.foundation.same.net.f;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: NetworkResponse.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f13852a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f13853b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, String> f13854c;

    /* renamed from: d, reason: collision with root package name */
    public final List<com.mbridge.msdk.foundation.same.net.d.b> f13855d;

    public c(int i2, byte[] bArr, List<com.mbridge.msdk.foundation.same.net.d.b> list) {
        this(i2, bArr, a(list), list);
    }

    private c(int i2, byte[] bArr, Map<String, String> map, List<com.mbridge.msdk.foundation.same.net.d.b> list) {
        this.f13852a = i2;
        this.f13853b = bArr;
        this.f13854c = map;
        if (list == null) {
            this.f13855d = null;
        } else {
            this.f13855d = Collections.unmodifiableList(list);
        }
    }

    private static Map<String, String> a(List<com.mbridge.msdk.foundation.same.net.d.b> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (com.mbridge.msdk.foundation.same.net.d.b bVar : list) {
            treeMap.put(bVar.a(), bVar.b());
        }
        return treeMap;
    }
}
