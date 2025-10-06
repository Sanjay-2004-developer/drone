package com.bytedance.sdk.component.p189e.p190a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2428e;
import com.bytedance.sdk.component.p189e.p190a.p195b.p197b.C2447a;
import com.bytedance.sdk.component.p189e.p190a.p195b.p197b.C2448b;
import com.bytedance.sdk.component.p189e.p190a.p195b.p198c.HandlerThreadC2452c;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2455a;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p203e.AbstractRunnableC2469e;
import com.bytedance.sdk.component.utils.C2533q;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: EventMultiUtils.java */
/* renamed from: com.bytedance.sdk.component.e.a.d */
/* loaded from: classes2.dex */
public class C2458d {

    /* renamed from: a */
    public static final C2458d f8464a = new C2458d();

    /* renamed from: c */
    public void m13070c() {
    }

    /* renamed from: a */
    public void m13064a(C2415a c2415a, Context context) {
        m13059b(c2415a, context);
        C2480i.m13173g().m13174a(context);
        C2480i.m13173g().m13176a(c2415a.m12770i());
        C2480i.m13173g().m13184b(c2415a.m12767f());
        C2480i.m13173g().m13188c(c2415a.m12768g());
        C2480i.m13173g().m13178a(c2415a.m12763b());
        C2480i.m13173g().m13190d(c2415a.m12769h());
        C2480i.m13173g().m13191e(c2415a.m12766e());
        C2480i.m13173g().m13175a(c2415a.m12762a() == null ? C2428e.f8301a : c2415a.m12762a());
        C2480i.m13173g().m13185b(c2415a.m12771j());
        C2480i.m13173g().m13179a(c2415a.m12765d());
        C2480i.m13173g().m13182a(c2415a.m12764c());
        HandlerThreadC2452c.m12961a(c2415a.m12773l());
        HandlerThreadC2452c.m12977b(c2415a.m12772k());
        m13049a(c2415a);
    }

    /* renamed from: a */
    private void m13049a(C2415a c2415a) {
        Executor mo13127f;
        if (Looper.myLooper() != Looper.getMainLooper() && C2455a.m13024b()) {
            C2455a.m13013a();
            return;
        }
        InterfaceC2470f m12765d = c2415a.m12765d();
        if (m12765d == null || !C2455a.m13024b() || (mo13127f = m12765d.mo13127f()) == null) {
            return;
        }
        mo13127f.execute(new Runnable() { // from class: com.bytedance.sdk.component.e.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                C2455a.m13013a();
            }
        });
    }

    /* renamed from: a */
    public void m13068a(boolean z) {
        C2480i.m13173g().m13182a(z);
    }

    /* renamed from: b */
    private void m13059b(C2415a c2415a, Context context) {
        C2454c.m13009a(context, "context == null");
        C2454c.m13009a(c2415a, "AdLogConfig == null");
        C2454c.m13009a(c2415a.m12765d(), "AdLogDepend ==null");
    }

    /* renamed from: a */
    private boolean m13057a(Context context, InterfaceC2470f interfaceC2470f) {
        if (context == null || interfaceC2470f == null) {
            return false;
        }
        if (interfaceC2470f.mo13128g() == 2) {
            return true;
        }
        if (interfaceC2470f.mo13128g() == 1) {
            return interfaceC2470f.mo13136o();
        }
        try {
            return C2533q.m13517a(context);
        } catch (Throwable th) {
            C2457c.m13047d(th.getMessage());
            return true;
        }
    }

    /* renamed from: a */
    public void m13063a() {
        C2457c.m13041a("EventMultiUtils start");
        final InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p == null || C2480i.m13173g().m13192f() == null || m13201p.mo13126e() == null) {
            return;
        }
        if (C2480i.m13173g().m13186b()) {
            if (m13057a(C2480i.m13173g().m13192f(), m13201p)) {
                C2480i.m13173g().m13194i();
                return;
            } else if (m13062d()) {
                m13201p.mo13126e().execute(new AbstractRunnableC2469e("start") { // from class: com.bytedance.sdk.component.e.a.d.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C2457c.m13041a("TTExecutor start");
                        C2458d.this.m13048a(m13201p.mo13128g());
                    }
                });
                return;
            } else {
                m13048a(m13201p.mo13128g());
                return;
            }
        }
        C2480i.m13173g().m13194i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13048a(int i2) {
        if (i2 == 0) {
            C2447a.m12936a();
        } else if (i2 == 1) {
            C2448b.m12944a();
        }
    }

    /* renamed from: b */
    public void m13069b() {
        final InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p == null || C2480i.m13173g().m13192f() == null || m13201p.mo13126e() == null) {
            return;
        }
        if (C2480i.m13173g().m13186b()) {
            if (m13057a(C2480i.m13173g().m13192f(), m13201p)) {
                C2480i.m13173g().m13196k();
                return;
            } else if (m13062d()) {
                m13201p.mo13126e().execute(new AbstractRunnableC2469e("stop") { // from class: com.bytedance.sdk.component.e.a.d.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C2458d.this.m13058b(m13201p.mo13128g());
                    }
                });
                return;
            } else {
                m13058b(m13201p.mo13128g());
                return;
            }
        }
        C2480i.m13173g().m13196k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13058b(int i2) {
        if (i2 == 0) {
            C2447a.m12940b();
        } else if (i2 == 1) {
            C2448b.m12948b();
        }
    }

    /* renamed from: a */
    public void m13065a(InterfaceC2459a interfaceC2459a) {
        m13060b(interfaceC2459a);
    }

    /* renamed from: d */
    private boolean m13062d() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* renamed from: b */
    private void m13060b(final InterfaceC2459a interfaceC2459a) {
        final InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (interfaceC2459a == null || m13201p == null || C2480i.m13173g().m13192f() == null || m13201p.mo13126e() == null) {
            return;
        }
        if (C2480i.m13173g().m13186b()) {
            boolean m13057a = m13057a(C2480i.m13173g().m13192f(), m13201p);
            C2457c.m13041a("dispatchEvent mainProcess:" + m13057a);
            if (m13057a) {
                C2480i.m13173g().m13177a(interfaceC2459a);
                return;
            }
            C2457c.m13041a("sub thread dispatch:" + m13062d());
            if (m13062d()) {
                m13201p.mo13126e().execute(new AbstractRunnableC2469e("dispatchEvent") { // from class: com.bytedance.sdk.component.e.a.d.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C2458d.this.m13050a(interfaceC2459a, m13201p.mo13128g());
                    }
                });
                return;
            } else {
                m13050a(interfaceC2459a, m13201p.mo13128g());
                return;
            }
        }
        C2480i.m13173g().m13177a(interfaceC2459a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13050a(InterfaceC2459a interfaceC2459a, int i2) {
        if (i2 == 0) {
            C2447a.m12937a(interfaceC2459a);
        } else if (i2 == 1) {
            C2448b.m12945a(interfaceC2459a);
        }
    }

    /* renamed from: a */
    public void m13067a(final String str, final List<String> list, final boolean z, Map<String, String> map) {
        final InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p == null || C2480i.m13173g().m13192f() == null || m13201p.mo13126e() == null || !m13201p.mo13130i()) {
            return;
        }
        if (m13201p.mo13128g() == 1) {
            if (list == null || list.isEmpty()) {
                return;
            }
        } else if (m13201p.mo13128g() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
            return;
        }
        if (!C2480i.m13173g().m13186b() || m13057a(C2480i.m13173g().m13192f(), m13201p)) {
            C2480i.m13173g().m13181a(str, list, z, map);
        } else if (m13062d()) {
            m13201p.mo13126e().execute(new AbstractRunnableC2469e("trackFailed") { // from class: com.bytedance.sdk.component.e.a.d.5
                @Override // java.lang.Runnable
                public void run() {
                    C2458d.this.m13056a(str, (List<String>) list, z, m13201p.mo13128g());
                }
            });
        } else {
            m13056a(str, list, z, m13201p.mo13128g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13056a(String str, List<String> list, boolean z, int i2) {
        if (i2 == 0) {
            C2447a.m12939a(str, list, z);
        } else if (i2 == 1) {
            C2448b.m12947a(str, list, z);
        }
    }

    /* renamed from: a */
    public void m13066a(final String str) {
        final InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p == null || C2480i.m13173g().m13192f() == null || m13201p.mo13126e() == null || !m13201p.mo13130i()) {
            return;
        }
        if (m13201p.mo13128g() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        if (!C2480i.m13173g().m13186b() || m13057a(C2480i.m13173g().m13192f(), m13201p)) {
            C2480i.m13173g().m13180a(str);
        } else if (m13062d()) {
            m13201p.mo13126e().execute(new AbstractRunnableC2469e("trackFailed") { // from class: com.bytedance.sdk.component.e.a.d.6
                @Override // java.lang.Runnable
                public void run() {
                    C2458d.this.m13055a(str, m13201p.mo13128g());
                }
            });
        } else {
            m13055a(str, m13201p.mo13128g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13055a(String str, int i2) {
        if (i2 == 0) {
            C2447a.m12938a(str);
        } else if (i2 == 1) {
            C2448b.m12946a(str);
        }
    }
}
