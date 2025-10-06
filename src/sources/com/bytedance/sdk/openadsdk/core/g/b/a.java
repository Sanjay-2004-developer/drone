package com.bytedance.sdk.openadsdk.core.g.b;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VastAbsoluteProgressTracker.java */
/* loaded from: classes2.dex */
public class a extends c implements Comparable<a> {

    /* renamed from: a, reason: collision with root package name */
    public long f6069a;

    protected a(long j2, String str, c.EnumC0141c enumC0141c, Boolean bool) {
        super(str, enumC0141c, bool);
        this.f6069a = j2;
    }

    public static int a(String str) {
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

    public boolean a(long j2) {
        return this.f6069a <= j2 && !e();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(a aVar) {
        if (aVar == null) {
            return 1;
        }
        long j2 = this.f6069a;
        long j3 = aVar.f6069a;
        if (j2 > j3) {
            return 1;
        }
        return j2 < j3 ? -1 : 0;
    }

    /* compiled from: VastAbsoluteProgressTracker.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.b.a$a, reason: collision with other inner class name */
    public static class C0140a {

        /* renamed from: a, reason: collision with root package name */
        private final String f6070a;

        /* renamed from: b, reason: collision with root package name */
        private final long f6071b;

        /* renamed from: c, reason: collision with root package name */
        private c.EnumC0141c f6072c = c.EnumC0141c.TRACKING_URL;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6073d = false;

        public C0140a(String str, long j2) {
            this.f6070a = str;
            this.f6071b = j2;
        }

        public a a() {
            return new a(this.f6071b, this.f6070a, this.f6072c, Boolean.valueOf(this.f6073d));
        }
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, c());
        jSONObject.put("trackingMilliseconds", this.f6069a);
        return jSONObject;
    }
}
