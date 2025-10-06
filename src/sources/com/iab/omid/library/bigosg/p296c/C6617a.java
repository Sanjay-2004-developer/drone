package com.iab.omid.library.bigosg.p296c;

import com.iab.omid.library.bigosg.p294b.C6615l;
import java.util.ArrayList;

/* renamed from: com.iab.omid.library.bigosg.c.a */
/* loaded from: classes3.dex */
public final class C6617a {

    /* renamed from: c */
    private static C6617a f13950c = new C6617a();

    /* renamed from: a */
    public final ArrayList<C6615l> f13951a = new ArrayList<>();

    /* renamed from: b */
    public final ArrayList<C6615l> f13952b = new ArrayList<>();

    private C6617a() {
    }

    /* renamed from: a */
    public static C6617a m19483a() {
        return f13950c;
    }

    /* renamed from: a */
    public final void m19484a(C6615l c6615l) {
        boolean m19485b = m19485b();
        this.f13952b.add(c6615l);
        if (m19485b) {
            return;
        }
        C6622f.m19502a().m19503b();
    }

    /* renamed from: b */
    public final boolean m19485b() {
        return this.f13952b.size() > 0;
    }
}
