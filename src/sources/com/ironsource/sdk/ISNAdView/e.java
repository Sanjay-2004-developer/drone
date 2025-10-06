package com.ironsource.sdk.ISNAdView;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    private int f10907b = 4;

    /* renamed from: c, reason: collision with root package name */
    private int f10908c = 4;

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, Boolean> f10906a = new a();

    class a extends HashMap<String, Boolean> {
        a() {
            put(com.ironsource.sdk.ISNAdView.a.f10880k, Boolean.valueOf(e.this.f10907b == 0));
            put(com.ironsource.sdk.ISNAdView.a.f10881l, Boolean.valueOf(e.this.f10908c == 0));
            Boolean bool = Boolean.FALSE;
            put(com.ironsource.sdk.ISNAdView.a.f10882m, bool);
            put(com.ironsource.sdk.ISNAdView.a.f10883n, bool);
        }
    }

    e() {
    }

    public JSONObject a() {
        return new JSONObject(this.f10906a);
    }

    void a(String str, int i2, boolean z) {
        if (this.f10906a.containsKey(str)) {
            this.f10906a.put(str, Boolean.valueOf(i2 == 0));
        }
        this.f10906a.put(com.ironsource.sdk.ISNAdView.a.f10882m, Boolean.valueOf(z));
        this.f10906a.put(com.ironsource.sdk.ISNAdView.a.f10883n, Boolean.valueOf((this.f10906a.get(com.ironsource.sdk.ISNAdView.a.f10881l).booleanValue() || this.f10906a.get(com.ironsource.sdk.ISNAdView.a.f10880k).booleanValue()) && this.f10906a.get(com.ironsource.sdk.ISNAdView.a.f10882m).booleanValue()));
    }
}
