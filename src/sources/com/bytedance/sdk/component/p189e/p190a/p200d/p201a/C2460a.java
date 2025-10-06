package com.bytedance.sdk.component.p189e.p190a.p200d.p201a;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdLogEvent.java */
/* renamed from: com.bytedance.sdk.component.e.a.d.a.a */
/* loaded from: classes2.dex */
public class C2460a implements InterfaceC2459a {

    /* renamed from: a */
    protected JSONObject f8481a;

    /* renamed from: b */
    private InterfaceC2461b f8482b;

    /* renamed from: c */
    private byte f8483c;

    /* renamed from: d */
    private byte f8484d;

    /* renamed from: e */
    private long f8485e;

    /* renamed from: f */
    private long f8486f;

    /* renamed from: g */
    private long f8487g;

    /* renamed from: h */
    private String f8488h;

    /* renamed from: i */
    private String f8489i;

    /* renamed from: j */
    private byte f8490j;

    /* renamed from: k */
    private String f8491k;

    /* renamed from: l */
    private int f8492l;

    public C2460a(String str, JSONObject jSONObject) {
        this.f8489i = str;
        this.f8481a = jSONObject;
    }

    public C2460a(String str, InterfaceC2461b interfaceC2461b) {
        this.f8489i = str;
        this.f8482b = interfaceC2461b;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: a */
    public InterfaceC2461b mo13071a() {
        return this.f8482b;
    }

    private C2460a() {
    }

    /* renamed from: k */
    public String m13092k() {
        return this.f8491k;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: g */
    public synchronized JSONObject mo13086g() {
        InterfaceC2461b interfaceC2461b;
        if (this.f8481a == null && (interfaceC2461b = this.f8482b) != null) {
            this.f8481a = interfaceC2461b.mo13095a(m13092k());
        }
        return this.f8481a;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: a */
    public void mo13076a(JSONObject jSONObject) {
        this.f8481a = jSONObject;
    }

    /* renamed from: c */
    public static InterfaceC2459a m13090c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("type");
            int optInt2 = jSONObject.optInt("priority");
            C2460a c2460a = new C2460a();
            c2460a.mo13072a((byte) optInt);
            c2460a.mo13078b((byte) optInt2);
            c2460a.mo13076a(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
            c2460a.mo13075a(jSONObject.optString("localId"));
            c2460a.mo13080b(jSONObject.optString("genTime"));
            c2460a.mo13073a(jSONObject.optInt("channel"));
            return c2460a;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public void m13091c(byte b2) {
        this.f8490j = b2;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: b */
    public byte mo13077b() {
        return this.f8490j;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: c */
    public String mo13081c() {
        return this.f8489i;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: d */
    public byte mo13083d() {
        return this.f8483c;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: a */
    public void mo13072a(byte b2) {
        this.f8483c = b2;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: a */
    public void mo13075a(String str) {
        this.f8489i = str;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: b */
    public void mo13080b(String str) {
        this.f8488h = str;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: a */
    public void mo13074a(long j2) {
        this.f8485e = j2;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: h */
    public long mo13087h() {
        return this.f8485e;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: b */
    public void mo13079b(long j2) {
        this.f8486f = j2;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: i */
    public long mo13088i() {
        return this.f8486f;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: c */
    public void mo13082c(long j2) {
        this.f8487g = j2;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: j */
    public int mo13089j() {
        return this.f8492l;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: a */
    public void mo13073a(int i2) {
        this.f8492l = i2;
    }

    /* renamed from: l */
    public String m13093l() {
        return this.f8488h;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: b */
    public void mo13078b(byte b2) {
        this.f8484d = b2;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: e */
    public byte mo13084e() {
        return this.f8484d;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a
    /* renamed from: f */
    public String mo13085f() {
        if (TextUtils.isEmpty(this.f8489i)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.f8489i);
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, mo13086g());
            jSONObject.put("genTime", m13093l());
            jSONObject.put("priority", (int) this.f8484d);
            jSONObject.put("type", (int) this.f8483c);
            jSONObject.put("channel", this.f8492l);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }
}
