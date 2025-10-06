package com.bytedance.sdk.openadsdk;

/* loaded from: classes2.dex */
public class TTImage {

    /* renamed from: a */
    private final int f8875a;

    /* renamed from: b */
    private final int f8876b;

    /* renamed from: c */
    private final String f8877c;

    /* renamed from: d */
    private double f8878d;

    public TTImage(int i2, int i3, String str, double d2) {
        this.f8875a = i2;
        this.f8876b = i3;
        this.f8877c = str;
        this.f8878d = d2;
    }

    public TTImage(int i2, int i3, String str) {
        this(i2, i3, str, 0.0d);
    }

    public int getHeight() {
        return this.f8875a;
    }

    public int getWidth() {
        return this.f8876b;
    }

    public String getImageUrl() {
        return this.f8877c;
    }

    public double getDuration() {
        return this.f8878d;
    }

    public boolean isValid() {
        String str;
        return this.f8875a > 0 && this.f8876b > 0 && (str = this.f8877c) != null && str.length() > 0;
    }
}
