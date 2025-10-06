package com.bytedance.sdk.component.p189e.p190a;

import android.content.Context;
import com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2453d;
import com.bytedance.sdk.component.p189e.p190a.p195b.InterfaceC2449c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p200d.p202b.C2463a;
import com.bytedance.sdk.component.p189e.p190a.p203e.C2466b;
import com.bytedance.sdk.component.p189e.p190a.p203e.InterfaceC2465a;
import com.bytedance.sdk.component.p189e.p190a.p204f.C2471a;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LogInternalManager.java */
/* renamed from: com.bytedance.sdk.component.e.a.i */
/* loaded from: classes2.dex */
public class C2480i {

    /* renamed from: j */
    private static volatile InterfaceC2465a f8519j;

    /* renamed from: m */
    private static C2480i f8520m;

    /* renamed from: a */
    private volatile Context f8521a;

    /* renamed from: b */
    private volatile C2463a f8522b;

    /* renamed from: c */
    private volatile C2463a f8523c;

    /* renamed from: d */
    private volatile C2463a f8524d;

    /* renamed from: e */
    private volatile C2463a f8525e;

    /* renamed from: f */
    private volatile C2463a f8526f;

    /* renamed from: g */
    private volatile InterfaceC2441e f8527g;

    /* renamed from: h */
    private volatile boolean f8528h;

    /* renamed from: i */
    private volatile InterfaceC2470f f8529i;

    /* renamed from: k */
    private volatile InterfaceC2449c f8530k;

    /* renamed from: l */
    private volatile Map<Integer, InterfaceC2449c> f8531l;

    /* renamed from: n */
    private final AtomicBoolean f8532n = new AtomicBoolean(false);

    /* renamed from: a */
    public boolean m13183a() {
        return this.f8532n.get();
    }

    /* renamed from: a */
    public void m13182a(boolean z) {
        this.f8532n.set(z);
    }

    /* renamed from: b */
    public boolean m13186b() {
        return this.f8528h;
    }

    /* renamed from: b */
    public void m13185b(boolean z) {
        this.f8528h = z;
    }

    /* renamed from: c */
    public Map<Integer, InterfaceC2449c> m13187c() {
        return this.f8531l;
    }

    /* renamed from: d */
    public InterfaceC2441e m13189d() {
        return this.f8527g;
    }

    /* renamed from: e */
    public static InterfaceC2465a m13172e() {
        if (f8519j == null) {
            synchronized (C2480i.class) {
                if (f8519j == null) {
                    f8519j = new C2466b();
                }
            }
        }
        return f8519j;
    }

    /* renamed from: a */
    public void m13175a(InterfaceC2441e interfaceC2441e) {
        this.f8527g = interfaceC2441e;
    }

    /* renamed from: f */
    public Context m13192f() {
        return this.f8521a;
    }

    /* renamed from: a */
    public void m13174a(Context context) {
        this.f8521a = context;
    }

    private C2480i() {
    }

    /* renamed from: g */
    public static synchronized C2480i m13173g() {
        C2480i c2480i;
        synchronized (C2480i.class) {
            if (f8520m == null) {
                f8520m = new C2480i();
            }
            c2480i = f8520m;
        }
        return c2480i;
    }

    /* renamed from: a */
    public void m13176a(InterfaceC2449c interfaceC2449c) {
        this.f8530k = interfaceC2449c;
    }

    /* renamed from: h */
    public InterfaceC2449c m13193h() {
        return this.f8530k;
    }

    /* renamed from: i */
    public void m13194i() {
        C2453d.f8437a.m13004b();
    }

    /* renamed from: j */
    public C2463a m13195j() {
        return this.f8526f;
    }

    /* renamed from: a */
    public void m13178a(C2463a c2463a) {
        this.f8526f = c2463a;
    }

    /* renamed from: k */
    public void m13196k() {
        C2453d.f8437a.m13005c();
    }

    /* renamed from: a */
    public void m13177a(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a == null) {
            return;
        }
        interfaceC2459a.mo13074a(System.currentTimeMillis());
        C2453d.f8437a.m13003a(interfaceC2459a, interfaceC2459a.mo13083d());
    }

    /* renamed from: a */
    public void m13180a(String str) {
        C2471a.m13137a().mo13138a(str);
    }

    /* renamed from: a */
    public void m13181a(String str, List<String> list, boolean z, Map<String, String> map) {
        C2471a.m13137a().mo13139a(str, list, z, map);
    }

    /* renamed from: b */
    public void m13184b(C2463a c2463a) {
        this.f8522b = c2463a;
    }

    /* renamed from: l */
    public C2463a m13197l() {
        return this.f8522b;
    }

    /* renamed from: c */
    public void m13188c(C2463a c2463a) {
        this.f8523c = c2463a;
    }

    /* renamed from: m */
    public C2463a m13198m() {
        return this.f8523c;
    }

    /* renamed from: d */
    public void m13190d(C2463a c2463a) {
        this.f8524d = c2463a;
    }

    /* renamed from: n */
    public C2463a m13199n() {
        return this.f8524d;
    }

    /* renamed from: o */
    public C2463a m13200o() {
        return this.f8525e;
    }

    /* renamed from: e */
    public void m13191e(C2463a c2463a) {
        this.f8525e = c2463a;
    }

    /* renamed from: a */
    public void m13179a(InterfaceC2470f interfaceC2470f) {
        this.f8529i = interfaceC2470f;
    }

    /* renamed from: p */
    public InterfaceC2470f m13201p() {
        return this.f8529i;
    }
}
