package com.iab.omid.library.ironsrc.walking;

import android.view.View;
import com.iab.omid.library.ironsrc.internal.e;
import com.iab.omid.library.ironsrc.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f8570a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0203a> f8571b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f8572c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet<View> f8573d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    private final HashSet<String> f8574e = new HashSet<>();

    /* renamed from: f, reason: collision with root package name */
    private final HashSet<String> f8575f = new HashSet<>();

    /* renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f8576g = new HashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f8577h = new WeakHashMap();

    /* renamed from: i, reason: collision with root package name */
    private boolean f8578i;

    /* renamed from: com.iab.omid.library.ironsrc.walking.a$a, reason: collision with other inner class name */
    public static class C0203a {

        /* renamed from: a, reason: collision with root package name */
        private final e f8579a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f8580b = new ArrayList<>();

        public C0203a(e eVar, String str) {
            this.f8579a = eVar;
            a(str);
        }

        public e a() {
            return this.f8579a;
        }

        public void a(String str) {
            this.f8580b.add(str);
        }

        public ArrayList<String> b() {
            return this.f8580b;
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
        this.f8573d.addAll(hashSet);
        return null;
    }

    private void a(com.iab.omid.library.ironsrc.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.ironsrc.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0203a c0203a = this.f8571b.get(view);
        if (c0203a != null) {
            c0203a.a(aVar.getAdSessionId());
        } else {
            this.f8571b.put(view, new C0203a(eVar, aVar.getAdSessionId()));
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f8577h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f8577h.containsKey(view)) {
            return this.f8577h.get(view);
        }
        Map<View, Boolean> map = this.f8577h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f8572c.get(str);
    }

    public void a() {
        this.f8570a.clear();
        this.f8571b.clear();
        this.f8572c.clear();
        this.f8573d.clear();
        this.f8574e.clear();
        this.f8575f.clear();
        this.f8576g.clear();
        this.f8578i = false;
    }

    public String b(String str) {
        return this.f8576g.get(str);
    }

    public HashSet<String> b() {
        return this.f8575f;
    }

    public C0203a c(View view) {
        C0203a c0203a = this.f8571b.get(view);
        if (c0203a != null) {
            this.f8571b.remove(view);
        }
        return c0203a;
    }

    public HashSet<String> c() {
        return this.f8574e;
    }

    public String d(View view) {
        if (this.f8570a.size() == 0) {
            return null;
        }
        String str = this.f8570a.get(view);
        if (str != null) {
            this.f8570a.remove(view);
        }
        return str;
    }

    public void d() {
        this.f8578i = true;
    }

    public c e(View view) {
        return this.f8573d.contains(view) ? c.PARENT_VIEW : this.f8578i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.ironsrc.internal.c c2 = com.iab.omid.library.ironsrc.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.ironsrc.adsession.a aVar : c2.a()) {
                View c3 = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (c3 != null) {
                        String a2 = a(c3);
                        if (a2 == null) {
                            this.f8574e.add(adSessionId);
                            this.f8570a.put(c3, adSessionId);
                            a(aVar);
                        } else if (a2 != "noWindowFocus") {
                            this.f8575f.add(adSessionId);
                            this.f8572c.put(adSessionId, c3);
                            this.f8576g.put(adSessionId, a2);
                        }
                    } else {
                        this.f8575f.add(adSessionId);
                        this.f8576g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public boolean f(View view) {
        if (!this.f8577h.containsKey(view)) {
            return true;
        }
        this.f8577h.put(view, Boolean.TRUE);
        return false;
    }
}
