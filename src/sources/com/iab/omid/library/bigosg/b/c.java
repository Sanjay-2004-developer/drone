package com.iab.omid.library.bigosg.b;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    final i f8190a;

    /* renamed from: b, reason: collision with root package name */
    public final i f8191b;

    /* renamed from: c, reason: collision with root package name */
    final boolean f8192c;

    /* renamed from: d, reason: collision with root package name */
    final f f8193d;

    /* renamed from: e, reason: collision with root package name */
    final h f8194e;

    private c(f fVar, h hVar, i iVar, i iVar2) {
        this.f8193d = fVar;
        this.f8194e = hVar;
        this.f8190a = iVar;
        if (iVar2 == null) {
            this.f8191b = i.NONE;
        } else {
            this.f8191b = iVar2;
        }
        this.f8192c = false;
    }

    public static c a(f fVar, h hVar, i iVar, i iVar2) {
        com.iab.omid.library.bigosg.e.d.a(fVar, "CreativeType is null");
        com.iab.omid.library.bigosg.e.d.a(hVar, "ImpressionType is null");
        com.iab.omid.library.bigosg.e.d.a(iVar, "Impression owner is null");
        if (iVar == i.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        if (fVar == f.DEFINED_BY_JAVASCRIPT && iVar == i.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (hVar == h.DEFINED_BY_JAVASCRIPT && iVar == i.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        return new c(fVar, hVar, iVar, iVar2);
    }
}
