package com.iab.omid.library.amazon.walking;

import android.view.View;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.internal.C6512c;
import com.iab.omid.library.amazon.internal.C6514e;
import com.iab.omid.library.amazon.utils.C6532h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.iab.omid.library.amazon.walking.a */
/* loaded from: classes3.dex */
public class C6536a {

    /* renamed from: a */
    private final HashMap<View, String> f13704a = new HashMap<>();

    /* renamed from: b */
    private final HashMap<View, a> f13705b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, View> f13706c = new HashMap<>();

    /* renamed from: d */
    private final HashSet<View> f13707d = new HashSet<>();

    /* renamed from: e */
    private final HashSet<String> f13708e = new HashSet<>();

    /* renamed from: f */
    private final HashSet<String> f13709f = new HashSet<>();

    /* renamed from: g */
    private final HashMap<String, String> f13710g = new HashMap<>();

    /* renamed from: h */
    private final Map<View, Boolean> f13711h = new WeakHashMap();

    /* renamed from: i */
    private boolean f13712i;

    /* renamed from: com.iab.omid.library.amazon.walking.a$a */
    public static class a {

        /* renamed from: a */
        private final C6514e f13713a;

        /* renamed from: b */
        private final ArrayList<String> f13714b = new ArrayList<>();

        public a(C6514e c6514e, String str) {
            this.f13713a = c6514e;
            m19193a(str);
        }

        /* renamed from: a */
        public C6514e m19192a() {
            return this.f13713a;
        }

        /* renamed from: a */
        public void m19193a(String str) {
            this.f13714b.add(str);
        }

        /* renamed from: b */
        public ArrayList<String> m19194b() {
            return this.f13714b;
        }
    }

    /* renamed from: a */
    private String m19177a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m19180b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String m19153a = C6532h.m19153a(view);
            if (m19153a != null) {
                return m19153a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f13707d.addAll(hashSet);
        return null;
    }

    /* renamed from: a */
    private void m19178a(C6502a c6502a) {
        Iterator<C6514e> it = c6502a.m18986d().iterator();
        while (it.hasNext()) {
            m19179a(it.next(), c6502a);
        }
    }

    /* renamed from: a */
    private void m19179a(C6514e c6514e, C6502a c6502a) {
        View view = c6514e.m19043c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f13705b.get(view);
        if (aVar != null) {
            aVar.m19193a(c6502a.getAdSessionId());
        } else {
            this.f13705b.put(view, new a(c6514e, c6502a.getAdSessionId()));
        }
    }

    /* renamed from: b */
    private Boolean m19180b(View view) {
        if (view.hasWindowFocus()) {
            this.f13711h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f13711h.containsKey(view)) {
            return this.f13711h.get(view);
        }
        Map<View, Boolean> map = this.f13711h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* renamed from: a */
    public View m19181a(String str) {
        return this.f13706c.get(str);
    }

    /* renamed from: a */
    public void m19182a() {
        this.f13704a.clear();
        this.f13705b.clear();
        this.f13706c.clear();
        this.f13707d.clear();
        this.f13708e.clear();
        this.f13709f.clear();
        this.f13710g.clear();
        this.f13712i = false;
    }

    /* renamed from: b */
    public String m19183b(String str) {
        return this.f13710g.get(str);
    }

    /* renamed from: b */
    public HashSet<String> m19184b() {
        return this.f13709f;
    }

    /* renamed from: c */
    public a m19185c(View view) {
        a aVar = this.f13705b.get(view);
        if (aVar != null) {
            this.f13705b.remove(view);
        }
        return aVar;
    }

    /* renamed from: c */
    public HashSet<String> m19186c() {
        return this.f13708e;
    }

    /* renamed from: d */
    public String m19187d(View view) {
        if (this.f13704a.size() == 0) {
            return null;
        }
        String str = this.f13704a.get(view);
        if (str != null) {
            this.f13704a.remove(view);
        }
        return str;
    }

    /* renamed from: d */
    public void m19188d() {
        this.f13712i = true;
    }

    /* renamed from: e */
    public EnumC6544c m19189e(View view) {
        return this.f13707d.contains(view) ? EnumC6544c.PARENT_VIEW : this.f13712i ? EnumC6544c.OBSTRUCTION_VIEW : EnumC6544c.UNDERLYING_VIEW;
    }

    /* renamed from: e */
    public void m19190e() {
        C6512c m19026c = C6512c.m19026c();
        if (m19026c != null) {
            for (C6502a c6502a : m19026c.m19027a()) {
                View m18985c = c6502a.m18985c();
                if (c6502a.m18988f()) {
                    String adSessionId = c6502a.getAdSessionId();
                    if (m18985c != null) {
                        String m19177a = m19177a(m18985c);
                        if (m19177a == null) {
                            this.f13708e.add(adSessionId);
                            this.f13704a.put(m18985c, adSessionId);
                            m19178a(c6502a);
                        } else if (m19177a != "noWindowFocus") {
                            this.f13709f.add(adSessionId);
                            this.f13706c.put(adSessionId, m18985c);
                            this.f13710g.put(adSessionId, m19177a);
                        }
                    } else {
                        this.f13709f.add(adSessionId);
                        this.f13710g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public boolean m19191f(View view) {
        if (!this.f13711h.containsKey(view)) {
            return true;
        }
        this.f13711h.put(view, Boolean.TRUE);
        return false;
    }
}
