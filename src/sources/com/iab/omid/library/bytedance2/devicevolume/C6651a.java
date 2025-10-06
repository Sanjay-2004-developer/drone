package com.iab.omid.library.bytedance2.devicevolume;

/* renamed from: com.iab.omid.library.bytedance2.devicevolume.a */
/* loaded from: classes3.dex */
public class C6651a {
    /* renamed from: a */
    public float m19591a(int i2, int i3) {
        if (i3 <= 0 || i2 <= 0) {
            return 0.0f;
        }
        float f2 = i2 / i3;
        if (f2 > 1.0f) {
            return 1.0f;
        }
        return f2;
    }
}
