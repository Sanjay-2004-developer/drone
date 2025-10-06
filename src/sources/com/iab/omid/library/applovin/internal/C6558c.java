package com.iab.omid.library.applovin.internal;

import com.iab.omid.library.applovin.adsession.C6548a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.iab.omid.library.applovin.internal.c */
/* loaded from: classes3.dex */
public class C6558c {

    /* renamed from: c */
    private static C6558c f13767c = new C6558c();

    /* renamed from: a */
    private final ArrayList<C6548a> f13768a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C6548a> f13769b = new ArrayList<>();

    private C6558c() {
    }

    /* renamed from: c */
    public static C6558c m19261c() {
        return f13767c;
    }

    /* renamed from: a */
    public Collection<C6548a> m19262a() {
        return Collections.unmodifiableCollection(this.f13769b);
    }

    /* renamed from: a */
    public void m19263a(C6548a c6548a) {
        this.f13768a.add(c6548a);
    }

    /* renamed from: b */
    public Collection<C6548a> m19264b() {
        return Collections.unmodifiableCollection(this.f13768a);
    }

    /* renamed from: b */
    public void m19265b(C6548a c6548a) {
        boolean m19267d = m19267d();
        this.f13768a.remove(c6548a);
        this.f13769b.remove(c6548a);
        if (!m19267d || m19267d()) {
            return;
        }
        C6563h.m19301c().m19305e();
    }

    /* renamed from: c */
    public void m19266c(C6548a c6548a) {
        boolean m19267d = m19267d();
        this.f13769b.add(c6548a);
        if (m19267d) {
            return;
        }
        C6563h.m19301c().m19304d();
    }

    /* renamed from: d */
    public boolean m19267d() {
        return this.f13769b.size() > 0;
    }
}
