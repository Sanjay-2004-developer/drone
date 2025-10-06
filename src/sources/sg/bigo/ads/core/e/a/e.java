package sg.bigo.ads.core.e.a;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.core.e.a;

/* loaded from: classes4.dex */
public final class e extends sg.bigo.ads.common.c.b.c {

    /* renamed from: i, reason: collision with root package name */
    public int f19577i;

    /* renamed from: j, reason: collision with root package name */
    public long f19578j;

    /* renamed from: k, reason: collision with root package name */
    public int f19579k;

    /* renamed from: l, reason: collision with root package name */
    public long f19580l;

    /* renamed from: m, reason: collision with root package name */
    public int f19581m;

    /* renamed from: n, reason: collision with root package name */
    public long f19582n;

    /* renamed from: o, reason: collision with root package name */
    public int f19583o;

    /* renamed from: p, reason: collision with root package name */
    public long f19584p;

    /* renamed from: q, reason: collision with root package name */
    final o f19585q;

    /* renamed from: r, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19586r;

    /* renamed from: s, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f19587s;
    public CopyOnWriteArrayList<d> t;
    public CopyOnWriteArrayList<d> u;

    public e(o oVar, Cursor cursor) {
        super(cursor);
        this.f19577i = 0;
        this.f19578j = 0L;
        this.f19579k = 0;
        this.f19580l = 0L;
        this.f19581m = 0;
        this.f19582n = 0L;
        this.f19583o = 0;
        this.f19584p = 0L;
        this.f19585q = oVar;
        this.f18391c = 1;
    }

    public e(o oVar, Map<String, String> map) {
        super(map);
        this.f19577i = 0;
        this.f19578j = 0L;
        this.f19579k = 0;
        this.f19580l = 0L;
        this.f19581m = 0;
        this.f19582n = 0L;
        this.f19583o = 0;
        this.f19584p = 0L;
        this.f19585q = oVar;
        this.f18391c = 1;
    }

    private void a(final String str, final d dVar) {
        String str2 = dVar.f19567b;
        if (!dVar.b()) {
            int i2 = this.f19577i;
            if ("click_track".equals(str)) {
                i2 = this.f19579k;
            } else if ("nurl_track".equals(str)) {
                i2 = this.f19581m;
            } else if ("lurl_track".equals(str)) {
                i2 = this.f19583o;
            }
            int i3 = i2;
            String d2 = dVar.d();
            dVar.a();
            sg.bigo.ads.core.e.a.a(str, d2, str2, this.f18390b, i3, this.f18396h, new a.InterfaceC0365a() { // from class: sg.bigo.ads.core.e.a.e.1
                @Override // sg.bigo.ads.core.e.a.InterfaceC0365a
                public final void a() {
                    c.a().b(e.this);
                }

                @Override // sg.bigo.ads.core.e.a.InterfaceC0365a
                public final boolean a(int i4) {
                    return e.this.f19585q.a(i4);
                }

                @Override // sg.bigo.ads.core.e.a.InterfaceC0365a
                public final void b() {
                    CopyOnWriteArrayList<d> copyOnWriteArrayList;
                    if ("impl_track".equals(str)) {
                        copyOnWriteArrayList = e.this.f19586r;
                    } else if ("click_track".equals(str)) {
                        copyOnWriteArrayList = e.this.f19587s;
                    } else {
                        if (!"nurl_track".equals(str)) {
                            if ("lurl_track".equals(str)) {
                                copyOnWriteArrayList = e.this.u;
                            }
                            c.a().b(e.this);
                        }
                        copyOnWriteArrayList = e.this.t;
                    }
                    copyOnWriteArrayList.remove(dVar);
                    c.a().b(e.this);
                }
            });
            return;
        }
        if ("impl_track".equals(str)) {
            this.f19586r.remove(dVar);
            return;
        }
        if ("click_track".equals(str)) {
            this.f19587s.remove(dVar);
        } else if ("nurl_track".equals(str)) {
            this.t.remove(dVar);
        } else if ("lurl_track".equals(str)) {
            this.u.remove(dVar);
        }
    }

    private static boolean a(List<d> list) {
        return list != null && list.size() == 0;
    }

    @Override // sg.bigo.ads.common.c.b.c
    public final void a(String str) {
        if (q.a((CharSequence) str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.f19586r = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.f19586r.add(new d(jSONArray.getJSONObject(i2)));
            }
        } catch (JSONException unused) {
        }
    }

    final boolean a(int i2) {
        return this.f19585q.b(i2);
    }

    final boolean a(List<d> list, int i2) {
        return list == null || list.size() == 0 || !a(i2);
    }

    @Override // sg.bigo.ads.common.c.b.c
    public final String b() {
        if (this.f19586r == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<d> it = this.f19586r.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().f19568c);
        }
        return jSONArray.toString();
    }

    @Override // sg.bigo.ads.common.c.b.c
    public final void b(String str) {
        if (q.a((CharSequence) str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.f19587s = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.f19587s.add(new d(jSONArray.getJSONObject(i2)));
            }
        } catch (JSONException unused) {
        }
    }

    @Override // sg.bigo.ads.common.c.b.c
    public final String c() {
        if (this.f19587s == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<d> it = this.f19587s.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().f19568c);
        }
        return jSONArray.toString();
    }

    @Override // sg.bigo.ads.common.c.b.c
    public final void c(String str) {
        if (q.a((CharSequence) str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.t = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.t.add(new d(jSONArray.getJSONObject(i2)));
            }
        } catch (JSONException unused) {
        }
    }

    @Override // sg.bigo.ads.common.c.b.c
    public final String d() {
        if (this.t == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<d> it = this.t.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().f19568c);
        }
        return jSONArray.toString();
    }

    @Override // sg.bigo.ads.common.c.b.c
    public final void d(String str) {
        if (q.a((CharSequence) str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.u = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.u.add(new d(jSONArray.getJSONObject(i2)));
            }
        } catch (JSONException unused) {
        }
    }

    @Override // sg.bigo.ads.common.c.b.c
    public final String e() {
        if (this.u == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<d> it = this.u.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().f19568c);
        }
        return jSONArray.toString();
    }

    @Override // sg.bigo.ads.common.c.b.c
    public final long f() {
        return Math.max(Math.max(this.f19578j, this.f19580l), this.f18392d);
    }

    public final boolean g() {
        return a(this.f19586r) && a(this.f19587s) && a(this.t) && a(this.u);
    }

    final void h() {
        Iterator<d> it = this.f19586r.iterator();
        while (it.hasNext()) {
            a("impl_track", it.next());
        }
    }

    final int i() {
        Iterator<d> it = this.f19587s.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2++;
            a("click_track", it.next());
        }
        return i2;
    }

    final int j() {
        Iterator<d> it = this.t.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2++;
            a("nurl_track", it.next());
        }
        return i2;
    }

    final int k() {
        Iterator<d> it = this.u.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2++;
            a("lurl_track", it.next());
        }
        return i2;
    }
}
