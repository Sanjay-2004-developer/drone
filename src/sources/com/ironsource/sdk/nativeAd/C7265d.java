package com.ironsource.sdk.nativeAd;

import com.ironsource.sdk.constants.C7198a;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¨\u0006\u0004"}, m29324d2 = {"Lorg/json/JSONObject;", "", C7198a.h.f17580W, "b", "mediationsdk_release"}, m29325k = 2, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.nativeAd.d */
/* loaded from: classes3.dex */
public final class C7265d {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final String m23645b(JSONObject jSONObject, String str) {
        String optString = jSONObject.optString(str);
        if (optString.length() == 0) {
            return null;
        }
        return optString;
    }
}
