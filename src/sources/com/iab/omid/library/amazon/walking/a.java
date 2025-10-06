package com.iab.omid.library.amazon.walking;

import android.view.View;
import com.iab.omid.library.amazon.internal.e;
import com.iab.omid.library.amazon.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f8012a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0190a> f8013b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f8014c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet<View> f8015d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    private final HashSet<String> f8016e = new HashSet<>();

    /* renamed from: f, reason: collision with root package name */
    private final HashSet<String> f8017f = new HashSet<>();

    /* renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f8018g = new HashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f8019h = new WeakHashMap();

    /* renamed from: i, reason: collision with root package name */
    private boolean f8020i;

    /* renamed from: com.iab.omid.library.amazon.walking.a$a, reason: collision with other inner class name */
    public static class C0190a {

        /* renamed from: a, reason: collision with root package name */
        private final e f8021a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f8022b = new ArrayList<>();

        public C0190a(e eVar, String str) {
            this.f8021a = eVar;
            a(str);
        }

        public e a() {
            return this.f8021a;
        }

        public void a(String str) {
            this.f8022b.add(str);
        }

        public ArrayList<String> b() {
            return this.f8022b;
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
        this.f8015d.addAll(hashSet);
        return null;
    }

    private void a(com.iab.omid.library.amazon.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.amazon.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0190a c0190a = this.f8013b.get(view);
        if (c0190a != null) {
            c0190a.a(aVar.getAdSessionId());
        } else {
            this.f8013b.put(view, new C0190a(eVar, aVar.getAdSessionId()));
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f8019h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f8019h.containsKey(view)) {
            return this.f8019h.get(view);
        }
        Map<View, Boolean> map = this.f8019h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f8014c.get(str);
    }

    public void a() {
        this.f8012a.clear();
        this.f8013b.clear();
        this.f8014c.clear();
        this.f8015d.clear();
        this.f8016e.clear();
        this.f8017f.clear();
        this.f8018g.clear();
        this.f8020i = false;
    }

    public String b(String str) {
        return this.f8018g.get(str);
    }

    public HashSet<String> b() {
        return this.f8017f;
    }

    public C0190a c(View view) {
        C0190a c0190a = this.f8013b.get(view);
        if (c0190a != null) {
            this.f8013b.remove(view);
        }
        return c0190a;
    }

    public HashSet<String> c() {
        return this.f8016e;
    }

    public String d(View view) {
        if (this.f8012a.size() == 0) {
            return null;
        }
        String str = this.f8012a.get(view);
        if (str != null) {
            this.f8012a.remove(view);
        }
        return str;
    }

    public void d() {
        this.f8020i = true;
    }

    public c e(View view) {
        return this.f8015d.contains(view) ? c.PARENT_VIEW : this.f8020i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.amazon.internal.c c2 = com.iab.omid.library.amazon.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.amazon.adsession.a aVar : c2.a()) {
                View c3 = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (c3 != null) {
                        String a2 = a(c3);
                        if (a2 == null) {
                            this.f8016e.add(adSessionId);
                            this.f8012a.put(c3, adSessionId);
                            a(aVar);
                        } else if (a2 != "noWindowFocus") {
                            this.f8017f.add(adSessionId);
                            this.f8014c.put(adSessionId, c3);
                            this.f8018g.put(adSessionId, a2);
                        }
                    } else {
                        this.f8017f.add(adSessionId);
                        this.f8018g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public boolean f(View view) {
        if (!this.f8019h.containsKey(view)) {
            return true;
        }
        this.f8019h.put(view, Boolean.TRUE);
        return false;
    }
}
