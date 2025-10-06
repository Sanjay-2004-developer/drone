package com.iab.omid.library.vungle.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    private static c f8758c = new c();

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.vungle.adsession.a> f8759a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.vungle.adsession.a> f8760b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f8758c;
    }

    public Collection<com.iab.omid.library.vungle.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f8760b);
    }

    public void a(com.iab.omid.library.vungle.adsession.a aVar) {
        this.f8759a.add(aVar);
    }

    public Collection<com.iab.omid.library.vungle.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f8759a);
    }

    public void b(com.iab.omid.library.vungle.adsession.a aVar) {
        boolean d2 = d();
        this.f8759a.remove(aVar);
        this.f8760b.remove(aVar);
        if (!d2 || d()) {
            return;
        }
        h.c().e();
    }

    public void c(com.iab.omid.library.vungle.adsession.a aVar) {
        boolean d2 = d();
        this.f8760b.add(aVar);
        if (d2) {
            return;
        }
        h.c().d();
    }

    public boolean d() {
        return this.f8760b.size() > 0;
    }
}
