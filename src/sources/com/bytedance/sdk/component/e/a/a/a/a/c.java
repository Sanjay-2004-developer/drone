package com.bytedance.sdk.component.e.a.a.a.a;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: DBInsertMemRepo.java */
/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3632a;

    /* renamed from: b, reason: collision with root package name */
    protected final List<com.bytedance.sdk.component.e.a.d.a> f3633b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private boolean f3634c = false;

    /* renamed from: d, reason: collision with root package name */
    private final Runnable f3635d = new Runnable() { // from class: com.bytedance.sdk.component.e.a.a.a.a.c.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.this) {
                if (c.this.f3633b.isEmpty()) {
                    c.this.f3634c = false;
                    return;
                }
                ArrayList arrayList = new ArrayList(c.this.f3633b);
                c.this.f3633b.clear();
                c.this.f3634c = false;
                c.this.d(arrayList);
            }
        }
    };

    public abstract String b();

    public c(Context context) {
        this.f3632a = context;
    }

    private void a() {
        if (this.f3634c) {
            return;
        }
        com.bytedance.sdk.component.e.a.g.a.a().postDelayed(this.f3635d, com.bytedance.sdk.component.e.a.g.a.b());
        this.f3634c = true;
    }

    protected void c(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<com.bytedance.sdk.component.e.a.d.a> it = this.f3633b.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.e.a.d.a next = it.next();
                if (next != null) {
                    String c2 = next.c();
                    if (!TextUtils.isEmpty(c2) && list.contains(c2)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.e.a.c.c.b("DBInsertMemRepo", b() + "deleteMemList: " + th.getMessage());
        }
    }

    public synchronized void a(com.bytedance.sdk.component.e.a.d.a aVar) {
        if (aVar.g() != null && !TextUtils.isEmpty(aVar.c())) {
            this.f3633b.add(aVar);
            a();
        }
    }

    public Context e() {
        return this.f3632a;
    }

    public void d(List<com.bytedance.sdk.component.e.a.d.a> list) {
        com.bytedance.sdk.component.e.a.a.a.c.a(e(), b(), list);
    }
}
