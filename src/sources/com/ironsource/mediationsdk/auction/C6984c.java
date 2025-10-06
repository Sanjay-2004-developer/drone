package com.ironsource.mediationsdk.auction;

import com.ironsource.mediationsdk.C7048h;
import com.ironsource.mediationsdk.InterfaceC7027e;
import java.net.URL;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.auction.c */
/* loaded from: classes3.dex */
public class C6984c extends C7048h.a {
    public C6984c(InterfaceC7027e interfaceC7027e, URL url, JSONObject jSONObject, boolean z, int i2, long j2, boolean z2, boolean z3, int i3) {
        super(interfaceC7027e, url, jSONObject, z, i2, j2, z2, z3, i3);
    }

    @Override // com.ironsource.mediationsdk.C7048h.a
    /* renamed from: a */
    protected void mo21135a(boolean z, InterfaceC7027e interfaceC7027e, long j2) {
        try {
            if (z) {
                ((InterfaceC6983b) interfaceC7027e).mo21134a(this.f15940b, this.f15944f + 1, j2, this.f15948j, this.f15947i);
            } else {
                interfaceC7027e.mo20975a(this.f15941c, this.f15942d, this.f15944f + 1, this.f15945g, j2);
            }
        } catch (Exception e2) {
            interfaceC7027e.mo20975a(1009, e2.getMessage(), this.f15944f + 1, this.f15945g, j2);
        }
    }
}
