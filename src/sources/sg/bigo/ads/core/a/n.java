package sg.bigo.ads.core.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.f;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes4.dex */
public final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public b f19372a;

    /* renamed from: b, reason: collision with root package name */
    public i f19373b;

    /* renamed from: c, reason: collision with root package name */
    public List<m> f19374c;

    /* renamed from: d, reason: collision with root package name */
    public sg.bigo.ads.common.f f19375d;

    /* renamed from: e, reason: collision with root package name */
    final AtomicBoolean f19376e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final n f19385a = new n(0);
    }

    private n() {
        this.f19376e = new AtomicBoolean(false);
    }

    /* synthetic */ n(byte b2) {
        this();
    }

    public static n a() {
        return a.f19385a;
    }

    static /* synthetic */ void a(n nVar) {
        if (nVar.f19376e.compareAndSet(false, true)) {
            sg.bigo.ads.common.f.c.a(1, nVar);
        }
    }

    static /* synthetic */ void a(n nVar, int i2) {
        if (i2 == -8) {
            nVar.f19373b.e();
            sg.bigo.ads.core.d.a.a(3004, 10109, "Failed to decrypt the report data in server.");
        }
        nVar.f19376e.set(false);
    }

    static /* synthetic */ void a(n nVar, final List list) {
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.a.n.4
            @Override // java.lang.Runnable
            public final void run() {
                l.b((List<m>) list);
                n.this.f19374c.removeAll(list);
                n.this.f19376e.set(false);
                n.a(n.this);
            }
        });
    }

    public final void a(final List<m> list) {
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.a.n.2
            @Override // java.lang.Runnable
            public final void run() {
                if (list.isEmpty()) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).f19362c = 1;
                }
                l.a((List<m>) list);
                n.this.f19374c.addAll(list);
                n.a(n.this);
            }
        });
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f19374c.isEmpty()) {
            this.f19376e.set(false);
            return;
        }
        d.a(this.f19374c, this.f19372a.c());
        final ArrayList arrayList = new ArrayList(this.f19374c.subList(0, Math.min(20, this.f19374c.size())));
        if (arrayList.isEmpty()) {
            this.f19376e.set(false);
            return;
        }
        sg.bigo.ads.common.k.a.a(0, 3, "AppCheckReport", "Start report apps, size = " + arrayList.size());
        final String jSONArray = d.a(arrayList).toString();
        if (q.a((CharSequence) jSONArray)) {
            this.f19376e.set(false);
            return;
        }
        String a2 = sg.bigo.ads.common.utils.o.a(jSONArray, this.f19373b.d());
        if (q.a((CharSequence) a2)) {
            this.f19376e.set(false);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("cur_index", Integer.valueOf(this.f19373b.c()));
        hashMap.put("apps", a2);
        this.f19375d.a(hashMap, new f.a() { // from class: sg.bigo.ads.core.a.n.3
            @Override // sg.bigo.ads.common.f.a
            public final void a(int i2, int i3, String str) {
                sg.bigo.ads.common.k.a.a(0, "AppCheckReport", "Fail to report apps: ".concat(String.valueOf(str)));
                n.a(n.this, i3);
            }

            @Override // sg.bigo.ads.common.f.a
            public final void a(String str) {
                t.a();
                n.a(n.this, arrayList);
                if (q.a((CharSequence) str)) {
                    return;
                }
                String b2 = sg.bigo.ads.common.utils.o.b(str, n.this.f19373b.d());
                if (q.a((CharSequence) b2)) {
                    return;
                }
                try {
                    sg.bigo.ads.common.k.a.a(0, 3, "AppCheckReport", "Response data after report apps: ".concat(String.valueOf(b2)));
                    JSONObject jSONObject = new JSONObject(b2);
                    n.this.f19373b.a(jSONObject.optInt("next_index"), jSONObject.optString("next_key"));
                } catch (JSONException unused) {
                }
            }
        });
    }
}
