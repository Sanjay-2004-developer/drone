package com.bytedance.sdk.component.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;

/* compiled from: ActivityUtil.java */
/* renamed from: com.bytedance.sdk.component.utils.b */
/* loaded from: classes2.dex */
public class C2518b {

    /* compiled from: ActivityUtil.java */
    /* renamed from: com.bytedance.sdk.component.utils.b$a */
    public interface a {
        /* renamed from: a */
        void mo13433a();

        /* renamed from: a */
        void mo13434a(Throwable th);
    }

    /* renamed from: a */
    public static boolean m13432a(Context context, Intent intent, a aVar) {
        if (context != null && intent != null) {
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                if (aVar == null) {
                    return true;
                }
                aVar.mo13433a();
                return true;
            } catch (Throwable th) {
                if (aVar != null) {
                    aVar.mo13434a(th);
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static Activity m13431a(View view) {
        View findViewById;
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        View rootView = view.getRootView();
        if (rootView == null || (findViewById = rootView.findViewById(R.id.content)) == null || (context = findViewById.getContext()) == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return null;
    }
}
