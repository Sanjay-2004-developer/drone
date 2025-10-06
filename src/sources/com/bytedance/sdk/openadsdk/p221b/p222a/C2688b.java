package com.bytedance.sdk.openadsdk.p221b.p222a;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* compiled from: AdEvenRecord.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.b */
/* loaded from: classes2.dex */
public class C2688b {

    /* renamed from: d */
    public int f9454d;

    /* renamed from: a */
    public AtomicInteger f9451a = new AtomicInteger(0);

    /* renamed from: b */
    public AtomicInteger f9452b = new AtomicInteger(0);

    /* renamed from: c */
    public AtomicLong f9453c = new AtomicLong(0);

    /* renamed from: e */
    public AtomicInteger f9455e = new AtomicInteger(0);

    /* renamed from: f */
    public Map<Integer, Integer> f9456f = new HashMap();

    /* renamed from: g */
    public AtomicBoolean f9457g = new AtomicBoolean(false);

    public C2688b(int i2) {
        this.f9454d = i2;
    }

    /* renamed from: a */
    JSONObject m14153a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.f9451a.get());
            jSONObject.put(C7198a.f.f17483e, this.f9452b.get());
            jSONObject.put("type", this.f9454d);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f9453c.get() / this.f9451a.get());
            JSONObject jSONObject2 = new JSONObject();
            if (this.f9456f.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.f9456f.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    JSONObject m14154b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.f9451a.get());
            jSONObject.put(C7198a.f.f17483e, this.f9452b.get());
            jSONObject.put("type", this.f9454d);
            jSONObject.put("time", this.f9455e.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
