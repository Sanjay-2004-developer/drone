package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.mediationsdk.h0 */
/* loaded from: classes3.dex */
public class C7049h0 {

    /* renamed from: c */
    private static C7049h0 f15956c;

    /* renamed from: a */
    private final HashSet<ImpressionDataListener> f15957a = new HashSet<>();

    /* renamed from: b */
    private ConcurrentHashMap<String, List<String>> f15958b = new ConcurrentHashMap<>();

    C7049h0() {
    }

    /* renamed from: b */
    public static synchronized C7049h0 m21734b() {
        C7049h0 c7049h0;
        synchronized (C7049h0.class) {
            if (f15956c == null) {
                f15956c = new C7049h0();
            }
            c7049h0 = f15956c;
        }
        return c7049h0;
    }

    /* renamed from: a */
    public HashSet<ImpressionDataListener> m21735a() {
        return this.f15957a;
    }

    /* renamed from: a */
    public void m21736a(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f15957a.add(impressionDataListener);
        }
    }

    /* renamed from: a */
    public void m21737a(String str, List<String> list) {
        this.f15958b.put(str, list);
    }

    /* renamed from: b */
    public void m21738b(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f15957a.remove(impressionDataListener);
        }
    }

    /* renamed from: c */
    public ConcurrentHashMap<String, List<String>> m21739c() {
        return this.f15958b;
    }

    /* renamed from: d */
    public void m21740d() {
        synchronized (this) {
            this.f15957a.clear();
        }
    }
}
