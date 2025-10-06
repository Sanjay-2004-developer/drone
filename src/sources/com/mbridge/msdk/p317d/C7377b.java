package com.mbridge.msdk.p317d;

import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p317d.C7376a;

/* compiled from: TimerController.java */
/* renamed from: com.mbridge.msdk.d.b */
/* loaded from: classes3.dex */
public class C7377b {

    /* compiled from: TimerController.java */
    /* renamed from: com.mbridge.msdk.d.b$a */
    static class a {

        /* renamed from: a */
        static C7377b f19315a = new C7377b();
    }

    private C7377b() {
    }

    public static C7377b getInstance() {
        return a.f19315a;
    }

    public void start() {
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null) {
            m24393b = C7354f.m24384a().m24392b();
        }
        if (m24393b.m24325e() > 0) {
            C7376a.a.f19314a.m24633a(r0 * 1000);
        }
    }

    public void addRewardList(String str, String str2) {
        try {
            C7376a.a.f19314a.m24634a(str, str2);
        } catch (Exception e2) {
            C7712aa.m26198d("TimerController", "addRewardList error:" + e2.getMessage());
        }
    }

    public void addInterstitialList(String str, String str2) {
        try {
            C7376a.a.f19314a.m24635b(str, str2);
        } catch (Exception e2) {
            C7712aa.m26198d("TimerController", "addInterstitialList error:" + e2.getMessage());
        }
    }
}
