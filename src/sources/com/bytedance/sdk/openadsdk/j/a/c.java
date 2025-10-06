package com.bytedance.sdk.openadsdk.j.a;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* compiled from: RequestMonitor.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public static String f7316a = "response is null";

    /* renamed from: b, reason: collision with root package name */
    public static int f7317b = -10;

    /* renamed from: c, reason: collision with root package name */
    private String f7318c;

    /* renamed from: d, reason: collision with root package name */
    private long f7319d;

    /* renamed from: e, reason: collision with root package name */
    private long f7320e;

    /* renamed from: f, reason: collision with root package name */
    private long f7321f;

    /* renamed from: g, reason: collision with root package name */
    private int f7322g;

    /* renamed from: h, reason: collision with root package name */
    private int f7323h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7324i = false;

    /* renamed from: j, reason: collision with root package name */
    private String f7325j;

    /* renamed from: k, reason: collision with root package name */
    private int f7326k;

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.f7318c);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f7320e);
            jSONObject.put("request_size", this.f7322g);
            jSONObject.put("response_size", this.f7323h);
            jSONObject.put("result", this.f7324i ? 1 : 0);
            if (!this.f7324i && !TextUtils.isEmpty(this.f7325j)) {
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.f7325j);
            }
            jSONObject.put("conn_type", ac.l(o.a()));
            jSONObject.put("timezone", ac.r());
            long j2 = this.f7321f;
            if (j2 > 0) {
                jSONObject.put("net_duration", j2);
            }
            jSONObject.put("code", this.f7326k);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public c a(String str) {
        this.f7318c = str;
        return this;
    }

    public c b(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.f7322g = bytes.length;
        }
        return this;
    }

    public c a(n nVar) {
        if (nVar != null) {
            if (nVar.f3375f == n.a.STRING_TYPE && !TextUtils.isEmpty(nVar.a())) {
                this.f7322g = nVar.a().getBytes().length;
            }
            if (nVar.f3375f == n.a.BYTE_ARRAY_TYPE && nVar.f3374e != null) {
                this.f7322g = nVar.f3374e.length;
            }
        }
        return this;
    }

    public void a() {
        this.f7319d = SystemClock.elapsedRealtime();
    }

    public c c(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.f7323h = bytes.length;
        }
        return this;
    }

    public c a(int i2) {
        this.f7326k = i2;
        return this;
    }

    public void b() {
        this.f7321f = SystemClock.elapsedRealtime() - this.f7319d;
    }

    public c d(String str) {
        this.f7325j = str;
        return this;
    }

    public c a(boolean z) {
        this.f7324i = z;
        return this;
    }

    public void c() {
        this.f7320e = SystemClock.elapsedRealtime() - this.f7319d;
        com.bytedance.sdk.openadsdk.j.b.a(this);
    }
}
