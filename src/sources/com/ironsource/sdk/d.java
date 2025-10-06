package com.ironsource.sdk;

import android.app.Activity;
import com.ironsource.sdk.controller.k;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface d extends f {
    k a();

    void a(Activity activity);

    void a(JSONObject jSONObject);

    void onPause(Activity activity);

    void onResume(Activity activity);
}
