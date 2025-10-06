package com.bytedance.sdk.openadsdk.core.f;

import android.content.Context;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.k.b;
import com.bytedance.sdk.openadsdk.k.c;

/* compiled from: TncHelper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f6021a = false;

    /* renamed from: b, reason: collision with root package name */
    private static final int f6022b = Integer.parseInt("1371");

    public static void a() {
        Context a2;
        if (!o.d().i() || f6021a || (a2 = o.a()) == null) {
            return;
        }
        try {
            l.c("TncHelper", "initTTAdNet: support TNC");
            c.a().b().a(a2, true, new b(a2));
            c.a().b().a(a2, com.bytedance.sdk.openadsdk.multipro.b.c());
            f6021a = true;
        } catch (Exception e2) {
            l.d("TncHelper", "initTTAdNet: ", e2.getMessage());
        }
    }

    public static void b() {
        Context a2;
        if (f6021a && o.d().i() && (a2 = o.a()) != null) {
            com.bytedance.sdk.component.f.c.a.a(a2, f6022b);
        }
    }
}
