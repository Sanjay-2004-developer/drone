package com.bytedance.sdk.openadsdk.core.g.a.a;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.g.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: VastAdVerificationsParser.java */
/* loaded from: classes2.dex */
public class d {
    public static Set<j> a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        j a2;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(e.f6050g, "vendor");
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
                                        if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(e.f6050g, NotificationCompat.CATEGORY_EVENT))) {
                                            break;
                                        } else {
                                            str3 = e.b(xmlPullParser, "Tracking");
                                            break;
                                        }
                                    case "JavaScriptResource":
                                        if (!CampaignEx.KEY_OMID.equals(xmlPullParser.getAttributeValue(e.f6050g, "apiFramework"))) {
                                            break;
                                        } else {
                                            str = e.b(xmlPullParser, "JavaScriptResource");
                                            break;
                                        }
                                    case "VerificationParameters":
                                        str2 = e.b(xmlPullParser, "VerificationParameters");
                                        break;
                                }
                            }
                        } else if (!TextUtils.isEmpty(str) && (a2 = j.a(CampaignEx.KEY_OMID, str, attributeValue, str2, str3)) != null) {
                            hashSet.add(a2);
                        }
                    }
                } else {
                    e.a(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
