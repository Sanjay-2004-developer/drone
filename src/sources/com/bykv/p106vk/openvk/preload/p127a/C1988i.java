package com.bykv.p106vk.openvk.preload.p127a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: JsonArray.java */
/* renamed from: com.bykv.vk.openvk.preload.a.i */
/* loaded from: classes.dex */
public final class C1988i extends AbstractC1990k implements Iterable<AbstractC1990k> {

    /* renamed from: a */
    private final List<AbstractC1990k> f6517a = new ArrayList();

    /* renamed from: a */
    public final void m10900a(AbstractC1990k abstractC1990k) {
        if (abstractC1990k == null) {
            abstractC1990k = C1992m.f6518a;
        }
        this.f6517a.add(abstractC1990k);
    }

    @Override // java.lang.Iterable
    public final Iterator<AbstractC1990k> iterator() {
        return this.f6517a.iterator();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: a */
    public final Number mo10899a() {
        if (this.f6517a.size() == 1) {
            return this.f6517a.get(0).mo10899a();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: b */
    public final String mo10901b() {
        if (this.f6517a.size() == 1) {
            return this.f6517a.get(0).mo10901b();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: c */
    public final double mo10902c() {
        if (this.f6517a.size() == 1) {
            return this.f6517a.get(0).mo10902c();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: d */
    public final long mo10903d() {
        if (this.f6517a.size() == 1) {
            return this.f6517a.get(0).mo10903d();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: e */
    public final int mo10904e() {
        if (this.f6517a.size() == 1) {
            return this.f6517a.get(0).mo10904e();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k
    /* renamed from: f */
    public final boolean mo10905f() {
        if (this.f6517a.size() == 1) {
            return this.f6517a.get(0).mo10905f();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C1988i) && ((C1988i) obj).f6517a.equals(this.f6517a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f6517a.hashCode();
    }
}
