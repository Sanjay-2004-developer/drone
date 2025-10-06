package com.iab.omid.library.adcolony.walking;

import android.view.View;
import com.iab.omid.library.adcolony.d.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f7886a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0187a> f7887b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f7888c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet<View> f7889d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    private final HashSet<String> f7890e = new HashSet<>();

    /* renamed from: f, reason: collision with root package name */
    private final HashSet<String> f7891f = new HashSet<>();

    /* renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f7892g = new HashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f7893h = new WeakHashMap();

    /* renamed from: i, reason: collision with root package name */
    private boolean f7894i;

    /* renamed from: com.iab.omid.library.adcolony.walking.a$a, reason: collision with other inner class name */
    public static class C0187a {

        /* renamed from: a, reason: collision with root package name */
        private final com.iab.omid.library.adcolony.b.c f7898a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f7899b = new ArrayList<>();

        public C0187a(com.iab.omid.library.adcolony.b.c cVar, String str) {
            this.f7898a = cVar;
            a(str);
        }

        public com.iab.omid.library.adcolony.b.c a() {
            return this.f7898a;
        }

        public void a(String str) {
            this.f7899b.add(str);
        }

        public ArrayList<String> b() {
            return this.f7899b;
        }
    }

    private void a(com.iab.omid.library.adcolony.adsession.a aVar) {
        Iterator<com.iab.omid.library.adcolony.b.c> it = aVar.a().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(com.iab.omid.library.adcolony.b.c cVar, com.iab.omid.library.adcolony.adsession.a aVar) {
        View view = cVar.a().get();
        if (view == null) {
            return;
        }
        C0187a c0187a = this.f7887b.get(view);
        if (c0187a != null) {
            c0187a.a(aVar.getAdSessionId());
        } else {
            this.f7887b.put(view, new C0187a(cVar, aVar.getAdSessionId()));
        }
    }

    private String e(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (f(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String e2 = f.e(view);
            if (e2 != null) {
                return e2;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f7889d.addAll(hashSet);
        return null;
    }

    private Boolean f(View view) {
        if (view.hasWindowFocus()) {
            this.f7893h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f7893h.containsKey(view)) {
            return this.f7893h.get(view);
        }
        Map<View, Boolean> map = this.f7893h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String a(View view) {
        if (this.f7886a.size() == 0) {
            return null;
        }
        String str = this.f7886a.get(view);
        if (str != null) {
            this.f7886a.remove(view);
        }
        return str;
    }

    public String a(String str) {
        return this.f7892g.get(str);
    }

    public HashSet<String> a() {
        return this.f7890e;
    }

    public View b(String str) {
        return this.f7888c.get(str);
    }

    public C0187a b(View view) {
        C0187a c0187a = this.f7887b.get(view);
        if (c0187a != null) {
            this.f7887b.remove(view);
        }
        return c0187a;
    }

    public HashSet<String> b() {
        return this.f7891f;
    }

    public c c(View view) {
        return this.f7889d.contains(view) ? c.PARENT_VIEW : this.f7894i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void c() {
        com.iab.omid.library.adcolony.b.a a2 = com.iab.omid.library.adcolony.b.a.a();
        if (a2 != null) {
            for (com.iab.omid.library.adcolony.adsession.a aVar : a2.c()) {
                View e2 = aVar.e();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (e2 != null) {
                        String e3 = e(e2);
                        if (e3 == null) {
                            this.f7890e.add(adSessionId);
                            this.f7886a.put(e2, adSessionId);
                            a(aVar);
                        } else if (e3 != "noWindowFocus") {
                            this.f7891f.add(adSessionId);
                            this.f7888c.put(adSessionId, e2);
                            this.f7892g.put(adSessionId, e3);
                        }
                    } else {
                        this.f7891f.add(adSessionId);
                        this.f7892g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public void d() {
        this.f7886a.clear();
        this.f7887b.clear();
        this.f7888c.clear();
        this.f7889d.clear();
        this.f7890e.clear();
        this.f7891f.clear();
        this.f7892g.clear();
        this.f7894i = false;
    }

    public boolean d(View view) {
        if (!this.f7893h.containsKey(view)) {
            return true;
        }
        this.f7893h.put(view, Boolean.TRUE);
        return false;
    }

    public void e() {
        this.f7894i = true;
    }
}
