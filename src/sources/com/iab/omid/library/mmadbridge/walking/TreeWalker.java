package com.iab.omid.library.mmadbridge.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import com.iab.omid.library.mmadbridge.internal.C6750c;
import com.iab.omid.library.mmadbridge.processor.C6757b;
import com.iab.omid.library.mmadbridge.processor.InterfaceC6756a;
import com.iab.omid.library.mmadbridge.utils.C6765c;
import com.iab.omid.library.mmadbridge.utils.C6768f;
import com.iab.omid.library.mmadbridge.utils.C6770h;
import com.iab.omid.library.mmadbridge.walking.C6774a;
import com.iab.omid.library.mmadbridge.walking.async.C6777c;
import com.iab.omid.library.mmadbridge.weakreference.C6783a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TreeWalker implements InterfaceC6756a.a {

    /* renamed from: i */
    private static TreeWalker f14373i = new TreeWalker();

    /* renamed from: j */
    private static Handler f14374j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private static Handler f14375k = null;

    /* renamed from: l */
    private static final Runnable f14376l = new RunnableC6772b();

    /* renamed from: m */
    private static final Runnable f14377m = new RunnableC6773c();

    /* renamed from: b */
    private int f14379b;

    /* renamed from: h */
    private long f14385h;

    /* renamed from: a */
    private List<TreeWalkerTimeLogger> f14378a = new ArrayList();

    /* renamed from: c */
    private boolean f14380c = false;

    /* renamed from: d */
    private final List<C6783a> f14381d = new ArrayList();

    /* renamed from: f */
    private C6774a f14383f = new C6774a();

    /* renamed from: e */
    private C6757b f14382e = new C6757b();

    /* renamed from: g */
    private C6781b f14384g = new C6781b(new C6777c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i2, long j2);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i2, long j2);
    }

    /* renamed from: com.iab.omid.library.mmadbridge.walking.TreeWalker$a */
    class RunnableC6771a implements Runnable {
        RunnableC6771a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f14384g.m20262b();
        }
    }

    /* renamed from: com.iab.omid.library.mmadbridge.walking.TreeWalker$b */
    class RunnableC6772b implements Runnable {
        RunnableC6772b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m20225l();
        }
    }

    /* renamed from: com.iab.omid.library.mmadbridge.walking.TreeWalker$c */
    class RunnableC6773c implements Runnable {
        RunnableC6773c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f14375k != null) {
                TreeWalker.f14375k.post(TreeWalker.f14376l);
                TreeWalker.f14375k.postDelayed(TreeWalker.f14377m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* renamed from: a */
    private void m20213a(long j2) {
        if (this.f14378a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f14378a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f14379b, TimeUnit.NANOSECONDS.toMillis(j2));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f14379b, j2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m20214a(View view, InterfaceC6756a interfaceC6756a, JSONObject jSONObject, EnumC6782c enumC6782c, boolean z) {
        interfaceC6756a.mo20126a(view, jSONObject, this, enumC6782c == EnumC6782c.PARENT_VIEW, z);
    }

    /* renamed from: a */
    private void m20215a(String str, View view, JSONObject jSONObject) {
        InterfaceC6756a m20129b = this.f14382e.m20129b();
        String m20236b = this.f14383f.m20236b(str);
        if (m20236b != null) {
            JSONObject mo20125a = m20129b.mo20125a(view);
            C6765c.m20172a(mo20125a, str);
            C6765c.m20178b(mo20125a, m20236b);
            C6765c.m20174a(jSONObject, mo20125a);
        }
    }

    /* renamed from: a */
    private boolean m20216a(View view, JSONObject jSONObject) {
        C6774a.a m20238c = this.f14383f.m20238c(view);
        if (m20238c == null) {
            return false;
        }
        C6765c.m20170a(jSONObject, m20238c);
        return true;
    }

    /* renamed from: b */
    private boolean m20219b(View view, JSONObject jSONObject) {
        String m20240d = this.f14383f.m20240d(view);
        if (m20240d == null) {
            return false;
        }
        C6765c.m20172a(jSONObject, m20240d);
        C6765c.m20171a(jSONObject, Boolean.valueOf(this.f14383f.m20244f(view)));
        this.f14383f.m20241d();
        return true;
    }

    /* renamed from: d */
    private void m20221d() {
        m20213a(C6768f.m20191b() - this.f14385h);
    }

    /* renamed from: e */
    private void m20222e() {
        this.f14379b = 0;
        this.f14381d.clear();
        this.f14380c = false;
        Iterator<C6740a> it = C6750c.m20079c().m20080a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().m20040e()) {
                this.f14380c = true;
                break;
            }
        }
        this.f14385h = C6768f.m20191b();
    }

    public static TreeWalker getInstance() {
        return f14373i;
    }

    /* renamed from: i */
    private void m20223i() {
        if (f14375k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f14375k = handler;
            handler.post(f14376l);
            f14375k.postDelayed(f14377m, 200L);
        }
    }

    /* renamed from: k */
    private void m20224k() {
        Handler handler = f14375k;
        if (handler != null) {
            handler.removeCallbacks(f14377m);
            f14375k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m20225l() {
        m20222e();
        m20226f();
        m20221d();
    }

    @Override // com.iab.omid.library.mmadbridge.processor.InterfaceC6756a.a
    /* renamed from: a */
    public void mo20127a(View view, InterfaceC6756a interfaceC6756a, JSONObject jSONObject, boolean z) {
        EnumC6782c m20242e;
        if (C6770h.m20209d(view) && (m20242e = this.f14383f.m20242e(view)) != EnumC6782c.UNDERLYING_VIEW) {
            JSONObject mo20125a = interfaceC6756a.mo20125a(view);
            C6765c.m20174a(jSONObject, mo20125a);
            if (!m20219b(view, mo20125a)) {
                boolean z2 = z || m20216a(view, mo20125a);
                if (this.f14380c && m20242e == EnumC6782c.OBSTRUCTION_VIEW && !z2) {
                    this.f14381d.add(new C6783a(view));
                }
                m20214a(view, interfaceC6756a, mo20125a, m20242e, z2);
            }
            this.f14379b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f14378a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f14378a.add(treeWalkerTimeLogger);
    }

    /* renamed from: f */
    void m20226f() {
        this.f14383f.m20243e();
        long m20191b = C6768f.m20191b();
        InterfaceC6756a m20128a = this.f14382e.m20128a();
        if (this.f14383f.m20237b().size() > 0) {
            Iterator<String> it = this.f14383f.m20237b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo20125a = m20128a.mo20125a(null);
                m20215a(next, this.f14383f.m20234a(next), mo20125a);
                C6765c.m20177b(mo20125a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f14384g.m20261a(mo20125a, hashSet, m20191b);
            }
        }
        if (this.f14383f.m20239c().size() > 0) {
            JSONObject mo20125a2 = m20128a.mo20125a(null);
            m20214a(null, m20128a, mo20125a2, EnumC6782c.PARENT_VIEW, false);
            C6765c.m20177b(mo20125a2);
            this.f14384g.m20263b(mo20125a2, this.f14383f.m20239c(), m20191b);
            if (this.f14380c) {
                Iterator<C6740a> it2 = C6750c.m20079c().m20080a().iterator();
                while (it2.hasNext()) {
                    it2.next().m20036a(this.f14381d);
                }
            }
        } else {
            this.f14384g.m20262b();
        }
        this.f14383f.m20235a();
    }

    /* renamed from: g */
    public void m20227g() {
        m20224k();
    }

    /* renamed from: h */
    public void m20228h() {
        m20223i();
    }

    /* renamed from: j */
    public void m20229j() {
        m20227g();
        this.f14378a.clear();
        f14374j.post(new RunnableC6771a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f14378a.contains(treeWalkerTimeLogger)) {
            this.f14378a.remove(treeWalkerTimeLogger);
        }
    }
}
