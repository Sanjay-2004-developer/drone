package com.mbridge.msdk.foundation.same.net.h;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.same.net.l;
import org.json.JSONObject;

/* compiled from: CommonMBListener.java */
/* loaded from: classes3.dex */
public abstract class c extends com.mbridge.msdk.foundation.same.net.f<JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f13885a = "c";

    public abstract void a(String str);

    public abstract void a(JSONObject jSONObject);

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onSuccess(l<JSONObject> lVar) {
        if (lVar == null) {
            a("response is null");
            return;
        }
        if (lVar.f13925c == null) {
            a(lVar);
        } else if (lVar.f13925c.f13852a == 204) {
            a(new JSONObject());
        } else {
            a(lVar);
        }
    }

    private void a(l<JSONObject> lVar) {
        if (lVar.f13923a == null) {
            a("response result is null");
            return;
        }
        int optInt = lVar.f13923a.optInt("status", -9999);
        if (optInt == -9999) {
            a(lVar.f13923a);
            return;
        }
        if (optInt == 1 || optInt == 200) {
            a(lVar.f13923a.optJSONObject("data"));
            return;
        }
        String optString = lVar.f13923a.optString(NotificationCompat.CATEGORY_MESSAGE);
        if (TextUtils.isEmpty(optString)) {
            optString = "error message is null";
        }
        a(optString);
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        a(com.mbridge.msdk.foundation.same.net.g.a.a(aVar));
    }
}
