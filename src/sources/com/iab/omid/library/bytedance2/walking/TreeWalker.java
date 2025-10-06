package com.iab.omid.library.bytedance2.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import com.iab.omid.library.bytedance2.internal.C6658c;
import com.iab.omid.library.bytedance2.processor.C6665b;
import com.iab.omid.library.bytedance2.processor.InterfaceC6664a;
import com.iab.omid.library.bytedance2.utils.C6673c;
import com.iab.omid.library.bytedance2.utils.C6676f;
import com.iab.omid.library.bytedance2.utils.C6678h;
import com.iab.omid.library.bytedance2.walking.C6682a;
import com.iab.omid.library.bytedance2.walking.async.C6685c;
import com.iab.omid.library.bytedance2.weakreference.C6691a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TreeWalker implements InterfaceC6664a.a {

    /* renamed from: i */
    private static TreeWalker f14123i = new TreeWalker();

    /* renamed from: j */
    private static Handler f14124j = new Handler(Looper.getMainLooper());

    /* renamed from: k */
    private static Handler f14125k = null;

    /* renamed from: l */
    private static final Runnable f14126l = new RunnableC6680b();

    /* renamed from: m */
    private static final Runnable f14127m = new RunnableC6681c();

    /* renamed from: b */
    private int f14129b;

    /* renamed from: h */
    private long f14135h;

    /* renamed from: a */
    private List<TreeWalkerTimeLogger> f14128a = new ArrayList();

    /* renamed from: c */
    private boolean f14130c = false;

    /* renamed from: d */
    private final List<C6691a> f14131d = new ArrayList();

    /* renamed from: f */
    private C6682a f14133f = new C6682a();

    /* renamed from: e */
    private C6665b f14132e = new C6665b();

    /* renamed from: g */
    private C6689b f14134g = new C6689b(new C6685c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i2, long j2);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i2, long j2);
    }

    /* renamed from: com.iab.omid.library.bytedance2.walking.TreeWalker$a */
    class RunnableC6679a implements Runnable {
        RunnableC6679a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f14134g.m19792b();
        }
    }

    /* renamed from: com.iab.omid.library.bytedance2.walking.TreeWalker$b */
    class RunnableC6680b implements Runnable {
        RunnableC6680b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().m19755l();
        }
    }

    /* renamed from: com.iab.omid.library.bytedance2.walking.TreeWalker$c */
    class RunnableC6681c implements Runnable {
        RunnableC6681c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f14125k != null) {
                TreeWalker.f14125k.post(TreeWalker.f14126l);
                TreeWalker.f14125k.postDelayed(TreeWalker.f14127m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    /* renamed from: a */
    private void m19743a(long j2) {
        if (this.f14128a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f14128a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f14129b, TimeUnit.NANOSECONDS.toMillis(j2));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f14129b, j2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m19744a(View view, InterfaceC6664a interfaceC6664a, JSONObject jSONObject, EnumC6690c enumC6690c, boolean z) {
        interfaceC6664a.mo19656a(view, jSONObject, this, enumC6690c == EnumC6690c.PARENT_VIEW, z);
    }

    /* renamed from: a */
    private void m19745a(String str, View view, JSONObject jSONObject) {
        InterfaceC6664a m19659b = this.f14132e.m19659b();
        String m19766b = this.f14133f.m19766b(str);
        if (m19766b != null) {
            JSONObject mo19655a = m19659b.mo19655a(view);
            C6673c.m19702a(mo19655a, str);
            C6673c.m19708b(mo19655a, m19766b);
            C6673c.m19704a(jSONObject, mo19655a);
        }
    }

    /* renamed from: a */
    private boolean m19746a(View view, JSONObject jSONObject) {
        C6682a.a m19768c = this.f14133f.m19768c(view);
        if (m19768c == null) {
            return false;
        }
        C6673c.m19700a(jSONObject, m19768c);
        return true;
    }

    /* renamed from: b */
    private boolean m19749b(View view, JSONObject jSONObject) {
        String m19770d = this.f14133f.m19770d(view);
        if (m19770d == null) {
            return false;
        }
        C6673c.m19702a(jSONObject, m19770d);
        C6673c.m19701a(jSONObject, Boolean.valueOf(this.f14133f.m19774f(view)));
        this.f14133f.m19771d();
        return true;
    }

    /* renamed from: d */
    private void m19751d() {
        m19743a(C6676f.m19721b() - this.f14135h);
    }

    /* renamed from: e */
    private void m19752e() {
        this.f14129b = 0;
        this.f14131d.clear();
        this.f14130c = false;
        Iterator<C6648a> it = C6658c.m19609c().m19610a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().m19570e()) {
                this.f14130c = true;
                break;
            }
        }
        this.f14135h = C6676f.m19721b();
    }

    public static TreeWalker getInstance() {
        return f14123i;
    }

    /* renamed from: i */
    private void m19753i() {
        if (f14125k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f14125k = handler;
            handler.post(f14126l);
            f14125k.postDelayed(f14127m, 200L);
        }
    }

    /* renamed from: k */
    private void m19754k() {
        Handler handler = f14125k;
        if (handler != null) {
            handler.removeCallbacks(f14127m);
            f14125k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m19755l() {
        m19752e();
        m19756f();
        m19751d();
    }

    @Override // com.iab.omid.library.bytedance2.processor.InterfaceC6664a.a
    /* renamed from: a */
    public void mo19657a(View view, InterfaceC6664a interfaceC6664a, JSONObject jSONObject, boolean z) {
        EnumC6690c m19772e;
        if (C6678h.m19739d(view) && (m19772e = this.f14133f.m19772e(view)) != EnumC6690c.UNDERLYING_VIEW) {
            JSONObject mo19655a = interfaceC6664a.mo19655a(view);
            C6673c.m19704a(jSONObject, mo19655a);
            if (!m19749b(view, mo19655a)) {
                boolean z2 = z || m19746a(view, mo19655a);
                if (this.f14130c && m19772e == EnumC6690c.OBSTRUCTION_VIEW && !z2) {
                    this.f14131d.add(new C6691a(view));
                }
                m19744a(view, interfaceC6664a, mo19655a, m19772e, z2);
            }
            this.f14129b++;
        }
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f14128a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f14128a.add(treeWalkerTimeLogger);
    }

    /* renamed from: f */
    void m19756f() {
        this.f14133f.m19773e();
        long m19721b = C6676f.m19721b();
        InterfaceC6664a m19658a = this.f14132e.m19658a();
        if (this.f14133f.m19767b().size() > 0) {
            Iterator<String> it = this.f14133f.m19767b().iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject mo19655a = m19658a.mo19655a(null);
                m19745a(next, this.f14133f.m19764a(next), mo19655a);
                C6673c.m19707b(mo19655a);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f14134g.m19791a(mo19655a, hashSet, m19721b);
            }
        }
        if (this.f14133f.m19769c().size() > 0) {
            JSONObject mo19655a2 = m19658a.mo19655a(null);
            m19744a(null, m19658a, mo19655a2, EnumC6690c.PARENT_VIEW, false);
            C6673c.m19707b(mo19655a2);
            this.f14134g.m19793b(mo19655a2, this.f14133f.m19769c(), m19721b);
            if (this.f14130c) {
                Iterator<C6648a> it2 = C6658c.m19609c().m19610a().iterator();
                while (it2.hasNext()) {
                    it2.next().m19566a(this.f14131d);
                }
            }
        } else {
            this.f14134g.m19792b();
        }
        this.f14133f.m19765a();
    }

    /* renamed from: g */
    public void m19757g() {
        m19754k();
    }

    /* renamed from: h */
    public void m19758h() {
        m19753i();
    }

    /* renamed from: j */
    public void m19759j() {
        m19757g();
        this.f14128a.clear();
        f14124j.post(new RunnableC6679a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f14128a.contains(treeWalkerTimeLogger)) {
            this.f14128a.remove(treeWalkerTimeLogger);
        }
    }
}
