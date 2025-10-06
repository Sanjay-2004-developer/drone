package com.iab.omid.library.vungle.walking;

import android.view.View;
import com.iab.omid.library.vungle.internal.e;
import com.iab.omid.library.vungle.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f8823a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0210a> f8824b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f8825c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet<View> f8826d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    private final HashSet<String> f8827e = new HashSet<>();

    /* renamed from: f, reason: collision with root package name */
    private final HashSet<String> f8828f = new HashSet<>();

    /* renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f8829g = new HashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f8830h = new WeakHashMap();

    /* renamed from: i, reason: collision with root package name */
    private boolean f8831i;

    /* renamed from: com.iab.omid.library.vungle.walking.a$a, reason: collision with other inner class name */
    public static class C0210a {

        /* renamed from: a, reason: collision with root package name */
        private final e f8832a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f8833b = new ArrayList<>();

        public C0210a(e eVar, String str) {
            this.f8832a = eVar;
            a(str);
        }

        public e a() {
            return this.f8832a;
        }

        public void a(String str) {
            this.f8833b.add(str);
        }

        public ArrayList<String> b() {
            return this.f8833b;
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
        this.f8826d.addAll(hashSet);
        return null;
    }

    private void a(com.iab.omid.library.vungle.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.vungle.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0210a c0210a = this.f8824b.get(view);
        if (c0210a != null) {
            c0210a.a(aVar.getAdSessionId());
        } else {
            this.f8824b.put(view, new C0210a(eVar, aVar.getAdSessionId()));
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f8830h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f8830h.containsKey(view)) {
            return this.f8830h.get(view);
        }
        Map<View, Boolean> map = this.f8830h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f8825c.get(str);
    }

    public void a() {
        this.f8823a.clear();
        this.f8824b.clear();
        this.f8825c.clear();
        this.f8826d.clear();
        this.f8827e.clear();
        this.f8828f.clear();
        this.f8829g.clear();
        this.f8831i = false;
    }

    public String b(String str) {
        return this.f8829g.get(str);
    }

    public HashSet<String> b() {
        return this.f8828f;
    }

    public C0210a c(View view) {
        C0210a c0210a = this.f8824b.get(view);
        if (c0210a != null) {
            this.f8824b.remove(view);
        }
        return c0210a;
    }

    public HashSet<String> c() {
        return this.f8827e;
    }

    public String d(View view) {
        if (this.f8823a.size() == 0) {
            return null;
        }
        String str = this.f8823a.get(view);
        if (str != null) {
            this.f8823a.remove(view);
        }
        return str;
    }

    public void d() {
        this.f8831i = true;
    }

    public c e(View view) {
        return this.f8826d.contains(view) ? c.PARENT_VIEW : this.f8831i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.vungle.internal.c c2 = com.iab.omid.library.vungle.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.vungle.adsession.a aVar : c2.a()) {
                View c3 = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (c3 != null) {
                        String a2 = a(c3);
                        if (a2 == null) {
                            this.f8827e.add(adSessionId);
                            this.f8823a.put(c3, adSessionId);
                            a(aVar);
                        } else if (a2 != "noWindowFocus") {
                            this.f8828f.add(adSessionId);
                            this.f8825c.put(adSessionId, c3);
                            this.f8829g.put(adSessionId, a2);
                        }
                    } else {
                        this.f8828f.add(adSessionId);
                        this.f8829g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public boolean f(View view) {
        if (!this.f8830h.containsKey(view)) {
            return true;
        }
        this.f8830h.put(view, Boolean.TRUE);
        return false;
    }
}
