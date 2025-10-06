package com.ironsource.mediationsdk.sdk;

import android.content.Context;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Map;

/* loaded from: classes3.dex */
public interface g extends j, com.ironsource.mediationsdk.logger.b, com.ironsource.mediationsdk.impressionData.c {
    void a(Context context, boolean z);

    void a(Map<String, String> map);

    void a(boolean z);

    String b(Context context);

    void b();

    void d();

    void e();

    boolean e(String str);

    void f();

    InterstitialPlacement g(String str);

    void h(String str);

    Placement i(String str);
}
