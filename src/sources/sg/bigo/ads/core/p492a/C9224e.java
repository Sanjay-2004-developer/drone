package sg.bigo.ads.core.p492a;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9118c;

/* renamed from: sg.bigo.ads.core.a.e */
/* loaded from: classes4.dex */
public final class C9224e {

    /* renamed from: a */
    final a f27163a;

    /* renamed from: sg.bigo.ads.core.a.e$a */
    public interface a {
        /* renamed from: a */
        void mo31001a(List<C9232m> list, List<C9232m> list2, long j2);
    }

    /* renamed from: sg.bigo.ads.core.a.e$b */
    class b implements Runnable {

        /* renamed from: b */
        private final LinkedList<C9232m> f27165b;

        /* renamed from: c */
        private final long f27166c;

        /* renamed from: d */
        private final List<C9232m> f27167d;

        /* renamed from: e */
        private final List<C9232m> f27168e;

        private b(List<C9232m> list, long j2) {
            this.f27166c = j2;
            this.f27165b = new LinkedList<>(list);
            this.f27167d = new ArrayList();
            this.f27168e = new ArrayList();
        }

        /* synthetic */ b(C9224e c9224e, List list, long j2, byte b2) {
            this(list, j2);
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<C9232m> list;
            C9232m poll = this.f27165b.poll();
            if (poll == null) {
                C9224e c9224e = C9224e.this;
                List<C9232m> list2 = this.f27167d;
                List<C9232m> list3 = this.f27168e;
                long currentTimeMillis = System.currentTimeMillis();
                if (c9224e.f27163a != null) {
                    c9224e.f27163a.mo31001a(list2, list3, currentTimeMillis);
                    return;
                }
                return;
            }
            if (System.currentTimeMillis() - poll.f27232i <= this.f27166c) {
                poll.f27227d = 0;
                C9224e.m31008a(poll);
                list = this.f27167d;
            } else {
                list = this.f27168e;
            }
            list.add(poll);
            C9060c.m30440a(1, this, 100L);
        }
    }

    public C9224e(a aVar) {
        this.f27163a = aVar;
    }

    /* renamed from: a */
    public static void m31008a(C9232m c9232m) {
        c9232m.f27228e = System.currentTimeMillis();
        c9232m.f27229f = C9118c.m30712d(C9025a.f26104a, c9232m.f27225b);
        if (c9232m.f27229f == 1) {
            c9232m.f27230g = C9118c.m30713e(C9025a.f26104a, c9232m.f27225b);
        }
        C9080a.m30531a(0, 3, "AppCheckReport", "Check: " + c9232m.f27225b);
    }
}
