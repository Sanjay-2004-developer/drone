package com.mbridge.msdk.videocommon.p421b;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdUnitInfo.java */
/* renamed from: com.mbridge.msdk.videocommon.b.b */
/* loaded from: classes4.dex */
public final class C8514b {

    /* renamed from: a */
    private int f24345a;

    /* renamed from: b */
    private int f24346b;

    /* renamed from: c */
    private C8513a f24347c;

    public C8514b(int i2, int i3, C8513a c8513a) {
        this.f24345a = i2;
        this.f24346b = i3;
        this.f24347c = c8513a;
    }

    /* renamed from: a */
    public final int m28721a() {
        return this.f24345a;
    }

    /* renamed from: b */
    public final int m28722b() {
        return this.f24346b;
    }

    /* renamed from: a */
    public static List<C8514b> m28720a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    int optInt = optJSONObject.optInt("id");
                    int optInt2 = optJSONObject.optInt("timeout");
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("params");
                    arrayList.add(new C8514b(optInt, optInt2, optJSONObject2 != null ? C8513a.m28719a(optJSONObject2) : null));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return arrayList;
        }
        return null;
    }
}
