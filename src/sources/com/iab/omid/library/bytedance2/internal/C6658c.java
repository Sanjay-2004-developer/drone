package com.iab.omid.library.bytedance2.internal;

import com.iab.omid.library.bytedance2.adsession.C6648a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.iab.omid.library.bytedance2.internal.c */
/* loaded from: classes3.dex */
public class C6658c {

    /* renamed from: c */
    private static C6658c f14074c = new C6658c();

    /* renamed from: a */
    private final ArrayList<C6648a> f14075a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C6648a> f14076b = new ArrayList<>();

    private C6658c() {
    }

    /* renamed from: c */
    public static C6658c m19609c() {
        return f14074c;
    }

    /* renamed from: a */
    public Collection<C6648a> m19610a() {
        return Collections.unmodifiableCollection(this.f14076b);
    }

    /* renamed from: a */
    public void m19611a(C6648a c6648a) {
        this.f14075a.add(c6648a);
    }

    /* renamed from: b */
    public Collection<C6648a> m19612b() {
        return Collections.unmodifiableCollection(this.f14075a);
    }

    /* renamed from: b */
    public void m19613b(C6648a c6648a) {
        boolean m19615d = m19615d();
        this.f14075a.remove(c6648a);
        this.f14076b.remove(c6648a);
        if (!m19615d || m19615d()) {
            return;
        }
        C6663h.m19650c().m19654e();
    }

    /* renamed from: c */
    public void m19614c(C6648a c6648a) {
        boolean m19615d = m19615d();
        this.f14076b.add(c6648a);
        if (m19615d) {
            return;
        }
        C6663h.m19650c().m19653d();
    }

    /* renamed from: d */
    public boolean m19615d() {
        return this.f14076b.size() > 0;
    }
}
