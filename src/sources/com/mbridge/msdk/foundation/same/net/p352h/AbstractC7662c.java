package com.mbridge.msdk.foundation.same.net.p352h;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p351g.C7655a;
import org.json.JSONObject;

/* compiled from: CommonMBListener.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.h.c */
/* loaded from: classes3.dex */
public abstract class AbstractC7662c extends C7650f<JSONObject> {

    /* renamed from: a */
    private static final String f20787a = "c";

    /* renamed from: a */
    public abstract void mo24416a(String str);

    /* renamed from: a */
    public abstract void mo24417a(JSONObject jSONObject);

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onSuccess(C7669l<JSONObject> c7669l) {
        if (c7669l == null) {
            mo24416a("response is null");
            return;
        }
        if (c7669l.f20827c == null) {
            m25840a(c7669l);
        } else if (c7669l.f20827c.f20715a == 204) {
            mo24417a(new JSONObject());
        } else {
            m25840a(c7669l);
        }
    }

    /* renamed from: a */
    private void m25840a(C7669l<JSONObject> c7669l) {
        if (c7669l.f20825a == null) {
            mo24416a("response result is null");
            return;
        }
        int optInt = c7669l.f20825a.optInt("status", -9999);
        if (optInt == -9999) {
            mo24417a(c7669l.f20825a);
            return;
        }
        if (optInt == 1 || optInt == 200) {
            mo24417a(c7669l.f20825a.optJSONObject("data"));
            return;
        }
        String optString = c7669l.f20825a.optString(NotificationCompat.CATEGORY_MESSAGE);
        if (TextUtils.isEmpty(optString)) {
            optString = "error message is null";
        }
        mo24416a(optString);
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        mo24416a(C7655a.m25816a(c7637a));
    }
}
