package com.bytedance.sdk.openadsdk.core.p246g;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.C2528l;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: ViewabilityTrackerFactory.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.h */
/* loaded from: classes2.dex */
public class C2919h {
    /* renamed from: a */
    public static C2918g m15882a(View view, Set<C2921j> set) {
        AdSession m15884a = m15884a(CreativeType.VIDEO, set, Owner.NATIVE);
        return new C2920i(m15884a, AdEvents.createAdEvents(m15884a), view, MediaEvents.createMediaEvents(m15884a));
    }

    /* renamed from: a */
    public static C2918g m15883a(WebView webView) {
        Partner m15831a = C2916e.m15831a();
        if (m15831a == null) {
            throw new IllegalArgumentException("Parameter 'partner' may not be null.");
        }
        AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(m15831a, webView, "", ""));
        return new C2918g(createAdSession, AdEvents.createAdEvents(createAdSession), webView);
    }

    /* renamed from: a */
    private static AdSession m15884a(CreativeType creativeType, Set<C2921j> set, Owner owner) {
        List<VerificationScriptResource> m15885a = m15885a(set);
        if (m15885a.isEmpty()) {
            C2528l.m13485d("verificationScriptResources is empty");
        }
        Partner m15831a = C2916e.m15831a();
        if (m15831a == null) {
            return null;
        }
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, owner, false), AdSessionContext.createNativeAdSessionContext(m15831a, C2916e.m15835b(), m15885a, "", ""));
    }

    /* renamed from: a */
    private static List<VerificationScriptResource> m15885a(Set<C2921j> set) {
        ArrayList arrayList = new ArrayList();
        for (C2921j c2921j : set) {
            if (!TextUtils.isEmpty(c2921j.m15890a()) && !TextUtils.isEmpty(c2921j.m15891b())) {
                arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(c2921j.m15890a(), c2921j.m15892c(), c2921j.m15891b()));
            }
            arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(c2921j.m15892c()));
        }
        return arrayList;
    }
}
