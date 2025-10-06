package com.bytedance.sdk.openadsdk.core.g.b;

import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VastFractionalProgressTracker.java */
/* loaded from: classes2.dex */
public class b extends c implements Comparable<b> {

    /* renamed from: a, reason: collision with root package name */
    private final float f6074a;

    private b(float f2, String str, c.EnumC0141c enumC0141c, Boolean bool) {
        super(str, enumC0141c, bool);
        this.f6074a = f2;
    }

    public boolean a(float f2) {
        return this.f6074a <= f2 && !e();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        if (bVar == null) {
            return 1;
        }
        float f2 = this.f6074a;
        float f3 = bVar.f6074a;
        if (f2 > f3) {
            return 1;
        }
        return f2 < f3 ? -1 : 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.b.c
    public void h_() {
        super.h_();
    }

    /* compiled from: VastFractionalProgressTracker.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f6075a;

        /* renamed from: b, reason: collision with root package name */
        private final float f6076b;

        /* renamed from: c, reason: collision with root package name */
        private c.EnumC0141c f6077c = c.EnumC0141c.TRACKING_URL;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6078d = false;

        public a(String str, float f2) {
            this.f6075a = str;
            this.f6076b = f2;
        }

        public b a() {
            return new b(this.f6076b, this.f6075a, this.f6077c, Boolean.valueOf(this.f6078d));
        }
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, c());
        jSONObject.put("trackingFraction", this.f6074a);
        return jSONObject;
    }
}
