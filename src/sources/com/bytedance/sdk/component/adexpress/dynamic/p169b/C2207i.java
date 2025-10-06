package com.bytedance.sdk.component.adexpress.dynamic.p169b;

import java.util.Arrays;

/* compiled from: DynamicPoint.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.b.i */
/* loaded from: classes2.dex */
public class C2207i {

    /* renamed from: a */
    public float f7330a;

    /* renamed from: b */
    public float f7331b;

    public C2207i(float f2, float f3) {
        this.f7330a = f2;
        this.f7331b = f3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2207i c2207i = (C2207i) obj;
        return Float.compare(c2207i.f7330a, this.f7330a) == 0 && Float.compare(c2207i.f7331b, this.f7331b) == 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f7330a), Float.valueOf(this.f7331b)});
    }
}
