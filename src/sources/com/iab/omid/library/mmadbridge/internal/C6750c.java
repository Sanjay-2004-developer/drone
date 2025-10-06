package com.iab.omid.library.mmadbridge.internal;

import com.iab.omid.library.mmadbridge.adsession.C6740a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.iab.omid.library.mmadbridge.internal.c */
/* loaded from: classes3.dex */
public class C6750c {

    /* renamed from: c */
    private static C6750c f14325c = new C6750c();

    /* renamed from: a */
    private final ArrayList<C6740a> f14326a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C6740a> f14327b = new ArrayList<>();

    private C6750c() {
    }

    /* renamed from: c */
    public static C6750c m20079c() {
        return f14325c;
    }

    /* renamed from: a */
    public Collection<C6740a> m20080a() {
        return Collections.unmodifiableCollection(this.f14327b);
    }

    /* renamed from: a */
    public void m20081a(C6740a c6740a) {
        this.f14326a.add(c6740a);
    }

    /* renamed from: b */
    public Collection<C6740a> m20082b() {
        return Collections.unmodifiableCollection(this.f14326a);
    }

    /* renamed from: b */
    public void m20083b(C6740a c6740a) {
        boolean m20085d = m20085d();
        this.f14326a.remove(c6740a);
        this.f14327b.remove(c6740a);
        if (!m20085d || m20085d()) {
            return;
        }
        C6755h.m20120c().m20124e();
    }

    /* renamed from: c */
    public void m20084c(C6740a c6740a) {
        boolean m20085d = m20085d();
        this.f14327b.add(c6740a);
        if (m20085d) {
            return;
        }
        C6755h.m20120c().m20123d();
    }

    /* renamed from: d */
    public boolean m20085d() {
        return this.f14327b.size() > 0;
    }
}
