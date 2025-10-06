package com.vungle.ads.internal.util;

import android.content.Context;
import android.util.Log;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.p424ui.PresenterAdOpenCallback;
import com.vungle.ads.internal.util.ActivityManager;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExternalRouter.kt */
@Metadata(m29323d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\nH\u0002J@\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m29324d2 = {"Lcom/vungle/ads/internal/util/ExternalRouter;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getIntentFromUrl", "Landroid/content/Intent;", "url", "contextIsNotActivity", "", "launch", "deeplinkUrl", "context", "Landroid/content/Context;", "leftApplicationCallback", "Lcom/vungle/ads/internal/util/ActivityManager$LeftApplicationCallback;", "adOpenCallback", "Lcom/vungle/ads/internal/ui/PresenterAdOpenCallback;", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class ExternalRouter {
    public static final ExternalRouter INSTANCE = new ExternalRouter();
    private static final String TAG = "ExternalRouter";

    private ExternalRouter() {
    }

    @JvmStatic
    public static final boolean launch(String deeplinkUrl, String url, Context context, boolean contextIsNotActivity, ActivityManager.LeftApplicationCallback leftApplicationCallback, PresenterAdOpenCallback adOpenCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = deeplinkUrl;
        boolean z = true;
        if (str == null || str.length() == 0) {
            String str2 = url;
            if (str2 == null || str2.length() == 0) {
                return false;
            }
        }
        try {
            ExternalRouter externalRouter = INSTANCE;
            ActivityManager.INSTANCE.startWhenForeground(context, externalRouter.getIntentFromUrl(deeplinkUrl, contextIsNotActivity), externalRouter.getIntentFromUrl(url, contextIsNotActivity), leftApplicationCallback, adOpenCallback);
            return true;
        } catch (Exception e2) {
            if (str != null && str.length() != 0) {
                z = false;
            }
            if (!z) {
                AnalyticsClient.INSTANCE.logError$vungle_ads_release(312, "Fail to open " + deeplinkUrl, (r13 & 4) != 0 ? null : "", (r13 & 8) != 0 ? null : null, (r13 & 16) != 0 ? null : null);
            } else {
                AnalyticsClient.INSTANCE.logError$vungle_ads_release(314, "Fail to open " + url, (r13 & 4) != 0 ? null : "", (r13 & 8) != 0 ? null : null, (r13 & 16) != 0 ? null : null);
            }
            String str3 = TAG;
            Log.e(str3, "Error while opening url" + e2.getLocalizedMessage());
            Log.d(str3, "Cannot open url " + url);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0014 A[Catch: URISyntaxException -> 0x0023, TryCatch #0 {URISyntaxException -> 0x0023, blocks: (B:3:0x0001, B:5:0x0007, B:13:0x001d, B:17:0x0014), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.content.Intent getIntentFromUrl(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            r0 = 0
            r1 = r4
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.net.URISyntaxException -> L23
            r2 = 0
            if (r1 == 0) goto L10
            int r1 = r1.length()     // Catch: java.net.URISyntaxException -> L23
            if (r1 != 0) goto Le
            goto L10
        Le:
            r1 = 0
            goto L11
        L10:
            r1 = 1
        L11:
            if (r1 == 0) goto L14
            goto L19
        L14:
            android.content.Intent r4 = android.content.Intent.parseUri(r4, r2)     // Catch: java.net.URISyntaxException -> L23
            r0 = r4
        L19:
            if (r0 == 0) goto L3b
            if (r5 == 0) goto L3b
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            r0.setFlags(r4)     // Catch: java.net.URISyntaxException -> L23
            goto L3b
        L23:
            r4 = move-exception
            java.lang.String r5 = com.vungle.ads.internal.util.ExternalRouter.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "url format is not correct "
            r1.<init>(r2)
            java.lang.String r4 = r4.getLocalizedMessage()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            android.util.Log.e(r5, r4)
        L3b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.util.ExternalRouter.getIntentFromUrl(java.lang.String, boolean):android.content.Intent");
    }
}
