package com.mbridge.msdk.d;

import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.d.a;
import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: TimerController.java */
/* loaded from: classes3.dex */
public class b {

    /* compiled from: TimerController.java */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        static b f12558a = new b();
    }

    private b() {
    }

    public static b getInstance() {
        return a.f12558a;
    }

    public void start() {
        e b2 = f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 == null) {
            b2 = f.a().b();
        }
        if (b2.e() > 0) {
            a.C0253a.f12557a.a(r0 * 1000);
        }
    }

    public void addRewardList(String str, String str2) {
        try {
            a.C0253a.f12557a.a(str, str2);
        } catch (Exception e2) {
            aa.d("TimerController", "addRewardList error:" + e2.getMessage());
        }
    }

    public void addInterstitialList(String str, String str2) {
        try {
            a.C0253a.f12557a.b(str, str2);
        } catch (Exception e2) {
            aa.d("TimerController", "addInterstitialList error:" + e2.getMessage());
        }
    }
}
