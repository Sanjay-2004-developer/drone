package com.mbridge.msdk.mbbid.common.b;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.List;
import org.json.JSONObject;

/* compiled from: BidResponseHandler.java */
/* loaded from: classes3.dex */
public abstract class b extends f<JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14675a = "b";

    public abstract void a(int i2, String str);

    public abstract void a(BidResponsedEx bidResponsedEx);

    public b(String str, String str2) {
        this.unitId = str2;
        this.placementId = str;
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onSuccess(l<JSONObject> lVar) {
        super.onSuccess(lVar);
        if (lVar == null || lVar.f13925c == null) {
            return;
        }
        List<com.mbridge.msdk.foundation.same.net.d.b> list = lVar.f13925c.f13855d;
        JSONObject jSONObject = lVar.f13923a;
        int optInt = jSONObject.optInt("status");
        if (200 == optInt) {
            BidResponsedEx parseBidResponsedEx = BidResponsedEx.parseBidResponsedEx(jSONObject.optJSONObject("data"), this.unitId);
            if (parseBidResponsedEx != null) {
                a(parseBidResponsedEx);
                return;
            } else {
                a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
                return;
            }
        }
        a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        a(aVar.f13799a, com.mbridge.msdk.foundation.same.net.g.a.a(aVar));
    }
}
