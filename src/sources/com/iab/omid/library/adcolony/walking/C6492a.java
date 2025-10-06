package com.iab.omid.library.adcolony.walking;

import android.view.View;
import com.iab.omid.library.adcolony.adsession.C6465a;
import com.iab.omid.library.adcolony.p288b.C6467a;
import com.iab.omid.library.adcolony.p288b.C6469c;
import com.iab.omid.library.adcolony.p290d.C6483f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.iab.omid.library.adcolony.walking.a */
/* loaded from: classes3.dex */
public class C6492a {

    /* renamed from: a */
    private final HashMap<View, String> f13578a = new HashMap<>();

    /* renamed from: b */
    private final HashMap<View, a> f13579b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, View> f13580c = new HashMap<>();

    /* renamed from: d */
    private final HashSet<View> f13581d = new HashSet<>();

    /* renamed from: e */
    private final HashSet<String> f13582e = new HashSet<>();

    /* renamed from: f */
    private final HashSet<String> f13583f = new HashSet<>();

    /* renamed from: g */
    private final HashMap<String, String> f13584g = new HashMap<>();

    /* renamed from: h */
    private final Map<View, Boolean> f13585h = new WeakHashMap();

    /* renamed from: i */
    private boolean f13586i;

    /* renamed from: com.iab.omid.library.adcolony.walking.a$a */
    public static class a {

        /* renamed from: a */
        private final C6469c f13590a;

        /* renamed from: b */
        private final ArrayList<String> f13591b = new ArrayList<>();

        public a(C6469c c6469c, String str) {
            this.f13590a = c6469c;
            m18958a(str);
        }

        /* renamed from: a */
        public C6469c m18957a() {
            return this.f13590a;
        }

        /* renamed from: a */
        public void m18958a(String str) {
            this.f13591b.add(str);
        }

        /* renamed from: b */
        public ArrayList<String> m18959b() {
            return this.f13591b;
        }
    }

    /* renamed from: a */
    private void m18942a(C6465a c6465a) {
        Iterator<C6469c> it = c6465a.m18777a().iterator();
        while (it.hasNext()) {
            m18943a(it.next(), c6465a);
        }
    }

    /* renamed from: a */
    private void m18943a(C6469c c6469c, C6465a c6465a) {
        View view = c6469c.m18811a().get();
        if (view == null) {
            return;
        }
        a aVar = this.f13579b.get(view);
        if (aVar != null) {
            aVar.m18958a(c6465a.getAdSessionId());
        } else {
            this.f13579b.put(view, new a(c6469c, c6465a.getAdSessionId()));
        }
    }

    /* renamed from: e */
    private String m18944e(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m18945f(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String m18897e = C6483f.m18897e(view);
            if (m18897e != null) {
                return m18897e;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f13581d.addAll(hashSet);
        return null;
    }

    /* renamed from: f */
    private Boolean m18945f(View view) {
        if (view.hasWindowFocus()) {
            this.f13585h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f13585h.containsKey(view)) {
            return this.f13585h.get(view);
        }
        Map<View, Boolean> map = this.f13585h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* renamed from: a */
    public String m18946a(View view) {
        if (this.f13578a.size() == 0) {
            return null;
        }
        String str = this.f13578a.get(view);
        if (str != null) {
            this.f13578a.remove(view);
        }
        return str;
    }

    /* renamed from: a */
    public String m18947a(String str) {
        return this.f13584g.get(str);
    }

    /* renamed from: a */
    public HashSet<String> m18948a() {
        return this.f13582e;
    }

    /* renamed from: b */
    public View m18949b(String str) {
        return this.f13580c.get(str);
    }

    /* renamed from: b */
    public a m18950b(View view) {
        a aVar = this.f13579b.get(view);
        if (aVar != null) {
            this.f13579b.remove(view);
        }
        return aVar;
    }

    /* renamed from: b */
    public HashSet<String> m18951b() {
        return this.f13583f;
    }

    /* renamed from: c */
    public EnumC6500c m18952c(View view) {
        return this.f13581d.contains(view) ? EnumC6500c.PARENT_VIEW : this.f13586i ? EnumC6500c.OBSTRUCTION_VIEW : EnumC6500c.UNDERLYING_VIEW;
    }

    /* renamed from: c */
    public void m18953c() {
        C6467a m18795a = C6467a.m18795a();
        if (m18795a != null) {
            for (C6465a c6465a : m18795a.m18799c()) {
                View m18783e = c6465a.m18783e();
                if (c6465a.m18784f()) {
                    String adSessionId = c6465a.getAdSessionId();
                    if (m18783e != null) {
                        String m18944e = m18944e(m18783e);
                        if (m18944e == null) {
                            this.f13582e.add(adSessionId);
                            this.f13578a.put(m18783e, adSessionId);
                            m18942a(c6465a);
                        } else if (m18944e != "noWindowFocus") {
                            this.f13583f.add(adSessionId);
                            this.f13580c.put(adSessionId, m18783e);
                            this.f13584g.put(adSessionId, m18944e);
                        }
                    } else {
                        this.f13583f.add(adSessionId);
                        this.f13584g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public void m18954d() {
        this.f13578a.clear();
        this.f13579b.clear();
        this.f13580c.clear();
        this.f13581d.clear();
        this.f13582e.clear();
        this.f13583f.clear();
        this.f13584g.clear();
        this.f13586i = false;
    }

    /* renamed from: d */
    public boolean m18955d(View view) {
        if (!this.f13585h.containsKey(view)) {
            return true;
        }
        this.f13585h.put(view, Boolean.TRUE);
        return false;
    }

    /* renamed from: e */
    public void m18956e() {
        this.f13586i = true;
    }
}
