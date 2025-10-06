package sg.bigo.ads.core.p498d.p500b;

import android.content.ContentValues;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.bigo.ads.common.p457c.p458a.C9029a;
import sg.bigo.ads.common.p457c.p459b.C9033b;
import sg.bigo.ads.common.p457c.p460c.C9036b;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9131p;
import sg.bigo.ads.core.p498d.p499a.C9253a;
import sg.bigo.ads.core.p498d.p501c.C9259a;

/* renamed from: sg.bigo.ads.core.d.b.c */
/* loaded from: classes4.dex */
public final class C9257c {

    /* renamed from: a */
    public Set<C9033b> f27359a;

    /* renamed from: b */
    public Set<C9033b> f27360b;

    /* renamed from: c */
    private final C9253a f27361c;

    public C9257c(C9253a c9253a) {
        this.f27361c = c9253a;
        this.f27359a = C9131p.m30772a(c9253a.f27332a);
        this.f27360b = C9131p.m30772a(c9253a.f27332a);
        C9259a.m31195a(new Runnable() { // from class: sg.bigo.ads.core.d.b.c.1
            @Override // java.lang.Runnable
            public final void run() {
                C9257c c9257c = C9257c.this;
                long currentTimeMillis = System.currentTimeMillis();
                C9080a.m30531a(0, 3, "StatsDbHelper", "clearStatInfo");
                C9080a.m30531a(0, 3, "StatsDbHelper", "clearStatInfo count = ".concat(String.valueOf(C9029a.m30270b("tb_stat", "expired_ts < ".concat(String.valueOf(currentTimeMillis)), null))));
                c9257c.f27359a.addAll(c9257c.m31189e());
            }
        });
    }

    /* renamed from: a */
    final synchronized List<C9033b> m31183a() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f27359a);
        Iterator<C9033b> it = this.f27360b.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        this.f27359a.clear();
        this.f27360b.addAll(arrayList);
        return arrayList;
    }

    /* renamed from: a */
    final synchronized void m31184a(List<C9033b> list, boolean z) {
        this.f27360b.removeAll(list);
        if (!z) {
            this.f27359a.addAll(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C9033b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().f26154a));
        }
        C9036b.m30290a(arrayList);
    }

    /* renamed from: a */
    final synchronized void m31185a(C9033b c9033b) {
        this.f27359a.add(c9033b);
        C9080a.m30531a(0, 3, "StatsDbHelper", "insertStatInfo:" + c9033b.toString());
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_id", c9033b.f26155b);
        contentValues.put("event_info", c9033b.f26156c);
        contentValues.put("expired_ts", Long.valueOf(c9033b.f26157d));
        contentValues.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, c9033b.f26158e);
        contentValues.put("ctime", Long.valueOf(c9033b.f26159f == 0 ? System.currentTimeMillis() : c9033b.f26159f));
        contentValues.put("mtime", Long.valueOf(c9033b.f26160g == 0 ? System.currentTimeMillis() : c9033b.f26160g));
        c9033b.f26154a = C9029a.m30265a("tb_stat", contentValues);
    }

    /* renamed from: b */
    final synchronized int m31186b() {
        return this.f27359a.size();
    }

    /* renamed from: c */
    final synchronized boolean m31187c() {
        return this.f27359a.isEmpty();
    }

    /* renamed from: d */
    public final synchronized void m31188d() {
        if (this.f27359a.isEmpty()) {
            List<C9033b> m31189e = m31189e();
            Iterator<C9033b> it = this.f27360b.iterator();
            while (it.hasNext()) {
                m31189e.remove(it.next());
            }
            this.f27359a.addAll(m31189e);
        }
    }

    /* renamed from: e */
    final List<C9033b> m31189e() {
        return C9036b.m30291a(this.f27361c.m31170a());
    }

    /* renamed from: f */
    public final synchronized void m31190f() {
        this.f27360b.clear();
        this.f27359a.clear();
    }
}
