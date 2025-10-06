package com.bytedance.sdk.openadsdk.component.h;

import com.bytedance.sdk.component.utils.l;
import com.ironsource.sdk.constants.a;

/* compiled from: OpenAdDisplayStat.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private float f5208a;

    /* renamed from: b, reason: collision with root package name */
    private long f5209b;

    public float a() {
        return this.f5208a;
    }

    public void a(float f2) {
        l.a("OpenAdDisplayStat", "open_ad", "setTotalTime() called with: time = [" + f2 + a.i.f11176e);
        this.f5208a = f2;
    }

    public long b() {
        return this.f5209b;
    }

    public void a(long j2) {
        this.f5209b = j2;
    }
}
