package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.C7155q;
import kotlin.Metadata;
import org.json.JSONObject;
import p426e.C8731b;

@Metadata(m29323d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\u0006"}, m29324d2 = {"Lcom/ironsource/mediationsdk/utils/q;", "tokenSettings", "Landroid/content/Context;", "context", "Lorg/json/JSONObject;", "b", "mediationsdk_release"}, m29325k = 2, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.g1 */
/* loaded from: classes3.dex */
public final class C7045g1 {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final JSONObject m21692b(C7155q c7155q, Context context) {
        AbstractAdapter m21228a;
        if (c7155q.m22731f()) {
            return new C8731b().m29250a(context);
        }
        NetworkSettings m22728c = c7155q.m22728c();
        if (m22728c == null || (m21228a = C6996d.m21220b().m21228a(m22728c, m22728c.getApplicationSettings(), true)) == null) {
            return null;
        }
        return C7043g.m21499c().m21511a(m21228a.getPlayerBiddingData(), c7155q.m22726b(), c7155q.m22729d());
    }
}
