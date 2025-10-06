package com.bykv.p106vk.openvk.component.video.p107a.p111b;

/* compiled from: IncrementalTimeout.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.c */
/* loaded from: classes.dex */
public class C1890c {

    /* renamed from: a */
    private final long f5925a;

    /* renamed from: b */
    private final long f5926b;

    /* renamed from: c */
    private final long f5927c;

    /* renamed from: a */
    public long m10231a(int i2) {
        if (i2 <= 0) {
            return this.f5925a;
        }
        return Math.min(this.f5925a + (this.f5926b * i2), this.f5927c);
    }
}
