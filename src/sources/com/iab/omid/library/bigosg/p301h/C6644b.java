package com.iab.omid.library.bigosg.p301h;

import android.view.View;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p296c.C6619c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: com.iab.omid.library.bigosg.h.b */
/* loaded from: classes3.dex */
public final class C6644b {

    /* renamed from: a */
    final HashMap<View, String> f14021a = new HashMap<>();

    /* renamed from: b */
    final HashMap<View, a> f14022b = new HashMap<>();

    /* renamed from: c */
    final HashMap<String, View> f14023c = new HashMap<>();

    /* renamed from: d */
    final HashSet<View> f14024d = new HashSet<>();

    /* renamed from: e */
    final HashSet<String> f14025e = new HashSet<>();

    /* renamed from: f */
    final HashSet<String> f14026f = new HashSet<>();

    /* renamed from: g */
    final HashMap<String, String> f14027g = new HashMap<>();

    /* renamed from: h */
    boolean f14028h;

    /* renamed from: com.iab.omid.library.bigosg.h.b$a */
    public static class a {

        /* renamed from: a */
        public final C6619c f14029a;

        /* renamed from: b */
        public final ArrayList<String> f14030b = new ArrayList<>();

        public a(C6619c c6619c, String str) {
            this.f14029a = c6619c;
            m19557a(str);
        }

        /* renamed from: a */
        public final void m19557a(String str) {
            this.f14030b.add(str);
        }
    }

    /* renamed from: a */
    final void m19556a(C6615l c6615l) {
        for (C6619c c6619c : c6615l.f13934b) {
            View view = (View) c6619c.f13960a.get();
            if (view != null) {
                a aVar = this.f14022b.get(view);
                if (aVar != null) {
                    aVar.m19557a(c6615l.f13938f);
                } else {
                    this.f14022b.put(view, new a(c6619c, c6615l.f13938f));
                }
            }
        }
    }
}
