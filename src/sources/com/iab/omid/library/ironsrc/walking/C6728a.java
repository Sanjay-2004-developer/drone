package com.iab.omid.library.ironsrc.walking;

import android.view.View;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import com.iab.omid.library.ironsrc.internal.C6704c;
import com.iab.omid.library.ironsrc.internal.C6706e;
import com.iab.omid.library.ironsrc.utils.C6724h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.iab.omid.library.ironsrc.walking.a */
/* loaded from: classes3.dex */
public class C6728a {

    /* renamed from: a */
    private final HashMap<View, String> f14262a = new HashMap<>();

    /* renamed from: b */
    private final HashMap<View, a> f14263b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, View> f14264c = new HashMap<>();

    /* renamed from: d */
    private final HashSet<View> f14265d = new HashSet<>();

    /* renamed from: e */
    private final HashSet<String> f14266e = new HashSet<>();

    /* renamed from: f */
    private final HashSet<String> f14267f = new HashSet<>();

    /* renamed from: g */
    private final HashMap<String, String> f14268g = new HashMap<>();

    /* renamed from: h */
    private final Map<View, Boolean> f14269h = new WeakHashMap();

    /* renamed from: i */
    private boolean f14270i;

    /* renamed from: com.iab.omid.library.ironsrc.walking.a$a */
    public static class a {

        /* renamed from: a */
        private final C6706e f14271a;

        /* renamed from: b */
        private final ArrayList<String> f14272b = new ArrayList<>();

        public a(C6706e c6706e, String str) {
            this.f14271a = c6706e;
            m20011a(str);
        }

        /* renamed from: a */
        public C6706e m20010a() {
            return this.f14271a;
        }

        /* renamed from: a */
        public void m20011a(String str) {
            this.f14272b.add(str);
        }

        /* renamed from: b */
        public ArrayList<String> m20012b() {
            return this.f14272b;
        }
    }

    /* renamed from: a */
    private String m19995a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m19998b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String m19971a = C6724h.m19971a(view);
            if (m19971a != null) {
                return m19971a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f14265d.addAll(hashSet);
        return null;
    }

    /* renamed from: a */
    private void m19996a(C6694a c6694a) {
        Iterator<C6706e> it = c6694a.m19804d().iterator();
        while (it.hasNext()) {
            m19997a(it.next(), c6694a);
        }
    }

    /* renamed from: a */
    private void m19997a(C6706e c6706e, C6694a c6694a) {
        View view = c6706e.m19861c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f14263b.get(view);
        if (aVar != null) {
            aVar.m20011a(c6694a.getAdSessionId());
        } else {
            this.f14263b.put(view, new a(c6706e, c6694a.getAdSessionId()));
        }
    }

    /* renamed from: b */
    private Boolean m19998b(View view) {
        if (view.hasWindowFocus()) {
            this.f14269h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f14269h.containsKey(view)) {
            return this.f14269h.get(view);
        }
        Map<View, Boolean> map = this.f14269h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* renamed from: a */
    public View m19999a(String str) {
        return this.f14264c.get(str);
    }

    /* renamed from: a */
    public void m20000a() {
        this.f14262a.clear();
        this.f14263b.clear();
        this.f14264c.clear();
        this.f14265d.clear();
        this.f14266e.clear();
        this.f14267f.clear();
        this.f14268g.clear();
        this.f14270i = false;
    }

    /* renamed from: b */
    public String m20001b(String str) {
        return this.f14268g.get(str);
    }

    /* renamed from: b */
    public HashSet<String> m20002b() {
        return this.f14267f;
    }

    /* renamed from: c */
    public a m20003c(View view) {
        a aVar = this.f14263b.get(view);
        if (aVar != null) {
            this.f14263b.remove(view);
        }
        return aVar;
    }

    /* renamed from: c */
    public HashSet<String> m20004c() {
        return this.f14266e;
    }

    /* renamed from: d */
    public String m20005d(View view) {
        if (this.f14262a.size() == 0) {
            return null;
        }
        String str = this.f14262a.get(view);
        if (str != null) {
            this.f14262a.remove(view);
        }
        return str;
    }

    /* renamed from: d */
    public void m20006d() {
        this.f14270i = true;
    }

    /* renamed from: e */
    public EnumC6736c m20007e(View view) {
        return this.f14265d.contains(view) ? EnumC6736c.PARENT_VIEW : this.f14270i ? EnumC6736c.OBSTRUCTION_VIEW : EnumC6736c.UNDERLYING_VIEW;
    }

    /* renamed from: e */
    public void m20008e() {
        C6704c m19844c = C6704c.m19844c();
        if (m19844c != null) {
            for (C6694a c6694a : m19844c.m19845a()) {
                View m19803c = c6694a.m19803c();
                if (c6694a.m19806f()) {
                    String adSessionId = c6694a.getAdSessionId();
                    if (m19803c != null) {
                        String m19995a = m19995a(m19803c);
                        if (m19995a == null) {
                            this.f14266e.add(adSessionId);
                            this.f14262a.put(m19803c, adSessionId);
                            m19996a(c6694a);
                        } else if (m19995a != "noWindowFocus") {
                            this.f14267f.add(adSessionId);
                            this.f14264c.put(adSessionId, m19803c);
                            this.f14268g.put(adSessionId, m19995a);
                        }
                    } else {
                        this.f14267f.add(adSessionId);
                        this.f14268g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public boolean m20009f(View view) {
        if (!this.f14269h.containsKey(view)) {
            return true;
        }
        this.f14269h.put(view, Boolean.TRUE);
        return false;
    }
}
