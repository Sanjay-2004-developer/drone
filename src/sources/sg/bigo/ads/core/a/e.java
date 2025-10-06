package sg.bigo.ads.core.a;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    final a f19299a;

    public interface a {
        void a(List<m> list, List<m> list2, long j2);
    }

    class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final LinkedList<m> f19301b;

        /* renamed from: c, reason: collision with root package name */
        private final long f19302c;

        /* renamed from: d, reason: collision with root package name */
        private final List<m> f19303d;

        /* renamed from: e, reason: collision with root package name */
        private final List<m> f19304e;

        private b(List<m> list, long j2) {
            this.f19302c = j2;
            this.f19301b = new LinkedList<>(list);
            this.f19303d = new ArrayList();
            this.f19304e = new ArrayList();
        }

        /* synthetic */ b(e eVar, List list, long j2, byte b2) {
            this(list, j2);
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<m> list;
            m poll = this.f19301b.poll();
            if (poll == null) {
                e eVar = e.this;
                List<m> list2 = this.f19303d;
                List<m> list3 = this.f19304e;
                long currentTimeMillis = System.currentTimeMillis();
                if (eVar.f19299a != null) {
                    eVar.f19299a.a(list2, list3, currentTimeMillis);
                    return;
                }
                return;
            }
            if (System.currentTimeMillis() - poll.f19368i <= this.f19302c) {
                poll.f19363d = 0;
                e.a(poll);
                list = this.f19303d;
            } else {
                list = this.f19304e;
            }
            list.add(poll);
            sg.bigo.ads.common.f.c.a(1, this, 100L);
        }
    }

    public e(a aVar) {
        this.f19299a = aVar;
    }

    public static void a(m mVar) {
        mVar.f19364e = System.currentTimeMillis();
        mVar.f19365f = sg.bigo.ads.common.utils.c.d(sg.bigo.ads.common.b.a.f18332a, mVar.f19361b);
        if (mVar.f19365f == 1) {
            mVar.f19366g = sg.bigo.ads.common.utils.c.e(sg.bigo.ads.common.b.a.f18332a, mVar.f19361b);
        }
        sg.bigo.ads.common.k.a.a(0, 3, "AppCheckReport", "Check: " + mVar.f19361b);
    }
}
