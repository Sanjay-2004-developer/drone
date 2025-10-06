package com.facebook.ads.redexgen.p284X;

import java.util.Collection;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.ax */
/* loaded from: assets/audience_network.dex */
public class C5541ax implements InterfaceC33540j {
    public final /* synthetic */ C5371YA A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public C5541ax(JSONObject jSONObject, C5371YA c5371ya, String str) {
        this.A02 = jSONObject;
        this.A00 = c5371ya;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33540j
    public final String A6N() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33540j
    public final Collection<String> A6g() {
        return C33550k.A03(this.A00, this.A02);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC33540j
    public final EnumC33530i A77() {
        return C33550k.A00(this.A02);
    }
}
