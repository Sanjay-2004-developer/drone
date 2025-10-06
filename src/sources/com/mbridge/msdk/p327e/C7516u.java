package com.mbridge.msdk.p327e;

import androidx.browser.trusted.sharing.ShareTarget;
import com.mbridge.msdk.p327e.p328a.AbstractC7486m;
import com.mbridge.msdk.p327e.p328a.C7478e;
import com.mbridge.msdk.p327e.p328a.C7484k;
import com.mbridge.msdk.p327e.p328a.C7488o;
import com.mbridge.msdk.p327e.p328a.InterfaceC7491r;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ReportRequest.java */
/* renamed from: com.mbridge.msdk.e.u */
/* loaded from: classes3.dex */
public final class C7516u<T> extends AbstractC7486m<T> {

    /* renamed from: a */
    private Map<String, String> f20053a;

    /* renamed from: b */
    private AbstractC7486m.b f20054b;

    /* renamed from: c */
    private C7488o.b<T> f20055c;

    /* renamed from: d */
    private AbstractC7517v f20056d;

    /* renamed from: e */
    private C7478e f20057e;

    public C7516u(String str, int i2) {
        super(i2, str);
    }

    public C7516u(String str, int i2, int i3) {
        super(i2, str, i3);
    }

    /* renamed from: a */
    public final void m25022a(AbstractC7517v abstractC7517v) {
        this.f20056d = abstractC7517v;
    }

    /* renamed from: a */
    public final void m25020a(AbstractC7486m.b bVar) {
        this.f20054b = bVar;
    }

    /* renamed from: a */
    public final void m25023a(Map<String, String> map) {
        this.f20053a = map;
    }

    /* renamed from: a */
    public final void m25021a(C7488o.b<T> bVar) {
        this.f20055c = bVar;
    }

    @Override // com.mbridge.msdk.p327e.p328a.AbstractC7486m
    /* renamed from: a */
    public final InterfaceC7491r mo24841a() {
        if (C7520y.m25049a(this.f20057e)) {
            this.f20057e = new C7478e(30000, 5, 1.0f);
        }
        return this.f20057e;
    }

    @Override // com.mbridge.msdk.p327e.p328a.AbstractC7486m
    /* renamed from: a */
    protected final C7488o<T> mo24840a(C7484k c7484k) {
        return this.f20056d.mo25024a(c7484k);
    }

    @Override // com.mbridge.msdk.p327e.p328a.AbstractC7486m
    /* renamed from: b */
    protected final Map<String, String> mo24851b() {
        return this.f20053a;
    }

    @Override // com.mbridge.msdk.p327e.p328a.AbstractC7486m
    /* renamed from: c */
    public final Map<String, String> mo24853c() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", ShareTarget.ENCODING_TYPE_URL_ENCODED);
        return hashMap;
    }

    @Override // com.mbridge.msdk.p327e.p328a.AbstractC7486m
    /* renamed from: d */
    public final AbstractC7486m.b mo24854d() {
        return this.f20054b;
    }

    @Override // com.mbridge.msdk.p327e.p328a.AbstractC7486m
    /* renamed from: a */
    protected final void mo24847a(T t) {
        C7488o.b<T> bVar = this.f20055c;
        this.f20055c = bVar;
        if (bVar != null) {
            bVar.mo24884a(t);
        }
    }
}
