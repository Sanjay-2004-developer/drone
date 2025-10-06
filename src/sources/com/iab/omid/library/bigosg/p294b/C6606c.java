package com.iab.omid.library.bigosg.p294b;

import com.iab.omid.library.bigosg.p298e.C6630d;

/* renamed from: com.iab.omid.library.bigosg.b.c */
/* loaded from: classes3.dex */
public final class C6606c {

    /* renamed from: a */
    final EnumC6612i f13882a;

    /* renamed from: b */
    public final EnumC6612i f13883b;

    /* renamed from: c */
    final boolean f13884c;

    /* renamed from: d */
    final EnumC6609f f13885d;

    /* renamed from: e */
    final EnumC6611h f13886e;

    private C6606c(EnumC6609f enumC6609f, EnumC6611h enumC6611h, EnumC6612i enumC6612i, EnumC6612i enumC6612i2) {
        this.f13885d = enumC6609f;
        this.f13886e = enumC6611h;
        this.f13882a = enumC6612i;
        if (enumC6612i2 == null) {
            this.f13883b = EnumC6612i.NONE;
        } else {
            this.f13883b = enumC6612i2;
        }
        this.f13884c = false;
    }

    /* renamed from: a */
    public static C6606c m19470a(EnumC6609f enumC6609f, EnumC6611h enumC6611h, EnumC6612i enumC6612i, EnumC6612i enumC6612i2) {
        C6630d.m19521a(enumC6609f, "CreativeType is null");
        C6630d.m19521a(enumC6611h, "ImpressionType is null");
        C6630d.m19521a(enumC6612i, "Impression owner is null");
        if (enumC6612i == EnumC6612i.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        if (enumC6609f == EnumC6609f.DEFINED_BY_JAVASCRIPT && enumC6612i == EnumC6612i.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (enumC6611h == EnumC6611h.DEFINED_BY_JAVASCRIPT && enumC6612i == EnumC6612i.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        return new C6606c(enumC6609f, enumC6611h, enumC6612i, enumC6612i2);
    }
}
