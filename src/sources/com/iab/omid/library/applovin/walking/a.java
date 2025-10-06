package com.iab.omid.library.applovin.walking;

import android.view.View;
import com.iab.omid.library.applovin.internal.e;
import com.iab.omid.library.applovin.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f8140a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0194a> f8141b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f8142c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet<View> f8143d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    private final HashSet<String> f8144e = new HashSet<>();

    /* renamed from: f, reason: collision with root package name */
    private final HashSet<String> f8145f = new HashSet<>();

    /* renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f8146g = new HashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f8147h = new WeakHashMap();

    /* renamed from: i, reason: collision with root package name */
    private boolean f8148i;

    /* renamed from: com.iab.omid.library.applovin.walking.a$a, reason: collision with other inner class name */
    public static class C0194a {

        /* renamed from: a, reason: collision with root package name */
        private final e f8149a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f8150b = new ArrayList<>();

        public C0194a(e eVar, String str) {
            this.f8149a = eVar;
            a(str);
        }

        public e a() {
            return this.f8149a;
        }

        public void a(String str) {
            this.f8150b.add(str);
        }

        public ArrayList<String> b() {
            return this.f8150b;
        }
    }

    private String a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String a2 = h.a(view);
            if (a2 != null) {
                return a2;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f8143d.addAll(hashSet);
        return null;
    }

    private void a(com.iab.omid.library.applovin.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.applovin.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0194a c0194a = this.f8141b.get(view);
        if (c0194a != null) {
            c0194a.a(aVar.getAdSessionId());
        } else {
            this.f8141b.put(view, new C0194a(eVar, aVar.getAdSessionId()));
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f8147h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f8147h.containsKey(view)) {
            return this.f8147h.get(view);
        }
        Map<View, Boolean> map = this.f8147h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f8142c.get(str);
    }

    public void a() {
        this.f8140a.clear();
        this.f8141b.clear();
        this.f8142c.clear();
        this.f8143d.clear();
        this.f8144e.clear();
        this.f8145f.clear();
        this.f8146g.clear();
        this.f8148i = false;
    }

    public String b(String str) {
        return this.f8146g.get(str);
    }

    public HashSet<String> b() {
        return this.f8145f;
    }

    public C0194a c(View view) {
        C0194a c0194a = this.f8141b.get(view);
        if (c0194a != null) {
            this.f8141b.remove(view);
        }
        return c0194a;
    }

    public HashSet<String> c() {
        return this.f8144e;
    }

    public String d(View view) {
        if (this.f8140a.size() == 0) {
            return null;
        }
        String str = this.f8140a.get(view);
        if (str != null) {
            this.f8140a.remove(view);
        }
        return str;
    }

    public void d() {
        this.f8148i = true;
    }

    public c e(View view) {
        return this.f8143d.contains(view) ? c.PARENT_VIEW : this.f8148i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.applovin.internal.c c2 = com.iab.omid.library.applovin.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.applovin.adsession.a aVar : c2.a()) {
                View c3 = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (c3 != null) {
                        String a2 = a(c3);
                        if (a2 == null) {
                            this.f8144e.add(adSessionId);
                            this.f8140a.put(c3, adSessionId);
                            a(aVar);
                        } else if (a2 != "noWindowFocus") {
                            this.f8145f.add(adSessionId);
                            this.f8142c.put(adSessionId, c3);
                            this.f8146g.put(adSessionId, a2);
                        }
                    } else {
                        this.f8145f.add(adSessionId);
                        this.f8146g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public boolean f(View view) {
        if (!this.f8147h.containsKey(view)) {
            return true;
        }
        this.f8147h.put(view, Boolean.TRUE);
        return false;
    }
}
