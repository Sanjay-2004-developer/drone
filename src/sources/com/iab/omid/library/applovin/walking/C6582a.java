package com.iab.omid.library.applovin.walking;

import android.view.View;
import com.iab.omid.library.applovin.adsession.C6548a;
import com.iab.omid.library.applovin.internal.C6558c;
import com.iab.omid.library.applovin.internal.C6560e;
import com.iab.omid.library.applovin.utils.C6578h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.iab.omid.library.applovin.walking.a */
/* loaded from: classes3.dex */
public class C6582a {

    /* renamed from: a */
    private final HashMap<View, String> f13832a = new HashMap<>();

    /* renamed from: b */
    private final HashMap<View, a> f13833b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, View> f13834c = new HashMap<>();

    /* renamed from: d */
    private final HashSet<View> f13835d = new HashSet<>();

    /* renamed from: e */
    private final HashSet<String> f13836e = new HashSet<>();

    /* renamed from: f */
    private final HashSet<String> f13837f = new HashSet<>();

    /* renamed from: g */
    private final HashMap<String, String> f13838g = new HashMap<>();

    /* renamed from: h */
    private final Map<View, Boolean> f13839h = new WeakHashMap();

    /* renamed from: i */
    private boolean f13840i;

    /* renamed from: com.iab.omid.library.applovin.walking.a$a */
    public static class a {

        /* renamed from: a */
        private final C6560e f13841a;

        /* renamed from: b */
        private final ArrayList<String> f13842b = new ArrayList<>();

        public a(C6560e c6560e, String str) {
            this.f13841a = c6560e;
            m19427a(str);
        }

        /* renamed from: a */
        public C6560e m19426a() {
            return this.f13841a;
        }

        /* renamed from: a */
        public void m19427a(String str) {
            this.f13842b.add(str);
        }

        /* renamed from: b */
        public ArrayList<String> m19428b() {
            return this.f13842b;
        }
    }

    /* renamed from: a */
    private String m19411a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m19414b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String m19387a = C6578h.m19387a(view);
            if (m19387a != null) {
                return m19387a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f13835d.addAll(hashSet);
        return null;
    }

    /* renamed from: a */
    private void m19412a(C6548a c6548a) {
        Iterator<C6560e> it = c6548a.m19221d().iterator();
        while (it.hasNext()) {
            m19413a(it.next(), c6548a);
        }
    }

    /* renamed from: a */
    private void m19413a(C6560e c6560e, C6548a c6548a) {
        View view = c6560e.m19278c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f13833b.get(view);
        if (aVar != null) {
            aVar.m19427a(c6548a.getAdSessionId());
        } else {
            this.f13833b.put(view, new a(c6560e, c6548a.getAdSessionId()));
        }
    }

    /* renamed from: b */
    private Boolean m19414b(View view) {
        if (view.hasWindowFocus()) {
            this.f13839h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f13839h.containsKey(view)) {
            return this.f13839h.get(view);
        }
        Map<View, Boolean> map = this.f13839h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* renamed from: a */
    public View m19415a(String str) {
        return this.f13834c.get(str);
    }

    /* renamed from: a */
    public void m19416a() {
        this.f13832a.clear();
        this.f13833b.clear();
        this.f13834c.clear();
        this.f13835d.clear();
        this.f13836e.clear();
        this.f13837f.clear();
        this.f13838g.clear();
        this.f13840i = false;
    }

    /* renamed from: b */
    public String m19417b(String str) {
        return this.f13838g.get(str);
    }

    /* renamed from: b */
    public HashSet<String> m19418b() {
        return this.f13837f;
    }

    /* renamed from: c */
    public a m19419c(View view) {
        a aVar = this.f13833b.get(view);
        if (aVar != null) {
            this.f13833b.remove(view);
        }
        return aVar;
    }

    /* renamed from: c */
    public HashSet<String> m19420c() {
        return this.f13836e;
    }

    /* renamed from: d */
    public String m19421d(View view) {
        if (this.f13832a.size() == 0) {
            return null;
        }
        String str = this.f13832a.get(view);
        if (str != null) {
            this.f13832a.remove(view);
        }
        return str;
    }

    /* renamed from: d */
    public void m19422d() {
        this.f13840i = true;
    }

    /* renamed from: e */
    public EnumC6590c m19423e(View view) {
        return this.f13835d.contains(view) ? EnumC6590c.PARENT_VIEW : this.f13840i ? EnumC6590c.OBSTRUCTION_VIEW : EnumC6590c.UNDERLYING_VIEW;
    }

    /* renamed from: e */
    public void m19424e() {
        C6558c m19261c = C6558c.m19261c();
        if (m19261c != null) {
            for (C6548a c6548a : m19261c.m19262a()) {
                View m19220c = c6548a.m19220c();
                if (c6548a.m19223f()) {
                    String adSessionId = c6548a.getAdSessionId();
                    if (m19220c != null) {
                        String m19411a = m19411a(m19220c);
                        if (m19411a == null) {
                            this.f13836e.add(adSessionId);
                            this.f13832a.put(m19220c, adSessionId);
                            m19412a(c6548a);
                        } else if (m19411a != "noWindowFocus") {
                            this.f13837f.add(adSessionId);
                            this.f13834c.put(adSessionId, m19220c);
                            this.f13838g.put(adSessionId, m19411a);
                        }
                    } else {
                        this.f13837f.add(adSessionId);
                        this.f13838g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public boolean m19425f(View view) {
        if (!this.f13839h.containsKey(view)) {
            return true;
        }
        this.f13839h.put(view, Boolean.TRUE);
        return false;
    }
}
