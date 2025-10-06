package com.applovin.exoplayer2.p062k;

import android.content.Context;
import com.applovin.exoplayer2.p062k.C1372q;
import com.applovin.exoplayer2.p062k.InterfaceC1364i;

@Deprecated
/* renamed from: com.applovin.exoplayer2.k.p */
/* loaded from: classes.dex */
public final class C1371p implements InterfaceC1364i.a {

    /* renamed from: E */
    private final Context f5043E;
    private final InterfaceC1364i.a aas;
    private final InterfaceC1355aa aat;

    public C1371p(Context context, String str) {
        this(context, str, (InterfaceC1355aa) null);
    }

    public C1371p(Context context, String str, InterfaceC1355aa interfaceC1355aa) {
        this(context, interfaceC1355aa, new C1372q.a().m5742aO(str));
    }

    public C1371p(Context context, InterfaceC1355aa interfaceC1355aa, InterfaceC1364i.a aVar) {
        this.f5043E = context.getApplicationContext();
        this.aat = interfaceC1355aa;
        this.aas = aVar;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i.a
    /* renamed from: ou, reason: merged with bridge method [inline-methods] */
    public C1370o mo5744ox() {
        C1370o c1370o = new C1370o(this.f5043E, this.aas.mo5744ox());
        InterfaceC1355aa interfaceC1355aa = this.aat;
        if (interfaceC1355aa != null) {
            c1370o.mo4975c(interfaceC1355aa);
        }
        return c1370o;
    }
}
