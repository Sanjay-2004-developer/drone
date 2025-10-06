package sg.bigo.ads.core.p492a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.p454a.InterfaceC8995e;
import sg.bigo.ads.common.InterfaceC9057f;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.utils.C9130o;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.core.p492a.C9224e;
import sg.bigo.ads.core.p492a.C9225f;
import sg.bigo.ads.core.p492a.C9227h;
import sg.bigo.ads.core.p492a.RunnableC9233n;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.core.a.c */
/* loaded from: classes4.dex */
public final class C9222c implements C9224e.a, C9227h.a {

    /* renamed from: a */
    public InterfaceC8995e f27144a;

    /* renamed from: b */
    public C9221b f27145b;

    /* renamed from: c */
    public C9228i f27146c;

    /* renamed from: d */
    public C9228i f27147d;

    /* renamed from: e */
    public long f27148e;

    /* renamed from: f */
    public C9227h f27149f;

    /* renamed from: g */
    public List<C9232m> f27150g;

    /* renamed from: h */
    public long f27151h;

    /* renamed from: i */
    public C9224e f27152i;

    /* renamed from: sg.bigo.ads.core.a.c$a */
    public static class a {

        /* renamed from: a */
        private static final C9222c f27162a = new C9222c(0);
    }

    private C9222c() {
    }

    /* synthetic */ C9222c(byte b2) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m31000a() {
        C9225f c9225f;
        if (this.f27144a == null) {
            return;
        }
        int i2 = 0;
        if (!C9108a.m30652p() && this.f27144a.mo29992f()) {
            boolean m29979a = this.f27144a.mo29988a("inst_app").m29979a();
            int i3 = m29979a;
            if (this.f27144a.mo29988a("remove_app").m29979a()) {
                i3 = (m29979a ? 1 : 0) | 2;
            }
            i2 = i3;
            if (this.f27144a.mo29988a("replace_app").m29979a()) {
                i2 |= 4;
            }
        }
        c9225f = C9225f.a.f27177a;
        c9225f.m31012a(i2);
    }

    @Override // sg.bigo.ads.core.p492a.C9224e.a
    /* renamed from: a */
    public final void mo31001a(final List<C9232m> list, final List<C9232m> list2, final long j2) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.a.c.5
            @Override // java.lang.Runnable
            public final void run() {
                C9222c.this.f27151h = j2;
                C9108a.m30635d(C9222c.this.f27151h);
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(list2);
                C9222c.this.f27150g.removeAll(arrayList);
                RunnableC9233n.a.f27249a.m31053a(list);
            }
        });
    }

    @Override // sg.bigo.ads.core.p492a.C9227h.a
    /* renamed from: a */
    public final void mo31002a(final C9226g c9226g) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.a.c.3
            @Override // java.lang.Runnable
            public final void run() {
                C9222c.this.f27146c.m31021a(c9226g.f27180a, c9226g.f27181b, c9226g.f27182c);
                List<String> list = c9226g.f27183d;
                if (list.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C9232m(it.next(), 0, 0));
                }
                C9231l.m31043a(arrayList);
                C9222c.this.f27150g.addAll(arrayList);
                if (list.size() >= 100) {
                    C9252a.m31116a(3004, 10108, "The size of the app list is: " + list.size());
                }
            }
        });
    }

    /* renamed from: b */
    public final void m31003b() {
        if (this.f27145b.m30995a() && System.currentTimeMillis() - this.f27148e >= this.f27145b.m30998d()) {
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.a.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    C9222c.this.f27148e = System.currentTimeMillis();
                    C9108a.m30632c(C9222c.this.f27148e);
                    C9227h c9227h = C9222c.this.f27149f;
                    C9222c c9222c = C9222c.this;
                    C9080a.m30531a(0, 3, "AppCheckReport", "Start to fetch app list.");
                    HashMap hashMap = new HashMap();
                    hashMap.put("latest_config_timestamp", Long.valueOf(c9227h.f27185b.f27188a));
                    hashMap.put("cur_index", Integer.valueOf(c9227h.f27185b.m31022c()));
                    c9227h.f27184a.mo30436a(hashMap, new InterfaceC9057f.a() { // from class: sg.bigo.ads.core.a.h.1

                        /* renamed from: a */
                        final /* synthetic */ a f27186a;

                        AnonymousClass1(a c9222c2) {
                            r2 = c9222c2;
                        }

                        @Override // sg.bigo.ads.common.InterfaceC9057f.a
                        /* renamed from: a */
                        public final void mo30437a(int i2, int i3, String str) {
                            C9080a.m30535b("AppCheckReport", "Failed to fetch app list: ".concat(String.valueOf(str)));
                            if (i3 == -8) {
                                C9227h.this.f27185b.m31024e();
                                C9252a.m31116a(3004, 10109, "Failed to encrypt the app list data in server.");
                            }
                        }

                        @Override // sg.bigo.ads.common.InterfaceC9057f.a
                        /* renamed from: a */
                        public final void mo30438a(String str) {
                            if (C9132q.m30789a((CharSequence) str)) {
                                C9080a.m30531a(0, 3, "AppCheckReport", "Succeed to fetch newest app list, but not data return.");
                                return;
                            }
                            String m30766b = C9130o.m30766b(str, C9227h.this.f27185b.m31023d());
                            if (C9132q.m30789a((CharSequence) m30766b)) {
                                return;
                            }
                            try {
                                C9226g c9226g = new C9226g(new JSONObject(m30766b));
                                C9135t.m30806a();
                                a aVar = r2;
                                if (aVar != null) {
                                    aVar.mo31002a(c9226g);
                                }
                            } catch (JSONException unused) {
                            }
                        }
                    });
                }
            });
        }
    }

    /* renamed from: c */
    public final void m31004c() {
        if (this.f27145b.m30995a() && System.currentTimeMillis() - this.f27151h >= this.f27145b.m30996b()) {
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.a.c.4
                @Override // java.lang.Runnable
                public final void run() {
                    long m30997c = C9222c.this.f27145b.m30997c();
                    C9223d.m31007a(C9222c.this.f27150g, m30997c);
                    if (C9222c.this.f27150g.isEmpty()) {
                        return;
                    }
                    C9060c.m30440a(1, new C9224e.b(C9222c.this.f27152i, new LinkedList(C9222c.this.f27150g.subList(0, Math.min(C9222c.this.f27145b.f27138a, C9222c.this.f27150g.size()))), m30997c, (byte) 0), 100L);
                }
            });
        }
    }
}
