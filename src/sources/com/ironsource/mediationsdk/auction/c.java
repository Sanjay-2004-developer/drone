package com.ironsource.mediationsdk.auction;

import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.h;
import java.net.URL;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c extends h.a {
    public c(e eVar, URL url, JSONObject jSONObject, boolean z, int i2, long j2, boolean z2, boolean z3, int i3) {
        super(eVar, url, jSONObject, z, i2, j2, z2, z3, i3);
    }

    @Override // com.ironsource.mediationsdk.h.a
    protected void a(boolean z, e eVar, long j2) {
        try {
            if (z) {
                ((b) eVar).a(this.f9840b, this.f9844f + 1, j2, this.f9848j, this.f9847i);
            } else {
                eVar.a(this.f9841c, this.f9842d, this.f9844f + 1, this.f9845g, j2);
            }
        } catch (Exception e2) {
            eVar.a(1009, e2.getMessage(), this.f9844f + 1, this.f9845g, j2);
        }
    }
}
