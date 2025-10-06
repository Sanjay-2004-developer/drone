package com.adcolony.sdk;

import android.util.Log;
import com.applovin.sdk.AppLovinEventTypes;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* renamed from: com.adcolony.sdk.g0 */
/* loaded from: classes.dex */
class C0672g0 {

    /* renamed from: f */
    static boolean f483f = false;

    /* renamed from: g */
    static int f484g = 3;

    /* renamed from: h */
    static int f485h = 1;

    /* renamed from: a */
    private C0670f1 f486a = C0660c0.m323b();

    /* renamed from: b */
    private C0667e1 f487b = null;

    /* renamed from: c */
    private ExecutorService f488c = null;

    /* renamed from: d */
    private final Queue<Runnable> f489d = new ConcurrentLinkedQueue();

    /* renamed from: e */
    C0697s0 f490e;

    /* renamed from: com.adcolony.sdk.g0$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0672g0.this.m521b(C0660c0.m333d(c0675h0.m537a(), "module"), 0, C0660c0.m337h(c0675h0.m537a(), "message"), true);
        }
    }

    /* renamed from: com.adcolony.sdk.g0$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f492a;

        /* renamed from: b */
        final /* synthetic */ String f493b;

        /* renamed from: c */
        final /* synthetic */ int f494c;

        /* renamed from: d */
        final /* synthetic */ boolean f495d;

        b(int i2, String str, int i3, boolean z) {
            this.f492a = i2;
            this.f493b = str;
            this.f494c = i3;
            this.f495d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0672g0.this.m511a(this.f492a, this.f493b, this.f494c);
            int i2 = 0;
            while (i2 <= this.f493b.length() / 4000) {
                int i3 = i2 * 4000;
                i2++;
                int min = Math.min(i2 * 4000, this.f493b.length());
                if (this.f494c == 3) {
                    C0672g0 c0672g0 = C0672g0.this;
                    if (c0672g0.m519a(C0660c0.m335f(c0672g0.f486a, Integer.toString(this.f492a)), 3, this.f495d)) {
                        Log.d("AdColony [TRACE]", this.f493b.substring(i3, min));
                    }
                }
                if (this.f494c == 2) {
                    C0672g0 c0672g02 = C0672g0.this;
                    if (c0672g02.m519a(C0660c0.m335f(c0672g02.f486a, Integer.toString(this.f492a)), 2, this.f495d)) {
                        Log.i("AdColony [INFO]", this.f493b.substring(i3, min));
                    }
                }
                if (this.f494c == 1) {
                    C0672g0 c0672g03 = C0672g0.this;
                    if (c0672g03.m519a(C0660c0.m335f(c0672g03.f486a, Integer.toString(this.f492a)), 1, this.f495d)) {
                        Log.w("AdColony [WARNING]", this.f493b.substring(i3, min));
                    }
                }
                if (this.f494c == 0) {
                    C0672g0 c0672g04 = C0672g0.this;
                    if (c0672g04.m519a(C0660c0.m335f(c0672g04.f486a, Integer.toString(this.f492a)), 0, this.f495d)) {
                        Log.e("AdColony [ERROR]", this.f493b.substring(i3, min));
                    }
                }
                if (this.f494c == -1 && C0672g0.f484g >= -1) {
                    Log.e("AdColony [FATAL]", this.f493b.substring(i3, min));
                }
            }
        }
    }

    /* renamed from: com.adcolony.sdk.g0$c */
    class c implements InterfaceC0679j0 {
        c(C0672g0 c0672g0) {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0672g0.f484g = C0660c0.m333d(c0675h0.m537a(), AppLovinEventTypes.USER_COMPLETED_LEVEL);
        }
    }

    /* renamed from: com.adcolony.sdk.g0$d */
    class d implements InterfaceC0679j0 {
        d() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0672g0.this.m521b(C0660c0.m333d(c0675h0.m537a(), "module"), 3, C0660c0.m337h(c0675h0.m537a(), "message"), false);
        }
    }

    /* renamed from: com.adcolony.sdk.g0$e */
    class e implements InterfaceC0679j0 {
        e() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0672g0.this.m521b(C0660c0.m333d(c0675h0.m537a(), "module"), 3, C0660c0.m337h(c0675h0.m537a(), "message"), true);
        }
    }

    /* renamed from: com.adcolony.sdk.g0$f */
    class f implements InterfaceC0679j0 {
        f() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0672g0.this.m521b(C0660c0.m333d(c0675h0.m537a(), "module"), 2, C0660c0.m337h(c0675h0.m537a(), "message"), false);
        }
    }

    /* renamed from: com.adcolony.sdk.g0$g */
    class g implements InterfaceC0679j0 {
        g() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0672g0.this.m521b(C0660c0.m333d(c0675h0.m537a(), "module"), 2, C0660c0.m337h(c0675h0.m537a(), "message"), true);
        }
    }

    /* renamed from: com.adcolony.sdk.g0$h */
    class h implements InterfaceC0679j0 {
        h() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0672g0.this.m521b(C0660c0.m333d(c0675h0.m537a(), "module"), 1, C0660c0.m337h(c0675h0.m537a(), "message"), false);
        }
    }

    /* renamed from: com.adcolony.sdk.g0$i */
    class i implements InterfaceC0679j0 {
        i() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0672g0.this.m521b(C0660c0.m333d(c0675h0.m537a(), "module"), 1, C0660c0.m337h(c0675h0.m537a(), "message"), true);
        }
    }

    /* renamed from: com.adcolony.sdk.g0$j */
    class j implements InterfaceC0679j0 {
        j() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0672g0.this.m521b(C0660c0.m333d(c0675h0.m537a(), "module"), 0, C0660c0.m337h(c0675h0.m537a(), "message"), false);
        }
    }

    C0672g0() {
    }

    /* renamed from: b */
    void m521b(int i2, int i3, String str, boolean z) {
        if (m513a(m510a(i2, i3, str, z))) {
            return;
        }
        synchronized (this.f489d) {
            this.f489d.add(m510a(i2, i3, str, z));
        }
    }

    /* renamed from: c */
    void m523c() {
        C0653a.m158a("Log.set_log_level", new c(this));
        C0653a.m158a("Log.public.trace", new d());
        C0653a.m158a("Log.private.trace", new e());
        C0653a.m158a("Log.public.info", new f());
        C0653a.m158a("Log.private.info", new g());
        C0653a.m158a("Log.public.warning", new h());
        C0653a.m158a("Log.private.warning", new i());
        C0653a.m158a("Log.public.error", new j());
        C0653a.m158a("Log.private.error", new a());
    }

    /* renamed from: d */
    void m525d() {
        ExecutorService executorService = this.f488c;
        if (executorService == null || executorService.isShutdown() || this.f488c.isTerminated()) {
            this.f488c = Executors.newSingleThreadExecutor();
        }
        synchronized (this.f489d) {
            while (!this.f489d.isEmpty()) {
                m513a(this.f489d.poll());
            }
        }
    }

    /* renamed from: a */
    void m516a(int i2, String str, boolean z) {
        m521b(0, i2, str, z);
    }

    /* renamed from: a */
    private Runnable m510a(int i2, int i3, String str, boolean z) {
        return new b(i2, str, i3, z);
    }

    /* renamed from: a */
    boolean m519a(C0670f1 c0670f1, int i2, boolean z) {
        int m333d = C0660c0.m333d(c0670f1, "print_level");
        boolean m326b = C0660c0.m326b(c0670f1, "log_private");
        if (c0670f1.m475b()) {
            m333d = f484g;
            m326b = f483f;
        }
        return (!z || m326b) && m333d != 4 && m333d >= i2;
    }

    /* renamed from: b */
    void m522b(C0667e1 c0667e1) {
        this.f486a = m514a(c0667e1);
    }

    /* renamed from: b */
    C0667e1 m520b() {
        return this.f487b;
    }

    /* renamed from: a */
    boolean m518a(C0670f1 c0670f1, int i2) {
        int m333d = C0660c0.m333d(c0670f1, "send_level");
        if (c0670f1.m475b()) {
            m333d = f485h;
        }
        return m333d >= i2 && m333d != 4;
    }

    /* renamed from: a */
    void m517a(HashMap<String, Object> hashMap) {
        try {
            C0697s0 c0697s0 = new C0697s0(new C0663d0(new URL("https://wd.adcolony.com/logs")), Executors.newSingleThreadScheduledExecutor(), hashMap);
            this.f490e = c0697s0;
            c0697s0.m879a(5L, TimeUnit.SECONDS);
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m511a(int i2, String str, int i3) {
        if (this.f490e == null) {
            return;
        }
        if (i3 == 3 && m518a(C0660c0.m335f(this.f486a, Integer.toString(i2)), 3)) {
            this.f490e.m880a(str);
            return;
        }
        if (i3 == 2 && m518a(C0660c0.m335f(this.f486a, Integer.toString(i2)), 2)) {
            this.f490e.m884c(str);
            return;
        }
        if (i3 == 1 && m518a(C0660c0.m335f(this.f486a, Integer.toString(i2)), 1)) {
            this.f490e.m885d(str);
        } else if (i3 == 0 && m518a(C0660c0.m335f(this.f486a, Integer.toString(i2)), 0)) {
            this.f490e.m883b(str);
        }
    }

    /* renamed from: a */
    C0670f1 m514a(C0667e1 c0667e1) {
        C0670f1 m323b = C0660c0.m323b();
        for (int i2 = 0; i2 < c0667e1.m433b(); i2++) {
            C0670f1 m312a = C0660c0.m312a(c0667e1, i2);
            C0660c0.m319a(m323b, Integer.toString(C0660c0.m333d(m312a, "id")), m312a);
        }
        return m323b;
    }

    /* renamed from: a */
    private boolean m513a(Runnable runnable) {
        try {
            ExecutorService executorService = this.f488c;
            if (executorService == null || executorService.isShutdown() || this.f488c.isTerminated()) {
                return false;
            }
            this.f488c.submit(runnable);
            return true;
        } catch (RejectedExecutionException unused) {
            Log.e("ADCLogError", "Internal error when submitting log to executor service.");
            return false;
        }
    }

    /* renamed from: c */
    void m524c(C0667e1 c0667e1) {
        if (c0667e1 != null) {
            c0667e1.m435b(AppLovinEventTypes.USER_COMPLETED_LEVEL);
            c0667e1.m435b("message");
        }
        this.f487b = c0667e1;
    }

    /* renamed from: a */
    C0697s0 m515a() {
        return this.f490e;
    }
}
