package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.mediationsdk.utils.C7155q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, m29324d2 = {"Lcom/ironsource/mediationsdk/f1;", "", "Landroid/content/Context;", "context", "Lcom/ironsource/mediationsdk/utils/q;", "tokenSettings", "Lorg/json/JSONObject;", "a", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.f1 */
/* loaded from: classes3.dex */
public final class C7042f1 {
    /* renamed from: a */
    public final JSONObject m21493a(Context context, C7155q tokenSettings) throws Exception {
        JSONObject m21692b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tokenSettings, "tokenSettings");
        m21692b = C7045g1.m21692b(tokenSettings, context);
        return m21692b;
    }
}
