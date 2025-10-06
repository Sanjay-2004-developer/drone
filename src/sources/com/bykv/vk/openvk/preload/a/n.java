package com.bykv.vk.openvk.preload.a;

/* compiled from: JsonObject.java */
/* loaded from: classes.dex */
public final class n extends k {

    /* renamed from: a, reason: collision with root package name */
    public final com.bykv.vk.openvk.preload.a.b.h<String, k> f2016a = new com.bykv.vk.openvk.preload.a.b.h<>();

    public final void a(String str, k kVar) {
        com.bykv.vk.openvk.preload.a.b.h<String, k> hVar = this.f2016a;
        if (kVar == null) {
            kVar = m.f2015a;
        }
        hVar.put(str, kVar);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof n) && ((n) obj).f2016a.equals(this.f2016a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f2016a.hashCode();
    }
}
