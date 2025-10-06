package com.bytedance.sdk.openadsdk.f;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ImageLoaderLogListenerWrapper.java */
/* loaded from: classes2.dex */
public class b<T> implements o<T> {

    /* renamed from: a, reason: collision with root package name */
    private final long f7262a = SystemClock.elapsedRealtime();

    /* renamed from: b, reason: collision with root package name */
    private final String f7263b;

    /* renamed from: c, reason: collision with root package name */
    private final o<T> f7264c;

    /* renamed from: d, reason: collision with root package name */
    private final q f7265d;

    public b(q qVar, String str, o<T> oVar) {
        this.f7264c = oVar;
        this.f7265d = qVar;
        this.f7263b = str;
    }

    @Override // com.bytedance.sdk.component.d.o
    public void a(k<T> kVar) {
        o<T> oVar = this.f7264c;
        if (oVar != null) {
            oVar.a(kVar);
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime() - this.f7262a;
        String a2 = ac.a(this.f7265d);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        final int f2 = kVar.f() / 1024;
        boolean e2 = kVar.e();
        long currentTimeMillis = System.currentTimeMillis();
        q qVar = this.f7265d;
        final int i2 = e2 ? 1 : 0;
        com.bytedance.sdk.openadsdk.b.c.a(currentTimeMillis, qVar, a2, "load_image_success", (JSONObject) null, (g) null, new com.bytedance.sdk.openadsdk.b.b.a() { // from class: com.bytedance.sdk.openadsdk.f.b.1
            @Override // com.bytedance.sdk.openadsdk.b.b.a
            public void a(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                jSONObject2.put("url", b.this.f7263b);
                jSONObject2.put("preload_size", f2);
                jSONObject2.put("local_cache", i2);
                jSONObject.put("ad_extra_data", jSONObject2.toString());
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
            }
        });
    }

    @Override // com.bytedance.sdk.component.d.o
    public void a(final int i2, final String str, Throwable th) {
        o<T> oVar = this.f7264c;
        if (oVar != null) {
            oVar.a(i2, str, th);
        }
        q qVar = this.f7265d;
        if (qVar != null) {
            String a2 = ac.a(qVar);
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            final long elapsedRealtime = SystemClock.elapsedRealtime() - this.f7262a;
            com.bytedance.sdk.openadsdk.b.c.a(System.currentTimeMillis(), this.f7265d, a2, "load_image_error", (JSONObject) null, (g) null, new com.bytedance.sdk.openadsdk.b.b.a() { // from class: com.bytedance.sdk.openadsdk.f.b.2
                @Override // com.bytedance.sdk.openadsdk.b.b.a
                public void a(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error_code", i2);
                    jSONObject2.put("error_message", str);
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                    jSONObject2.put("url", b.this.f7263b);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                }
            });
        }
    }
}
