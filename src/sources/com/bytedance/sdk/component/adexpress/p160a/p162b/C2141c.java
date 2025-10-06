package com.bytedance.sdk.component.adexpress.p160a.p162b;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2145a;
import com.bytedance.sdk.component.adexpress.p166d.C2177e;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p208b.C2484a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2533q;
import com.bytedance.sdk.component.utils.C2541y;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.sdk.constants.C7198a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: TemplateManager.java */
/* renamed from: com.bytedance.sdk.component.adexpress.a.b.c */
/* loaded from: classes2.dex */
public class C2141c {

    /* renamed from: a */
    private static File f6920a;

    /* renamed from: b */
    private static volatile C2141c f6921b;

    /* renamed from: c */
    private AtomicBoolean f6922c = new AtomicBoolean(true);

    /* renamed from: d */
    private AtomicBoolean f6923d = new AtomicBoolean(false);

    /* renamed from: e */
    private boolean f6924e = false;

    /* renamed from: f */
    private AtomicBoolean f6925f = new AtomicBoolean(false);

    /* renamed from: g */
    private AtomicInteger f6926g = new AtomicInteger(0);

    /* renamed from: h */
    private AtomicLong f6927h = new AtomicLong();

    /* renamed from: a */
    public static C2141c m11249a() {
        if (f6921b == null) {
            synchronized (C2141c.class) {
                if (f6921b == null) {
                    f6921b = new C2141c();
                }
            }
        }
        return f6921b;
    }

    private C2141c() {
        m11261h();
    }

    /* renamed from: b */
    public void m11265b() {
        m11261h();
    }

    /* renamed from: h */
    private void m11261h() {
        C2511f.m13395a(new AbstractRunnableC2513h(C7198a.a.f17408e) { // from class: com.bytedance.sdk.component.adexpress.a.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                C2144f.m11293a();
                C2141c.this.f6922c.set(false);
                C2141c.this.m11262i();
                C2141c.this.m11269e();
                if (C2135a.m11206a().m11212c() == null || !C2533q.m13517a(C2135a.m11206a().m11212c().mo11220b())) {
                    return;
                }
                C2135a.m11206a().m11212c().mo11221c().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.a.b.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C2135a.m11206a().m11212c() != null) {
                            C2135a.m11206a().m11212c().mo11222d();
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m11262i() {
        C2528l.m13477b("TemplateManager", "check template usable1");
        C2145a m11295b = C2144f.m11295b();
        if (m11295b == null || !m11295b.m11311f()) {
            C2528l.m13477b("TemplateManager", "check template usable2");
            return;
        }
        boolean z = m11254a(m11295b.m11309d()) || m11256a(m11295b.m11310e());
        if (!z) {
            C2144f.m11298d();
        }
        C2528l.m13477b("TemplateManager", "check template usable4: " + z);
        this.f6924e = z;
    }

    /* renamed from: a */
    private boolean m11256a(List<C2145a.a> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (C2145a.a aVar : list) {
            File file = new File(m11260f(), C2521e.m13443a(aVar.m11313a()));
            String m13442a = C2521e.m13442a(file);
            if (!file.exists() || !file.isFile() || aVar.m11316b() == null || !aVar.m11316b().equals(m13442a)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private boolean m11254a(C2145a.b bVar) {
        if (bVar == null) {
            return false;
        }
        List<Pair<String, String>> m11324b = bVar.m11324b();
        if (m11324b == null || m11324b.size() <= 0) {
            return true;
        }
        Iterator<Pair<String, String>> it = m11324b.iterator();
        while (it.hasNext()) {
            File file = new File(m11260f(), (String) it.next().first);
            if (!file.exists() || !file.isFile()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public boolean m11267c() {
        return this.f6924e;
    }

    /* renamed from: d */
    public C2145a m11268d() {
        return C2144f.m11295b();
    }

    /* renamed from: e */
    public void m11269e() {
        m11264a(false);
    }

    /* renamed from: a */
    public void m11264a(boolean z) {
        List<C2145a.a> list;
        if (this.f6922c.get()) {
            C2528l.m13477b("TemplateManager", "loadTemplate error1");
            return;
        }
        try {
            if (this.f6923d.get()) {
                if (z) {
                    this.f6926g.getAndIncrement();
                }
                C2528l.m13477b("TemplateManager", "loadTemplate error2: " + z);
                return;
            }
            boolean z2 = true;
            this.f6923d.set(true);
            C2145a mo11223e = C2135a.m11206a().m11212c().mo11223e();
            C2145a m11295b = C2144f.m11295b();
            if (mo11223e != null && mo11223e.m11311f()) {
                boolean m11296b = C2144f.m11296b(mo11223e.m11305b());
                if (!m11296b) {
                    this.f6923d.set(false);
                    this.f6927h.set(System.currentTimeMillis());
                    C2528l.m13477b("TemplateManager", "loadTemplate error4");
                    return;
                }
                if (m11296b && C2135a.m11206a().m11212c() != null) {
                    C2135a.m11206a().m11212c().mo11221c().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.a.b.c.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C2177e.m11596a().m11604b();
                        }
                    });
                }
                boolean m11255a = (mo11223e.m11309d() == null || TextUtils.isEmpty(mo11223e.m11309d().m11321a())) ? false : m11255a(mo11223e.m11309d().m11321a());
                if (m11255a) {
                    list = null;
                } else {
                    list = m11250a(mo11223e, m11295b);
                    if (list == null) {
                        z2 = false;
                    }
                    m11255a = z2;
                }
                if (m11255a && mo11223e != null && (m11256a(mo11223e.m11310e()) || m11254a(mo11223e.m11309d()))) {
                    C2144f.m11294a(mo11223e);
                    C2144f.m11297c();
                    m11258b(list);
                }
                C2528l.m13477b("TemplateManager", "loadTemplate update success: " + mo11223e.m11305b());
                m11262i();
                this.f6923d.set(false);
                this.f6927h.set(System.currentTimeMillis());
                m11263j();
                return;
            }
            this.f6923d.set(false);
            m11252a(109);
            C2528l.m13477b("TemplateManager", "loadTemplate error3");
        } catch (Throwable th) {
            C2528l.m13472a("TemplateManager", "loadTemplate error: ", th);
        }
    }

    /* renamed from: a */
    private List<C2145a.a> m11250a(C2145a c2145a, C2145a c2145a2) {
        String str;
        int i2;
        ArrayList arrayList = new ArrayList();
        ArrayList<C2145a.a> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (c2145a2 == null || c2145a2.m11310e().isEmpty()) {
            arrayList2.addAll(c2145a.m11310e());
            C2528l.m13477b("TemplateManager", "loadTemplate update1");
        } else if (c2145a.m11310e().isEmpty()) {
            arrayList.addAll(c2145a2.m11310e());
            C2528l.m13477b("TemplateManager", "loadTemplate update2");
        } else {
            for (C2145a.a aVar : c2145a.m11310e()) {
                if (!c2145a2.m11310e().contains(aVar)) {
                    arrayList2.add(aVar);
                } else {
                    C2145a.a m11292a = C2144f.m11292a(aVar.m11313a());
                    if (m11292a != null && aVar.m11316b() != null && !aVar.m11316b().equals(m11292a.m11316b())) {
                        arrayList2.add(aVar);
                    }
                }
            }
            for (C2145a.a aVar2 : c2145a2.m11310e()) {
                if (!c2145a.m11310e().contains(aVar2)) {
                    arrayList.add(aVar2);
                }
            }
            C2528l.m13477b("TemplateManager", "loadTemplate update3");
        }
        for (C2145a.a aVar3 : arrayList2) {
            String m11313a = aVar3.m11313a();
            String m13443a = C2521e.m13443a(m11313a);
            File file = new File(m11260f(), m13443a);
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
            C2484a mo11224f = C2135a.m11206a().m11212c().mo11224f();
            mo11224f.m13248a(m11313a);
            mo11224f.m13242a(m11260f().getAbsolutePath(), m13443a);
            C2483b m13239a = mo11224f.m13239a();
            arrayList3.add(aVar3);
            if (m13239a == null || !m13239a.m13229f() || m13239a.m13228e() == null || !m13239a.m13228e().exists()) {
                if (m13239a == null) {
                    str = "response is null";
                    i2 = -1;
                } else {
                    try {
                        if (m13239a.m13228e() != null && m13239a.m13228e().exists()) {
                            i2 = m13239a.m13221a();
                            str = m13239a.m13225b();
                        }
                        str = "file is null";
                        i2 = -2;
                    } catch (Throwable th) {
                        C2528l.m13487d("TemplateManager", th);
                    }
                }
                m11253a(i2, str);
                this.f6923d.set(false);
                m11259c(arrayList3);
                C2528l.m13477b("TemplateManager", "loadTemplate error5");
                return null;
            }
            C2528l.m13477b("TemplateManager", "loadTemplate success");
        }
        return arrayList;
    }

    /* renamed from: b */
    private void m11258b(List<C2145a.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<C2145a.a> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(m11260f(), C2521e.m13443a(it.next().m11313a()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m11255a(String str) {
        String m13443a = C2521e.m13443a(str);
        File file = new File(m11260f().getAbsoluteFile(), m13443a + ".zip");
        C2484a mo11224f = C2135a.m11206a().m11212c().mo11224f();
        mo11224f.m13248a(str);
        mo11224f.m13242a(file.getParent(), file.getName());
        C2483b m13239a = mo11224f.m13239a();
        if (m13239a.m13229f() && m13239a.m13228e() != null && m13239a.m13228e().exists()) {
            File m13228e = m13239a.m13228e();
            try {
                C2541y.m13566a(m13228e.getAbsolutePath(), file.getParent());
                if (!m13228e.exists()) {
                    return true;
                }
                m13228e.delete();
                return true;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m11252a(int i2) {
        if (C2135a.m11206a().m11213d() != null) {
            C2135a.m11206a().m11213d().mo11230a(i2);
        }
    }

    /* renamed from: a */
    private void m11253a(int i2, String str) {
        if (C2135a.m11206a().m11213d() != null) {
            C2135a.m11206a().m11213d().mo11231a(i2, str);
        }
    }

    /* renamed from: j */
    private void m11263j() {
        if (this.f6926g.getAndSet(0) <= 0 || System.currentTimeMillis() - this.f6927h.get() <= TTAdConstant.AD_MAX_EVENT_TIME) {
            return;
        }
        m11269e();
    }

    /* renamed from: c */
    private void m11259c(List<C2145a.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<C2145a.a> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(m11260f(), C2521e.m13443a(it.next().m11313a()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* renamed from: f */
    public static File m11260f() {
        if (f6920a == null) {
            try {
                File file = new File(new File(C2140b.m11248a(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                f6920a = file;
            } catch (Throwable th) {
                C2528l.m13483c("TemplateManager", "getTemplateDir error", th);
            }
        }
        return f6920a;
    }

    /* renamed from: b */
    public void m11266b(boolean z) {
        this.f6925f.set(z);
    }

    /* renamed from: g */
    public void m11270g() {
        this.f6925f.set(true);
        this.f6924e = false;
        this.f6923d.set(false);
    }
}
