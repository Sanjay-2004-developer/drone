package com.mbridge.msdk.foundation.same.net;

import android.os.Process;
import com.mbridge.msdk.foundation.same.net.stack.OkHttpStack;
import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: NetworkDispatcher.java */
/* loaded from: classes3.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static final String f13899a = "i";

    /* renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.net.stack.b f13900b;

    /* renamed from: c, reason: collision with root package name */
    private h f13901c;

    /* renamed from: d, reason: collision with root package name */
    private c f13902d;

    public i(c cVar) {
        a();
        this.f13901c = new com.mbridge.msdk.foundation.same.net.f.a(this.f13900b, cVar);
        this.f13902d = cVar;
    }

    public i(c cVar, com.mbridge.msdk.foundation.same.net.stack.b bVar) {
        if (bVar == null) {
            a();
        } else {
            this.f13900b = bVar;
        }
        this.f13901c = new com.mbridge.msdk.foundation.same.net.f.a(this.f13900b, cVar);
        this.f13902d = cVar;
    }

    public final void a(j jVar) {
        Process.setThreadPriority(10);
        try {
            this.f13902d.c(jVar);
            if (jVar.d()) {
                jVar.a("network-discard-cancelled");
                this.f13902d.b(jVar);
                this.f13902d.a(jVar);
            } else {
                this.f13902d.d(jVar);
                this.f13902d.a((j<?>) jVar, jVar.a(this.f13901c.a(jVar)));
            }
        } catch (com.mbridge.msdk.foundation.same.net.b.a e2) {
            this.f13902d.a((j<?>) jVar, e2);
        } catch (Exception e3) {
            aa.d(f13899a, "Unhandled exception " + e3.getMessage());
            this.f13902d.a((j<?>) jVar, new com.mbridge.msdk.foundation.same.net.b.a(4, null));
        }
    }

    private void a() {
        try {
            if (com.mbridge.msdk.f.b.b()) {
                this.f13900b = new com.mbridge.msdk.foundation.same.net.stack.a();
                return;
            }
        } catch (Throwable th) {
            aa.d(f13899a, th.getMessage());
        }
        this.f13900b = new OkHttpStack();
    }
}
