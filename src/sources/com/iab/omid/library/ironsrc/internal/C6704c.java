package com.iab.omid.library.ironsrc.internal;

import com.iab.omid.library.ironsrc.adsession.C6694a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.iab.omid.library.ironsrc.internal.c */
/* loaded from: classes3.dex */
public class C6704c {

    /* renamed from: c */
    private static C6704c f14200c = new C6704c();

    /* renamed from: a */
    private final ArrayList<C6694a> f14201a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C6694a> f14202b = new ArrayList<>();

    private C6704c() {
    }

    /* renamed from: c */
    public static C6704c m19844c() {
        return f14200c;
    }

    /* renamed from: a */
    public Collection<C6694a> m19845a() {
        return Collections.unmodifiableCollection(this.f14202b);
    }

    /* renamed from: a */
    public void m19846a(C6694a c6694a) {
        this.f14201a.add(c6694a);
    }

    /* renamed from: b */
    public Collection<C6694a> m19847b() {
        return Collections.unmodifiableCollection(this.f14201a);
    }

    /* renamed from: b */
    public void m19848b(C6694a c6694a) {
        boolean m19850d = m19850d();
        this.f14201a.remove(c6694a);
        this.f14202b.remove(c6694a);
        if (!m19850d || m19850d()) {
            return;
        }
        C6709h.m19885c().m19889e();
    }

    /* renamed from: c */
    public void m19849c(C6694a c6694a) {
        boolean m19850d = m19850d();
        this.f14202b.add(c6694a);
        if (m19850d) {
            return;
        }
        C6709h.m19885c().m19888d();
    }

    /* renamed from: d */
    public boolean m19850d() {
        return this.f14202b.size() > 0;
    }
}
