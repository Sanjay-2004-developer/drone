package com.adcolony.sdk;

import android.content.Context;
import com.adcolony.sdk.C0666e0;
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

/* renamed from: com.adcolony.sdk.i0 */
/* loaded from: classes.dex */
class C0677i0 {

    /* renamed from: a */
    private final LinkedHashMap<Integer, InterfaceC0681k0> f513a = new LinkedHashMap<>();

    /* renamed from: b */
    private int f514b = 2;

    /* renamed from: c */
    private final HashMap<String, ArrayList<InterfaceC0679j0>> f515c = new HashMap<>();

    /* renamed from: d */
    private int f516d = 1;

    /* renamed from: e */
    private final LinkedBlockingQueue<C0670f1> f517e = new LinkedBlockingQueue<>();

    /* renamed from: f */
    private boolean f518f = false;

    /* renamed from: g */
    private final ScheduledExecutorService f519g = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: h */
    private final ExecutorService f520h = Executors.newSingleThreadExecutor();

    /* renamed from: i */
    private ScheduledFuture<?> f521i;

    /* renamed from: com.adcolony.sdk.i0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f522a;

        a(Context context) {
            this.f522a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0670f1 m91b = C0653a.m159b().m670u().m91b();
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m320a(m91b, "os_name", DtbConstants.NATIVE_OS_NAME);
            C0660c0.m320a(m323b, "filepath", C0653a.m159b().m675z().m956a() + "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
            C0660c0.m319a(m323b, "info", m91b);
            C0660c0.m327b(m323b, "m_origin", 0);
            C0660c0.m327b(m323b, "m_id", C0677i0.m543a(C0677i0.this));
            C0660c0.m320a(m323b, "m_type", "Controller.create");
            try {
                C0682l.m681b(this.f522a, new C0675h0(m323b));
            } catch (RuntimeException e2) {
                new C0666e0.a().m427a(e2.toString() + ": during WebView initialization.").m427a(" Disabling AdColony.").m428a(C0666e0.f463h);
                AdColony.disable();
            }
        }
    }

    /* renamed from: com.adcolony.sdk.i0$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    C0670f1 c0670f1 = (C0670f1) C0677i0.this.f517e.poll(60L, TimeUnit.SECONDS);
                    if (c0670f1 != null) {
                        C0677i0.this.m551b(c0670f1);
                    } else {
                        synchronized (C0677i0.this.f517e) {
                            if (C0677i0.this.f517e.peek() == null) {
                                C0677i0.this.f518f = false;
                                return;
                            }
                        }
                    }
                } catch (InterruptedException e2) {
                    new C0666e0.a().m427a("Native messages thread was interrupted: ").m427a(e2.toString()).m428a(C0666e0.f464i);
                }
            }
        }
    }

    /* renamed from: com.adcolony.sdk.i0$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0653a.m164f();
            if (C0677i0.this.m564f()) {
                return;
            }
            C0677i0.this.m566i();
        }
    }

    /* renamed from: com.adcolony.sdk.i0$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f526a;

        /* renamed from: b */
        final /* synthetic */ C0670f1 f527b;

        d(String str, C0670f1 c0670f1) {
            this.f526a = str;
            this.f527b = c0670f1;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0677i0.this.m547a(this.f526a, this.f527b);
        }
    }

    C0677i0() {
    }

    /* renamed from: a */
    static /* synthetic */ int m543a(C0677i0 c0677i0) {
        int i2 = c0677i0.f516d;
        c0677i0.f516d = i2 + 1;
        return i2;
    }

    /* renamed from: g */
    private void m552g() {
        if (this.f521i == null) {
            try {
                this.f521i = this.f519g.scheduleAtFixedRate(new c(), 0L, 17L, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                new C0666e0.a().m427a("Error when scheduling message pumping").m427a(e2.toString()).m428a(C0666e0.f464i);
            }
        }
    }

    /* renamed from: c */
    void m561c(C0670f1 c0670f1) {
        try {
            if (c0670f1.m477c("m_id", this.f516d)) {
                this.f516d++;
            }
            c0670f1.m477c("m_origin", 0);
            int m470b = c0670f1.m470b("m_target");
            if (m470b == 0) {
                m544a(c0670f1);
                return;
            }
            InterfaceC0681k0 interfaceC0681k0 = this.f513a.get(Integer.valueOf(m470b));
            if (interfaceC0681k0 != null) {
                interfaceC0681k0.mo360a(c0670f1);
            }
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON error in ADCMessageDispatcher's sendMessage(): ").m427a(e2.toString()).m428a(C0666e0.f464i);
        }
    }

    /* renamed from: d */
    LinkedHashMap<Integer, InterfaceC0681k0> m562d() {
        return this.f513a;
    }

    /* renamed from: e */
    int m563e() {
        int i2 = this.f514b;
        this.f514b = i2 + 1;
        return i2;
    }

    /* renamed from: f */
    boolean m564f() {
        Iterator<InterfaceC0681k0> it = this.f513a.values().iterator();
        while (it.hasNext()) {
            if (it.next().mo361a()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    void m565h() {
        if (m564f()) {
            m552g();
        }
    }

    /* renamed from: i */
    void m566i() {
        ScheduledFuture<?> scheduledFuture = this.f521i;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isCancelled()) {
                this.f521i.cancel(false);
            }
            this.f521i = null;
        }
    }

    /* renamed from: j */
    void m567j() {
        synchronized (this.f513a) {
            ArrayList arrayList = new ArrayList(this.f513a.values());
            Collections.reverse(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC0681k0) it.next()).mo362b();
            }
        }
    }

    /* renamed from: b */
    void m557b(String str, InterfaceC0679j0 interfaceC0679j0) {
        synchronized (this.f515c) {
            ArrayList<InterfaceC0679j0> arrayList = this.f515c.get(str);
            if (arrayList != null) {
                arrayList.remove(interfaceC0679j0);
            }
        }
    }

    /* renamed from: a */
    void m556a(String str, InterfaceC0679j0 interfaceC0679j0) {
        ArrayList<InterfaceC0679j0> arrayList = this.f515c.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f515c.put(str, arrayList);
        }
        arrayList.add(interfaceC0679j0);
    }

    /* renamed from: b */
    boolean m559b(InterfaceC0681k0 interfaceC0681k0) {
        return m558b(interfaceC0681k0.getAdcModuleId());
    }

    /* renamed from: b */
    boolean m558b(int i2) {
        synchronized (this.f513a) {
            InterfaceC0681k0 remove = this.f513a.remove(Integer.valueOf(i2));
            if (remove == null) {
                return false;
            }
            remove.mo365c();
            return true;
        }
    }

    /* renamed from: a */
    void m555a() {
        Context m152a;
        C0680k m159b = C0653a.m159b();
        if (m159b.m625E() || m159b.m626F() || (m152a = C0653a.m152a()) == null) {
            return;
        }
        m550b();
        C0711z0.m1071b(new a(m152a));
    }

    /* renamed from: b */
    private void m550b() {
        if (this.f518f) {
            return;
        }
        synchronized (this.f517e) {
            if (this.f518f) {
                return;
            }
            this.f518f = true;
            new Thread(new b()).start();
        }
    }

    /* renamed from: c */
    C0682l m560c() {
        InterfaceC0681k0 m553a = m553a(1);
        if (m553a instanceof C0682l) {
            return (C0682l) m553a;
        }
        return null;
    }

    /* renamed from: a */
    InterfaceC0681k0 m554a(InterfaceC0681k0 interfaceC0681k0) {
        synchronized (this.f513a) {
            this.f513a.put(Integer.valueOf(interfaceC0681k0.getAdcModuleId()), interfaceC0681k0);
            m565h();
        }
        return interfaceC0681k0;
    }

    /* renamed from: a */
    private void m544a(C0670f1 c0670f1) {
        m550b();
        this.f517e.add(c0670f1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m547a(String str, C0670f1 c0670f1) {
        synchronized (this.f515c) {
            ArrayList<InterfaceC0679j0> arrayList = this.f515c.get(str);
            if (arrayList == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            C0675h0 c0675h0 = new C0675h0(c0670f1);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC0679j0) it.next()).mo174a(c0675h0);
                } catch (RuntimeException e2) {
                    new C0666e0.a().m426a(e2).m428a(C0666e0.f464i);
                    e2.printStackTrace();
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    InterfaceC0681k0 m553a(int i2) {
        return this.f513a.get(Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m551b(C0670f1 c0670f1) {
        try {
            String m480e = c0670f1.m480e("m_type");
            int m470b = c0670f1.m470b("m_origin");
            d dVar = new d(m480e, c0670f1);
            if (m470b >= 2) {
                C0711z0.m1071b(dVar);
            } else {
                this.f520h.execute(dVar);
            }
        } catch (RejectedExecutionException e2) {
            new C0666e0.a().m427a("RejectedExecutionException from message dispatcher's dispatchNativeMessage(): ").m427a(e2.toString()).m428a(C0666e0.f464i);
        } catch (JSONException e3) {
            new C0666e0.a().m427a("JSON error from message dispatcher's dispatchNativeMessage(): ").m427a(e3.toString()).m428a(C0666e0.f464i);
        }
    }
}
