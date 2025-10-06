package com.bytedance.sdk.openadsdk.utils;

import org.json.JSONObject;

/* compiled from: MemoryUtils.java */
/* loaded from: classes2.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public static final long f7737a = a(0.05f);

    public static long a(float f2) {
        return Double.valueOf(f2 * Runtime.getRuntime().maxMemory()).longValue();
    }

    public static boolean a(long j2, String str) {
        if (!com.bytedance.sdk.openadsdk.core.o.d().l() || Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) >= j2) {
            return true;
        }
        b(j2, str);
        return false;
    }

    private static void b(final long j2, final String str) {
        aa.b(new com.bytedance.sdk.component.g.h("isMemoryEnough") { // from class: com.bytedance.sdk.openadsdk.utils.n.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scene", str);
                    jSONObject.put("mem_size", j2);
                    com.bytedance.sdk.openadsdk.j.b.a().a("dynamic_mem_not_enough", jSONObject);
                    com.bytedance.sdk.component.utils.l.b("MemoryUtils", "dynamic_mem_not_enough", jSONObject);
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.l.c("MemoryUtils", "run: ", e2);
                }
            }
        }, 5);
    }

    public static int a() {
        try {
            int maxMemory = (int) (Runtime.getRuntime().maxMemory() / 33554432);
            if (maxMemory <= 2) {
                return 2;
            }
            if (maxMemory >= 5) {
                return 5;
            }
            return maxMemory;
        } catch (Throwable unused) {
            return 2;
        }
    }
}
