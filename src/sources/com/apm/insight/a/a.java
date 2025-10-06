package com.apm.insight.a;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.runtime.p;

/* loaded from: classes.dex */
public class a implements ICrashCallback {

    /* renamed from: d, reason: collision with root package name */
    private static volatile a f806d;

    /* renamed from: a, reason: collision with root package name */
    private volatile String f807a;

    /* renamed from: b, reason: collision with root package name */
    private volatile b f808b;

    /* renamed from: c, reason: collision with root package name */
    private volatile c f809c;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f810e = false;

    private a() {
    }

    public static a a() {
        if (f806d == null) {
            synchronized (a.class) {
                if (f806d == null) {
                    f806d = new a();
                }
            }
        }
        return f806d;
    }

    public void a(CrashType crashType, long j2, String str) {
    }

    public void a(String str) {
    }

    public void a(String str, b bVar, c cVar) {
        this.f807a = str;
        this.f808b = bVar;
        this.f809c = cVar;
        if (this.f810e) {
            return;
        }
        this.f810e = true;
        p.b().a(new Runnable() { // from class: com.apm.insight.a.a.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public void b() {
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(CrashType crashType, String str, Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }
}
