package com.apm.insight.p007a;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.runtime.C0872p;

/* renamed from: com.apm.insight.a.a */
/* loaded from: classes.dex */
public class C0746a implements ICrashCallback {

    /* renamed from: d */
    private static volatile C0746a f955d;

    /* renamed from: a */
    private volatile String f956a;

    /* renamed from: b */
    private volatile InterfaceC0747b f957b;

    /* renamed from: c */
    private volatile InterfaceC0748c f958c;

    /* renamed from: e */
    private volatile boolean f959e = false;

    private C0746a() {
    }

    /* renamed from: a */
    public static C0746a m1152a() {
        if (f955d == null) {
            synchronized (C0746a.class) {
                if (f955d == null) {
                    f955d = new C0746a();
                }
            }
        }
        return f955d;
    }

    /* renamed from: a */
    public void m1153a(CrashType crashType, long j2, String str) {
    }

    /* renamed from: a */
    public void m1154a(String str) {
    }

    /* renamed from: a */
    public void m1155a(String str, InterfaceC0747b interfaceC0747b, InterfaceC0748c interfaceC0748c) {
        this.f956a = str;
        this.f957b = interfaceC0747b;
        this.f958c = interfaceC0748c;
        if (this.f959e) {
            return;
        }
        this.f959e = true;
        C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.a.a.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    /* renamed from: b */
    public void m1156b() {
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(CrashType crashType, String str, Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }
}
