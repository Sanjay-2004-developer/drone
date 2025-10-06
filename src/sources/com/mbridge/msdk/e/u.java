package com.mbridge.msdk.e;

import androidx.browser.trusted.sharing.ShareTarget;
import com.mbridge.msdk.e.a.m;
import com.mbridge.msdk.e.a.o;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ReportRequest.java */
/* loaded from: classes3.dex */
public final class u<T> extends com.mbridge.msdk.e.a.m<T> {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, String> f13244a;

    /* renamed from: b, reason: collision with root package name */
    private m.b f13245b;

    /* renamed from: c, reason: collision with root package name */
    private o.b<T> f13246c;

    /* renamed from: d, reason: collision with root package name */
    private v f13247d;

    /* renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.e.a.e f13248e;

    public u(String str, int i2) {
        super(i2, str);
    }

    public u(String str, int i2, int i3) {
        super(i2, str, i3);
    }

    public final void a(v vVar) {
        this.f13247d = vVar;
    }

    public final void a(m.b bVar) {
        this.f13245b = bVar;
    }

    public final void a(Map<String, String> map) {
        this.f13244a = map;
    }

    public final void a(o.b<T> bVar) {
        this.f13246c = bVar;
    }

    @Override // com.mbridge.msdk.e.a.m
    public final com.mbridge.msdk.e.a.r a() {
        if (y.a(this.f13248e)) {
            this.f13248e = new com.mbridge.msdk.e.a.e(30000, 5, 1.0f);
        }
        return this.f13248e;
    }

    @Override // com.mbridge.msdk.e.a.m
    protected final com.mbridge.msdk.e.a.o<T> a(com.mbridge.msdk.e.a.k kVar) {
        return this.f13247d.a(kVar);
    }

    @Override // com.mbridge.msdk.e.a.m
    protected final Map<String, String> b() {
        return this.f13244a;
    }

    @Override // com.mbridge.msdk.e.a.m
    public final Map<String, String> c() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", ShareTarget.ENCODING_TYPE_URL_ENCODED);
        return hashMap;
    }

    @Override // com.mbridge.msdk.e.a.m
    public final m.b d() {
        return this.f13245b;
    }

    @Override // com.mbridge.msdk.e.a.m
    protected final void a(T t) {
        o.b<T> bVar = this.f13246c;
        this.f13246c = bVar;
        if (bVar != null) {
            bVar.a(t);
        }
    }
}
