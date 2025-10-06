package com.ironsource.sdk.ISNAdView;

import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.ISNAdView.e */
/* loaded from: classes3.dex */
public class C7184e {

    /* renamed from: b */
    private int f17236b = 4;

    /* renamed from: c */
    private int f17237c = 4;

    /* renamed from: a */
    private HashMap<String, Boolean> f17235a = new a();

    /* renamed from: com.ironsource.sdk.ISNAdView.e$a */
    class a extends HashMap<String, Boolean> {
        a() {
            put(C7180a.f17203k, Boolean.valueOf(C7184e.this.f17236b == 0));
            put(C7180a.f17204l, Boolean.valueOf(C7184e.this.f17237c == 0));
            Boolean bool = Boolean.FALSE;
            put(C7180a.f17205m, bool);
            put(C7180a.f17206n, bool);
        }
    }

    C7184e() {
    }

    /* renamed from: a */
    public JSONObject m22929a() {
        return new JSONObject(this.f17235a);
    }

    /* renamed from: a */
    void m22930a(String str, int i2, boolean z) {
        if (this.f17235a.containsKey(str)) {
            this.f17235a.put(str, Boolean.valueOf(i2 == 0));
        }
        this.f17235a.put(C7180a.f17205m, Boolean.valueOf(z));
        this.f17235a.put(C7180a.f17206n, Boolean.valueOf((this.f17235a.get(C7180a.f17204l).booleanValue() || this.f17235a.get(C7180a.f17203k).booleanValue()) && this.f17235a.get(C7180a.f17205m).booleanValue()));
    }
}
