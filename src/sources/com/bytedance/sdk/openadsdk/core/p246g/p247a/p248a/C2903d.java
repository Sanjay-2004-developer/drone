package com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.p246g.C2921j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: VastAdVerificationsParser.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.a.a.d */
/* loaded from: classes2.dex */
public class C2903d {
    /* renamed from: a */
    public static Set<C2921j> m15720a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        C2921j m15886a;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(C2904e.f11004g, "vendor");
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    while (true) {
                        if (xmlPullParser.getEventType() != 3 || !"Verification".equals(xmlPullParser.getName())) {
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                switch (name) {
                                    case "Tracking":
                                        if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(C2904e.f11004g, NotificationCompat.CATEGORY_EVENT))) {
                                            break;
                                        } else {
                                            str3 = C2904e.m15729b(xmlPullParser, "Tracking");
                                            break;
                                        }
                                    case "JavaScriptResource":
                                        if (!CampaignEx.KEY_OMID.equals(xmlPullParser.getAttributeValue(C2904e.f11004g, "apiFramework"))) {
                                            break;
                                        } else {
                                            str = C2904e.m15729b(xmlPullParser, "JavaScriptResource");
                                            break;
                                        }
                                    case "VerificationParameters":
                                        str2 = C2904e.m15729b(xmlPullParser, "VerificationParameters");
                                        break;
                                }
                            }
                        } else if (!TextUtils.isEmpty(str) && (m15886a = C2921j.m15886a(CampaignEx.KEY_OMID, str, attributeValue, str2, str3)) != null) {
                            hashSet.add(m15886a);
                        }
                    }
                } else {
                    C2904e.m15725a(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
