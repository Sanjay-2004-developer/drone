package com.iab.omid.library.bigosg.p301h;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p296c.C6617a;
import com.iab.omid.library.bigosg.p297d.C6624b;
import com.iab.omid.library.bigosg.p297d.C6625c;
import com.iab.omid.library.bigosg.p297d.C6626d;
import com.iab.omid.library.bigosg.p297d.InterfaceC6623a;
import com.iab.omid.library.bigosg.p298e.C6628b;
import com.iab.omid.library.bigosg.p298e.C6631e;
import com.iab.omid.library.bigosg.p301h.C6644b;
import com.iab.omid.library.bigosg.p301h.p302a.AsyncTaskC6642e;
import com.iab.omid.library.bigosg.p301h.p302a.AsyncTaskC6643f;
import com.iab.omid.library.bigosg.p301h.p302a.C6640c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.h.a */
/* loaded from: classes3.dex */
public final class C6637a implements InterfaceC6623a.a {

    /* renamed from: e */
    private int f14006e;

    /* renamed from: i */
    private long f14010i;

    /* renamed from: c */
    private static C6637a f14001c = new C6637a();

    /* renamed from: a */
    public static Handler f14000a = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    private static Handler f14002d = null;

    /* renamed from: j */
    private static final Runnable f14003j = new Runnable() { // from class: com.iab.omid.library.bigosg.h.a.2
        @Override // java.lang.Runnable
        public final void run() {
            C6637a.m19544b(C6637a.m19539a());
        }
    };

    /* renamed from: k */
    private static final Runnable f14004k = new Runnable() { // from class: com.iab.omid.library.bigosg.h.a.3
        @Override // java.lang.Runnable
        public final void run() {
            if (C6637a.f14002d != null) {
                C6637a.f14002d.post(C6637a.f14003j);
                C6637a.f14002d.postDelayed(C6637a.f14004k, 200L);
            }
        }
    };

    /* renamed from: b */
    public List<Object> f14005b = new ArrayList();

    /* renamed from: g */
    private C6644b f14008g = new C6644b();

    /* renamed from: f */
    private C6624b f14007f = new C6624b();

    /* renamed from: h */
    private C6645c f14009h = new C6645c(new C6640c());

    C6637a() {
    }

    /* renamed from: a */
    public static C6637a m19539a() {
        return f14001c;
    }

    /* renamed from: a */
    private void m19541a(long j2) {
        if (this.f14005b.size() > 0) {
            Iterator<Object> it = this.f14005b.iterator();
            while (it.hasNext()) {
                it.next();
                TimeUnit.NANOSECONDS.toMillis(j2);
            }
        }
    }

    /* renamed from: a */
    private void m19542a(View view, InterfaceC6623a interfaceC6623a, JSONObject jSONObject, int i2) {
        interfaceC6623a.mo19505a(view, jSONObject, this, i2 == C6646d.f14033a);
    }

    /* renamed from: b */
    public static void m19543b() {
        if (f14002d == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f14002d = handler;
            handler.post(f14003j);
            f14002d.postDelayed(f14004k, 200L);
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m19544b(C6637a c6637a) {
        String str;
        c6637a.f14006e = 0;
        c6637a.f14010i = System.nanoTime();
        C6644b c6644b = c6637a.f14008g;
        C6617a m19483a = C6617a.m19483a();
        if (m19483a != null) {
            for (C6615l c6615l : Collections.unmodifiableCollection(m19483a.f13952b)) {
                View m19475e = c6615l.m19475e();
                if (c6615l.m19476f()) {
                    String str2 = c6615l.f13938f;
                    if (m19475e != null) {
                        if (m19475e.hasWindowFocus()) {
                            HashSet hashSet = new HashSet();
                            View view = m19475e;
                            while (true) {
                                if (view == null) {
                                    c6644b.f14024d.addAll(hashSet);
                                    str = null;
                                    break;
                                }
                                String m19528c = C6631e.m19528c(view);
                                if (m19528c != null) {
                                    str = m19528c;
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
                            c6644b.f14025e.add(str2);
                            c6644b.f14021a.put(m19475e, str2);
                            c6644b.m19556a(c6615l);
                        } else {
                            c6644b.f14026f.add(str2);
                            c6644b.f14023c.put(str2, m19475e);
                            c6644b.f14027g.put(str2, str);
                        }
                    } else {
                        c6644b.f14026f.add(str2);
                        c6644b.f14027g.put(str2, "noAdView");
                    }
                }
            }
        }
        long nanoTime = System.nanoTime();
        C6625c c6625c = c6637a.f14007f.f13977b;
        if (c6637a.f14008g.f14026f.size() > 0) {
            Iterator<String> it = c6637a.f14008g.f14026f.iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo19504a = c6625c.mo19504a(null);
                View view2 = c6637a.f14008g.f14023c.get(next);
                C6626d c6626d = c6637a.f14007f.f13976a;
                String str3 = c6637a.f14008g.f14027g.get(next);
                if (str3 != null) {
                    JSONObject mo19504a2 = c6626d.mo19504a(view2);
                    C6628b.m19512a(mo19504a2, next);
                    C6628b.m19516b(mo19504a2, str3);
                    C6628b.m19514a(mo19504a, mo19504a2);
                }
                C6628b.m19510a(mo19504a);
                HashSet hashSet2 = new HashSet();
                hashSet2.add(next);
                C6645c c6645c = c6637a.f14009h;
                c6645c.f14031a.m19555a(new AsyncTaskC6642e(c6645c, hashSet2, mo19504a, nanoTime));
            }
        }
        if (c6637a.f14008g.f14025e.size() > 0) {
            JSONObject mo19504a3 = c6625c.mo19504a(null);
            c6637a.m19542a(null, c6625c, mo19504a3, C6646d.f14033a);
            C6628b.m19510a(mo19504a3);
            C6645c c6645c2 = c6637a.f14009h;
            c6645c2.f14031a.m19555a(new AsyncTaskC6643f(c6645c2, c6637a.f14008g.f14025e, mo19504a3, nanoTime));
        } else {
            c6637a.f14009h.m19558b();
        }
        C6644b c6644b2 = c6637a.f14008g;
        c6644b2.f14021a.clear();
        c6644b2.f14022b.clear();
        c6644b2.f14023c.clear();
        c6644b2.f14024d.clear();
        c6644b2.f14025e.clear();
        c6644b2.f14026f.clear();
        c6644b2.f14027g.clear();
        c6644b2.f14028h = false;
        c6637a.m19541a(System.nanoTime() - c6637a.f14010i);
    }

    /* renamed from: c */
    public static void m19545c() {
        Handler handler = f14002d;
        if (handler != null) {
            handler.removeCallbacks(f14004k);
            f14002d = null;
        }
    }

    @Override // com.iab.omid.library.bigosg.p297d.InterfaceC6623a.a
    /* renamed from: a */
    public final void mo19506a(View view, InterfaceC6623a interfaceC6623a, JSONObject jSONObject) {
        String str;
        boolean z = false;
        if (C6631e.m19528c(view) == null) {
            C6644b c6644b = this.f14008g;
            int i2 = c6644b.f14024d.contains(view) ? C6646d.f14033a : c6644b.f14028h ? C6646d.f14034b : C6646d.f14035c;
            if (i2 == C6646d.f14035c) {
                return;
            }
            JSONObject mo19504a = interfaceC6623a.mo19504a(view);
            C6628b.m19514a(jSONObject, mo19504a);
            C6644b c6644b2 = this.f14008g;
            if (c6644b2.f14021a.size() == 0) {
                str = null;
            } else {
                String str2 = c6644b2.f14021a.get(view);
                if (str2 != null) {
                    c6644b2.f14021a.remove(view);
                }
                str = str2;
            }
            if (str != null) {
                C6628b.m19512a(mo19504a, str);
                this.f14008g.f14028h = true;
                z = true;
            }
            if (!z) {
                C6644b c6644b3 = this.f14008g;
                C6644b.a aVar = c6644b3.f14022b.get(view);
                if (aVar != null) {
                    c6644b3.f14022b.remove(view);
                }
                if (aVar != null) {
                    C6628b.m19511a(mo19504a, aVar);
                }
                m19542a(view, interfaceC6623a, mo19504a, i2);
            }
            this.f14006e++;
        }
    }
}
