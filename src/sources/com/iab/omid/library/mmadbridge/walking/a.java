package com.iab.omid.library.mmadbridge.walking;

import android.view.View;
import com.iab.omid.library.mmadbridge.internal.e;
import com.iab.omid.library.mmadbridge.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f8695a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0206a> f8696b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f8697c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet<View> f8698d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    private final HashSet<String> f8699e = new HashSet<>();

    /* renamed from: f, reason: collision with root package name */
    private final HashSet<String> f8700f = new HashSet<>();

    /* renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f8701g = new HashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f8702h = new WeakHashMap();

    /* renamed from: i, reason: collision with root package name */
    private boolean f8703i;

    /* renamed from: com.iab.omid.library.mmadbridge.walking.a$a, reason: collision with other inner class name */
    public static class C0206a {

        /* renamed from: a, reason: collision with root package name */
        private final e f8704a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f8705b = new ArrayList<>();

        public C0206a(e eVar, String str) {
            this.f8704a = eVar;
            a(str);
        }

        public e a() {
            return this.f8704a;
        }

        public void a(String str) {
            this.f8705b.add(str);
        }

        public ArrayList<String> b() {
            return this.f8705b;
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
        this.f8698d.addAll(hashSet);
        return null;
    }

    private void a(com.iab.omid.library.mmadbridge.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.mmadbridge.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0206a c0206a = this.f8696b.get(view);
        if (c0206a != null) {
            c0206a.a(aVar.getAdSessionId());
        } else {
            this.f8696b.put(view, new C0206a(eVar, aVar.getAdSessionId()));
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f8702h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f8702h.containsKey(view)) {
            return this.f8702h.get(view);
        }
        Map<View, Boolean> map = this.f8702h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f8697c.get(str);
    }

    public void a() {
        this.f8695a.clear();
        this.f8696b.clear();
        this.f8697c.clear();
        this.f8698d.clear();
        this.f8699e.clear();
        this.f8700f.clear();
        this.f8701g.clear();
        this.f8703i = false;
    }

    public String b(String str) {
        return this.f8701g.get(str);
    }

    public HashSet<String> b() {
        return this.f8700f;
    }

    public C0206a c(View view) {
        C0206a c0206a = this.f8696b.get(view);
        if (c0206a != null) {
            this.f8696b.remove(view);
        }
        return c0206a;
    }

    public HashSet<String> c() {
        return this.f8699e;
    }

    public String d(View view) {
        if (this.f8695a.size() == 0) {
            return null;
        }
        String str = this.f8695a.get(view);
        if (str != null) {
            this.f8695a.remove(view);
        }
        return str;
    }

    public void d() {
        this.f8703i = true;
    }

    public c e(View view) {
        return this.f8698d.contains(view) ? c.PARENT_VIEW : this.f8703i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.mmadbridge.internal.c c2 = com.iab.omid.library.mmadbridge.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.mmadbridge.adsession.a aVar : c2.a()) {
                View c3 = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (c3 != null) {
                        String a2 = a(c3);
                        if (a2 == null) {
                            this.f8699e.add(adSessionId);
                            this.f8695a.put(c3, adSessionId);
                            a(aVar);
                        } else if (a2 != "noWindowFocus") {
                            this.f8700f.add(adSessionId);
                            this.f8697c.put(adSessionId, c3);
                            this.f8701g.put(adSessionId, a2);
                        }
                    } else {
                        this.f8700f.add(adSessionId);
                        this.f8701g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public boolean f(View view) {
        if (!this.f8702h.containsKey(view)) {
            return true;
        }
        this.f8702h.put(view, Boolean.TRUE);
        return false;
    }
}
