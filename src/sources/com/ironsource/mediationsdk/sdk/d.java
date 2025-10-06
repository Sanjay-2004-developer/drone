package com.ironsource.mediationsdk.sdk;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    public static final String f10368b = "userId";

    /* renamed from: c, reason: collision with root package name */
    private static d f10369c;

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f10370a = new JSONObject();

    private d() {
    }

    public static synchronized d a() {
        d dVar;
        synchronized (d.class) {
            if (f10369c == null) {
                f10369c = new d();
            }
            dVar = f10369c;
        }
        return dVar;
    }

    public synchronized String a(String str) {
        return this.f10370a.optString(str);
    }

    public synchronized void a(String str, Object obj) {
        try {
            this.f10370a.put(str, obj);
        } catch (Exception unused) {
        }
    }

    public synchronized void a(Map<String, Object> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                a(str, map.get(str));
            }
        }
    }

    public synchronized JSONObject b() {
        return this.f10370a;
    }
}
