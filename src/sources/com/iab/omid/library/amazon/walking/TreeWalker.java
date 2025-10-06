package com.iab.omid.library.amazon.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.internal.C6512c;
import com.iab.omid.library.amazon.processor.C6519b;
import com.iab.omid.library.amazon.processor.InterfaceC6518a;
import com.iab.omid.library.amazon.utils.C6527c;
import com.iab.omid.library.amazon.utils.C6530f;
import com.iab.omid.library.amazon.utils.C6532h;
import com.iab.omid.library.amazon.walking.C6536a;
import com.iab.omid.library.amazon.walking.async.C6539c;
import com.iab.omid.library.amazon.weakreference.C6545a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TreeWalker implements InterfaceC6518a.a {

    /* renamed from: i */
    private static TreeWalker f13690i = new TreeWalker();

    /* renamed from: j */
    private static Handler f13691j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private static Handler f13692k = null;

    /* renamed from: l */
    private static final Runnable f13693l = new RunnableC6534b();

    /* renamed from: m */
    private static final Runnable f13694m = new RunnableC6535c();

    /* renamed from: b */
    private int f13696b;

    /* renamed from: h */
    private long f13702h;

    /* renamed from: a */
    private List<TreeWalkerTimeLogger> f13695a = new ArrayList();

    /* renamed from: c */
    private boolean f13697c = false;

    /* renamed from: d */
    private final List<C6545a> f13698d = new ArrayList();

    /* renamed from: f */
    private C6536a f13700f = new C6536a();

    /* renamed from: e */
    private C6519b f13699e = new C6519b();

    /* renamed from: g */
    private C6543b f13701g = new C6543b(new C6539c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i2, long j2);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i2, long j2);
    }

    /* renamed from: com.iab.omid.library.amazon.walking.TreeWalker$a */
    class RunnableC6533a implements Runnable {
        RunnableC6533a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f13701g.m19209b();
        }
    }

    /* renamed from: com.iab.omid.library.amazon.walking.TreeWalker$b */
    class RunnableC6534b implements Runnable {
        RunnableC6534b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m19172l();
        }
    }

    /* renamed from: com.iab.omid.library.amazon.walking.TreeWalker$c */
    class RunnableC6535c implements Runnable {
        RunnableC6535c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f13692k != null) {
                TreeWalker.f13692k.post(TreeWalker.f13693l);
                TreeWalker.f13692k.postDelayed(TreeWalker.f13694m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* renamed from: a */
    private void m19160a(long j2) {
        if (this.f13695a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f13695a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f13696b, TimeUnit.NANOSECONDS.toMillis(j2));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f13696b, j2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m19161a(View view, InterfaceC6518a interfaceC6518a, JSONObject jSONObject, EnumC6544c enumC6544c, boolean z) {
        interfaceC6518a.mo19073a(view, jSONObject, this, enumC6544c == EnumC6544c.PARENT_VIEW, z);
    }

    /* renamed from: a */
    private void m19162a(String str, View view, JSONObject jSONObject) {
        InterfaceC6518a m19076b = this.f13699e.m19076b();
        String m19183b = this.f13700f.m19183b(str);
        if (m19183b != null) {
            JSONObject mo19072a = m19076b.mo19072a(view);
            C6527c.m19119a(mo19072a, str);
            C6527c.m19125b(mo19072a, m19183b);
            C6527c.m19121a(jSONObject, mo19072a);
        }
    }

    /* renamed from: a */
    private boolean m19163a(View view, JSONObject jSONObject) {
        C6536a.a m19185c = this.f13700f.m19185c(view);
        if (m19185c == null) {
            return false;
        }
        C6527c.m19117a(jSONObject, m19185c);
        return true;
    }

    /* renamed from: b */
    private boolean m19166b(View view, JSONObject jSONObject) {
        String m19187d = this.f13700f.m19187d(view);
        if (m19187d == null) {
            return false;
        }
        C6527c.m19119a(jSONObject, m19187d);
        C6527c.m19118a(jSONObject, Boolean.valueOf(this.f13700f.m19191f(view)));
        this.f13700f.m19188d();
        return true;
    }

    /* renamed from: d */
    private void m19168d() {
        m19160a(C6530f.m19138b() - this.f13702h);
    }

    /* renamed from: e */
    private void m19169e() {
        this.f13696b = 0;
        this.f13698d.clear();
        this.f13697c = false;
        Iterator<C6502a> it = C6512c.m19026c().m19027a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().m18987e()) {
                this.f13697c = true;
                break;
            }
        }
        this.f13702h = C6530f.m19138b();
    }

    public static TreeWalker getInstance() {
        return f13690i;
    }

    /* renamed from: i */
    private void m19170i() {
        if (f13692k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f13692k = handler;
            handler.post(f13693l);
            f13692k.postDelayed(f13694m, 200L);
        }
    }

    /* renamed from: k */
    private void m19171k() {
        Handler handler = f13692k;
        if (handler != null) {
            handler.removeCallbacks(f13694m);
            f13692k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m19172l() {
        m19169e();
        m19173f();
        m19168d();
    }

    @Override // com.iab.omid.library.amazon.processor.InterfaceC6518a.a
    /* renamed from: a */
    public void mo19074a(View view, InterfaceC6518a interfaceC6518a, JSONObject jSONObject, boolean z) {
        EnumC6544c m19189e;
        if (C6532h.m19156d(view) && (m19189e = this.f13700f.m19189e(view)) != EnumC6544c.UNDERLYING_VIEW) {
            JSONObject mo19072a = interfaceC6518a.mo19072a(view);
            C6527c.m19121a(jSONObject, mo19072a);
            if (!m19166b(view, mo19072a)) {
                boolean z2 = z || m19163a(view, mo19072a);
                if (this.f13697c && m19189e == EnumC6544c.OBSTRUCTION_VIEW && !z2) {
                    this.f13698d.add(new C6545a(view));
                }
                m19161a(view, interfaceC6518a, mo19072a, m19189e, z2);
            }
            this.f13696b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f13695a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f13695a.add(treeWalkerTimeLogger);
    }

    /* renamed from: f */
    void m19173f() {
        this.f13700f.m19190e();
        long m19138b = C6530f.m19138b();
        InterfaceC6518a m19075a = this.f13699e.m19075a();
        if (this.f13700f.m19184b().size() > 0) {
            Iterator<String> it = this.f13700f.m19184b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo19072a = m19075a.mo19072a(null);
                m19162a(next, this.f13700f.m19181a(next), mo19072a);
                C6527c.m19124b(mo19072a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f13701g.m19208a(mo19072a, hashSet, m19138b);
            }
        }
        if (this.f13700f.m19186c().size() > 0) {
            JSONObject mo19072a2 = m19075a.mo19072a(null);
            m19161a(null, m19075a, mo19072a2, EnumC6544c.PARENT_VIEW, false);
            C6527c.m19124b(mo19072a2);
            this.f13701g.m19210b(mo19072a2, this.f13700f.m19186c(), m19138b);
            if (this.f13697c) {
                Iterator<C6502a> it2 = C6512c.m19026c().m19027a().iterator();
                while (it2.hasNext()) {
                    it2.next().m18983a(this.f13698d);
                }
            }
        } else {
            this.f13701g.m19209b();
        }
        this.f13700f.m19182a();
    }

    /* renamed from: g */
    public void m19174g() {
        m19171k();
    }

    /* renamed from: h */
    public void m19175h() {
        m19170i();
    }

    /* renamed from: j */
    public void m19176j() {
        m19174g();
        this.f13695a.clear();
        f13691j.post(new RunnableC6533a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f13695a.contains(treeWalkerTimeLogger)) {
            this.f13695a.remove(treeWalkerTimeLogger);
        }
    }
}
