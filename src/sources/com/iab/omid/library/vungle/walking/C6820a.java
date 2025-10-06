package com.iab.omid.library.vungle.walking;

import android.view.View;
import com.iab.omid.library.vungle.adsession.C6786a;
import com.iab.omid.library.vungle.internal.C6796c;
import com.iab.omid.library.vungle.internal.C6798e;
import com.iab.omid.library.vungle.utils.C6816h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.iab.omid.library.vungle.walking.a */
/* loaded from: classes3.dex */
public class C6820a {

    /* renamed from: a */
    private final HashMap<View, String> f14515a = new HashMap<>();

    /* renamed from: b */
    private final HashMap<View, a> f14516b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, View> f14517c = new HashMap<>();

    /* renamed from: d */
    private final HashSet<View> f14518d = new HashSet<>();

    /* renamed from: e */
    private final HashSet<String> f14519e = new HashSet<>();

    /* renamed from: f */
    private final HashSet<String> f14520f = new HashSet<>();

    /* renamed from: g */
    private final HashMap<String, String> f14521g = new HashMap<>();

    /* renamed from: h */
    private final Map<View, Boolean> f14522h = new WeakHashMap();

    /* renamed from: i */
    private boolean f14523i;

    /* renamed from: com.iab.omid.library.vungle.walking.a$a */
    public static class a {

        /* renamed from: a */
        private final C6798e f14524a;

        /* renamed from: b */
        private final ArrayList<String> f14525b = new ArrayList<>();

        public a(C6798e c6798e, String str) {
            this.f14524a = c6798e;
            m20481a(str);
        }

        /* renamed from: a */
        public C6798e m20480a() {
            return this.f14524a;
        }

        /* renamed from: a */
        public void m20481a(String str) {
            this.f14525b.add(str);
        }

        /* renamed from: b */
        public ArrayList<String> m20482b() {
            return this.f14525b;
        }
    }

    /* renamed from: a */
    private String m20465a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m20468b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String m20441a = C6816h.m20441a(view);
            if (m20441a != null) {
                return m20441a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f14518d.addAll(hashSet);
        return null;
    }

    /* renamed from: a */
    private void m20466a(C6786a c6786a) {
        Iterator<C6798e> it = c6786a.m20274d().iterator();
        while (it.hasNext()) {
            m20467a(it.next(), c6786a);
        }
    }

    /* renamed from: a */
    private void m20467a(C6798e c6798e, C6786a c6786a) {
        View view = c6798e.m20331c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f14516b.get(view);
        if (aVar != null) {
            aVar.m20481a(c6786a.getAdSessionId());
        } else {
            this.f14516b.put(view, new a(c6798e, c6786a.getAdSessionId()));
        }
    }

    /* renamed from: b */
    private Boolean m20468b(View view) {
        if (view.hasWindowFocus()) {
            this.f14522h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f14522h.containsKey(view)) {
            return this.f14522h.get(view);
        }
        Map<View, Boolean> map = this.f14522h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* renamed from: a */
    public View m20469a(String str) {
        return this.f14517c.get(str);
    }

    /* renamed from: a */
    public void m20470a() {
        this.f14515a.clear();
        this.f14516b.clear();
        this.f14517c.clear();
        this.f14518d.clear();
        this.f14519e.clear();
        this.f14520f.clear();
        this.f14521g.clear();
        this.f14523i = false;
    }

    /* renamed from: b */
    public String m20471b(String str) {
        return this.f14521g.get(str);
    }

    /* renamed from: b */
    public HashSet<String> m20472b() {
        return this.f14520f;
    }

    /* renamed from: c */
    public a m20473c(View view) {
        a aVar = this.f14516b.get(view);
        if (aVar != null) {
            this.f14516b.remove(view);
        }
        return aVar;
    }

    /* renamed from: c */
    public HashSet<String> m20474c() {
        return this.f14519e;
    }

    /* renamed from: d */
    public String m20475d(View view) {
        if (this.f14515a.size() == 0) {
            return null;
        }
        String str = this.f14515a.get(view);
        if (str != null) {
            this.f14515a.remove(view);
        }
        return str;
    }

    /* renamed from: d */
    public void m20476d() {
        this.f14523i = true;
    }

    /* renamed from: e */
    public EnumC6828c m20477e(View view) {
        return this.f14518d.contains(view) ? EnumC6828c.PARENT_VIEW : this.f14523i ? EnumC6828c.OBSTRUCTION_VIEW : EnumC6828c.UNDERLYING_VIEW;
    }

    /* renamed from: e */
    public void m20478e() {
        C6796c m20314c = C6796c.m20314c();
        if (m20314c != null) {
            for (C6786a c6786a : m20314c.m20315a()) {
                View m20273c = c6786a.m20273c();
                if (c6786a.m20276f()) {
                    String adSessionId = c6786a.getAdSessionId();
                    if (m20273c != null) {
                        String m20465a = m20465a(m20273c);
                        if (m20465a == null) {
                            this.f14519e.add(adSessionId);
                            this.f14515a.put(m20273c, adSessionId);
                            m20466a(c6786a);
                        } else if (m20465a != "noWindowFocus") {
                            this.f14520f.add(adSessionId);
                            this.f14517c.put(adSessionId, m20273c);
                            this.f14521g.put(adSessionId, m20465a);
                        }
                    } else {
                        this.f14520f.add(adSessionId);
                        this.f14521g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public boolean m20479f(View view) {
        if (!this.f14522h.containsKey(view)) {
            return true;
        }
        this.f14522h.put(view, Boolean.TRUE);
        return false;
    }
}
