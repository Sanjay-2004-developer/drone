package com.applovin.impl.sdk.utils;

import android.content.Context;
import com.applovin.impl.sdk.C1784o;
import com.applovin.impl.sdk.C1786q;
import com.applovin.impl.sdk.utils.C1795d;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* renamed from: com.applovin.impl.sdk.utils.j */
/* loaded from: classes.dex */
public class C1801j {
    /* renamed from: ac */
    public static void m9695ac(final Context context) {
        new Thread(new Runnable() { // from class: com.applovin.impl.sdk.utils.j$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1801j.m9696ad(context);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ad */
    public static /* synthetic */ void m9696ad(Context context) {
        C1795d.a m9629U = C1795d.m9629U(context);
        C1786q.m9472a(m9629U);
        C1784o.m9431a(m9629U);
        if (AbstractC1812u.m9959dE("com.google.android.gms.appset.AppSet")) {
            try {
                AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.applovin.impl.sdk.utils.j.1
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(AppSetIdInfo appSetIdInfo) {
                        if (appSetIdInfo == null) {
                            throw new NullPointerException("info is marked non-null but is null");
                        }
                        C1786q.m9471a(new C1786q.b(appSetIdInfo.getId(), appSetIdInfo.getScope()));
                        C1784o.m9430a(new C1784o.a(appSetIdInfo.getId(), appSetIdInfo.getScope()));
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }
}
