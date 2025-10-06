package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.InterfaceC7068m0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\b"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/t;", "Lcom/ironsource/mediationsdk/m0;", "", "Lcom/ironsource/mediationsdk/g$a;", "input", "a", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.demandOnly.t */
/* loaded from: classes3.dex */
public final class C7020t implements InterfaceC7068m0<String, C7043g.a> {
    @Override // com.ironsource.mediationsdk.InterfaceC7068m0
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C7043g.a mo21376a(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        C7043g.a m21515b = C7043g.m21499c().m21515b(new JSONObject(input));
        Intrinsics.checkNotNullExpressionValue(m21515b, "getInstance().getAuction…sponse(JSONObject(input))");
        return m21515b;
    }
}
