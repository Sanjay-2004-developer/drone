package sg.bigo.ads.core.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.f;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.core.a.e;
import sg.bigo.ads.core.a.f;
import sg.bigo.ads.core.a.h;
import sg.bigo.ads.core.a.n;

/* loaded from: classes4.dex */
public final class c implements e.a, h.a {

    /* renamed from: a, reason: collision with root package name */
    public sg.bigo.ads.api.a.e f19280a;

    /* renamed from: b, reason: collision with root package name */
    public b f19281b;

    /* renamed from: c, reason: collision with root package name */
    public i f19282c;

    /* renamed from: d, reason: collision with root package name */
    public i f19283d;

    /* renamed from: e, reason: collision with root package name */
    public long f19284e;

    /* renamed from: f, reason: collision with root package name */
    public h f19285f;

    /* renamed from: g, reason: collision with root package name */
    public List<m> f19286g;

    /* renamed from: h, reason: collision with root package name */
    public long f19287h;

    /* renamed from: i, reason: collision with root package name */
    public e f19288i;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f19298a = new c(0);
    }

    private c() {
    }

    /* synthetic */ c(byte b2) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        f fVar;
        if (this.f19280a == null) {
            return;
        }
        int i2 = 0;
        if (!sg.bigo.ads.common.o.a.p() && this.f19280a.f()) {
            boolean a2 = this.f19280a.a("inst_app").a();
            int i3 = a2;
            if (this.f19280a.a("remove_app").a()) {
                i3 = (a2 ? 1 : 0) | 2;
            }
            i2 = i3;
            if (this.f19280a.a("replace_app").a()) {
                i2 |= 4;
            }
        }
        fVar = f.a.f19313a;
        fVar.a(i2);
    }

    @Override // sg.bigo.ads.core.a.e.a
    public final void a(final List<m> list, final List<m> list2, final long j2) {
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.a.c.5
            @Override // java.lang.Runnable
            public final void run() {
                c.this.f19287h = j2;
                sg.bigo.ads.common.o.a.d(c.this.f19287h);
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(list2);
                c.this.f19286g.removeAll(arrayList);
                n.a.f19385a.a(list);
            }
        });
    }

    @Override // sg.bigo.ads.core.a.h.a
    public final void a(final g gVar) {
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.a.c.3
            @Override // java.lang.Runnable
            public final void run() {
                c.this.f19282c.a(gVar.f19316a, gVar.f19317b, gVar.f19318c);
                List<String> list = gVar.f19319d;
                if (list.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new m(it.next(), 0, 0));
                }
                l.a(arrayList);
                c.this.f19286g.addAll(arrayList);
                if (list.size() >= 100) {
                    sg.bigo.ads.core.d.a.a(3004, 10108, "The size of the app list is: " + list.size());
                }
            }
        });
    }

    public final void b() {
        if (this.f19281b.a() && System.currentTimeMillis() - this.f19284e >= this.f19281b.d()) {
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.a.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.f19284e = System.currentTimeMillis();
                    sg.bigo.ads.common.o.a.c(c.this.f19284e);
                    h hVar = c.this.f19285f;
                    c cVar = c.this;
                    sg.bigo.ads.common.k.a.a(0, 3, "AppCheckReport", "Start to fetch app list.");
                    HashMap hashMap = new HashMap();
                    hashMap.put("latest_config_timestamp", Long.valueOf(hVar.f19321b.f19324a));
                    hashMap.put("cur_index", Integer.valueOf(hVar.f19321b.c()));
                    hVar.f19320a.a(hashMap, new f.a() { // from class: sg.bigo.ads.core.a.h.1

                        /* renamed from: a */
                        final /* synthetic */ a f19322a;

                        AnonymousClass1(a cVar2) {
                            r2 = cVar2;
                        }

                        @Override // sg.bigo.ads.common.f.a
                        public final void a(int i2, int i3, String str) {
                            sg.bigo.ads.common.k.a.b("AppCheckReport", "Failed to fetch app list: ".concat(String.valueOf(str)));
                            if (i3 == -8) {
                                h.this.f19321b.e();
                                sg.bigo.ads.core.d.a.a(3004, 10109, "Failed to encrypt the app list data in server.");
                            }
                        }

                        @Override // sg.bigo.ads.common.f.a
                        public final void a(String str) {
                            if (q.a((CharSequence) str)) {
                                sg.bigo.ads.common.k.a.a(0, 3, "AppCheckReport", "Succeed to fetch newest app list, but not data return.");
                                return;
                            }
                            String b2 = sg.bigo.ads.common.utils.o.b(str, h.this.f19321b.d());
                            if (q.a((CharSequence) b2)) {
                                return;
                            }
                            try {
                                g gVar = new g(new JSONObject(b2));
                                t.a();
                                a aVar = r2;
                                if (aVar != null) {
                                    aVar.a(gVar);
                                }
                            } catch (JSONException unused) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void c() {
        if (this.f19281b.a() && System.currentTimeMillis() - this.f19287h >= this.f19281b.b()) {
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.a.c.4
                @Override // java.lang.Runnable
                public final void run() {
                    long c2 = c.this.f19281b.c();
                    d.a(c.this.f19286g, c2);
                    if (c.this.f19286g.isEmpty()) {
                        return;
                    }
                    sg.bigo.ads.common.f.c.a(1, new e.b(c.this.f19288i, new LinkedList(c.this.f19286g.subList(0, Math.min(c.this.f19281b.f19274a, c.this.f19286g.size()))), c2, (byte) 0), 100L);
                }
            });
        }
    }
}
