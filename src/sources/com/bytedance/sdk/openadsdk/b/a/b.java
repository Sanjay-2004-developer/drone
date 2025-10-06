package com.bytedance.sdk.openadsdk.b.a;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* compiled from: AdEvenRecord.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    public int f4629d;

    /* renamed from: a, reason: collision with root package name */
    public AtomicInteger f4626a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public AtomicInteger f4627b = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public AtomicLong f4628c = new AtomicLong(0);

    /* renamed from: e, reason: collision with root package name */
    public AtomicInteger f4630e = new AtomicInteger(0);

    /* renamed from: f, reason: collision with root package name */
    public Map<Integer, Integer> f4631f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public AtomicBoolean f4632g = new AtomicBoolean(false);

    public b(int i2) {
        this.f4629d = i2;
    }

    JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.f4626a.get());
            jSONObject.put(a.f.f11133e, this.f4627b.get());
            jSONObject.put("type", this.f4629d);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f4628c.get() / this.f4626a.get());
            JSONObject jSONObject2 = new JSONObject();
            if (this.f4631f.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.f4631f.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.f4626a.get());
            jSONObject.put(a.f.f11133e, this.f4627b.get());
            jSONObject.put("type", this.f4629d);
            jSONObject.put("time", this.f4630e.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
