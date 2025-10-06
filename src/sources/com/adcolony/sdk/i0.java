package com.adcolony.sdk;

import android.content.Context;
import com.adcolony.sdk.e0;
import com.amazon.device.ads.DtbConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes.dex */
class i0 {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<Integer, k0> f415a = new LinkedHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private int f416b = 2;

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, ArrayList<j0>> f417c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private int f418d = 1;

    /* renamed from: e, reason: collision with root package name */
    private final LinkedBlockingQueue<f1> f419e = new LinkedBlockingQueue<>();

    /* renamed from: f, reason: collision with root package name */
    private boolean f420f = false;

    /* renamed from: g, reason: collision with root package name */
    private final ScheduledExecutorService f421g = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: h, reason: collision with root package name */
    private final ExecutorService f422h = Executors.newSingleThreadExecutor();

    /* renamed from: i, reason: collision with root package name */
    private ScheduledFuture<?> f423i;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f424a;

        a(Context context) {
            this.f424a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            f1 b2 = com.adcolony.sdk.a.b().u().b();
            f1 b3 = c0.b();
            c0.a(b2, "os_name", DtbConstants.NATIVE_OS_NAME);
            c0.a(b3, "filepath", com.adcolony.sdk.a.b().z().a() + "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
            c0.a(b3, "info", b2);
            c0.b(b3, "m_origin", 0);
            c0.b(b3, "m_id", i0.a(i0.this));
            c0.a(b3, "m_type", "Controller.create");
            try {
                l.b(this.f424a, new h0(b3));
            } catch (RuntimeException e2) {
                new e0.a().a(e2.toString() + ": during WebView initialization.").a(" Disabling AdColony.").a(e0.f365h);
                AdColony.disable();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    f1 f1Var = (f1) i0.this.f419e.poll(60L, TimeUnit.SECONDS);
                    if (f1Var != null) {
                        i0.this.b(f1Var);
                    } else {
                        synchronized (i0.this.f419e) {
                            if (i0.this.f419e.peek() == null) {
                                i0.this.f420f = false;
                                return;
                            }
                        }
                    }
                } catch (InterruptedException e2) {
                    new e0.a().a("Native messages thread was interrupted: ").a(e2.toString()).a(e0.f366i);
                }
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.adcolony.sdk.a.f();
            if (i0.this.f()) {
                return;
            }
            i0.this.i();
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f428a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ f1 f429b;

        d(String str, f1 f1Var) {
            this.f428a = str;
            this.f429b = f1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.this.a(this.f428a, this.f429b);
        }
    }

    i0() {
    }

    static /* synthetic */ int a(i0 i0Var) {
        int i2 = i0Var.f418d;
        i0Var.f418d = i2 + 1;
        return i2;
    }

    private void g() {
        if (this.f423i == null) {
            try {
                this.f423i = this.f421g.scheduleAtFixedRate(new c(), 0L, 17L, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                new e0.a().a("Error when scheduling message pumping").a(e2.toString()).a(e0.f366i);
            }
        }
    }

    void c(f1 f1Var) {
        try {
            if (f1Var.c("m_id", this.f418d)) {
                this.f418d++;
            }
            f1Var.c("m_origin", 0);
            int b2 = f1Var.b("m_target");
            if (b2 == 0) {
                a(f1Var);
                return;
            }
            k0 k0Var = this.f415a.get(Integer.valueOf(b2));
            if (k0Var != null) {
                k0Var.a(f1Var);
            }
        } catch (JSONException e2) {
            new e0.a().a("JSON error in ADCMessageDispatcher's sendMessage(): ").a(e2.toString()).a(e0.f366i);
        }
    }

    LinkedHashMap<Integer, k0> d() {
        return this.f415a;
    }

    int e() {
        int i2 = this.f416b;
        this.f416b = i2 + 1;
        return i2;
    }

    boolean f() {
        Iterator<k0> it = this.f415a.values().iterator();
        while (it.hasNext()) {
            if (it.next().a()) {
                return true;
            }
        }
        return false;
    }

    void h() {
        if (f()) {
            g();
        }
    }

    void i() {
        ScheduledFuture<?> scheduledFuture = this.f423i;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isCancelled()) {
                this.f423i.cancel(false);
            }
            this.f423i = null;
        }
    }

    void j() {
        synchronized (this.f415a) {
            ArrayList arrayList = new ArrayList(this.f415a.values());
            Collections.reverse(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((k0) it.next()).b();
            }
        }
    }

    void b(String str, j0 j0Var) {
        synchronized (this.f417c) {
            ArrayList<j0> arrayList = this.f417c.get(str);
            if (arrayList != null) {
                arrayList.remove(j0Var);
            }
        }
    }

    void a(String str, j0 j0Var) {
        ArrayList<j0> arrayList = this.f417c.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f417c.put(str, arrayList);
        }
        arrayList.add(j0Var);
    }

    boolean b(k0 k0Var) {
        return b(k0Var.getAdcModuleId());
    }

    boolean b(int i2) {
        synchronized (this.f415a) {
            k0 remove = this.f415a.remove(Integer.valueOf(i2));
            if (remove == null) {
                return false;
            }
            remove.c();
            return true;
        }
    }

    void a() {
        Context a2;
        k b2 = com.adcolony.sdk.a.b();
        if (b2.E() || b2.F() || (a2 = com.adcolony.sdk.a.a()) == null) {
            return;
        }
        b();
        z0.b(new a(a2));
    }

    private void b() {
        if (this.f420f) {
            return;
        }
        synchronized (this.f419e) {
            if (this.f420f) {
                return;
            }
            this.f420f = true;
            new Thread(new b()).start();
        }
    }

    l c() {
        k0 a2 = a(1);
        if (a2 instanceof l) {
            return (l) a2;
        }
        return null;
    }

    k0 a(k0 k0Var) {
        synchronized (this.f415a) {
            this.f415a.put(Integer.valueOf(k0Var.getAdcModuleId()), k0Var);
            h();
        }
        return k0Var;
    }

    private void a(f1 f1Var) {
        b();
        this.f419e.add(f1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, f1 f1Var) {
        synchronized (this.f417c) {
            ArrayList<j0> arrayList = this.f417c.get(str);
            if (arrayList == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            h0 h0Var = new h0(f1Var);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                try {
                    ((j0) it.next()).a(h0Var);
                } catch (RuntimeException e2) {
                    new e0.a().a(e2).a(e0.f366i);
                    e2.printStackTrace();
                    return;
                }
            }
        }
    }

    k0 a(int i2) {
        return this.f415a.get(Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(f1 f1Var) {
        try {
            String e2 = f1Var.e("m_type");
            int b2 = f1Var.b("m_origin");
            d dVar = new d(e2, f1Var);
            if (b2 >= 2) {
                z0.b(dVar);
            } else {
                this.f422h.execute(dVar);
            }
        } catch (RejectedExecutionException e3) {
            new e0.a().a("RejectedExecutionException from message dispatcher's dispatchNativeMessage(): ").a(e3.toString()).a(e0.f366i);
        } catch (JSONException e4) {
            new e0.a().a("JSON error from message dispatcher's dispatchNativeMessage(): ").a(e4.toString()).a(e0.f366i);
        }
    }
}
