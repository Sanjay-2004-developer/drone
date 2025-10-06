package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import org.json.JSONObject;

/* compiled from: MemoryUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.n */
/* loaded from: classes2.dex */
public class C3179n {

    /* renamed from: a */
    public static final long f13216a = m18442a(0.05f);

    /* renamed from: a */
    public static long m18442a(float f2) {
        return Double.valueOf(f2 * Runtime.getRuntime().maxMemory()).longValue();
    }

    /* renamed from: a */
    public static boolean m18443a(long j2, String str) {
        if (!C2985o.m16727d().mo16900l() || Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) >= j2) {
            return true;
        }
        m18444b(j2, str);
        return false;
    }

    /* renamed from: b */
    private static void m18444b(final long j2, final String str) {
        C3162aa.m18256b(new AbstractRunnableC2513h("isMemoryEnough") { // from class: com.bytedance.sdk.openadsdk.utils.n.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scene", str);
                    jSONObject.put("mem_size", j2);
                    C3095b.m17787a().m17799a("dynamic_mem_not_enough", jSONObject);
                    C2528l.m13479b("MemoryUtils", "dynamic_mem_not_enough", jSONObject);
                } catch (Exception e2) {
                    C2528l.m13483c("MemoryUtils", "run: ", e2);
                }
            }
        }, 5);
    }

    /* renamed from: a */
    public static int m18441a() {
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
