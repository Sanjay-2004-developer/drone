package com.iab.omid.library.adcolony.p288b;

import com.iab.omid.library.adcolony.adsession.C6465a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.iab.omid.library.adcolony.b.a */
/* loaded from: classes3.dex */
public class C6467a {

    /* renamed from: a */
    private static C6467a f13510a = new C6467a();

    /* renamed from: b */
    private final ArrayList<C6465a> f13511b = new ArrayList<>();

    /* renamed from: c */
    private final ArrayList<C6465a> f13512c = new ArrayList<>();

    private C6467a() {
    }

    /* renamed from: a */
    public static C6467a m18795a() {
        return f13510a;
    }

    /* renamed from: a */
    public void m18796a(C6465a c6465a) {
        this.f13511b.add(c6465a);
    }

    /* renamed from: b */
    public Collection<C6465a> m18797b() {
        return Collections.unmodifiableCollection(this.f13511b);
    }

    /* renamed from: b */
    public void m18798b(C6465a c6465a) {
        boolean m18801d = m18801d();
        this.f13512c.add(c6465a);
        if (m18801d) {
            return;
        }
        C6472f.m18835a().m18838b();
    }

    /* renamed from: c */
    public Collection<C6465a> m18799c() {
        return Collections.unmodifiableCollection(this.f13512c);
    }

    /* renamed from: c */
    public void m18800c(C6465a c6465a) {
        boolean m18801d = m18801d();
        this.f13511b.remove(c6465a);
        this.f13512c.remove(c6465a);
        if (!m18801d || m18801d()) {
            return;
        }
        C6472f.m18835a().m18839c();
    }

    /* renamed from: d */
    public boolean m18801d() {
        return this.f13512c.size() > 0;
    }
}
