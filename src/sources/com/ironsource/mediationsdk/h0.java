package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class h0 {

    /* renamed from: c, reason: collision with root package name */
    private static h0 f9856c;

    /* renamed from: a, reason: collision with root package name */
    private final HashSet<ImpressionDataListener> f9857a = new HashSet<>();

    /* renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, List<String>> f9858b = new ConcurrentHashMap<>();

    h0() {
    }

    public static synchronized h0 b() {
        h0 h0Var;
        synchronized (h0.class) {
            if (f9856c == null) {
                f9856c = new h0();
            }
            h0Var = f9856c;
        }
        return h0Var;
    }

    public HashSet<ImpressionDataListener> a() {
        return this.f9857a;
    }

    public void a(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f9857a.add(impressionDataListener);
        }
    }

    public void a(String str, List<String> list) {
        this.f9858b.put(str, list);
    }

    public void b(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f9857a.remove(impressionDataListener);
        }
    }

    public ConcurrentHashMap<String, List<String>> c() {
        return this.f9858b;
    }

    public void d() {
        synchronized (this) {
            this.f9857a.clear();
        }
    }
}
