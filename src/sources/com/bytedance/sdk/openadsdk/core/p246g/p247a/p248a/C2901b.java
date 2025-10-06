package com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: InLineParser.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.a.a.b */
/* loaded from: classes2.dex */
public class C2901b {
    /* renamed from: a */
    public static C2898a m15711a(Context context, XmlPullParser xmlPullParser, List<C2909c> list, int i2, double d2) throws IOException, XmlPullParserException {
        String name;
        xmlPullParser.require(2, C2904e.f11004g, "InLine");
        C2898a c2898a = new C2898a();
        while (true) {
            if (xmlPullParser.next() != 3 || !"InLine".equals(xmlPullParser.getName())) {
                if (xmlPullParser.getEventType() == 2) {
                    name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "AdVerifications":
                            c2898a.m15687a(C2903d.m15720a(xmlPullParser));
                            break;
                        case "Creatives":
                            if (!TextUtils.isEmpty(c2898a.m15699g()) && c2898a.m15691c() != null) {
                                C2904e.m15725a(xmlPullParser);
                                break;
                            } else {
                                while (xmlPullParser.next() != 3) {
                                    if (xmlPullParser.getEventType() == 2) {
                                        if ("Creative".equals(xmlPullParser.getName())) {
                                            m15712a(context, xmlPullParser, c2898a, i2, d2);
                                        } else {
                                            C2904e.m15725a(xmlPullParser);
                                        }
                                    }
                                }
                                break;
                            }
                        case "Description":
                            c2898a.m15690b(C2904e.m15729b(xmlPullParser, name));
                            break;
                        case "Error":
                            list.addAll(C2904e.m15723a(xmlPullParser, name));
                            break;
                        case "Extensions":
                            while (true) {
                                if (xmlPullParser.getEventType() != 3 || !"Extensions".equals(xmlPullParser.getName())) {
                                    xmlPullParser.next();
                                    if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                        c2898a.m15687a(C2903d.m15720a(xmlPullParser));
                                    }
                                }
                            }
                            break;
                        case "AdTitle":
                            c2898a.m15686a(C2904e.m15729b(xmlPullParser, name));
                            break;
                        case "Impression":
                            c2898a.m15680a().m15810a(C2904e.m15723a(xmlPullParser, name));
                            break;
                        default:
                            C2904e.m15725a(xmlPullParser);
                            break;
                    }
                }
            } else {
                c2898a.m15680a().m15828j(list);
                return c2898a;
            }
        }
    }

    /* renamed from: a */
    public static void m15712a(Context context, XmlPullParser xmlPullParser, C2898a c2898a, int i2, double d2) throws IOException, XmlPullParserException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(c2898a.m15699g())) {
                    C2902c.m15716a(xmlPullParser, c2898a, i2, d2);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && c2898a.m15691c() == null) {
                    c2898a.m15684a(C2900a.m15710a(context, xmlPullParser));
                } else {
                    C2904e.m15725a(xmlPullParser);
                }
            }
        }
    }
}
