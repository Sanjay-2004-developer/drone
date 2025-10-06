package com.bytedance.sdk.component.adexpress.a.b;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.adexpress.a.c.a;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.q;
import com.bytedance.sdk.component.utils.y;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.sdk.constants.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: TemplateManager.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static File f2386a;

    /* renamed from: b, reason: collision with root package name */
    private static volatile c f2387b;

    /* renamed from: c, reason: collision with root package name */
    private AtomicBoolean f2388c = new AtomicBoolean(true);

    /* renamed from: d, reason: collision with root package name */
    private AtomicBoolean f2389d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    private boolean f2390e = false;

    /* renamed from: f, reason: collision with root package name */
    private AtomicBoolean f2391f = new AtomicBoolean(false);

    /* renamed from: g, reason: collision with root package name */
    private AtomicInteger f2392g = new AtomicInteger(0);

    /* renamed from: h, reason: collision with root package name */
    private AtomicLong f2393h = new AtomicLong();

    public static c a() {
        if (f2387b == null) {
            synchronized (c.class) {
                if (f2387b == null) {
                    f2387b = new c();
                }
            }
        }
        return f2387b;
    }

    private c() {
        h();
    }

    public void b() {
        h();
    }

    private void h() {
        com.bytedance.sdk.component.g.f.a(new h(a.C0240a.f11074e) { // from class: com.bytedance.sdk.component.adexpress.a.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                f.a();
                c.this.f2388c.set(false);
                c.this.i();
                c.this.e();
                if (com.bytedance.sdk.component.adexpress.a.a.a.a().c() == null || !q.a(com.bytedance.sdk.component.adexpress.a.a.a.a().c().b())) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.a.a.a.a().c().c().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.a.b.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.bytedance.sdk.component.adexpress.a.a.a.a().c() != null) {
                            com.bytedance.sdk.component.adexpress.a.a.a.a().c().d();
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        l.b("TemplateManager", "check template usable1");
        com.bytedance.sdk.component.adexpress.a.c.a b2 = f.b();
        if (b2 == null || !b2.f()) {
            l.b("TemplateManager", "check template usable2");
            return;
        }
        boolean z = a(b2.d()) || a(b2.e());
        if (!z) {
            f.d();
        }
        l.b("TemplateManager", "check template usable4: " + z);
        this.f2390e = z;
    }

    private boolean a(List<a.C0107a> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (a.C0107a c0107a : list) {
            File file = new File(f(), com.bytedance.sdk.component.utils.e.a(c0107a.a()));
            String a2 = com.bytedance.sdk.component.utils.e.a(file);
            if (!file.exists() || !file.isFile() || c0107a.b() == null || !c0107a.b().equals(a2)) {
                return false;
            }
        }
        return true;
    }

    private boolean a(a.b bVar) {
        if (bVar == null) {
            return false;
        }
        List<Pair<String, String>> b2 = bVar.b();
        if (b2 == null || b2.size() <= 0) {
            return true;
        }
        Iterator<Pair<String, String>> it = b2.iterator();
        while (it.hasNext()) {
            File file = new File(f(), (String) it.next().first);
            if (!file.exists() || !file.isFile()) {
                return false;
            }
        }
        return true;
    }

    public boolean c() {
        return this.f2390e;
    }

    public com.bytedance.sdk.component.adexpress.a.c.a d() {
        return f.b();
    }

    public void e() {
        a(false);
    }

    public void a(boolean z) {
        List<a.C0107a> list;
        if (this.f2388c.get()) {
            l.b("TemplateManager", "loadTemplate error1");
            return;
        }
        try {
            if (this.f2389d.get()) {
                if (z) {
                    this.f2392g.getAndIncrement();
                }
                l.b("TemplateManager", "loadTemplate error2: " + z);
                return;
            }
            boolean z2 = true;
            this.f2389d.set(true);
            com.bytedance.sdk.component.adexpress.a.c.a e2 = com.bytedance.sdk.component.adexpress.a.a.a.a().c().e();
            com.bytedance.sdk.component.adexpress.a.c.a b2 = f.b();
            if (e2 != null && e2.f()) {
                boolean b3 = f.b(e2.b());
                if (!b3) {
                    this.f2389d.set(false);
                    this.f2393h.set(System.currentTimeMillis());
                    l.b("TemplateManager", "loadTemplate error4");
                    return;
                }
                if (b3 && com.bytedance.sdk.component.adexpress.a.a.a.a().c() != null) {
                    com.bytedance.sdk.component.adexpress.a.a.a.a().c().c().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.a.b.c.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.adexpress.d.e.a().b();
                        }
                    });
                }
                boolean a2 = (e2.d() == null || TextUtils.isEmpty(e2.d().a())) ? false : a(e2.d().a());
                if (a2) {
                    list = null;
                } else {
                    list = a(e2, b2);
                    if (list == null) {
                        z2 = false;
                    }
                    a2 = z2;
                }
                if (a2 && e2 != null && (a(e2.e()) || a(e2.d()))) {
                    f.a(e2);
                    f.c();
                    b(list);
                }
                l.b("TemplateManager", "loadTemplate update success: " + e2.b());
                i();
                this.f2389d.set(false);
                this.f2393h.set(System.currentTimeMillis());
                j();
                return;
            }
            this.f2389d.set(false);
            a(109);
            l.b("TemplateManager", "loadTemplate error3");
        } catch (Throwable th) {
            l.a("TemplateManager", "loadTemplate error: ", th);
        }
    }

    private List<a.C0107a> a(com.bytedance.sdk.component.adexpress.a.c.a aVar, com.bytedance.sdk.component.adexpress.a.c.a aVar2) {
        String str;
        int i2;
        ArrayList arrayList = new ArrayList();
        ArrayList<a.C0107a> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (aVar2 == null || aVar2.e().isEmpty()) {
            arrayList2.addAll(aVar.e());
            l.b("TemplateManager", "loadTemplate update1");
        } else if (aVar.e().isEmpty()) {
            arrayList.addAll(aVar2.e());
            l.b("TemplateManager", "loadTemplate update2");
        } else {
            for (a.C0107a c0107a : aVar.e()) {
                if (!aVar2.e().contains(c0107a)) {
                    arrayList2.add(c0107a);
                } else {
                    a.C0107a a2 = f.a(c0107a.a());
                    if (a2 != null && c0107a.b() != null && !c0107a.b().equals(a2.b())) {
                        arrayList2.add(c0107a);
                    }
                }
            }
            for (a.C0107a c0107a2 : aVar2.e()) {
                if (!aVar.e().contains(c0107a2)) {
                    arrayList.add(c0107a2);
                }
            }
            l.b("TemplateManager", "loadTemplate update3");
        }
        for (a.C0107a c0107a3 : arrayList2) {
            String a3 = c0107a3.a();
            String a4 = com.bytedance.sdk.component.utils.e.a(a3);
            File file = new File(f(), a4);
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
            com.bytedance.sdk.component.f.b.a f2 = com.bytedance.sdk.component.adexpress.a.a.a.a().c().f();
            f2.a(a3);
            f2.a(f().getAbsolutePath(), a4);
            com.bytedance.sdk.component.f.b a5 = f2.a();
            arrayList3.add(c0107a3);
            if (a5 == null || !a5.f() || a5.e() == null || !a5.e().exists()) {
                if (a5 == null) {
                    str = "response is null";
                    i2 = -1;
                } else {
                    try {
                        if (a5.e() != null && a5.e().exists()) {
                            i2 = a5.a();
                            str = a5.b();
                        }
                        str = "file is null";
                        i2 = -2;
                    } catch (Throwable th) {
                        l.d("TemplateManager", th);
                    }
                }
                a(i2, str);
                this.f2389d.set(false);
                c(arrayList3);
                l.b("TemplateManager", "loadTemplate error5");
                return null;
            }
            l.b("TemplateManager", "loadTemplate success");
        }
        return arrayList;
    }

    private void b(List<a.C0107a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<a.C0107a> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(f(), com.bytedance.sdk.component.utils.e.a(it.next().a()));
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

    private boolean a(String str) {
        String a2 = com.bytedance.sdk.component.utils.e.a(str);
        File file = new File(f().getAbsoluteFile(), a2 + ".zip");
        com.bytedance.sdk.component.f.b.a f2 = com.bytedance.sdk.component.adexpress.a.a.a.a().c().f();
        f2.a(str);
        f2.a(file.getParent(), file.getName());
        com.bytedance.sdk.component.f.b a3 = f2.a();
        if (a3.f() && a3.e() != null && a3.e().exists()) {
            File e2 = a3.e();
            try {
                y.a(e2.getAbsolutePath(), file.getParent());
                if (!e2.exists()) {
                    return true;
                }
                e2.delete();
                return true;
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return false;
    }

    private void a(int i2) {
        if (com.bytedance.sdk.component.adexpress.a.a.a.a().d() != null) {
            com.bytedance.sdk.component.adexpress.a.a.a.a().d().a(i2);
        }
    }

    private void a(int i2, String str) {
        if (com.bytedance.sdk.component.adexpress.a.a.a.a().d() != null) {
            com.bytedance.sdk.component.adexpress.a.a.a.a().d().a(i2, str);
        }
    }

    private void j() {
        if (this.f2392g.getAndSet(0) <= 0 || System.currentTimeMillis() - this.f2393h.get() <= TTAdConstant.AD_MAX_EVENT_TIME) {
            return;
        }
        e();
    }

    private void c(List<a.C0107a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<a.C0107a> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(f(), com.bytedance.sdk.component.utils.e.a(it.next().a()));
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

    public static File f() {
        if (f2386a == null) {
            try {
                File file = new File(new File(b.a(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                f2386a = file;
            } catch (Throwable th) {
                l.c("TemplateManager", "getTemplateDir error", th);
            }
        }
        return f2386a;
    }

    public void b(boolean z) {
        this.f2391f.set(z);
    }

    public void g() {
        this.f2391f.set(true);
        this.f2390e = false;
        this.f2389d.set(false);
    }
}
