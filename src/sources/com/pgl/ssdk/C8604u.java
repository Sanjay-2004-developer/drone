package com.pgl.ssdk;

import android.os.HandlerThread;

/* renamed from: com.pgl.ssdk.u */
/* loaded from: classes4.dex */
public class C8604u {

    /* renamed from: a */
    private final C8607x f24694a;

    /* renamed from: b */
    private HandlerC8601r f24695b;

    private C8604u() {
        this.f24694a = C8607x.m29095a(1);
    }

    /* renamed from: a */
    public static C8604u m29091a() {
        C8604u c8604u;
        c8604u = C8603t.f24693a;
        return c8604u;
    }

    /* renamed from: b */
    public HandlerC8601r m29092b() {
        if (this.f24695b == null) {
            synchronized (C8604u.class) {
                if (this.f24695b == null) {
                    HandlerC8605v handlerC8605v = (HandlerC8605v) this.f24694a.m29096a();
                    if (handlerC8605v != null) {
                        handlerC8605v.m29093a((InterfaceC8600q) null);
                        handlerC8605v.m29094a("ssdk_io_handler");
                    } else if (C8596m.m29083b().m29084a()) {
                        handlerC8605v = null;
                    } else {
                        HandlerThread handlerThread = new HandlerThread("ssdk_io_handler");
                        handlerThread.start();
                        handlerC8605v = new HandlerC8605v(handlerThread, null);
                    }
                    this.f24695b = handlerC8605v;
                }
            }
        }
        return this.f24695b;
    }
}
