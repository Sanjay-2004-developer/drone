package com.iab.omid.library.bytedance2.walking;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import com.iab.omid.library.bytedance2.internal.C6658c;
import com.iab.omid.library.bytedance2.internal.C6660e;
import com.iab.omid.library.bytedance2.utils.C6678h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.iab.omid.library.bytedance2.walking.a */
/* loaded from: classes3.dex */
public class C6682a {

    /* renamed from: a */
    private final HashMap<View, String> f14137a = new HashMap<>();

    /* renamed from: b */
    private final HashMap<View, a> f14138b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, View> f14139c = new HashMap<>();

    /* renamed from: d */
    private final HashSet<View> f14140d = new HashSet<>();

    /* renamed from: e */
    private final HashSet<String> f14141e = new HashSet<>();

    /* renamed from: f */
    private final HashSet<String> f14142f = new HashSet<>();

    /* renamed from: g */
    private final HashMap<String, String> f14143g = new HashMap<>();

    /* renamed from: h */
    private final Map<View, Boolean> f14144h = new WeakHashMap();

    /* renamed from: i */
    private boolean f14145i;

    /* renamed from: com.iab.omid.library.bytedance2.walking.a$a */
    public static class a {

        /* renamed from: a */
        private final C6660e f14146a;

        /* renamed from: b */
        private final ArrayList<String> f14147b = new ArrayList<>();

        public a(C6660e c6660e, String str) {
            this.f14146a = c6660e;
            m19776a(str);
        }

        /* renamed from: a */
        public C6660e m19775a() {
            return this.f14146a;
        }

        /* renamed from: a */
        public void m19776a(String str) {
            this.f14147b.add(str);
        }

        /* renamed from: b */
        public ArrayList<String> m19777b() {
            return this.f14147b;
        }
    }

    /* renamed from: a */
    private String m19760a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m19763b(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String m19736a = C6678h.m19736a(view);
            if (m19736a != null) {
                return m19736a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f14140d.addAll(hashSet);
        return null;
    }

    /* renamed from: a */
    private void m19761a(C6648a c6648a) {
        Iterator<C6660e> it = c6648a.m19569d().iterator();
        while (it.hasNext()) {
            m19762a(it.next(), c6648a);
        }
    }

    /* renamed from: a */
    private void m19762a(C6660e c6660e, C6648a c6648a) {
        View view = c6660e.m19626c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f14138b.get(view);
        if (aVar != null) {
            aVar.m19776a(c6648a.getAdSessionId());
        } else {
            this.f14138b.put(view, new a(c6660e, c6648a.getAdSessionId()));
        }
    }

    /* renamed from: b */
    private Boolean m19763b(View view) {
        if (view.hasWindowFocus()) {
            this.f14144h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f14144h.containsKey(view)) {
            return this.f14144h.get(view);
        }
        Map<View, Boolean> map = this.f14144h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* renamed from: a */
    public View m19764a(String str) {
        return this.f14139c.get(str);
    }

    /* renamed from: a */
    public void m19765a() {
        this.f14137a.clear();
        this.f14138b.clear();
        this.f14139c.clear();
        this.f14140d.clear();
        this.f14141e.clear();
        this.f14142f.clear();
        this.f14143g.clear();
        this.f14145i = false;
    }

    /* renamed from: b */
    public String m19766b(String str) {
        return this.f14143g.get(str);
    }

    /* renamed from: b */
    public HashSet<String> m19767b() {
        return this.f14142f;
    }

    /* renamed from: c */
    public a m19768c(View view) {
        a aVar = this.f14138b.get(view);
        if (aVar != null) {
            this.f14138b.remove(view);
        }
        return aVar;
    }

    /* renamed from: c */
    public HashSet<String> m19769c() {
        return this.f14141e;
    }

    /* renamed from: d */
    public String m19770d(View view) {
        if (this.f14137a.size() == 0) {
            return null;
        }
        String str = this.f14137a.get(view);
        if (str != null) {
            this.f14137a.remove(view);
        }
        return str;
    }

    /* renamed from: d */
    public void m19771d() {
        this.f14145i = true;
    }

    /* renamed from: e */
    public EnumC6690c m19772e(View view) {
        return this.f14140d.contains(view) ? EnumC6690c.PARENT_VIEW : this.f14145i ? EnumC6690c.OBSTRUCTION_VIEW : EnumC6690c.UNDERLYING_VIEW;
    }

    /* renamed from: e */
    public void m19773e() {
        C6658c m19609c = C6658c.m19609c();
        if (m19609c != null) {
            for (C6648a c6648a : m19609c.m19610a()) {
                View m19568c = c6648a.m19568c();
                if (c6648a.m19571f()) {
                    String adSessionId = c6648a.getAdSessionId();
                    if (m19568c != null) {
                        String m19760a = m19760a(m19568c);
                        if (m19760a == null) {
                            this.f14141e.add(adSessionId);
                            this.f14137a.put(m19568c, adSessionId);
                            m19761a(c6648a);
                        } else if (m19760a != "noWindowFocus") {
                            this.f14142f.add(adSessionId);
                            this.f14139c.put(adSessionId, m19568c);
                            this.f14143g.put(adSessionId, m19760a);
                        }
                    } else {
                        this.f14142f.add(adSessionId);
                        this.f14143g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public boolean m19774f(View view) {
        if (!this.f14144h.containsKey(view)) {
            return true;
        }
        this.f14144h.put(view, Boolean.TRUE);
        return false;
    }
}
