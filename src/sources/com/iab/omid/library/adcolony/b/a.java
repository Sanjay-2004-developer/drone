package com.iab.omid.library.adcolony.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static a f7818a = new a();

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.adcolony.adsession.a> f7819b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.adcolony.adsession.a> f7820c = new ArrayList<>();

    private a() {
    }

    public static a a() {
        return f7818a;
    }

    public void a(com.iab.omid.library.adcolony.adsession.a aVar) {
        this.f7819b.add(aVar);
    }

    public Collection<com.iab.omid.library.adcolony.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f7819b);
    }

    public void b(com.iab.omid.library.adcolony.adsession.a aVar) {
        boolean d2 = d();
        this.f7820c.add(aVar);
        if (d2) {
            return;
        }
        f.a().b();
    }

    public Collection<com.iab.omid.library.adcolony.adsession.a> c() {
        return Collections.unmodifiableCollection(this.f7820c);
    }

    public void c(com.iab.omid.library.adcolony.adsession.a aVar) {
        boolean d2 = d();
        this.f7819b.remove(aVar);
        this.f7820c.remove(aVar);
        if (!d2 || d()) {
            return;
        }
        f.a().c();
    }

    public boolean d() {
        return this.f7820c.size() > 0;
    }
}
