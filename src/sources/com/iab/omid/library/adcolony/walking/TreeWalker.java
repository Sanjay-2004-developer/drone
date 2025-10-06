package com.iab.omid.library.adcolony.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.adcolony.adsession.C6465a;
import com.iab.omid.library.adcolony.p288b.C6467a;
import com.iab.omid.library.adcolony.p289c.C6475b;
import com.iab.omid.library.adcolony.p289c.InterfaceC6474a;
import com.iab.omid.library.adcolony.p290d.C6479b;
import com.iab.omid.library.adcolony.p290d.C6481d;
import com.iab.omid.library.adcolony.p290d.C6483f;
import com.iab.omid.library.adcolony.p291e.C6484a;
import com.iab.omid.library.adcolony.walking.C6492a;
import com.iab.omid.library.adcolony.walking.p292a.C6495c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TreeWalker implements InterfaceC6474a.a {

    /* renamed from: a */
    private static TreeWalker f13564a = new TreeWalker();

    /* renamed from: b */
    private static Handler f13565b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private static Handler f13566c = null;

    /* renamed from: l */
    private static final Runnable f13567l = new Runnable() { // from class: com.iab.omid.library.adcolony.walking.TreeWalker.2
        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m18933h();
        }
    };

    /* renamed from: m */
    private static final Runnable f13568m = new Runnable() { // from class: com.iab.omid.library.adcolony.walking.TreeWalker.3
        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f13566c != null) {
                TreeWalker.f13566c.post(TreeWalker.f13567l);
                TreeWalker.f13566c.postDelayed(TreeWalker.f13568m, 200L);
            }
        }
    };

    /* renamed from: e */
    private int f13570e;

    /* renamed from: k */
    private long f13576k;

    /* renamed from: d */
    private List<TreeWalkerTimeLogger> f13569d = new ArrayList();

    /* renamed from: f */
    private boolean f13571f = false;

    /* renamed from: g */
    private final List<C6484a> f13572g = new ArrayList();

    /* renamed from: i */
    private C6492a f13574i = new C6492a();

    /* renamed from: h */
    private C6475b f13573h = new C6475b();

    /* renamed from: j */
    private C6499b f13575j = new C6499b(new C6495c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i2, long j2);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i2, long j2);
    }

    TreeWalker() {
    }

    /* renamed from: a */
    private void m18924a(long j2) {
        if (this.f13569d.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f13569d) {
                treeWalkerTimeLogger.onTreeProcessed(this.f13570e, TimeUnit.NANOSECONDS.toMillis(j2));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f13570e, j2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m18925a(View view, InterfaceC6474a interfaceC6474a, JSONObject jSONObject, EnumC6500c enumC6500c, boolean z) {
        interfaceC6474a.mo18848a(view, jSONObject, this, enumC6500c == EnumC6500c.PARENT_VIEW, z);
    }

    /* renamed from: a */
    private void m18926a(String str, View view, JSONObject jSONObject) {
        InterfaceC6474a m18851b = this.f13573h.m18851b();
        String m18947a = this.f13574i.m18947a(str);
        if (m18947a != null) {
            JSONObject mo18847a = m18851b.mo18847a(view);
            C6479b.m18865a(mo18847a, str);
            C6479b.m18870b(mo18847a, m18947a);
            C6479b.m18867a(jSONObject, mo18847a);
        }
    }

    /* renamed from: a */
    private boolean m18927a(View view, JSONObject jSONObject) {
        String m18946a = this.f13574i.m18946a(view);
        if (m18946a == null) {
            return false;
        }
        C6479b.m18865a(jSONObject, m18946a);
        C6479b.m18864a(jSONObject, Boolean.valueOf(this.f13574i.m18955d(view)));
        this.f13574i.m18956e();
        return true;
    }

    /* renamed from: b */
    private boolean m18929b(View view, JSONObject jSONObject) {
        C6492a.a m18950b = this.f13574i.m18950b(view);
        if (m18950b == null) {
            return false;
        }
        C6479b.m18863a(jSONObject, m18950b);
        return true;
    }

    public static TreeWalker getInstance() {
        return f13564a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m18933h() {
        m18934i();
        m18941d();
        m18935j();
    }

    /* renamed from: i */
    private void m18934i() {
        this.f13570e = 0;
        this.f13572g.clear();
        this.f13571f = false;
        Iterator<C6465a> it = C6467a.m18795a().m18799c().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().m18780b()) {
                this.f13571f = true;
                break;
            }
        }
        this.f13576k = C6481d.m18879a();
    }

    /* renamed from: j */
    private void m18935j() {
        m18924a(C6481d.m18879a() - this.f13576k);
    }

    /* renamed from: k */
    private void m18936k() {
        if (f13566c == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f13566c = handler;
            handler.post(f13567l);
            f13566c.postDelayed(f13568m, 200L);
        }
    }

    /* renamed from: l */
    private void m18937l() {
        Handler handler = f13566c;
        if (handler != null) {
            handler.removeCallbacks(f13568m);
            f13566c = null;
        }
    }

    /* renamed from: a */
    public void m18938a() {
        m18936k();
    }

    @Override // com.iab.omid.library.adcolony.p289c.InterfaceC6474a.a
    /* renamed from: a */
    public void mo18849a(View view, InterfaceC6474a interfaceC6474a, JSONObject jSONObject, boolean z) {
        EnumC6500c m18952c;
        if (C6483f.m18896d(view) && (m18952c = this.f13574i.m18952c(view)) != EnumC6500c.UNDERLYING_VIEW) {
            JSONObject mo18847a = interfaceC6474a.mo18847a(view);
            C6479b.m18867a(jSONObject, mo18847a);
            if (!m18927a(view, mo18847a)) {
                boolean z2 = z || m18929b(view, mo18847a);
                if (this.f13571f && m18952c == EnumC6500c.OBSTRUCTION_VIEW && !z2) {
                    this.f13572g.add(new C6484a(view));
                }
                m18925a(view, interfaceC6474a, mo18847a, m18952c, z2);
            }
            this.f13570e++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f13569d.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f13569d.add(treeWalkerTimeLogger);
    }

    /* renamed from: b */
    public void m18939b() {
        m18940c();
        this.f13569d.clear();
        f13565b.post(new Runnable() { // from class: com.iab.omid.library.adcolony.walking.TreeWalker.1
            @Override // java.lang.Runnable
            public void run() {
                TreeWalker.this.f13575j.m18973a();
            }
        });
    }

    /* renamed from: c */
    public void m18940c() {
        m18937l();
    }

    /* renamed from: d */
    void m18941d() {
        this.f13574i.m18953c();
        long m18879a = C6481d.m18879a();
        InterfaceC6474a m18850a = this.f13573h.m18850a();
        if (this.f13574i.m18951b().size() > 0) {
            Iterator<String> it = this.f13574i.m18951b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo18847a = m18850a.mo18847a(null);
                m18926a(next, this.f13574i.m18949b(next), mo18847a);
                C6479b.m18862a(mo18847a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f13575j.m18975b(mo18847a, hashSet, m18879a);
            }
        }
        if (this.f13574i.m18948a().size() > 0) {
            JSONObject mo18847a2 = m18850a.mo18847a(null);
            m18925a(null, m18850a, mo18847a2, EnumC6500c.PARENT_VIEW, false);
            C6479b.m18862a(mo18847a2);
            this.f13575j.m18974a(mo18847a2, this.f13574i.m18948a(), m18879a);
            if (this.f13571f) {
                Iterator<C6465a> it2 = C6467a.m18795a().m18799c().iterator();
                while (it2.hasNext()) {
                    it2.next().m18778a(this.f13572g);
                }
            }
        } else {
            this.f13575j.m18973a();
        }
        this.f13574i.m18954d();
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f13569d.contains(treeWalkerTimeLogger)) {
            this.f13569d.remove(treeWalkerTimeLogger);
        }
    }
}
