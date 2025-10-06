package com.iab.omid.library.vungle.internal;

import com.iab.omid.library.vungle.adsession.C6786a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.iab.omid.library.vungle.internal.c */
/* loaded from: classes3.dex */
public class C6796c {

    /* renamed from: c */
    private static C6796c f14450c = new C6796c();

    /* renamed from: a */
    private final ArrayList<C6786a> f14451a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C6786a> f14452b = new ArrayList<>();

    private C6796c() {
    }

    /* renamed from: c */
    public static C6796c m20314c() {
        return f14450c;
    }

    /* renamed from: a */
    public Collection<C6786a> m20315a() {
        return Collections.unmodifiableCollection(this.f14452b);
    }

    /* renamed from: a */
    public void m20316a(C6786a c6786a) {
        this.f14451a.add(c6786a);
    }

    /* renamed from: b */
    public Collection<C6786a> m20317b() {
        return Collections.unmodifiableCollection(this.f14451a);
    }

    /* renamed from: b */
    public void m20318b(C6786a c6786a) {
        boolean m20320d = m20320d();
        this.f14451a.remove(c6786a);
        this.f14452b.remove(c6786a);
        if (!m20320d || m20320d()) {
            return;
        }
        C6801h.m20355c().m20359e();
    }

    /* renamed from: c */
    public void m20319c(C6786a c6786a) {
        boolean m20320d = m20320d();
        this.f14452b.add(c6786a);
        if (m20320d) {
            return;
        }
        C6801h.m20355c().m20358d();
    }

    /* renamed from: d */
    public boolean m20320d() {
        return this.f14452b.size() > 0;
    }
}
