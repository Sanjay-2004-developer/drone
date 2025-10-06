package com.apm.insight.p019k;

import org.json.JSONObject;

/* renamed from: com.apm.insight.k.l */
/* loaded from: classes.dex */
public class C0810l {

    /* renamed from: a */
    private final int f1315a;

    /* renamed from: b */
    private String f1316b;

    /* renamed from: c */
    private JSONObject f1317c;

    /* renamed from: d */
    private byte[] f1318d;

    public C0810l(int i2) {
        this.f1315a = i2;
    }

    public C0810l(int i2, String str) {
        this.f1315a = i2;
        this.f1316b = str;
    }

    public C0810l(int i2, Throwable th) {
        this.f1315a = i2;
        if (th != null) {
            this.f1316b = th.getMessage();
        }
    }

    public C0810l(int i2, JSONObject jSONObject) {
        this.f1315a = i2;
        this.f1317c = jSONObject;
    }

    public C0810l(int i2, byte[] bArr) {
        this.f1315a = i2;
        this.f1318d = bArr;
    }

    /* renamed from: a */
    public boolean m1618a() {
        return this.f1315a != 207;
    }

    /* renamed from: b */
    public byte[] m1619b() {
        return this.f1318d;
    }
}
