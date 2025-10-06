package sg.bigo.ads.core.a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import sg.bigo.ads.core.a.k;

/* loaded from: classes4.dex */
public final class f implements k.a {

    /* renamed from: a, reason: collision with root package name */
    final Map<m, b> f19305a;

    /* renamed from: b, reason: collision with root package name */
    public j f19306b;

    /* renamed from: c, reason: collision with root package name */
    public sg.bigo.ads.core.a.a f19307c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f19308d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final f f19313a = new f(0);
    }

    class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final m f19315b;

        b(m mVar) {
            this.f19315b = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f19315b.f19363d = 5;
            e.a(this.f19315b);
            f.this.f19305a.remove(this.f19315b);
            f.a((List<m>) Collections.singletonList(this.f19315b));
        }
    }

    private f() {
        this.f19305a = new ConcurrentHashMap();
        this.f19308d = false;
    }

    /* synthetic */ f(byte b2) {
        this();
    }

    private void a() {
        if (this.f19308d) {
            return;
        }
        this.f19308d = true;
        k.a(sg.bigo.ads.common.b.a.f18332a, this, this.f19307c);
    }

    static void a(List<m> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n.a().a(list);
    }

    static /* synthetic */ void a(f fVar, m mVar, long j2) {
        fVar.a();
        if (fVar.f19305a.containsKey(mVar)) {
            return;
        }
        mVar.f19367h = System.currentTimeMillis() + j2;
        b bVar = fVar.new b(mVar);
        fVar.f19305a.put(mVar, bVar);
        if (!mVar.a()) {
            l.a(mVar);
        }
        sg.bigo.ads.common.f.c.a(1, bVar, j2);
    }

    public final void a(int i2) {
        j jVar = this.f19306b;
        if (jVar == null || i2 == jVar.f19331a) {
            return;
        }
        this.f19306b.f19331a = i2;
        if (this.f19306b.a()) {
            a();
        }
    }

    @Override // sg.bigo.ads.core.a.k.a
    public final void a(String str, long j2) {
        sg.bigo.ads.common.k.a.a(0, 3, "AppCheckReport", "Received app installation: " + str + ", firstInstallTime=" + j2);
        j jVar = this.f19306b;
        if (jVar != null) {
            jVar.a(0, str, j2);
        }
        ArrayList<m> arrayList = new ArrayList();
        for (m mVar : this.f19305a.keySet()) {
            if (TextUtils.equals(str, mVar.f19361b)) {
                mVar.f19363d = 4;
                mVar.f19364e = System.currentTimeMillis();
                mVar.f19365f = 1;
                mVar.f19366g = j2;
                arrayList.add(mVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        for (m mVar2 : arrayList) {
            sg.bigo.ads.common.f.c.a(this.f19305a.get(mVar2));
            this.f19305a.remove(mVar2);
        }
        a(arrayList);
    }

    @Override // sg.bigo.ads.core.a.k.a
    public final void a(String str, long j2, long j3) {
        sg.bigo.ads.common.k.a.a(0, 3, "AppCheckReport", "Received app replace: " + str + ", firstInstallTime=" + j2 + ", lastUpdateTime=" + j3);
        j jVar = this.f19306b;
        if (jVar != null) {
            jVar.a(2, str, j3);
        }
    }

    public final void a(final m mVar, final long j2) {
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.a.f.2
            @Override // java.lang.Runnable
            public final void run() {
                f.a(f.this, mVar, j2);
            }
        });
    }

    @Override // sg.bigo.ads.core.a.k.a
    public final void b(String str, long j2) {
        sg.bigo.ads.common.k.a.a(0, 3, "AppCheckReport", "Received app remove: " + str + ", uninstallTime=" + j2);
        j jVar = this.f19306b;
        if (jVar != null) {
            jVar.a(1, str, j2);
        }
    }
}
