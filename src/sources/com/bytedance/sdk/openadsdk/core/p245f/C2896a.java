package com.bytedance.sdk.openadsdk.core.p245f;

import android.content.Context;
import com.bytedance.sdk.component.p206f.p209c.C2488a;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.p268k.C3104b;
import com.bytedance.sdk.openadsdk.p268k.C3105c;

/* compiled from: TncHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.f.a */
/* loaded from: classes2.dex */
public class C2896a {

    /* renamed from: a */
    public static boolean f10975a = false;

    /* renamed from: b */
    private static final int f10976b = Integer.parseInt("1371");

    /* renamed from: a */
    public static void m15664a() {
        Context m16723a;
        if (!C2985o.m16727d().mo16894i() || f10975a || (m16723a = C2985o.m16723a()) == null) {
            return;
        }
        try {
            C2528l.m13482c("TncHelper", "initTTAdNet: support TNC");
            C3105c.m17819a().m17824b().m13205a(m16723a, true, new C3104b(m16723a));
            C3105c.m17819a().m17824b().m13204a(m16723a, C3136b.m18071c());
            f10975a = true;
        } catch (Exception e2) {
            C2528l.m13487d("TncHelper", "initTTAdNet: ", e2.getMessage());
        }
    }

    /* renamed from: b */
    public static void m15665b() {
        Context m16723a;
        if (f10975a && C2985o.m16727d().mo16894i() && (m16723a = C2985o.m16723a()) != null) {
            C2488a.m13271a(m16723a, f10976b);
        }
    }
}
