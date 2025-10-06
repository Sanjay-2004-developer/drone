package com.bykv.p106vk.openvk.preload.p127a;

import com.bykv.p106vk.openvk.preload.p127a.p129b.C1947a;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1971g;
import java.math.BigInteger;

/* compiled from: JsonPrimitive.java */
/* renamed from: com.bykv.vk.openvk.preload.a.p */
/* loaded from: classes.dex */
public final class C1995p extends AbstractC1990k {

    /* renamed from: a */
    public final Object f6520a;

    public C1995p(Boolean bool) {
        this.f6520a = C1947a.m10728a(bool);
    }

    public C1995p(Number number) {
        this.f6520a = C1947a.m10728a(number);
    }

    public C1995p(String str) {
        this.f6520a = C1947a.m10728a(str);
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: a */
    public final Number mo10899a() {
        Object obj = this.f6520a;
        return obj instanceof String ? new C1971g((String) obj) : (Number) obj;
    }

    public final int hashCode() {
        long doubleToLongBits;
        if (this.f6520a == null) {
            return 31;
        }
        if (m10909a(this)) {
            doubleToLongBits = mo10899a().longValue();
        } else {
            Object obj = this.f6520a;
            if (obj instanceof Number) {
                doubleToLongBits = Double.doubleToLongBits(mo10899a().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1995p c1995p = (C1995p) obj;
        if (this.f6520a == null) {
            return c1995p.f6520a == null;
        }
        if (m10909a(this) && m10909a(c1995p)) {
            return mo10899a().longValue() == c1995p.mo10899a().longValue();
        }
        Object obj2 = this.f6520a;
        if ((obj2 instanceof Number) && (c1995p.f6520a instanceof Number)) {
            double doubleValue = mo10899a().doubleValue();
            double doubleValue2 = c1995p.mo10899a().doubleValue();
            return doubleValue == doubleValue2 || (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2));
        }
        return obj2.equals(c1995p.f6520a);
    }

    /* renamed from: a */
    private static boolean m10909a(C1995p c1995p) {
        Object obj = c1995p.f6520a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: f */
    public final boolean mo10905f() {
        Object obj = this.f6520a;
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return Boolean.parseBoolean(mo10901b());
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: b */
    public final String mo10901b() {
        Object obj = this.f6520a;
        if (obj instanceof Number) {
            return mo10899a().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        return (String) obj;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: c */
    public final double mo10902c() {
        return this.f6520a instanceof Number ? mo10899a().doubleValue() : Double.parseDouble(mo10901b());
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: d */
    public final long mo10903d() {
        return this.f6520a instanceof Number ? mo10899a().longValue() : Long.parseLong(mo10901b());
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: e */
    public final int mo10904e() {
        return this.f6520a instanceof Number ? mo10899a().intValue() : Integer.parseInt(mo10901b());
    }
}
