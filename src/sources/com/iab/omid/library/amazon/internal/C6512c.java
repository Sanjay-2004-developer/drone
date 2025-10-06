package com.iab.omid.library.amazon.internal;

import com.iab.omid.library.amazon.adsession.C6502a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.iab.omid.library.amazon.internal.c */
/* loaded from: classes3.dex */
public class C6512c {

    /* renamed from: c */
    private static C6512c f13641c = new C6512c();

    /* renamed from: a */
    private final ArrayList<C6502a> f13642a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C6502a> f13643b = new ArrayList<>();

    private C6512c() {
    }

    /* renamed from: c */
    public static C6512c m19026c() {
        return f13641c;
    }

    /* renamed from: a */
    public Collection<C6502a> m19027a() {
        return Collections.unmodifiableCollection(this.f13643b);
    }

    /* renamed from: a */
    public void m19028a(C6502a c6502a) {
        this.f13642a.add(c6502a);
    }

    /* renamed from: b */
    public Collection<C6502a> m19029b() {
        return Collections.unmodifiableCollection(this.f13642a);
    }

    /* renamed from: b */
    public void m19030b(C6502a c6502a) {
        boolean m19032d = m19032d();
        this.f13642a.remove(c6502a);
        this.f13643b.remove(c6502a);
        if (!m19032d || m19032d()) {
            return;
        }
        C6517h.m19067c().m19071e();
    }

    /* renamed from: c */
    public void m19031c(C6502a c6502a) {
        boolean m19032d = m19032d();
        this.f13643b.add(c6502a);
        if (m19032d) {
            return;
        }
        C6517h.m19067c().m19070d();
    }

    /* renamed from: d */
    public boolean m19032d() {
        return this.f13643b.size() > 0;
    }
}
