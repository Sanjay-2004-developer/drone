package com.bykv.vk.openvk.component.video.a.b;

/* compiled from: IncrementalTimeout.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final long f1482a;

    /* renamed from: b, reason: collision with root package name */
    private final long f1483b;

    /* renamed from: c, reason: collision with root package name */
    private final long f1484c;

    public long a(int i2) {
        if (i2 <= 0) {
            return this.f1482a;
        }
        return Math.min(this.f1482a + (this.f1483b * i2), this.f1484c);
    }
}
