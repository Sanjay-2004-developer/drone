package sg.bigo.ads.core.d.b;

import android.content.ContentValues;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.bigo.ads.common.utils.p;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public Set<sg.bigo.ads.common.c.b.b> f19495a;

    /* renamed from: b, reason: collision with root package name */
    public Set<sg.bigo.ads.common.c.b.b> f19496b;

    /* renamed from: c, reason: collision with root package name */
    private final sg.bigo.ads.core.d.a.a f19497c;

    public c(sg.bigo.ads.core.d.a.a aVar) {
        this.f19497c = aVar;
        this.f19495a = p.a(aVar.f19468a);
        this.f19496b = p.a(aVar.f19468a);
        sg.bigo.ads.core.d.c.a.a(new Runnable() { // from class: sg.bigo.ads.core.d.b.c.1
            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                long currentTimeMillis = System.currentTimeMillis();
                sg.bigo.ads.common.k.a.a(0, 3, "StatsDbHelper", "clearStatInfo");
                sg.bigo.ads.common.k.a.a(0, 3, "StatsDbHelper", "clearStatInfo count = ".concat(String.valueOf(sg.bigo.ads.common.c.a.a.b("tb_stat", "expired_ts < ".concat(String.valueOf(currentTimeMillis)), null))));
                cVar.f19495a.addAll(cVar.e());
            }
        });
    }

    final synchronized List<sg.bigo.ads.common.c.b.b> a() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f19495a);
        Iterator<sg.bigo.ads.common.c.b.b> it = this.f19496b.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        this.f19495a.clear();
        this.f19496b.addAll(arrayList);
        return arrayList;
    }

    final synchronized void a(List<sg.bigo.ads.common.c.b.b> list, boolean z) {
        this.f19496b.removeAll(list);
        if (!z) {
            this.f19495a.addAll(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<sg.bigo.ads.common.c.b.b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().f18382a));
        }
        sg.bigo.ads.common.c.c.b.a(arrayList);
    }

    final synchronized void a(sg.bigo.ads.common.c.b.b bVar) {
        this.f19495a.add(bVar);
        sg.bigo.ads.common.k.a.a(0, 3, "StatsDbHelper", "insertStatInfo:" + bVar.toString());
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_id", bVar.f18383b);
        contentValues.put("event_info", bVar.f18384c);
        contentValues.put("expired_ts", Long.valueOf(bVar.f18385d));
        contentValues.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, bVar.f18386e);
        contentValues.put("ctime", Long.valueOf(bVar.f18387f == 0 ? System.currentTimeMillis() : bVar.f18387f));
        contentValues.put("mtime", Long.valueOf(bVar.f18388g == 0 ? System.currentTimeMillis() : bVar.f18388g));
        bVar.f18382a = sg.bigo.ads.common.c.a.a.a("tb_stat", contentValues);
    }

    final synchronized int b() {
        return this.f19495a.size();
    }

    final synchronized boolean c() {
        return this.f19495a.isEmpty();
    }

    public final synchronized void d() {
        if (this.f19495a.isEmpty()) {
            List<sg.bigo.ads.common.c.b.b> e2 = e();
            Iterator<sg.bigo.ads.common.c.b.b> it = this.f19496b.iterator();
            while (it.hasNext()) {
                e2.remove(it.next());
            }
            this.f19495a.addAll(e2);
        }
    }

    final List<sg.bigo.ads.common.c.b.b> e() {
        return sg.bigo.ads.common.c.c.b.a(this.f19497c.a());
    }

    public final synchronized void f() {
        this.f19496b.clear();
        this.f19495a.clear();
    }
}
