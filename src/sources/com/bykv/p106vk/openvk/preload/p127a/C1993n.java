package com.bykv.p106vk.openvk.preload.p127a;

import com.bykv.p106vk.openvk.preload.p127a.p129b.C1972h;

/* compiled from: JsonObject.java */
/* renamed from: com.bykv.vk.openvk.preload.a.n */
/* loaded from: classes.dex */
public final class C1993n extends AbstractC1990k {

    /* renamed from: a */
    public final C1972h<String, AbstractC1990k> f6519a = new C1972h<>();

    /* renamed from: a */
    public final void m10908a(String str, AbstractC1990k abstractC1990k) {
        C1972h<String, AbstractC1990k> c1972h = this.f6519a;
        if (abstractC1990k == null) {
            abstractC1990k = C1992m.f6518a;
        }
        c1972h.put(str, abstractC1990k);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C1993n) && ((C1993n) obj).f6519a.equals(this.f6519a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f6519a.hashCode();
    }
}
