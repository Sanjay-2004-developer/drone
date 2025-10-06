package com.bytedance.sdk.openadsdk.core.model;

import androidx.work.WorkRequest;

/* compiled from: LoadingInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.p */
/* loaded from: classes2.dex */
public class C2943p {

    /* renamed from: a */
    private long f11396a = WorkRequest.MIN_BACKOFF_MILLIS;

    /* renamed from: b */
    private long f11397b = WorkRequest.MIN_BACKOFF_MILLIS;

    /* renamed from: c */
    private String f11398c = "";

    /* renamed from: a */
    public long m16197a() {
        return this.f11396a;
    }

    /* renamed from: a */
    public void m16198a(long j2) {
        if (j2 <= 0) {
            this.f11396a = 10L;
        } else {
            this.f11396a = j2;
        }
    }

    /* renamed from: b */
    public long m16200b() {
        return this.f11397b;
    }

    /* renamed from: b */
    public void m16201b(long j2) {
        if (j2 < 0) {
            this.f11397b = 20L;
        } else {
            this.f11397b = j2;
        }
    }

    /* renamed from: c */
    public String m16202c() {
        return this.f11398c;
    }

    /* renamed from: a */
    public void m16199a(String str) {
        this.f11398c = str;
    }
}
