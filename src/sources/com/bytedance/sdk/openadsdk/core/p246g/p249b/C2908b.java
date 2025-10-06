package com.bytedance.sdk.openadsdk.core.p246g.p249b;

import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VastFractionalProgressTracker.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.b.b */
/* loaded from: classes2.dex */
public class C2908b extends C2909c implements Comparable<C2908b> {

    /* renamed from: a */
    private final float f11028a;

    private C2908b(float f2, String str, C2909c.c cVar, Boolean bool) {
        super(str, cVar, bool);
        this.f11028a = f2;
    }

    /* renamed from: a */
    public boolean m15747a(float f2) {
        return this.f11028a <= f2 && !m15768e();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2908b c2908b) {
        if (c2908b == null) {
            return 1;
        }
        float f2 = this.f11028a;
        float f3 = c2908b.f11028a;
        if (f2 > f3) {
            return 1;
        }
        return f2 < f3 ? -1 : 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c
    /* renamed from: h_ */
    public void mo15749h_() {
        super.mo15749h_();
    }

    /* compiled from: VastFractionalProgressTracker.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.b.b$a */
    public static class a {

        /* renamed from: a */
        private final String f11029a;

        /* renamed from: b */
        private final float f11030b;

        /* renamed from: c */
        private C2909c.c f11031c = C2909c.c.TRACKING_URL;

        /* renamed from: d */
        private boolean f11032d = false;

        public a(String str, float f2) {
            this.f11029a = str;
            this.f11030b = f2;
        }

        /* renamed from: a */
        public C2908b m15750a() {
            return new C2908b(this.f11030b, this.f11029a, this.f11031c, Boolean.valueOf(this.f11032d));
        }
    }

    /* renamed from: b */
    public JSONObject m15748b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, m15766c());
        jSONObject.put("trackingFraction", this.f11028a);
        return jSONObject;
    }
}
