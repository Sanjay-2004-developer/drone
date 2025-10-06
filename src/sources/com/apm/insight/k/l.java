package com.apm.insight.k;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final int f1152a;

    /* renamed from: b, reason: collision with root package name */
    private String f1153b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f1154c;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f1155d;

    public l(int i2) {
        this.f1152a = i2;
    }

    public l(int i2, String str) {
        this.f1152a = i2;
        this.f1153b = str;
    }

    public l(int i2, Throwable th) {
        this.f1152a = i2;
        if (th != null) {
            this.f1153b = th.getMessage();
        }
    }

    public l(int i2, JSONObject jSONObject) {
        this.f1152a = i2;
        this.f1154c = jSONObject;
    }

    public l(int i2, byte[] bArr) {
        this.f1152a = i2;
        this.f1155d = bArr;
    }

    public boolean a() {
        return this.f1152a != 207;
    }

    public byte[] b() {
        return this.f1155d;
    }
}
