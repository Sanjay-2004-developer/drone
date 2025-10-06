package com.iab.omid.library.bigosg.h;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.bigosg.b.l;
import com.iab.omid.library.bigosg.d.a;
import com.iab.omid.library.bigosg.e.e;
import com.iab.omid.library.bigosg.h.a.f;
import com.iab.omid.library.bigosg.h.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a implements a.InterfaceC0196a {

    /* renamed from: e, reason: collision with root package name */
    private int f8314e;

    /* renamed from: i, reason: collision with root package name */
    private long f8318i;

    /* renamed from: c, reason: collision with root package name */
    private static a f8309c = new a();

    /* renamed from: a, reason: collision with root package name */
    public static Handler f8308a = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    private static Handler f8310d = null;

    /* renamed from: j, reason: collision with root package name */
    private static final Runnable f8311j = new Runnable() { // from class: com.iab.omid.library.bigosg.h.a.2
        @Override // java.lang.Runnable
        public final void run() {
            a.b(a.a());
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private static final Runnable f8312k = new Runnable() { // from class: com.iab.omid.library.bigosg.h.a.3
        @Override // java.lang.Runnable
        public final void run() {
            if (a.f8310d != null) {
                a.f8310d.post(a.f8311j);
                a.f8310d.postDelayed(a.f8312k, 200L);
            }
        }
    };

    /* renamed from: b, reason: collision with root package name */
    public List<Object> f8313b = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private b f8316g = new b();

    /* renamed from: f, reason: collision with root package name */
    private com.iab.omid.library.bigosg.d.b f8315f = new com.iab.omid.library.bigosg.d.b();

    /* renamed from: h, reason: collision with root package name */
    private c f8317h = new c(new com.iab.omid.library.bigosg.h.a.c());

    a() {
    }

    public static a a() {
        return f8309c;
    }

    private void a(long j2) {
        if (this.f8313b.size() > 0) {
            Iterator<Object> it = this.f8313b.iterator();
            while (it.hasNext()) {
                it.next();
                TimeUnit.NANOSECONDS.toMillis(j2);
            }
        }
    }

    private void a(View view, com.iab.omid.library.bigosg.d.a aVar, JSONObject jSONObject, int i2) {
        aVar.a(view, jSONObject, this, i2 == d.f8341a);
    }

    public static void b() {
        if (f8310d == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f8310d = handler;
            handler.post(f8311j);
            f8310d.postDelayed(f8312k, 200L);
        }
    }

    static /* synthetic */ void b(a aVar) {
        String str;
        aVar.f8314e = 0;
        aVar.f8318i = System.nanoTime();
        b bVar = aVar.f8316g;
        com.iab.omid.library.bigosg.c.a a2 = com.iab.omid.library.bigosg.c.a.a();
        if (a2 != null) {
            for (l lVar : Collections.unmodifiableCollection(a2.f8260b)) {
                View e2 = lVar.e();
                if (lVar.f()) {
                    String str2 = lVar.f8246f;
                    if (e2 != null) {
                        if (e2.hasWindowFocus()) {
                            HashSet hashSet = new HashSet();
                            View view = e2;
                            while (true) {
                                if (view == null) {
                                    bVar.f8332d.addAll(hashSet);
                                    str = null;
                                    break;
                                }
                                String c2 = e.c(view);
                                if (c2 != null) {
                                    str = c2;
                                    break;
                                } else {
                                    hashSet.add(view);
                                    Object parent = view.getParent();
                                    view = parent instanceof View ? (View) parent : null;
                                }
                            }
                        } else {
                            str = "noWindowFocus";
                        }
                        if (str == null) {
                            bVar.f8333e.add(str2);
                            bVar.f8329a.put(e2, str2);
                            bVar.a(lVar);
                        } else {
                            bVar.f8334f.add(str2);
                            bVar.f8331c.put(str2, e2);
                            bVar.f8335g.put(str2, str);
                        }
                    } else {
                        bVar.f8334f.add(str2);
                        bVar.f8335g.put(str2, "noAdView");
                    }
                }
            }
        }
        long nanoTime = System.nanoTime();
        com.iab.omid.library.bigosg.d.c cVar = aVar.f8315f.f8285b;
        if (aVar.f8316g.f8334f.size() > 0) {
            Iterator<String> it = aVar.f8316g.f8334f.iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject a3 = cVar.a(null);
                View view2 = aVar.f8316g.f8331c.get(next);
                com.iab.omid.library.bigosg.d.d dVar = aVar.f8315f.f8284a;
                String str3 = aVar.f8316g.f8335g.get(next);
                if (str3 != null) {
                    JSONObject a4 = dVar.a(view2);
                    com.iab.omid.library.bigosg.e.b.a(a4, next);
                    com.iab.omid.library.bigosg.e.b.b(a4, str3);
                    com.iab.omid.library.bigosg.e.b.a(a3, a4);
                }
                com.iab.omid.library.bigosg.e.b.a(a3);
                HashSet hashSet2 = new HashSet();
                hashSet2.add(next);
                c cVar2 = aVar.f8317h;
                cVar2.f8339a.a(new com.iab.omid.library.bigosg.h.a.e(cVar2, hashSet2, a3, nanoTime));
            }
        }
        if (aVar.f8316g.f8333e.size() > 0) {
            JSONObject a5 = cVar.a(null);
            aVar.a(null, cVar, a5, d.f8341a);
            com.iab.omid.library.bigosg.e.b.a(a5);
            c cVar3 = aVar.f8317h;
            cVar3.f8339a.a(new f(cVar3, aVar.f8316g.f8333e, a5, nanoTime));
        } else {
            aVar.f8317h.b();
        }
        b bVar2 = aVar.f8316g;
        bVar2.f8329a.clear();
        bVar2.f8330b.clear();
        bVar2.f8331c.clear();
        bVar2.f8332d.clear();
        bVar2.f8333e.clear();
        bVar2.f8334f.clear();
        bVar2.f8335g.clear();
        bVar2.f8336h = false;
        aVar.a(System.nanoTime() - aVar.f8318i);
    }

    public static void c() {
        Handler handler = f8310d;
        if (handler != null) {
            handler.removeCallbacks(f8312k);
            f8310d = null;
        }
    }

    @Override // com.iab.omid.library.bigosg.d.a.InterfaceC0196a
    public final void a(View view, com.iab.omid.library.bigosg.d.a aVar, JSONObject jSONObject) {
        String str;
        boolean z = false;
        if (e.c(view) == null) {
            b bVar = this.f8316g;
            int i2 = bVar.f8332d.contains(view) ? d.f8341a : bVar.f8336h ? d.f8342b : d.f8343c;
            if (i2 == d.f8343c) {
                return;
            }
            JSONObject a2 = aVar.a(view);
            com.iab.omid.library.bigosg.e.b.a(jSONObject, a2);
            b bVar2 = this.f8316g;
            if (bVar2.f8329a.size() == 0) {
                str = null;
            } else {
                String str2 = bVar2.f8329a.get(view);
                if (str2 != null) {
                    bVar2.f8329a.remove(view);
                }
                str = str2;
            }
            if (str != null) {
                com.iab.omid.library.bigosg.e.b.a(a2, str);
                this.f8316g.f8336h = true;
                z = true;
            }
            if (!z) {
                b bVar3 = this.f8316g;
                b.a aVar2 = bVar3.f8330b.get(view);
                if (aVar2 != null) {
                    bVar3.f8330b.remove(view);
                }
                if (aVar2 != null) {
                    com.iab.omid.library.bigosg.e.b.a(a2, aVar2);
                }
                a(view, aVar, a2, i2);
            }
            this.f8314e++;
        }
    }
}
