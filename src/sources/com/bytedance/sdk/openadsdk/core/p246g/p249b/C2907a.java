package com.bytedance.sdk.openadsdk.core.p246g.p249b;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VastAbsoluteProgressTracker.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.b.a */
/* loaded from: classes2.dex */
public class C2907a extends C2909c implements Comparable<C2907a> {

    /* renamed from: a */
    public long f11023a;

    protected C2907a(long j2, String str, C2909c.c cVar, Boolean bool) {
        super(str, cVar, bool);
        this.f11023a = j2;
    }

    /* renamed from: a */
    public static int m15741a(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] split = str.split(":");
        if (split.length == 3) {
            try {
                return (int) ((Integer.parseInt(split[0]) * 60 * 60 * 1000) + (Integer.parseInt(split[1]) * 60 * 1000) + (Float.parseFloat(split[2]) * 1000.0f));
            } catch (Throwable unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public boolean m15744a(long j2) {
        return this.f11023a <= j2 && !m15768e();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2907a c2907a) {
        if (c2907a == null) {
            return 1;
        }
        long j2 = this.f11023a;
        long j3 = c2907a.f11023a;
        if (j2 > j3) {
            return 1;
        }
        return j2 < j3 ? -1 : 0;
    }

    /* compiled from: VastAbsoluteProgressTracker.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.b.a$a */
    public static class a {

        /* renamed from: a */
        private final String f11024a;

        /* renamed from: b */
        private final long f11025b;

        /* renamed from: c */
        private C2909c.c f11026c = C2909c.c.TRACKING_URL;

        /* renamed from: d */
        private boolean f11027d = false;

        public a(String str, long j2) {
            this.f11024a = str;
            this.f11025b = j2;
        }

        /* renamed from: a */
        public C2907a m15745a() {
            return new C2907a(this.f11025b, this.f11024a, this.f11026c, Boolean.valueOf(this.f11027d));
        }
    }

    /* renamed from: a */
    public JSONObject m15743a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, m15766c());
        jSONObject.put("trackingMilliseconds", this.f11023a);
        return jSONObject;
    }
}
