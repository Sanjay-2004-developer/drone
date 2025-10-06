package com.applovin.impl.sdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import com.applovin.impl.sdk.C1678a;

/* renamed from: com.applovin.impl.sdk.utils.b */
/* loaded from: classes.dex */
public class C1793b {

    /* renamed from: com.applovin.impl.sdk.utils.b$a */
    public interface a<T extends Activity> {
        void onActivityCreated(T t);
    }

    /* renamed from: a */
    public static void m9618a(Context context, final Class cls, final C1678a c1678a, final a aVar) {
        c1678a.m8420a(new AbstractC1792a() { // from class: com.applovin.impl.sdk.utils.b.1
            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                if (cls.isInstance(activity)) {
                    aVar.onActivityCreated(activity);
                }
            }

            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                if (!cls.isInstance(activity) || activity.isChangingConfigurations()) {
                    return;
                }
                c1678a.m8421b(this);
            }
        });
        context.startActivity(new Intent(context, (Class<?>) cls));
    }

    /* renamed from: a */
    public static void m9619a(boolean z, Activity activity) {
        if (z && C1799h.m9657Ld()) {
            WindowInsetsController insetsController = activity.getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsBehavior(2);
                insetsController.hide(WindowInsets.Type.systemBars());
                return;
            } else {
                activity.getWindow().getDecorView().setSystemUiVisibility(5894);
                return;
            }
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    /* renamed from: i */
    public static boolean m9620i(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isChangingConfigurations() || (C1799h.m9649KV() && activity.isDestroyed());
    }

    /* renamed from: y */
    public static Activity m9621y(View view) {
        if (view == null) {
            return null;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
