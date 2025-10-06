package com.iab.omid.library.bytedance2.walking;

import android.view.View;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f8445a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0200a> f8446b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f8447c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final HashSet<View> f8448d = new HashSet<>();

    /* renamed from: e, reason: collision with root package name */
    private final HashSet<String> f8449e = new HashSet<>();

    /* renamed from: f, reason: collision with root package name */
    private final HashSet<String> f8450f = new HashSet<>();

    /* renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f8451g = new HashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f8452h = new WeakHashMap();

    /* renamed from: i, reason: collision with root package name */
    private boolean f8453i;

    /* renamed from: com.iab.omid.library.bytedance2.walking.a$a, reason: collision with other inner class name */
    public static class C0200a {

        /* renamed from: a, reason: collision with root package name */
        private final e f8454a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f8455b = new ArrayList<>();

        public C0200a(e eVar, String str) {
            this.f8454a = eVar;
            a(str);
        }

        public e a() {
            return this.f8454a;
        }

        public void a(String str) {
            this.f8455b.add(str);
        }

        public ArrayList<String> b() {
            return this.f8455b;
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
        this.f8448d.addAll(hashSet);
        return null;
    }

    private void a(com.iab.omid.library.bytedance2.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.bytedance2.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0200a c0200a = this.f8446b.get(view);
        if (c0200a != null) {
            c0200a.a(aVar.getAdSessionId());
        } else {
            this.f8446b.put(view, new C0200a(eVar, aVar.getAdSessionId()));
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f8452h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f8452h.containsKey(view)) {
            return this.f8452h.get(view);
        }
        Map<View, Boolean> map = this.f8452h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f8447c.get(str);
    }

    public void a() {
        this.f8445a.clear();
        this.f8446b.clear();
        this.f8447c.clear();
        this.f8448d.clear();
        this.f8449e.clear();
        this.f8450f.clear();
        this.f8451g.clear();
        this.f8453i = false;
    }

    public String b(String str) {
        return this.f8451g.get(str);
    }

    public HashSet<String> b() {
        return this.f8450f;
    }

    public C0200a c(View view) {
        C0200a c0200a = this.f8446b.get(view);
        if (c0200a != null) {
            this.f8446b.remove(view);
        }
        return c0200a;
    }

    public HashSet<String> c() {
        return this.f8449e;
    }

    public String d(View view) {
        if (this.f8445a.size() == 0) {
            return null;
        }
        String str = this.f8445a.get(view);
        if (str != null) {
            this.f8445a.remove(view);
        }
        return str;
    }

    public void d() {
        this.f8453i = true;
    }

    public c e(View view) {
        return this.f8448d.contains(view) ? c.PARENT_VIEW : this.f8453i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.bytedance2.internal.c c2 = com.iab.omid.library.bytedance2.internal.c.c();
        if (c2 != null) {
            for (com.iab.omid.library.bytedance2.adsession.a aVar : c2.a()) {
                View c3 = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (c3 != null) {
                        String a2 = a(c3);
                        if (a2 == null) {
                            this.f8449e.add(adSessionId);
                            this.f8445a.put(c3, adSessionId);
                            a(aVar);
                        } else if (a2 != "noWindowFocus") {
                            this.f8450f.add(adSessionId);
                            this.f8447c.put(adSessionId, c3);
                            this.f8451g.put(adSessionId, a2);
                        }
                    } else {
                        this.f8450f.add(adSessionId);
                        this.f8451g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public boolean f(View view) {
        if (!this.f8452h.containsKey(view)) {
            return true;
        }
        this.f8452h.put(view, Boolean.TRUE);
        return false;
    }
}
