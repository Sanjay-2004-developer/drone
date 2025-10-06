package com.iab.omid.library.ironsrc.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import com.iab.omid.library.ironsrc.internal.C6704c;
import com.iab.omid.library.ironsrc.processor.C6711b;
import com.iab.omid.library.ironsrc.processor.InterfaceC6710a;
import com.iab.omid.library.ironsrc.utils.C6719c;
import com.iab.omid.library.ironsrc.utils.C6722f;
import com.iab.omid.library.ironsrc.utils.C6724h;
import com.iab.omid.library.ironsrc.walking.C6728a;
import com.iab.omid.library.ironsrc.walking.async.C6731c;
import com.iab.omid.library.ironsrc.weakreference.C6737a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TreeWalker implements InterfaceC6710a.a {

    /* renamed from: i */
    private static TreeWalker f14248i = new TreeWalker();

    /* renamed from: j */
    private static Handler f14249j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private static Handler f14250k = null;

    /* renamed from: l */
    private static final Runnable f14251l = new RunnableC6726b();

    /* renamed from: m */
    private static final Runnable f14252m = new RunnableC6727c();

    /* renamed from: b */
    private int f14254b;

    /* renamed from: h */
    private long f14260h;

    /* renamed from: a */
    private List<TreeWalkerTimeLogger> f14253a = new ArrayList();

    /* renamed from: c */
    private boolean f14255c = false;

    /* renamed from: d */
    private final List<C6737a> f14256d = new ArrayList();

    /* renamed from: f */
    private C6728a f14258f = new C6728a();

    /* renamed from: e */
    private C6711b f14257e = new C6711b();

    /* renamed from: g */
    private C6735b f14259g = new C6735b(new C6731c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i2, long j2);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i2, long j2);
    }

    /* renamed from: com.iab.omid.library.ironsrc.walking.TreeWalker$a */
    class RunnableC6725a implements Runnable {
        RunnableC6725a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f14259g.m20027b();
        }
    }

    /* renamed from: com.iab.omid.library.ironsrc.walking.TreeWalker$b */
    class RunnableC6726b implements Runnable {
        RunnableC6726b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m19990l();
        }
    }

    /* renamed from: com.iab.omid.library.ironsrc.walking.TreeWalker$c */
    class RunnableC6727c implements Runnable {
        RunnableC6727c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f14250k != null) {
                TreeWalker.f14250k.post(TreeWalker.f14251l);
                TreeWalker.f14250k.postDelayed(TreeWalker.f14252m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* renamed from: a */
    private void m19978a(long j2) {
        if (this.f14253a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f14253a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f14254b, TimeUnit.NANOSECONDS.toMillis(j2));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f14254b, j2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m19979a(View view, InterfaceC6710a interfaceC6710a, JSONObject jSONObject, EnumC6736c enumC6736c, boolean z) {
        interfaceC6710a.mo19891a(view, jSONObject, this, enumC6736c == EnumC6736c.PARENT_VIEW, z);
    }

    /* renamed from: a */
    private void m19980a(String str, View view, JSONObject jSONObject) {
        InterfaceC6710a m19894b = this.f14257e.m19894b();
        String m20001b = this.f14258f.m20001b(str);
        if (m20001b != null) {
            JSONObject mo19890a = m19894b.mo19890a(view);
            C6719c.m19937a(mo19890a, str);
            C6719c.m19943b(mo19890a, m20001b);
            C6719c.m19939a(jSONObject, mo19890a);
        }
    }

    /* renamed from: a */
    private boolean m19981a(View view, JSONObject jSONObject) {
        C6728a.a m20003c = this.f14258f.m20003c(view);
        if (m20003c == null) {
            return false;
        }
        C6719c.m19935a(jSONObject, m20003c);
        return true;
    }

    /* renamed from: b */
    private boolean m19984b(View view, JSONObject jSONObject) {
        String m20005d = this.f14258f.m20005d(view);
        if (m20005d == null) {
            return false;
        }
        C6719c.m19937a(jSONObject, m20005d);
        C6719c.m19936a(jSONObject, Boolean.valueOf(this.f14258f.m20009f(view)));
        this.f14258f.m20006d();
        return true;
    }

    /* renamed from: d */
    private void m19986d() {
        m19978a(C6722f.m19956b() - this.f14260h);
    }

    /* renamed from: e */
    private void m19987e() {
        this.f14254b = 0;
        this.f14256d.clear();
        this.f14255c = false;
        Iterator<C6694a> it = C6704c.m19844c().m19845a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().m19805e()) {
                this.f14255c = true;
                break;
            }
        }
        this.f14260h = C6722f.m19956b();
    }

    public static TreeWalker getInstance() {
        return f14248i;
    }

    /* renamed from: i */
    private void m19988i() {
        if (f14250k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f14250k = handler;
            handler.post(f14251l);
            f14250k.postDelayed(f14252m, 200L);
        }
    }

    /* renamed from: k */
    private void m19989k() {
        Handler handler = f14250k;
        if (handler != null) {
            handler.removeCallbacks(f14252m);
            f14250k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m19990l() {
        m19987e();
        m19991f();
        m19986d();
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC6710a.a
    /* renamed from: a */
    public void mo19892a(View view, InterfaceC6710a interfaceC6710a, JSONObject jSONObject, boolean z) {
        EnumC6736c m20007e;
        if (C6724h.m19974d(view) && (m20007e = this.f14258f.m20007e(view)) != EnumC6736c.UNDERLYING_VIEW) {
            JSONObject mo19890a = interfaceC6710a.mo19890a(view);
            C6719c.m19939a(jSONObject, mo19890a);
            if (!m19984b(view, mo19890a)) {
                boolean z2 = z || m19981a(view, mo19890a);
                if (this.f14255c && m20007e == EnumC6736c.OBSTRUCTION_VIEW && !z2) {
                    this.f14256d.add(new C6737a(view));
                }
                m19979a(view, interfaceC6710a, mo19890a, m20007e, z2);
            }
            this.f14254b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f14253a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f14253a.add(treeWalkerTimeLogger);
    }

    /* renamed from: f */
    void m19991f() {
        this.f14258f.m20008e();
        long m19956b = C6722f.m19956b();
        InterfaceC6710a m19893a = this.f14257e.m19893a();
        if (this.f14258f.m20002b().size() > 0) {
            Iterator<String> it = this.f14258f.m20002b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo19890a = m19893a.mo19890a(null);
                m19980a(next, this.f14258f.m19999a(next), mo19890a);
                C6719c.m19942b(mo19890a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f14259g.m20026a(mo19890a, hashSet, m19956b);
            }
        }
        if (this.f14258f.m20004c().size() > 0) {
            JSONObject mo19890a2 = m19893a.mo19890a(null);
            m19979a(null, m19893a, mo19890a2, EnumC6736c.PARENT_VIEW, false);
            C6719c.m19942b(mo19890a2);
            this.f14259g.m20028b(mo19890a2, this.f14258f.m20004c(), m19956b);
            if (this.f14255c) {
                Iterator<C6694a> it2 = C6704c.m19844c().m19845a().iterator();
                while (it2.hasNext()) {
                    it2.next().m19801a(this.f14256d);
                }
            }
        } else {
            this.f14259g.m20027b();
        }
        this.f14258f.m20000a();
    }

    /* renamed from: g */
    public void m19992g() {
        m19989k();
    }

    /* renamed from: h */
    public void m19993h() {
        m19988i();
    }

    /* renamed from: j */
    public void m19994j() {
        m19992g();
        this.f14253a.clear();
        f14249j.post(new RunnableC6725a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f14253a.contains(treeWalkerTimeLogger)) {
            this.f14253a.remove(treeWalkerTimeLogger);
        }
    }
}
