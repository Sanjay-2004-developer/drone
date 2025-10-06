package com.bytedance.sdk.openadsdk.core.model;

import androidx.work.WorkRequest;

/* compiled from: LoadingInfo.java */
/* loaded from: classes2.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private long f6410a = WorkRequest.MIN_BACKOFF_MILLIS;

    /* renamed from: b, reason: collision with root package name */
    private long f6411b = WorkRequest.MIN_BACKOFF_MILLIS;

    /* renamed from: c, reason: collision with root package name */
    private String f6412c = "";

    public long a() {
        return this.f6410a;
    }

    public void a(long j2) {
        if (j2 <= 0) {
            this.f6410a = 10L;
        } else {
            this.f6410a = j2;
        }
    }

    public long b() {
        return this.f6411b;
    }

    public void b(long j2) {
        if (j2 < 0) {
            this.f6411b = 20L;
        } else {
            this.f6411b = j2;
        }
    }

    public String c() {
        return this.f6412c;
    }

    public void a(String str) {
        this.f6412c = str;
    }
}
