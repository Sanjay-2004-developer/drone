package com.bytedance.sdk.openadsdk.p264j.p265a;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.p173b.p174a.C2343n;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* compiled from: RequestMonitor.java */
/* renamed from: com.bytedance.sdk.openadsdk.j.a.c */
/* loaded from: classes2.dex */
public class C3094c {

    /* renamed from: a */
    public static String f12595a = "response is null";

    /* renamed from: b */
    public static int f12596b = -10;

    /* renamed from: c */
    private String f12597c;

    /* renamed from: d */
    private long f12598d;

    /* renamed from: e */
    private long f12599e;

    /* renamed from: f */
    private long f12600f;

    /* renamed from: g */
    private int f12601g;

    /* renamed from: h */
    private int f12602h;

    /* renamed from: i */
    private boolean f12603i = false;

    /* renamed from: j */
    private String f12604j;

    /* renamed from: k */
    private int f12605k;

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.f12597c);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f12599e);
            jSONObject.put("request_size", this.f12601g);
            jSONObject.put("response_size", this.f12602h);
            jSONObject.put("result", this.f12603i ? 1 : 0);
            if (!this.f12603i && !TextUtils.isEmpty(this.f12604j)) {
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.f12604j);
            }
            jSONObject.put("conn_type", C3164ac.m18328l(C2985o.m16723a()));
            jSONObject.put("timezone", C3164ac.m18337r());
            long j2 = this.f12600f;
            if (j2 > 0) {
                jSONObject.put("net_duration", j2);
            }
            jSONObject.put("code", this.f12605k);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public C3094c m17778a(String str) {
        this.f12597c = str;
        return this;
    }

    /* renamed from: b */
    public C3094c m17781b(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.f12601g = bytes.length;
        }
        return this;
    }

    /* renamed from: a */
    public C3094c m17777a(C2343n c2343n) {
        if (c2343n != null) {
            if (c2343n.f8017f == C2343n.a.STRING_TYPE && !TextUtils.isEmpty(c2343n.m12460a())) {
                this.f12601g = c2343n.m12460a().getBytes().length;
            }
            if (c2343n.f8017f == C2343n.a.BYTE_ARRAY_TYPE && c2343n.f8016e != null) {
                this.f12601g = c2343n.f8016e.length;
            }
        }
        return this;
    }

    /* renamed from: a */
    public void m17780a() {
        this.f12598d = SystemClock.elapsedRealtime();
    }

    /* renamed from: c */
    public C3094c m17783c(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.f12602h = bytes.length;
        }
        return this;
    }

    /* renamed from: a */
    public C3094c m17776a(int i2) {
        this.f12605k = i2;
        return this;
    }

    /* renamed from: b */
    public void m17782b() {
        this.f12600f = SystemClock.elapsedRealtime() - this.f12598d;
    }

    /* renamed from: d */
    public C3094c m17785d(String str) {
        this.f12604j = str;
        return this;
    }

    /* renamed from: a */
    public C3094c m17779a(boolean z) {
        this.f12603i = z;
        return this;
    }

    /* renamed from: c */
    public void m17784c() {
        this.f12599e = SystemClock.elapsedRealtime() - this.f12598d;
        C3095b.m17789a(this);
    }
}
