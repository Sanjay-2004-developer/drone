package com.iab.omid.library.applovin.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.applovin.adsession.C6548a;
import com.iab.omid.library.applovin.internal.C6558c;
import com.iab.omid.library.applovin.processor.C6565b;
import com.iab.omid.library.applovin.processor.InterfaceC6564a;
import com.iab.omid.library.applovin.utils.C6573c;
import com.iab.omid.library.applovin.utils.C6576f;
import com.iab.omid.library.applovin.utils.C6578h;
import com.iab.omid.library.applovin.walking.C6582a;
import com.iab.omid.library.applovin.walking.async.C6585c;
import com.iab.omid.library.applovin.weakreference.C6591a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TreeWalker implements InterfaceC6564a.a {

    /* renamed from: i */
    private static TreeWalker f13818i = new TreeWalker();

    /* renamed from: j */
    private static Handler f13819j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private static Handler f13820k = null;

    /* renamed from: l */
    private static final Runnable f13821l = new RunnableC6580b();

    /* renamed from: m */
    private static final Runnable f13822m = new RunnableC6581c();

    /* renamed from: b */
    private int f13824b;

    /* renamed from: h */
    private long f13830h;

    /* renamed from: a */
    private List<TreeWalkerTimeLogger> f13823a = new ArrayList();

    /* renamed from: c */
    private boolean f13825c = false;

    /* renamed from: d */
    private final List<C6591a> f13826d = new ArrayList();

    /* renamed from: f */
    private C6582a f13828f = new C6582a();

    /* renamed from: e */
    private C6565b f13827e = new C6565b();

    /* renamed from: g */
    private C6589b f13829g = new C6589b(new C6585c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i2, long j2);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i2, long j2);
    }

    /* renamed from: com.iab.omid.library.applovin.walking.TreeWalker$a */
    class RunnableC6579a implements Runnable {
        RunnableC6579a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f13829g.m19443b();
        }
    }

    /* renamed from: com.iab.omid.library.applovin.walking.TreeWalker$b */
    class RunnableC6580b implements Runnable {
        RunnableC6580b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m19406l();
        }
    }

    /* renamed from: com.iab.omid.library.applovin.walking.TreeWalker$c */
    class RunnableC6581c implements Runnable {
        RunnableC6581c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f13820k != null) {
                TreeWalker.f13820k.post(TreeWalker.f13821l);
                TreeWalker.f13820k.postDelayed(TreeWalker.f13822m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* renamed from: a */
    private void m19394a(long j2) {
        if (this.f13823a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f13823a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f13824b, TimeUnit.NANOSECONDS.toMillis(j2));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f13824b, j2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m19395a(View view, InterfaceC6564a interfaceC6564a, JSONObject jSONObject, EnumC6590c enumC6590c, boolean z) {
        interfaceC6564a.mo19307a(view, jSONObject, this, enumC6590c == EnumC6590c.PARENT_VIEW, z);
    }

    /* renamed from: a */
    private void m19396a(String str, View view, JSONObject jSONObject) {
        InterfaceC6564a m19310b = this.f13827e.m19310b();
        String m19417b = this.f13828f.m19417b(str);
        if (m19417b != null) {
            JSONObject mo19306a = m19310b.mo19306a(view);
            C6573c.m19353a(mo19306a, str);
            C6573c.m19359b(mo19306a, m19417b);
            C6573c.m19355a(jSONObject, mo19306a);
        }
    }

    /* renamed from: a */
    private boolean m19397a(View view, JSONObject jSONObject) {
        C6582a.a m19419c = this.f13828f.m19419c(view);
        if (m19419c == null) {
            return false;
        }
        C6573c.m19351a(jSONObject, m19419c);
        return true;
    }

    /* renamed from: b */
    private boolean m19400b(View view, JSONObject jSONObject) {
        String m19421d = this.f13828f.m19421d(view);
        if (m19421d == null) {
            return false;
        }
        C6573c.m19353a(jSONObject, m19421d);
        C6573c.m19352a(jSONObject, Boolean.valueOf(this.f13828f.m19425f(view)));
        this.f13828f.m19422d();
        return true;
    }

    /* renamed from: d */
    private void m19402d() {
        m19394a(C6576f.m19372b() - this.f13830h);
    }

    /* renamed from: e */
    private void m19403e() {
        this.f13824b = 0;
        this.f13826d.clear();
        this.f13825c = false;
        Iterator<C6548a> it = C6558c.m19261c().m19262a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().m19222e()) {
                this.f13825c = true;
                break;
            }
        }
        this.f13830h = C6576f.m19372b();
    }

    public static TreeWalker getInstance() {
        return f13818i;
    }

    /* renamed from: i */
    private void m19404i() {
        if (f13820k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f13820k = handler;
            handler.post(f13821l);
            f13820k.postDelayed(f13822m, 200L);
        }
    }

    /* renamed from: k */
    private void m19405k() {
        Handler handler = f13820k;
        if (handler != null) {
            handler.removeCallbacks(f13822m);
            f13820k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m19406l() {
        m19403e();
        m19407f();
        m19402d();
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC6564a.a
    /* renamed from: a */
    public void mo19308a(View view, InterfaceC6564a interfaceC6564a, JSONObject jSONObject, boolean z) {
        EnumC6590c m19423e;
        if (C6578h.m19390d(view) && (m19423e = this.f13828f.m19423e(view)) != EnumC6590c.UNDERLYING_VIEW) {
            JSONObject mo19306a = interfaceC6564a.mo19306a(view);
            C6573c.m19355a(jSONObject, mo19306a);
            if (!m19400b(view, mo19306a)) {
                boolean z2 = z || m19397a(view, mo19306a);
                if (this.f13825c && m19423e == EnumC6590c.OBSTRUCTION_VIEW && !z2) {
                    this.f13826d.add(new C6591a(view));
                }
                m19395a(view, interfaceC6564a, mo19306a, m19423e, z2);
            }
            this.f13824b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f13823a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f13823a.add(treeWalkerTimeLogger);
    }

    /* renamed from: f */
    void m19407f() {
        this.f13828f.m19424e();
        long m19372b = C6576f.m19372b();
        InterfaceC6564a m19309a = this.f13827e.m19309a();
        if (this.f13828f.m19418b().size() > 0) {
            Iterator<String> it = this.f13828f.m19418b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo19306a = m19309a.mo19306a(null);
                m19396a(next, this.f13828f.m19415a(next), mo19306a);
                C6573c.m19358b(mo19306a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f13829g.m19442a(mo19306a, hashSet, m19372b);
            }
        }
        if (this.f13828f.m19420c().size() > 0) {
            JSONObject mo19306a2 = m19309a.mo19306a(null);
            m19395a(null, m19309a, mo19306a2, EnumC6590c.PARENT_VIEW, false);
            C6573c.m19358b(mo19306a2);
            this.f13829g.m19444b(mo19306a2, this.f13828f.m19420c(), m19372b);
            if (this.f13825c) {
                Iterator<C6548a> it2 = C6558c.m19261c().m19262a().iterator();
                while (it2.hasNext()) {
                    it2.next().m19218a(this.f13826d);
                }
            }
        } else {
            this.f13829g.m19443b();
        }
        this.f13828f.m19416a();
    }

    /* renamed from: g */
    public void m19408g() {
        m19405k();
    }

    /* renamed from: h */
    public void m19409h() {
        m19404i();
    }

    /* renamed from: j */
    public void m19410j() {
        m19408g();
        this.f13823a.clear();
        f13819j.post(new RunnableC6579a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f13823a.contains(treeWalkerTimeLogger)) {
            this.f13823a.remove(treeWalkerTimeLogger);
        }
    }
}
