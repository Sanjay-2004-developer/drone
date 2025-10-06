package com.bytedance.sdk.openadsdk.api.nativeAd;

/* loaded from: classes2.dex */
public class PAGImageItem {

    /* renamed from: a */
    private final int f9291a;

    /* renamed from: b */
    private final int f9292b;

    /* renamed from: c */
    private final String f9293c;

    /* renamed from: d */
    private float f9294d;

    public PAGImageItem(int i2, int i3, String str, float f2) {
        this.f9291a = i2;
        this.f9292b = i3;
        this.f9293c = str;
        this.f9294d = f2;
    }

    public PAGImageItem(int i2, int i3, String str) {
        this(i2, i3, str, 0.0f);
    }

    public int getHeight() {
        return this.f9291a;
    }

    public int getWidth() {
        return this.f9292b;
    }

    public String getImageUrl() {
        return this.f9293c;
    }

    public float getDuration() {
        return this.f9294d;
    }
}
