package com.iab.omid.library.mmadbridge.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    private static c f8633c = new c();

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.mmadbridge.adsession.a> f8634a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.mmadbridge.adsession.a> f8635b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f8633c;
    }

    public Collection<com.iab.omid.library.mmadbridge.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f8635b);
    }

    public void a(com.iab.omid.library.mmadbridge.adsession.a aVar) {
        this.f8634a.add(aVar);
    }

    public Collection<com.iab.omid.library.mmadbridge.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f8634a);
    }

    public void b(com.iab.omid.library.mmadbridge.adsession.a aVar) {
        boolean d2 = d();
        this.f8634a.remove(aVar);
        this.f8635b.remove(aVar);
        if (!d2 || d()) {
            return;
        }
        h.c().e();
    }

    public void c(com.iab.omid.library.mmadbridge.adsession.a aVar) {
        boolean d2 = d();
        this.f8635b.add(aVar);
        if (d2) {
            return;
        }
        h.c().d();
    }

    public boolean d() {
        return this.f8635b.size() > 0;
    }
}
