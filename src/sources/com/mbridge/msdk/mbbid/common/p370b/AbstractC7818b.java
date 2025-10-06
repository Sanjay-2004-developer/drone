package com.mbridge.msdk.mbbid.common.p370b;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p351g.C7655a;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.List;
import org.json.JSONObject;

/* compiled from: BidResponseHandler.java */
/* renamed from: com.mbridge.msdk.mbbid.common.b.b */
/* loaded from: classes3.dex */
public abstract class AbstractC7818b extends C7650f<JSONObject> {

    /* renamed from: a */
    private static final String f21617a = "b";

    /* renamed from: a */
    public abstract void mo26817a(int i2, String str);

    /* renamed from: a */
    public abstract void mo26818a(BidResponsedEx bidResponsedEx);

    public AbstractC7818b(String str, String str2) {
        this.unitId = str2;
        this.placementId = str;
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onSuccess(C7669l<JSONObject> c7669l) {
        super.onSuccess(c7669l);
        if (c7669l == null || c7669l.f20827c == null) {
            return;
        }
        List<C7642b> list = c7669l.f20827c.f20718d;
        JSONObject jSONObject = c7669l.f20825a;
        int optInt = jSONObject.optInt("status");
        if (200 == optInt) {
            BidResponsedEx parseBidResponsedEx = BidResponsedEx.parseBidResponsedEx(jSONObject.optJSONObject("data"), this.unitId);
            if (parseBidResponsedEx != null) {
                mo26818a(parseBidResponsedEx);
                return;
            } else {
                mo26817a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
                return;
            }
        }
        mo26817a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        mo26817a(c7637a.f20662a, C7655a.m25816a(c7637a));
    }
}
