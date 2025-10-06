package com.bytedance.sdk.component.e.a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.q;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: EventMultiUtils.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f3766a = new d();

    public void c() {
    }

    public void a(a aVar, Context context) {
        b(aVar, context);
        i.g().a(context);
        i.g().a(aVar.i());
        i.g().b(aVar.f());
        i.g().c(aVar.g());
        i.g().a(aVar.b());
        i.g().d(aVar.h());
        i.g().e(aVar.e());
        i.g().a(aVar.a() == null ? com.bytedance.sdk.component.e.a.a.a.e.f3645a : aVar.a());
        i.g().b(aVar.j());
        i.g().a(aVar.d());
        i.g().a(aVar.c());
        com.bytedance.sdk.component.e.a.b.c.c.a(aVar.l());
        com.bytedance.sdk.component.e.a.b.c.c.b(aVar.k());
        a(aVar);
    }

    private void a(a aVar) {
        Executor f2;
        if (Looper.myLooper() != Looper.getMainLooper() && com.bytedance.sdk.component.e.a.c.a.b()) {
            com.bytedance.sdk.component.e.a.c.a.a();
            return;
        }
        f d2 = aVar.d();
        if (d2 == null || !com.bytedance.sdk.component.e.a.c.a.b() || (f2 = d2.f()) == null) {
            return;
        }
        f2.execute(new Runnable() { // from class: com.bytedance.sdk.component.e.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.e.a.c.a.a();
            }
        });
    }

    public void a(boolean z) {
        i.g().a(z);
    }

    private void b(a aVar, Context context) {
        c.a(context, "context == null");
        c.a(aVar, "AdLogConfig == null");
        c.a(aVar.d(), "AdLogDepend ==null");
    }

    private boolean a(Context context, f fVar) {
        if (context == null || fVar == null) {
            return false;
        }
        if (fVar.g() == 2) {
            return true;
        }
        if (fVar.g() == 1) {
            return fVar.o();
        }
        try {
            return q.a(context);
        } catch (Throwable th) {
            com.bytedance.sdk.component.e.a.c.c.d(th.getMessage());
            return true;
        }
    }

    public void a() {
        com.bytedance.sdk.component.e.a.c.c.a("EventMultiUtils start");
        final f p2 = i.g().p();
        if (p2 == null || i.g().f() == null || p2.e() == null) {
            return;
        }
        if (i.g().b()) {
            if (a(i.g().f(), p2)) {
                i.g().i();
                return;
            } else if (d()) {
                p2.e().execute(new com.bytedance.sdk.component.e.a.e.e("start") { // from class: com.bytedance.sdk.component.e.a.d.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.component.e.a.c.c.a("TTExecutor start");
                        d.this.a(p2.g());
                    }
                });
                return;
            } else {
                a(p2.g());
                return;
            }
        }
        i.g().i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        if (i2 == 0) {
            com.bytedance.sdk.component.e.a.b.b.a.a();
        } else if (i2 == 1) {
            com.bytedance.sdk.component.e.a.b.b.b.a();
        }
    }

    public void b() {
        final f p2 = i.g().p();
        if (p2 == null || i.g().f() == null || p2.e() == null) {
            return;
        }
        if (i.g().b()) {
            if (a(i.g().f(), p2)) {
                i.g().k();
                return;
            } else if (d()) {
                p2.e().execute(new com.bytedance.sdk.component.e.a.e.e("stop") { // from class: com.bytedance.sdk.component.e.a.d.3
                    @Override // java.lang.Runnable
                    public void run() {
                        d.this.b(p2.g());
                    }
                });
                return;
            } else {
                b(p2.g());
                return;
            }
        }
        i.g().k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        if (i2 == 0) {
            com.bytedance.sdk.component.e.a.b.b.a.b();
        } else if (i2 == 1) {
            com.bytedance.sdk.component.e.a.b.b.b.b();
        }
    }

    public void a(com.bytedance.sdk.component.e.a.d.a aVar) {
        b(aVar);
    }

    private boolean d() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    private void b(final com.bytedance.sdk.component.e.a.d.a aVar) {
        final f p2 = i.g().p();
        if (aVar == null || p2 == null || i.g().f() == null || p2.e() == null) {
            return;
        }
        if (i.g().b()) {
            boolean a2 = a(i.g().f(), p2);
            com.bytedance.sdk.component.e.a.c.c.a("dispatchEvent mainProcess:" + a2);
            if (a2) {
                i.g().a(aVar);
                return;
            }
            com.bytedance.sdk.component.e.a.c.c.a("sub thread dispatch:" + d());
            if (d()) {
                p2.e().execute(new com.bytedance.sdk.component.e.a.e.e("dispatchEvent") { // from class: com.bytedance.sdk.component.e.a.d.4
                    @Override // java.lang.Runnable
                    public void run() {
                        d.this.a(aVar, p2.g());
                    }
                });
                return;
            } else {
                a(aVar, p2.g());
                return;
            }
        }
        i.g().a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.sdk.component.e.a.d.a aVar, int i2) {
        if (i2 == 0) {
            com.bytedance.sdk.component.e.a.b.b.a.a(aVar);
        } else if (i2 == 1) {
            com.bytedance.sdk.component.e.a.b.b.b.a(aVar);
        }
    }

    public void a(final String str, final List<String> list, final boolean z, Map<String, String> map) {
        final f p2 = i.g().p();
        if (p2 == null || i.g().f() == null || p2.e() == null || !p2.i()) {
            return;
        }
        if (p2.g() == 1) {
            if (list == null || list.isEmpty()) {
                return;
            }
        } else if (p2.g() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
            return;
        }
        if (!i.g().b() || a(i.g().f(), p2)) {
            i.g().a(str, list, z, map);
        } else if (d()) {
            p2.e().execute(new com.bytedance.sdk.component.e.a.e.e("trackFailed") { // from class: com.bytedance.sdk.component.e.a.d.5
                @Override // java.lang.Runnable
                public void run() {
                    d.this.a(str, (List<String>) list, z, p2.g());
                }
            });
        } else {
            a(str, list, z, p2.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, List<String> list, boolean z, int i2) {
        if (i2 == 0) {
            com.bytedance.sdk.component.e.a.b.b.a.a(str, list, z);
        } else if (i2 == 1) {
            com.bytedance.sdk.component.e.a.b.b.b.a(str, list, z);
        }
    }

    public void a(final String str) {
        final f p2 = i.g().p();
        if (p2 == null || i.g().f() == null || p2.e() == null || !p2.i()) {
            return;
        }
        if (p2.g() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        if (!i.g().b() || a(i.g().f(), p2)) {
            i.g().a(str);
        } else if (d()) {
            p2.e().execute(new com.bytedance.sdk.component.e.a.e.e("trackFailed") { // from class: com.bytedance.sdk.component.e.a.d.6
                @Override // java.lang.Runnable
                public void run() {
                    d.this.a(str, p2.g());
                }
            });
        } else {
            a(str, p2.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i2) {
        if (i2 == 0) {
            com.bytedance.sdk.component.e.a.b.b.a.a(str);
        } else if (i2 == 1) {
            com.bytedance.sdk.component.e.a.b.b.b.a(str);
        }
    }
}
