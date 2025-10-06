package com.ironsource.mediationsdk.sdk;

import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.sdk.d */
/* loaded from: classes3.dex */
public class C7109d {

    /* renamed from: b */
    public static final String f16513b = "userId";

    /* renamed from: c */
    private static C7109d f16514c;

    /* renamed from: a */
    private JSONObject f16515a = new JSONObject();

    private C7109d() {
    }

    /* renamed from: a */
    public static synchronized C7109d m22360a() {
        C7109d c7109d;
        synchronized (C7109d.class) {
            if (f16514c == null) {
                f16514c = new C7109d();
            }
            c7109d = f16514c;
        }
        return c7109d;
    }

    /* renamed from: a */
    public synchronized String m22361a(String str) {
        return this.f16515a.optString(str);
    }

    /* renamed from: a */
    public synchronized void m22362a(String str, Object obj) {
        try {
            this.f16515a.put(str, obj);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public synchronized void m22363a(Map<String, Object> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                m22362a(str, map.get(str));
            }
        }
    }

    /* renamed from: b */
    public synchronized JSONObject m22364b() {
        return this.f16515a;
    }
}
