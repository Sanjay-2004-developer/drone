package sg.bigo.ads.core.p492a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.InterfaceC9057f;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9130o;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.core.a.n */
/* loaded from: classes4.dex */
public final class RunnableC9233n implements Runnable {

    /* renamed from: a */
    public C9221b f27236a;

    /* renamed from: b */
    public C9228i f27237b;

    /* renamed from: c */
    public List<C9232m> f27238c;

    /* renamed from: d */
    public InterfaceC9057f f27239d;

    /* renamed from: e */
    final AtomicBoolean f27240e;

    /* renamed from: sg.bigo.ads.core.a.n$a */
    public static class a {

        /* renamed from: a */
        private static final RunnableC9233n f27249a = new RunnableC9233n(0);
    }

    private RunnableC9233n() {
        this.f27240e = new AtomicBoolean(false);
    }

    /* synthetic */ RunnableC9233n(byte b2) {
        this();
    }

    /* renamed from: a */
    public static RunnableC9233n m31048a() {
        return a.f27249a;
    }

    /* renamed from: a */
    static /* synthetic */ void m31049a(RunnableC9233n runnableC9233n) {
        if (runnableC9233n.f27240e.compareAndSet(false, true)) {
            C9060c.m30439a(1, runnableC9233n);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m31050a(RunnableC9233n runnableC9233n, int i2) {
        if (i2 == -8) {
            runnableC9233n.f27237b.m31024e();
            C9252a.m31116a(3004, 10109, "Failed to decrypt the report data in server.");
        }
        runnableC9233n.f27240e.set(false);
    }

    /* renamed from: a */
    static /* synthetic */ void m31051a(RunnableC9233n runnableC9233n, final List list) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.a.n.4
            @Override // java.lang.Runnable
            public final void run() {
                C9231l.m31045b((List<C9232m>) list);
                RunnableC9233n.this.f27238c.removeAll(list);
                RunnableC9233n.this.f27240e.set(false);
                RunnableC9233n.m31049a(RunnableC9233n.this);
            }
        });
    }

    /* renamed from: a */
    public final void m31053a(final List<C9232m> list) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.a.n.2
            @Override // java.lang.Runnable
            public final void run() {
                if (list.isEmpty()) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C9232m) it.next()).f27226c = 1;
                }
                C9231l.m31043a((List<C9232m>) list);
                RunnableC9233n.this.f27238c.addAll(list);
                RunnableC9233n.m31049a(RunnableC9233n.this);
            }
        });
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f27238c.isEmpty()) {
            this.f27240e.set(false);
            return;
        }
        C9223d.m31007a(this.f27238c, this.f27236a.m30997c());
        final ArrayList arrayList = new ArrayList(this.f27238c.subList(0, Math.min(20, this.f27238c.size())));
        if (arrayList.isEmpty()) {
            this.f27240e.set(false);
            return;
        }
        C9080a.m30531a(0, 3, "AppCheckReport", "Start report apps, size = " + arrayList.size());
        final String jSONArray = C9223d.m31006a(arrayList).toString();
        if (C9132q.m30789a((CharSequence) jSONArray)) {
            this.f27240e.set(false);
            return;
        }
        String m30760a = C9130o.m30760a(jSONArray, this.f27237b.m31023d());
        if (C9132q.m30789a((CharSequence) m30760a)) {
            this.f27240e.set(false);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("cur_index", Integer.valueOf(this.f27237b.m31022c()));
        hashMap.put("apps", m30760a);
        this.f27239d.mo30436a(hashMap, new InterfaceC9057f.a() { // from class: sg.bigo.ads.core.a.n.3
            @Override // sg.bigo.ads.common.InterfaceC9057f.a
            /* renamed from: a */
            public final void mo30437a(int i2, int i3, String str) {
                C9080a.m30532a(0, "AppCheckReport", "Fail to report apps: ".concat(String.valueOf(str)));
                RunnableC9233n.m31050a(RunnableC9233n.this, i3);
            }

            @Override // sg.bigo.ads.common.InterfaceC9057f.a
            /* renamed from: a */
            public final void mo30438a(String str) {
                C9135t.m30806a();
                RunnableC9233n.m31051a(RunnableC9233n.this, arrayList);
                if (C9132q.m30789a((CharSequence) str)) {
                    return;
                }
                String m30766b = C9130o.m30766b(str, RunnableC9233n.this.f27237b.m31023d());
                if (C9132q.m30789a((CharSequence) m30766b)) {
                    return;
                }
                try {
                    C9080a.m30531a(0, 3, "AppCheckReport", "Response data after report apps: ".concat(String.valueOf(m30766b)));
                    JSONObject jSONObject = new JSONObject(m30766b);
                    RunnableC9233n.this.f27237b.m31020a(jSONObject.optInt("next_index"), jSONObject.optString("next_key"));
                } catch (JSONException unused) {
                }
            }
        });
    }
}
