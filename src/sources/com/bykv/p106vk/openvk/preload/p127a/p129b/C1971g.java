package com.bykv.p106vk.openvk.preload.p127a.p129b;

import java.math.BigDecimal;

/* compiled from: LazilyParsedNumber.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.g */
/* loaded from: classes.dex */
public final class C1971g extends Number {

    /* renamed from: a */
    private final String f6392a;

    public C1971g(String str) {
        this.f6392a = str;
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f6392a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f6392a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f6392a).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f6392a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f6392a).longValue();
        }
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f6392a);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f6392a);
    }

    public final String toString() {
        return this.f6392a;
    }

    public final int hashCode() {
        return this.f6392a.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1971g)) {
            return false;
        }
        String str = this.f6392a;
        String str2 = ((C1971g) obj).f6392a;
        return str == str2 || str.equals(str2);
    }
}
