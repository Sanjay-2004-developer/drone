package com.bytedance.sdk.openadsdk.p221b.p222a;

import android.content.Context;
import com.bytedance.sdk.component.p189e.p190a.C2415a;
import com.bytedance.sdk.component.p189e.p190a.C2443b;
import com.bytedance.sdk.component.p189e.p190a.p200d.p201a.C2460a;
import com.bytedance.sdk.component.p189e.p190a.p200d.p202b.C2463a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.p221b.C2686a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p264j.p267c.InterfaceC3097a;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: AdLogSwitchUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.d */
/* loaded from: classes2.dex */
public class C2690d {

    /* renamed from: a */
    public static AtomicInteger f9463a = new AtomicInteger(0);

    /* renamed from: b */
    public static final AtomicBoolean f9464b = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m14168a(Context context, boolean z) {
        if (f9464b.compareAndSet(false, true)) {
            C2443b.m12855a(new C2415a.a().m12776a(new C2696j()).m12782b(C2463a.m13099c()).m12783c(C2463a.m13101e()).m12777a(C2463a.m13100d()).m12779a(z).m12778a(new C2697k()).m12775a(C2694h.f9476a).m12781b(C2985o.m16727d().mo16903n()).m12774a(C2985o.m16727d().mo16905o()).m12780a(), context);
            m14172b();
        }
    }

    /* renamed from: a */
    public static void m14169a(C2686a c2686a) {
        C2460a c2460a = new C2460a(c2686a.m14119d(), c2686a);
        c2460a.mo13078b(c2686a.m14120e() ? (byte) 1 : (byte) 2);
        c2460a.mo13072a((byte) 0);
        if (C2443b.m12861b()) {
            m14168a(C2985o.m16723a(), C3136b.m18071c());
        }
        C2443b.m12856a(c2460a);
    }

    /* renamed from: a */
    public static InterfaceC3097a m14167a() {
        return C2698l.f9496a;
    }

    /* renamed from: a */
    public static void m14171a(final List<String> list) {
        if (list == null) {
            return;
        }
        C2703c.m14204a(new AbstractRunnableC2513h("track") { // from class: com.bytedance.sdk.openadsdk.b.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2443b.m12861b()) {
                    C2690d.m14168a(C2985o.m16723a(), C3136b.m18071c());
                }
                C2443b.m12858a(C2924j.m15949a(C2985o.m16723a()), list, true);
            }
        });
    }

    /* renamed from: a */
    public static void m14170a(String str) {
        if (C2443b.m12861b()) {
            m14168a(C2985o.m16723a(), C3136b.m18071c());
        }
        C2443b.m12857a(str);
    }

    /* renamed from: b */
    public static void m14172b() {
        C2443b.m12862c();
    }

    /* renamed from: c */
    public static void m14173c() {
        try {
            C2443b.m12863d();
            C2443b.m12864e();
        } catch (Throwable th) {
            C2528l.m13490e("AdLogSwitchUtils", th.getMessage());
        }
    }
}
