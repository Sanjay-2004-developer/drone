package sg.bigo.ads.core.p493b.p495b;

import android.content.ContentValues;
import androidx.work.PeriodicWorkRequest;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.bigo.ads.common.p457c.p458a.C9029a;
import sg.bigo.ads.common.p457c.p459b.C9032a;
import sg.bigo.ads.common.p457c.p460c.C9035a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.utils.C9131p;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p493b.p494a.C9243a;
import sg.bigo.ads.core.p493b.p496c.C9248b;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.core.b.b.b */
/* loaded from: classes4.dex */
public final class C9246b {

    /* renamed from: a */
    final C9243a f27292a;

    /* renamed from: b */
    public Set<C9032a> f27293b;

    /* renamed from: c */
    public Set<C9032a> f27294c;

    /* renamed from: d */
    long f27295d = 0;

    /* renamed from: e */
    a f27296e;

    /* renamed from: sg.bigo.ads.core.b.b.b$a */
    static class a {

        /* renamed from: a */
        int f27298a;

        /* renamed from: b */
        int f27299b;

        /* renamed from: c */
        int f27300c;

        /* renamed from: d */
        int f27301d;

        private a() {
        }

        /* renamed from: a */
        static a m31090a() {
            a aVar = new a();
            for (boolean z = true; z; z = false) {
                String m30649m = C9108a.m30649m();
                if (C9132q.m30789a((CharSequence) m30649m)) {
                    break;
                }
                String[] split = m30649m.split(",");
                if (split.length != 4) {
                    break;
                }
                try {
                    aVar.f27298a = Integer.parseInt(split[0]);
                    aVar.f27299b = Integer.parseInt(split[1]);
                    aVar.f27300c = Integer.parseInt(split[2]);
                    aVar.f27301d = Integer.parseInt(split[3]);
                } catch (NumberFormatException unused) {
                }
            }
            return aVar;
        }

        /* renamed from: b */
        final boolean m31091b() {
            return ((this.f27298a + this.f27299b) + this.f27300c) + this.f27301d == 0;
        }

        /* renamed from: c */
        final void m31092c() {
            this.f27298a = 0;
            this.f27299b = 0;
            this.f27300c = 0;
            this.f27301d = 0;
            C9108a.m30636d(toString());
        }

        public final String toString() {
            return this.f27298a + "," + this.f27299b + "," + this.f27300c + "," + this.f27301d;
        }
    }

    public C9246b(C9243a c9243a) {
        this.f27292a = c9243a;
        this.f27293b = C9131p.m30772a(c9243a.f27273a);
        this.f27294c = C9131p.m30772a(c9243a.f27273a);
        C9248b.m31094a(new Runnable() { // from class: sg.bigo.ads.core.b.b.b.1
            @Override // java.lang.Runnable
            public final void run() {
                C9246b c9246b = C9246b.this;
                long currentTimeMillis = System.currentTimeMillis() - c9246b.f27292a.f27275c;
                C9080a.m30531a(0, 3, "EventDbHelper", "clearEventInfo");
                C9080a.m30531a(0, 3, "EventDbHelper", "clearEventInfo count = ".concat(String.valueOf(C9029a.m30270b("tb_event", "ctime < ".concat(String.valueOf(currentTimeMillis)), null))));
                c9246b.f27293b.addAll(c9246b.m31088f());
                c9246b.f27295d = C9108a.m30648l();
                if (c9246b.f27295d == 0) {
                    c9246b.f27295d = System.currentTimeMillis();
                }
                c9246b.f27296e = a.m31090a();
                c9246b.m31081a();
            }
        });
    }

    /* renamed from: a */
    final void m31081a() {
        a aVar = this.f27296e;
        if (aVar == null || aVar.m31091b()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.f27295d;
        if (currentTimeMillis - j2 >= PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
            C9252a.m31118a(j2, this.f27296e.f27298a, this.f27296e.f27299b, this.f27296e.f27300c, this.f27296e.f27301d);
            this.f27295d = currentTimeMillis;
            C9108a.m30641f(currentTimeMillis);
            this.f27296e.m31092c();
        }
    }

    /* renamed from: a */
    final synchronized void m31082a(List<C9032a> list, boolean z) {
        this.f27294c.removeAll(list);
        if (!z) {
            this.f27293b.addAll(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C9032a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().f26147a));
        }
        C9035a.m30288a(arrayList);
    }

    /* renamed from: a */
    final synchronized void m31083a(C9032a c9032a) {
        this.f27293b.add(c9032a);
        char c2 = 0;
        C9080a.m30531a(0, 3, "EventDbHelper", "insertEventInfo:" + c9032a.toString());
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_action", c9032a.f26148b);
        contentValues.put("event_info", c9032a.f26149c);
        contentValues.put("states", Integer.valueOf(c9032a.f26150d));
        contentValues.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, c9032a.f26151e);
        contentValues.put("ctime", Long.valueOf(c9032a.f26152f == 0 ? System.currentTimeMillis() : c9032a.f26152f));
        contentValues.put("mtime", Long.valueOf(c9032a.f26153g == 0 ? System.currentTimeMillis() : c9032a.f26153g));
        c9032a.f26147a = C9029a.m30265a("tb_event", contentValues);
        m31081a();
        a aVar = this.f27296e;
        String str = c9032a.f26148b;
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
            aVar.f27298a++;
        } else if (c2 == 1) {
            aVar.f27299b++;
        } else if (c2 == 2) {
            aVar.f27300c++;
        } else if (c2 == 3) {
            aVar.f27301d++;
        }
        C9108a.m30636d(aVar.toString());
    }

    /* renamed from: b */
    final synchronized List<C9032a> m31084b() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f27293b);
        Iterator<C9032a> it = this.f27294c.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        this.f27293b.clear();
        this.f27294c.addAll(arrayList);
        return arrayList;
    }

    /* renamed from: c */
    final synchronized int m31085c() {
        return this.f27293b.size();
    }

    /* renamed from: d */
    final synchronized boolean m31086d() {
        return this.f27293b.isEmpty();
    }

    /* renamed from: e */
    public final synchronized void m31087e() {
        if (this.f27293b.isEmpty()) {
            List<C9032a> m31088f = m31088f();
            Iterator<C9032a> it = this.f27294c.iterator();
            while (it.hasNext()) {
                m31088f.remove(it.next());
            }
            this.f27293b.addAll(m31088f);
        }
    }

    /* renamed from: f */
    final List<C9032a> m31088f() {
        return C9035a.m30289a(this.f27292a.m31072a());
    }

    /* renamed from: g */
    public final synchronized void m31089g() {
        this.f27294c.clear();
        this.f27293b.clear();
    }
}
