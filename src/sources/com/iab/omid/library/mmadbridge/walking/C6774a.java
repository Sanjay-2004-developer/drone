package com.iab.omid.library.mmadbridge.walking;

import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import com.iab.omid.library.mmadbridge.internal.C6750c;
import com.iab.omid.library.mmadbridge.internal.C6752e;
import com.iab.omid.library.mmadbridge.utils.C6770h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.iab.omid.library.mmadbridge.walking.a */
/* loaded from: classes3.dex */
public class C6774a {

    /* renamed from: a */
    private final HashMap<View, String> f14387a = new HashMap<>();

    /* renamed from: b */
    private final HashMap<View, a> f14388b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, View> f14389c = new HashMap<>();

    /* renamed from: d */
    private final HashSet<View> f14390d = new HashSet<>();

    /* renamed from: e */
    private final HashSet<String> f14391e = new HashSet<>();

    /* renamed from: f */
    private final HashSet<String> f14392f = new HashSet<>();

    /* renamed from: g */
    private final HashMap<String, String> f14393g = new HashMap<>();

    /* renamed from: h */
    private final Map<View, Boolean> f14394h = new WeakHashMap();

    /* renamed from: i */
    private boolean f14395i;

    /* renamed from: com.iab.omid.library.mmadbridge.walking.a$a */
    public static class a {

        /* renamed from: a */
        private final C6752e f14396a;

        /* renamed from: b */
        private final ArrayList<String> f14397b = new ArrayList<>();

        public a(C6752e c6752e, String str) {
            this.f14396a = c6752e;
            m20246a(str);
        }

        /* renamed from: a */
        public C6752e m20245a() {
            return this.f14396a;
        }

        /* renamed from: a */
        public void m20246a(String str) {
            this.f14397b.add(str);
        }

        /* renamed from: b */
        public ArrayList<String> m20247b() {
            return this.f14397b;
        }
    }

    /* renamed from: a */
    private String m20230a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m20233b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String m20206a = C6770h.m20206a(view);
            if (m20206a != null) {
                return m20206a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f14390d.addAll(hashSet);
        return null;
    }

    /* renamed from: a */
    private void m20231a(C6740a c6740a) {
        Iterator<C6752e> it = c6740a.m20039d().iterator();
        while (it.hasNext()) {
            m20232a(it.next(), c6740a);
        }
    }

    /* renamed from: a */
    private void m20232a(C6752e c6752e, C6740a c6740a) {
        View view = c6752e.m20096c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f14388b.get(view);
        if (aVar != null) {
            aVar.m20246a(c6740a.getAdSessionId());
        } else {
            this.f14388b.put(view, new a(c6752e, c6740a.getAdSessionId()));
        }
    }

    /* renamed from: b */
    private Boolean m20233b(View view) {
        if (view.hasWindowFocus()) {
            this.f14394h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f14394h.containsKey(view)) {
            return this.f14394h.get(view);
        }
        Map<View, Boolean> map = this.f14394h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* renamed from: a */
    public View m20234a(String str) {
        return this.f14389c.get(str);
    }

    /* renamed from: a */
    public void m20235a() {
        this.f14387a.clear();
        this.f14388b.clear();
        this.f14389c.clear();
        this.f14390d.clear();
        this.f14391e.clear();
        this.f14392f.clear();
        this.f14393g.clear();
        this.f14395i = false;
    }

    /* renamed from: b */
    public String m20236b(String str) {
        return this.f14393g.get(str);
    }

    /* renamed from: b */
    public HashSet<String> m20237b() {
        return this.f14392f;
    }

    /* renamed from: c */
    public a m20238c(View view) {
        a aVar = this.f14388b.get(view);
        if (aVar != null) {
            this.f14388b.remove(view);
        }
        return aVar;
    }

    /* renamed from: c */
    public HashSet<String> m20239c() {
        return this.f14391e;
    }

    /* renamed from: d */
    public String m20240d(View view) {
        if (this.f14387a.size() == 0) {
            return null;
        }
        String str = this.f14387a.get(view);
        if (str != null) {
            this.f14387a.remove(view);
        }
        return str;
    }

    /* renamed from: d */
    public void m20241d() {
        this.f14395i = true;
    }

    /* renamed from: e */
    public EnumC6782c m20242e(View view) {
        return this.f14390d.contains(view) ? EnumC6782c.PARENT_VIEW : this.f14395i ? EnumC6782c.OBSTRUCTION_VIEW : EnumC6782c.UNDERLYING_VIEW;
    }

    /* renamed from: e */
    public void m20243e() {
        C6750c m20079c = C6750c.m20079c();
        if (m20079c != null) {
            for (C6740a c6740a : m20079c.m20080a()) {
                View m20038c = c6740a.m20038c();
                if (c6740a.m20041f()) {
                    String adSessionId = c6740a.getAdSessionId();
                    if (m20038c != null) {
                        String m20230a = m20230a(m20038c);
                        if (m20230a == null) {
                            this.f14391e.add(adSessionId);
                            this.f14387a.put(m20038c, adSessionId);
                            m20231a(c6740a);
                        } else if (m20230a != "noWindowFocus") {
                            this.f14392f.add(adSessionId);
                            this.f14389c.put(adSessionId, m20038c);
                            this.f14393g.put(adSessionId, m20230a);
                        }
                    } else {
                        this.f14392f.add(adSessionId);
                        this.f14393g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public boolean m20244f(View view) {
        if (!this.f14394h.containsKey(view)) {
            return true;
        }
        this.f14394h.put(view, Boolean.TRUE);
        return false;
    }
}
