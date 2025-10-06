package com.ironsource.mediationsdk;

import android.content.Context;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.utils.C7152n;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m29324d2 = {"Lcom/ironsource/mediationsdk/d0;", "", "<init>", "()V", "a", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.d0 */
/* loaded from: classes3.dex */
public class C6997d0 {

    /* renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m29323d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u000e"}, m29324d2 = {"Lcom/ironsource/mediationsdk/d0$a;", "", "Landroid/content/Context;", "context", "Lorg/json/JSONObject;", "a", "Lcom/ironsource/mediationsdk/utils/n;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Lcom/ironsource/mediationsdk/v;", "d", "", "b", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.d0$a, reason: from kotlin metadata */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        private final JSONObject m21243a(Context context) {
            try {
                return new JSONObject(IronSourceUtils.getLastResponse(context));
            } catch (JSONException unused) {
                return new JSONObject();
            }
        }

        @JvmStatic
        /* renamed from: b */
        public final boolean m21244b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C7156v m21246d = m21246d(context);
            if (m21246d.m22740d().length() > 0) {
                if (m21246d.m22741e().length() > 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
        
            if ((r0.m22741e().length() > 0) != false) goto L14;
         */
        @kotlin.jvm.JvmStatic
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.ironsource.mediationsdk.utils.C7152n m21245c(android.content.Context r5) {
            /*
                r4 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                com.ironsource.mediationsdk.v r0 = r4.m21246d(r5)
                java.lang.String r1 = r0.m22740d()
                int r1 = r1.length()
                r2 = 1
                r3 = 0
                if (r1 <= 0) goto L17
                r1 = 1
                goto L18
            L17:
                r1 = 0
            L18:
                if (r1 == 0) goto L2a
                java.lang.String r1 = r0.m22741e()
                int r1 = r1.length()
                if (r1 <= 0) goto L26
                r1 = 1
                goto L27
            L26:
                r1 = 0
            L27:
                if (r1 == 0) goto L2a
                goto L2b
            L2a:
                r2 = 0
            L2b:
                r1 = 0
                if (r2 == 0) goto L2f
                goto L30
            L2f:
                r0 = r1
            L30:
                if (r0 == 0) goto L48
                com.ironsource.mediationsdk.utils.n r1 = new com.ironsource.mediationsdk.utils.n
                java.lang.String r2 = r0.m22740d()
                java.lang.String r3 = r0.m22742f()
                java.lang.String r0 = r0.m22741e()
                r1.<init>(r5, r2, r3, r0)
                com.ironsource.mediationsdk.utils.n$a r5 = com.ironsource.mediationsdk.utils.C7152n.a.CACHE
                r1.m22707a(r5)
            L48:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C6997d0.Companion.m21245c(android.content.Context):com.ironsource.mediationsdk.utils.n");
        }

        @JvmStatic
        /* renamed from: d */
        public final C7156v m21246d(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            JSONObject m21243a = m21243a(context);
            String cachedAppKey = m21243a.optString("appKey");
            String cachedUserId = m21243a.optString("userId");
            String cachedSettings = m21243a.optString(C7152n.f16851Y1);
            Intrinsics.checkNotNullExpressionValue(cachedAppKey, "cachedAppKey");
            Intrinsics.checkNotNullExpressionValue(cachedUserId, "cachedUserId");
            Intrinsics.checkNotNullExpressionValue(cachedSettings, "cachedSettings");
            return new C7156v(cachedAppKey, cachedUserId, cachedSettings);
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final boolean m21240a(Context context) {
        return INSTANCE.m21244b(context);
    }

    @JvmStatic
    /* renamed from: b */
    public static final C7152n m21241b(Context context) {
        return INSTANCE.m21245c(context);
    }

    @JvmStatic
    /* renamed from: c */
    public static final C7156v m21242c(Context context) {
        return INSTANCE.m21246d(context);
    }
}
