package sg.bigo.ads.core.b.b;

import android.content.ContentValues;
import androidx.work.PeriodicWorkRequest;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    final sg.bigo.ads.core.b.a.a f19428a;

    /* renamed from: b, reason: collision with root package name */
    public Set<sg.bigo.ads.common.c.b.a> f19429b;

    /* renamed from: c, reason: collision with root package name */
    public Set<sg.bigo.ads.common.c.b.a> f19430c;

    /* renamed from: d, reason: collision with root package name */
    long f19431d = 0;

    /* renamed from: e, reason: collision with root package name */
    a f19432e;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f19434a;

        /* renamed from: b, reason: collision with root package name */
        int f19435b;

        /* renamed from: c, reason: collision with root package name */
        int f19436c;

        /* renamed from: d, reason: collision with root package name */
        int f19437d;

        private a() {
        }

        static a a() {
            a aVar = new a();
            for (boolean z = true; z; z = false) {
                String m2 = sg.bigo.ads.common.o.a.m();
                if (q.a((CharSequence) m2)) {
                    break;
                }
                String[] split = m2.split(",");
                if (split.length != 4) {
                    break;
                }
                try {
                    aVar.f19434a = Integer.parseInt(split[0]);
                    aVar.f19435b = Integer.parseInt(split[1]);
                    aVar.f19436c = Integer.parseInt(split[2]);
                    aVar.f19437d = Integer.parseInt(split[3]);
                } catch (NumberFormatException unused) {
                }
            }
            return aVar;
        }

        final boolean b() {
            return ((this.f19434a + this.f19435b) + this.f19436c) + this.f19437d == 0;
        }

        final void c() {
            this.f19434a = 0;
            this.f19435b = 0;
            this.f19436c = 0;
            this.f19437d = 0;
            sg.bigo.ads.common.o.a.d(toString());
        }

        public final String toString() {
            return this.f19434a + "," + this.f19435b + "," + this.f19436c + "," + this.f19437d;
        }
    }

    public b(sg.bigo.ads.core.b.a.a aVar) {
        this.f19428a = aVar;
        this.f19429b = p.a(aVar.f19409a);
        this.f19430c = p.a(aVar.f19409a);
        sg.bigo.ads.core.b.c.b.a(new Runnable() { // from class: sg.bigo.ads.core.b.b.b.1
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                long currentTimeMillis = System.currentTimeMillis() - bVar.f19428a.f19411c;
                sg.bigo.ads.common.k.a.a(0, 3, "EventDbHelper", "clearEventInfo");
                sg.bigo.ads.common.k.a.a(0, 3, "EventDbHelper", "clearEventInfo count = ".concat(String.valueOf(sg.bigo.ads.common.c.a.a.b("tb_event", "ctime < ".concat(String.valueOf(currentTimeMillis)), null))));
                bVar.f19429b.addAll(bVar.f());
                bVar.f19431d = sg.bigo.ads.common.o.a.l();
                if (bVar.f19431d == 0) {
                    bVar.f19431d = System.currentTimeMillis();
                }
                bVar.f19432e = a.a();
                bVar.a();
            }
        });
    }

    final void a() {
        a aVar = this.f19432e;
        if (aVar == null || aVar.b()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.f19431d;
        if (currentTimeMillis - j2 >= PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
            sg.bigo.ads.core.d.a.a(j2, this.f19432e.f19434a, this.f19432e.f19435b, this.f19432e.f19436c, this.f19432e.f19437d);
            this.f19431d = currentTimeMillis;
            sg.bigo.ads.common.o.a.f(currentTimeMillis);
            this.f19432e.c();
        }
    }

    final synchronized void a(List<sg.bigo.ads.common.c.b.a> list, boolean z) {
        this.f19430c.removeAll(list);
        if (!z) {
            this.f19429b.addAll(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<sg.bigo.ads.common.c.b.a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().f18375a));
        }
        sg.bigo.ads.common.c.c.a.a(arrayList);
    }

    final synchronized void a(sg.bigo.ads.common.c.b.a aVar) {
        this.f19429b.add(aVar);
        char c2 = 0;
        sg.bigo.ads.common.k.a.a(0, 3, "EventDbHelper", "insertEventInfo:" + aVar.toString());
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_action", aVar.f18376b);
        contentValues.put("event_info", aVar.f18377c);
        contentValues.put("states", Integer.valueOf(aVar.f18378d));
        contentValues.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, aVar.f18379e);
        contentValues.put("ctime", Long.valueOf(aVar.f18380f == 0 ? System.currentTimeMillis() : aVar.f18380f));
        contentValues.put("mtime", Long.valueOf(aVar.f18381g == 0 ? System.currentTimeMillis() : aVar.f18381g));
        aVar.f18375a = sg.bigo.ads.common.c.a.a.a("tb_event", contentValues);
        a();
        a aVar2 = this.f19432e;
        String str = aVar.f18376b;
        switch (str.hashCode()) {
            case -1274499742:
                if (str.equals("filled")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 3327206:
                if (str.equals("load")) {
                    break;
                }
                c2 = 65535;
                break;
            case 120623625:
                if (str.equals("impression")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 860524583:
                if (str.equals("clicked")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            aVar2.f19434a++;
        } else if (c2 == 1) {
            aVar2.f19435b++;
        } else if (c2 == 2) {
            aVar2.f19436c++;
        } else if (c2 == 3) {
            aVar2.f19437d++;
        }
        sg.bigo.ads.common.o.a.d(aVar2.toString());
    }

    final synchronized List<sg.bigo.ads.common.c.b.a> b() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f19429b);
        Iterator<sg.bigo.ads.common.c.b.a> it = this.f19430c.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        this.f19429b.clear();
        this.f19430c.addAll(arrayList);
        return arrayList;
    }

    final synchronized int c() {
        return this.f19429b.size();
    }

    final synchronized boolean d() {
        return this.f19429b.isEmpty();
    }

    public final synchronized void e() {
        if (this.f19429b.isEmpty()) {
            List<sg.bigo.ads.common.c.b.a> f2 = f();
            Iterator<sg.bigo.ads.common.c.b.a> it = this.f19430c.iterator();
            while (it.hasNext()) {
                f2.remove(it.next());
            }
            this.f19429b.addAll(f2);
        }
    }

    final List<sg.bigo.ads.common.c.b.a> f() {
        return sg.bigo.ads.common.c.c.a.a(this.f19428a.a());
    }

    public final synchronized void g() {
        this.f19430c.clear();
        this.f19429b.clear();
    }
}
