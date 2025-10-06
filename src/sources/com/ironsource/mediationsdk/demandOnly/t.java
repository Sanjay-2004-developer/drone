package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.g;
import com.ironsource.mediationsdk.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/ironsource/mediationsdk/demandOnly/t;", "Lcom/ironsource/mediationsdk/m0;", "", "Lcom/ironsource/mediationsdk/g$a;", "input", "a", "<init>", "()V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class t implements m0<String, g.a> {
    @Override // com.ironsource.mediationsdk.m0
    public g.a a(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        g.a b2 = com.ironsource.mediationsdk.g.c().b(new JSONObject(input));
        Intrinsics.checkNotNullExpressionValue(b2, "getInstance().getAuction…sponse(JSONObject(input))");
        return b2;
    }
}
