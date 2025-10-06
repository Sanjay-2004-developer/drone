package com.bykv.vk.openvk.preload.a.b;

import java.math.BigDecimal;

/* compiled from: LazilyParsedNumber.java */
/* loaded from: classes.dex */
public final class g extends Number {

    /* renamed from: a, reason: collision with root package name */
    private final String f1892a;

    public g(String str) {
        this.f1892a = str;
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f1892a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f1892a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f1892a).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f1892a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f1892a).longValue();
        }
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f1892a);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f1892a);
    }

    public final String toString() {
        return this.f1892a;
    }

    public final int hashCode() {
        return this.f1892a.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        String str = this.f1892a;
        String str2 = ((g) obj).f1892a;
        return str == str2 || str.equals(str2);
    }
}
