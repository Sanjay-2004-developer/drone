package com.applovin.exoplayer2.p048h;

import android.os.Handler;
import android.os.Looper;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1278q;
import com.applovin.exoplayer2.p062k.InterfaceC1355aa;
import com.applovin.exoplayer2.p063l.C1383a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.applovin.exoplayer2.h.a */
/* loaded from: classes.dex */
public abstract class AbstractC1254a implements InterfaceC1277p {

    /* renamed from: ci */
    private AbstractC0935ba f4083ci;

    /* renamed from: gU */
    private Looper f4085gU;

    /* renamed from: KM */
    private final ArrayList<InterfaceC1277p.b> f4080KM = new ArrayList<>(1);

    /* renamed from: KN */
    private final HashSet<InterfaceC1277p.b> f4081KN = new HashSet<>(1);

    /* renamed from: KO */
    private final InterfaceC1278q.a f4082KO = new InterfaceC1278q.a();

    /* renamed from: fY */
    private final InterfaceC1070g.a f4084fY = new InterfaceC1070g.a();

    /* renamed from: b */
    protected abstract void mo4890b(InterfaceC1355aa interfaceC1355aa);

    /* renamed from: kH */
    protected void mo4897kH() {
    }

    /* renamed from: kI */
    protected void mo4898kI() {
    }

    /* renamed from: kJ */
    protected abstract void mo4899kJ();

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: lb */
    public /* synthetic */ AbstractC0935ba mo4900lb() {
        return InterfaceC1277p.CC.$default$lb(this);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: lc */
    public /* synthetic */ boolean mo4901lc() {
        return InterfaceC1277p.CC.$default$lc(this);
    }

    /* renamed from: e */
    protected final void m4893e(AbstractC0935ba abstractC0935ba) {
        this.f4083ci = abstractC0935ba;
        Iterator<InterfaceC1277p.b> it = this.f4080KM.iterator();
        while (it.hasNext()) {
            it.next().onSourceInfoRefreshed(this, abstractC0935ba);
        }
    }

    /* renamed from: e */
    protected final InterfaceC1278q.a m4892e(InterfaceC1277p.a aVar) {
        return this.f4082KO.m5017b(0, aVar, 0L);
    }

    /* renamed from: a */
    protected final InterfaceC1278q.a m4883a(int i2, InterfaceC1277p.a aVar, long j2) {
        return this.f4082KO.m5017b(i2, aVar, j2);
    }

    /* renamed from: f */
    protected final InterfaceC1070g.a m4894f(InterfaceC1277p.a aVar) {
        return this.f4084fY.m3753h(0, aVar);
    }

    /* renamed from: i */
    protected final InterfaceC1070g.a m4896i(int i2, InterfaceC1277p.a aVar) {
        return this.f4084fY.m3753h(i2, aVar);
    }

    protected final boolean isEnabled() {
        return !this.f4081KN.isEmpty();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: a */
    public final void mo4884a(Handler handler, InterfaceC1278q interfaceC1278q) {
        C1383a.checkNotNull(handler);
        C1383a.checkNotNull(interfaceC1278q);
        this.f4082KO.m5011a(handler, interfaceC1278q);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: a */
    public final void mo4887a(InterfaceC1278q interfaceC1278q) {
        this.f4082KO.m5016a(interfaceC1278q);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: b */
    public final void mo4888b(Handler handler, InterfaceC1070g interfaceC1070g) {
        C1383a.checkNotNull(handler);
        C1383a.checkNotNull(interfaceC1070g);
        this.f4084fY.m3750a(handler, interfaceC1070g);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: f */
    public final void mo4895f(InterfaceC1070g interfaceC1070g) {
        this.f4084fY.m3751a(interfaceC1070g);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: a */
    public final void mo4886a(InterfaceC1277p.b bVar, InterfaceC1355aa interfaceC1355aa) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f4085gU;
        C1383a.checkArgument(looper == null || looper == myLooper);
        AbstractC0935ba abstractC0935ba = this.f4083ci;
        this.f4080KM.add(bVar);
        if (this.f4085gU == null) {
            this.f4085gU = myLooper;
            this.f4081KN.add(bVar);
            mo4890b(interfaceC1355aa);
        } else if (abstractC0935ba != null) {
            mo4885a(bVar);
            bVar.onSourceInfoRefreshed(this, abstractC0935ba);
        }
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: a */
    public final void mo4885a(InterfaceC1277p.b bVar) {
        C1383a.checkNotNull(this.f4085gU);
        boolean isEmpty = this.f4081KN.isEmpty();
        this.f4081KN.add(bVar);
        if (isEmpty) {
            mo4897kH();
        }
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: b */
    public final void mo4889b(InterfaceC1277p.b bVar) {
        boolean z = !this.f4081KN.isEmpty();
        this.f4081KN.remove(bVar);
        if (z && this.f4081KN.isEmpty()) {
            mo4898kI();
        }
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: c */
    public final void mo4891c(InterfaceC1277p.b bVar) {
        this.f4080KM.remove(bVar);
        if (this.f4080KM.isEmpty()) {
            this.f4085gU = null;
            this.f4083ci = null;
            this.f4081KN.clear();
            mo4899kJ();
            return;
        }
        mo4889b(bVar);
    }
}
