package com.ironsource.mediationsdk.adquality;

import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.environment.globaldata.C6896c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, m29324d2 = {"Lcom/ironsource/mediationsdk/adquality/b;", "", "Lorg/json/JSONObject;", "a", "", "", "Ljava/util/List;", "keys", "Lcom/ironsource/environment/globaldata/c;", "b", "Lcom/ironsource/environment/globaldata/c;", "mGlobalDataReader", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.adquality.b */
/* loaded from: classes3.dex */
public final class C6945b {

    /* renamed from: a, reason: from kotlin metadata */
    private final List<String> keys = CollectionsKt.listOf((Object[]) new String[]{C6894a.f14684r0, "auid"});

    /* renamed from: b, reason: from kotlin metadata */
    private final C6896c mGlobalDataReader = new C6896c();

    /* renamed from: a */
    public final JSONObject m20792a() {
        JSONObject m20588a = this.mGlobalDataReader.m20588a(this.keys);
        Intrinsics.checkNotNullExpressionValue(m20588a, "mGlobalDataReader.getDataByKeys(keys)");
        return m20588a;
    }
}
