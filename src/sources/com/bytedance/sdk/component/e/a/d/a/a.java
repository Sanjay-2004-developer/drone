package com.bytedance.sdk.component.e.a.d.a;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdLogEvent.java */
/* loaded from: classes2.dex */
public class a implements com.bytedance.sdk.component.e.a.d.a {

    /* renamed from: a, reason: collision with root package name */
    protected JSONObject f3783a;

    /* renamed from: b, reason: collision with root package name */
    private b f3784b;

    /* renamed from: c, reason: collision with root package name */
    private byte f3785c;

    /* renamed from: d, reason: collision with root package name */
    private byte f3786d;

    /* renamed from: e, reason: collision with root package name */
    private long f3787e;

    /* renamed from: f, reason: collision with root package name */
    private long f3788f;

    /* renamed from: g, reason: collision with root package name */
    private long f3789g;

    /* renamed from: h, reason: collision with root package name */
    private String f3790h;

    /* renamed from: i, reason: collision with root package name */
    private String f3791i;

    /* renamed from: j, reason: collision with root package name */
    private byte f3792j;

    /* renamed from: k, reason: collision with root package name */
    private String f3793k;

    /* renamed from: l, reason: collision with root package name */
    private int f3794l;

    public a(String str, JSONObject jSONObject) {
        this.f3791i = str;
        this.f3783a = jSONObject;
    }

    public a(String str, b bVar) {
        this.f3791i = str;
        this.f3784b = bVar;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public b a() {
        return this.f3784b;
    }

    private a() {
    }

    public String k() {
        return this.f3793k;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public synchronized JSONObject g() {
        b bVar;
        if (this.f3783a == null && (bVar = this.f3784b) != null) {
            this.f3783a = bVar.a(k());
        }
        return this.f3783a;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public void a(JSONObject jSONObject) {
        this.f3783a = jSONObject;
    }

    public static com.bytedance.sdk.component.e.a.d.a c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("type");
            int optInt2 = jSONObject.optInt("priority");
            a aVar = new a();
            aVar.a((byte) optInt);
            aVar.b((byte) optInt2);
            aVar.a(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
            aVar.a(jSONObject.optString("localId"));
            aVar.b(jSONObject.optString("genTime"));
            aVar.a(jSONObject.optInt("channel"));
            return aVar;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void c(byte b2) {
        this.f3792j = b2;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public byte b() {
        return this.f3792j;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public String c() {
        return this.f3791i;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public byte d() {
        return this.f3785c;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public void a(byte b2) {
        this.f3785c = b2;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public void a(String str) {
        this.f3791i = str;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public void b(String str) {
        this.f3790h = str;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public void a(long j2) {
        this.f3787e = j2;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public long h() {
        return this.f3787e;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public void b(long j2) {
        this.f3788f = j2;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public long i() {
        return this.f3788f;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public void c(long j2) {
        this.f3789g = j2;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public int j() {
        return this.f3794l;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public void a(int i2) {
        this.f3794l = i2;
    }

    public String l() {
        return this.f3790h;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public void b(byte b2) {
        this.f3786d = b2;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public byte e() {
        return this.f3786d;
    }

    @Override // com.bytedance.sdk.component.e.a.d.a
    public String f() {
        if (TextUtils.isEmpty(this.f3791i)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.f3791i);
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, g());
            jSONObject.put("genTime", l());
            jSONObject.put("priority", (int) this.f3786d);
            jSONObject.put("type", (int) this.f3785c);
            jSONObject.put("channel", this.f3794l);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }
}
