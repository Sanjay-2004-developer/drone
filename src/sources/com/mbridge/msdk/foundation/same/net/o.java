package com.mbridge.msdk.foundation.same.net;

import android.content.Context;

/* compiled from: VolleyManager.java */
/* loaded from: classes3.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    private static o f13941d;

    /* renamed from: a, reason: collision with root package name */
    private k f13942a;

    /* renamed from: b, reason: collision with root package name */
    private k f13943b;

    /* renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.net.e.b f13944c;

    private o() {
    }

    public static void a(Context context) {
        if (f13941d == null) {
            o oVar = new o();
            f13941d = oVar;
            oVar.f13942a = new k(context.getApplicationContext());
            f13941d.f13944c = new com.mbridge.msdk.foundation.same.net.e.b(b(), 3);
        }
    }

    public static void b(j jVar) {
        b().a(jVar);
    }

    private static k b() {
        o oVar = f13941d;
        if (oVar != null) {
            k kVar = oVar.f13942a;
            if (kVar != null) {
                return kVar;
            }
            oVar.f13942a = new k(com.mbridge.msdk.foundation.controller.b.d().g());
            return f13941d.f13942a;
        }
        o oVar2 = new o();
        f13941d = oVar2;
        if (oVar2.f13942a == null) {
            oVar2.f13942a = new k(com.mbridge.msdk.foundation.controller.b.d().g());
        }
        return f13941d.f13942a;
    }

    public static com.mbridge.msdk.foundation.same.net.e.b a() {
        o oVar = f13941d;
        if (oVar != null) {
            com.mbridge.msdk.foundation.same.net.e.b bVar = oVar.f13944c;
            if (bVar != null) {
                return bVar;
            }
            oVar.f13944c = new com.mbridge.msdk.foundation.same.net.e.b(b(), 3);
            return f13941d.f13944c;
        }
        o oVar2 = new o();
        f13941d = oVar2;
        if (oVar2.f13944c == null) {
            oVar2.f13944c = new com.mbridge.msdk.foundation.same.net.e.b(b(), 3);
        }
        return f13941d.f13944c;
    }

    public static void a(j jVar) {
        o oVar = f13941d;
        if (oVar != null) {
            if (oVar.f13943b == null) {
                oVar.f13943b = new k(com.mbridge.msdk.foundation.controller.b.d().g(), null);
            }
        } else {
            o oVar2 = new o();
            f13941d = oVar2;
            if (oVar2.f13943b == null) {
                oVar2.f13943b = new k(com.mbridge.msdk.foundation.controller.b.d().g(), null);
            }
        }
        f13941d.f13943b.a(jVar);
    }
}
