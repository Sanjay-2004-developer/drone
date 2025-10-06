package com.iab.omid.library.vungle.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.vungle.adsession.C6786a;
import com.iab.omid.library.vungle.internal.C6796c;
import com.iab.omid.library.vungle.processor.C6803b;
import com.iab.omid.library.vungle.processor.InterfaceC6802a;
import com.iab.omid.library.vungle.utils.C6811c;
import com.iab.omid.library.vungle.utils.C6814f;
import com.iab.omid.library.vungle.utils.C6816h;
import com.iab.omid.library.vungle.walking.C6820a;
import com.iab.omid.library.vungle.walking.async.C6823c;
import com.iab.omid.library.vungle.weakreference.C6829a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TreeWalker implements InterfaceC6802a.a {

    /* renamed from: i */
    private static TreeWalker f14501i = new TreeWalker();

    /* renamed from: j */
    private static Handler f14502j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private static Handler f14503k = null;

    /* renamed from: l */
    private static final Runnable f14504l = new RunnableC6818b();

    /* renamed from: m */
    private static final Runnable f14505m = new RunnableC6819c();

    /* renamed from: b */
    private int f14507b;

    /* renamed from: h */
    private long f14513h;

    /* renamed from: a */
    private List<TreeWalkerTimeLogger> f14506a = new ArrayList();

    /* renamed from: c */
    private boolean f14508c = false;

    /* renamed from: d */
    private final List<C6829a> f14509d = new ArrayList();

    /* renamed from: f */
    private C6820a f14511f = new C6820a();

    /* renamed from: e */
    private C6803b f14510e = new C6803b();

    /* renamed from: g */
    private C6827b f14512g = new C6827b(new C6823c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i2, long j2);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i2, long j2);
    }

    /* renamed from: com.iab.omid.library.vungle.walking.TreeWalker$a */
    class RunnableC6817a implements Runnable {
        RunnableC6817a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f14512g.m20497b();
        }
    }

    /* renamed from: com.iab.omid.library.vungle.walking.TreeWalker$b */
    class RunnableC6818b implements Runnable {
        RunnableC6818b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m20460l();
        }
    }

    /* renamed from: com.iab.omid.library.vungle.walking.TreeWalker$c */
    class RunnableC6819c implements Runnable {
        RunnableC6819c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f14503k != null) {
                TreeWalker.f14503k.post(TreeWalker.f14504l);
                TreeWalker.f14503k.postDelayed(TreeWalker.f14505m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* renamed from: a */
    private void m20448a(long j2) {
        if (this.f14506a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f14506a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f14507b, TimeUnit.NANOSECONDS.toMillis(j2));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f14507b, j2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m20449a(View view, InterfaceC6802a interfaceC6802a, JSONObject jSONObject, EnumC6828c enumC6828c, boolean z) {
        interfaceC6802a.mo20361a(view, jSONObject, this, enumC6828c == EnumC6828c.PARENT_VIEW, z);
    }

    /* renamed from: a */
    private void m20450a(String str, View view, JSONObject jSONObject) {
        InterfaceC6802a m20364b = this.f14510e.m20364b();
        String m20471b = this.f14511f.m20471b(str);
        if (m20471b != null) {
            JSONObject mo20360a = m20364b.mo20360a(view);
            C6811c.m20407a(mo20360a, str);
            C6811c.m20413b(mo20360a, m20471b);
            C6811c.m20409a(jSONObject, mo20360a);
        }
    }

    /* renamed from: a */
    private boolean m20451a(View view, JSONObject jSONObject) {
        C6820a.a m20473c = this.f14511f.m20473c(view);
        if (m20473c == null) {
            return false;
        }
        C6811c.m20405a(jSONObject, m20473c);
        return true;
    }

    /* renamed from: b */
    private boolean m20454b(View view, JSONObject jSONObject) {
        String m20475d = this.f14511f.m20475d(view);
        if (m20475d == null) {
            return false;
        }
        C6811c.m20407a(jSONObject, m20475d);
        C6811c.m20406a(jSONObject, Boolean.valueOf(this.f14511f.m20479f(view)));
        this.f14511f.m20476d();
        return true;
    }

    /* renamed from: d */
    private void m20456d() {
        m20448a(C6814f.m20426b() - this.f14513h);
    }

    /* renamed from: e */
    private void m20457e() {
        this.f14507b = 0;
        this.f14509d.clear();
        this.f14508c = false;
        Iterator<C6786a> it = C6796c.m20314c().m20315a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().m20275e()) {
                this.f14508c = true;
                break;
            }
        }
        this.f14513h = C6814f.m20426b();
    }

    public static TreeWalker getInstance() {
        return f14501i;
    }

    /* renamed from: i */
    private void m20458i() {
        if (f14503k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f14503k = handler;
            handler.post(f14504l);
            f14503k.postDelayed(f14505m, 200L);
        }
    }

    /* renamed from: k */
    private void m20459k() {
        Handler handler = f14503k;
        if (handler != null) {
            handler.removeCallbacks(f14505m);
            f14503k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m20460l() {
        m20457e();
        m20461f();
        m20456d();
    }

    @Override // com.iab.omid.library.vungle.processor.InterfaceC6802a.a
    /* renamed from: a */
    public void mo20362a(View view, InterfaceC6802a interfaceC6802a, JSONObject jSONObject, boolean z) {
        EnumC6828c m20477e;
        if (C6816h.m20444d(view) && (m20477e = this.f14511f.m20477e(view)) != EnumC6828c.UNDERLYING_VIEW) {
            JSONObject mo20360a = interfaceC6802a.mo20360a(view);
            C6811c.m20409a(jSONObject, mo20360a);
            if (!m20454b(view, mo20360a)) {
                boolean z2 = z || m20451a(view, mo20360a);
                if (this.f14508c && m20477e == EnumC6828c.OBSTRUCTION_VIEW && !z2) {
                    this.f14509d.add(new C6829a(view));
                }
                m20449a(view, interfaceC6802a, mo20360a, m20477e, z2);
            }
            this.f14507b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f14506a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f14506a.add(treeWalkerTimeLogger);
    }

    /* renamed from: f */
    void m20461f() {
        this.f14511f.m20478e();
        long m20426b = C6814f.m20426b();
        InterfaceC6802a m20363a = this.f14510e.m20363a();
        if (this.f14511f.m20472b().size() > 0) {
            Iterator<String> it = this.f14511f.m20472b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo20360a = m20363a.mo20360a(null);
                m20450a(next, this.f14511f.m20469a(next), mo20360a);
                C6811c.m20412b(mo20360a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f14512g.m20496a(mo20360a, hashSet, m20426b);
            }
        }
        if (this.f14511f.m20474c().size() > 0) {
            JSONObject mo20360a2 = m20363a.mo20360a(null);
            m20449a(null, m20363a, mo20360a2, EnumC6828c.PARENT_VIEW, false);
            C6811c.m20412b(mo20360a2);
            this.f14512g.m20498b(mo20360a2, this.f14511f.m20474c(), m20426b);
            if (this.f14508c) {
                Iterator<C6786a> it2 = C6796c.m20314c().m20315a().iterator();
                while (it2.hasNext()) {
                    it2.next().m20271a(this.f14509d);
                }
            }
        } else {
            this.f14512g.m20497b();
        }
        this.f14511f.m20470a();
    }

    /* renamed from: g */
    public void m20462g() {
        m20459k();
    }

    /* renamed from: h */
    public void m20463h() {
        m20458i();
    }

    /* renamed from: j */
    public void m20464j() {
        m20462g();
        this.f14506a.clear();
        f14502j.post(new RunnableC6817a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f14506a.contains(treeWalkerTimeLogger)) {
            this.f14506a.remove(treeWalkerTimeLogger);
        }
    }
}
