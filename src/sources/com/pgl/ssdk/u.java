package com.pgl.ssdk;

import android.os.HandlerThread;

/* loaded from: classes4.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private final x f17124a;

    /* renamed from: b, reason: collision with root package name */
    private r f17125b;

    private u() {
        this.f17124a = x.a(1);
    }

    public static u a() {
        u uVar;
        uVar = t.f17123a;
        return uVar;
    }

    public r b() {
        if (this.f17125b == null) {
            synchronized (u.class) {
                if (this.f17125b == null) {
                    v vVar = (v) this.f17124a.a();
                    if (vVar != null) {
                        vVar.a((q) null);
                        vVar.a("ssdk_io_handler");
                    } else if (m.b().a()) {
                        vVar = null;
                    } else {
                        HandlerThread handlerThread = new HandlerThread("ssdk_io_handler");
                        handlerThread.start();
                        vVar = new v(handlerThread, null);
                    }
                    this.f17125b = vVar;
                }
            }
        }
        return this.f17125b;
    }
}
