package com.bytedance.sdk.component.adexpress.dynamic.b;

import java.util.Arrays;

/* compiled from: DynamicPoint.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public float f2708a;

    /* renamed from: b, reason: collision with root package name */
    public float f2709b;

    public i(float f2, float f3) {
        this.f2708a = f2;
        this.f2709b = f3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(iVar.f2708a, this.f2708a) == 0 && Float.compare(iVar.f2709b, this.f2709b) == 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2708a), Float.valueOf(this.f2709b)});
    }
}
