package com.bytedance.sdk.openadsdk.core.p243d;

import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p208b.AbstractC2486c;
import com.bytedance.sdk.component.p206f.p208b.C2487d;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FrequentCallEventHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.d.c */
/* loaded from: classes2.dex */
public class C2890c {
    /* renamed from: a */
    public static void m15626a(String str, long j2) {
        JSONObject m15627b = m15627b(str, j2);
        C2487d m13206b = C3105c.m17819a().m17824b().m13206b();
        m13206b.m13248a(C3164ac.m18301d("/api/ad/union/sdk/stats/"));
        m13206b.m13266c(m15627b.toString());
        m13206b.m13261a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.d.c.1
            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
            }

            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                C2528l.m13482c("uploadFrequentEvent", iOException.getMessage());
            }
        });
    }

    /* renamed from: b */
    private static JSONObject m15627b(String str, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("timestamp", j2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
