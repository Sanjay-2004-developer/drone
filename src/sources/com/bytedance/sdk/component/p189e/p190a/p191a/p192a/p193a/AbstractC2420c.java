package com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2426c;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p205g.C2478a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: DBInsertMemRepo.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.a.c */
/* loaded from: classes2.dex */
public abstract class AbstractC2420c {

    /* renamed from: a */
    private final Context f8288a;

    /* renamed from: b */
    protected final List<InterfaceC2459a> f8289b = new ArrayList();

    /* renamed from: c */
    private boolean f8290c = false;

    /* renamed from: d */
    private final Runnable f8291d = new Runnable() { // from class: com.bytedance.sdk.component.e.a.a.a.a.c.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (AbstractC2420c.this) {
                if (AbstractC2420c.this.f8289b.isEmpty()) {
                    AbstractC2420c.this.f8290c = false;
                    return;
                }
                ArrayList arrayList = new ArrayList(AbstractC2420c.this.f8289b);
                AbstractC2420c.this.f8289b.clear();
                AbstractC2420c.this.f8290c = false;
                AbstractC2420c.this.m12802d(arrayList);
            }
        }
    };

    /* renamed from: b */
    public abstract String mo12794b();

    public AbstractC2420c(Context context) {
        this.f8288a = context;
    }

    /* renamed from: a */
    private void m12798a() {
        if (this.f8290c) {
            return;
        }
        C2478a.m13166a().postDelayed(this.f8291d, C2478a.m13167b());
        this.f8290c = true;
    }

    /* renamed from: c */
    protected void m12801c(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<InterfaceC2459a> it = this.f8289b.iterator();
            while (it.hasNext()) {
                InterfaceC2459a next = it.next();
                if (next != null) {
                    String mo13081c = next.mo13081c();
                    if (!TextUtils.isEmpty(mo13081c) && list.contains(mo13081c)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            C2457c.m13044b("DBInsertMemRepo", mo12794b() + "deleteMemList: " + th.getMessage());
        }
    }

    /* renamed from: a */
    public synchronized void m12800a(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a.mo13086g() != null && !TextUtils.isEmpty(interfaceC2459a.mo13081c())) {
            this.f8289b.add(interfaceC2459a);
            m12798a();
        }
    }

    /* renamed from: e */
    public Context m12803e() {
        return this.f8288a;
    }

    /* renamed from: d */
    public void m12802d(List<InterfaceC2459a> list) {
        C2426c.m12830a(m12803e(), mo12794b(), list);
    }
}
