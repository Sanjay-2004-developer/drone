package com.iab.omid.library.bigosg.h;

import android.view.View;
import com.iab.omid.library.bigosg.b.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    final HashMap<View, String> f8329a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    final HashMap<View, a> f8330b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    final HashMap<String, View> f8331c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    final HashSet<View> f8332d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    final HashSet<String> f8333e = new HashSet<>();

    /* renamed from: f, reason: collision with root package name */
    final HashSet<String> f8334f = new HashSet<>();

    /* renamed from: g, reason: collision with root package name */
    final HashMap<String, String> f8335g = new HashMap<>();

    /* renamed from: h, reason: collision with root package name */
    boolean f8336h;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final com.iab.omid.library.bigosg.c.c f8337a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<String> f8338b = new ArrayList<>();

        public a(com.iab.omid.library.bigosg.c.c cVar, String str) {
            this.f8337a = cVar;
            a(str);
        }

        public final void a(String str) {
            this.f8338b.add(str);
        }
    }

    final void a(l lVar) {
        for (com.iab.omid.library.bigosg.c.c cVar : lVar.f8242b) {
            View view = (View) cVar.f8268a.get();
            if (view != null) {
                a aVar = this.f8330b.get(view);
                if (aVar != null) {
                    aVar.a(lVar.f8246f);
                } else {
                    this.f8330b.put(view, new a(cVar, lVar.f8246f));
                }
            }
        }
    }
}
