package com.iab.omid.library.amazon.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    private static c f7949c = new c();

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.amazon.adsession.a> f7950a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.amazon.adsession.a> f7951b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f7949c;
    }

    public Collection<com.iab.omid.library.amazon.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f7951b);
    }

    public void a(com.iab.omid.library.amazon.adsession.a aVar) {
        this.f7950a.add(aVar);
    }

    public Collection<com.iab.omid.library.amazon.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f7950a);
    }

    public void b(com.iab.omid.library.amazon.adsession.a aVar) {
        boolean d2 = d();
        this.f7950a.remove(aVar);
        this.f7951b.remove(aVar);
        if (!d2 || d()) {
            return;
        }
        h.c().e();
    }

    public void c(com.iab.omid.library.amazon.adsession.a aVar) {
        boolean d2 = d();
        this.f7951b.add(aVar);
        if (d2) {
            return;
        }
        h.c().d();
    }

    public boolean d() {
        return this.f7951b.size() > 0;
    }
}
