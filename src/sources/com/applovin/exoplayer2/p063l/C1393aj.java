package com.applovin.exoplayer2.p063l;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: com.applovin.exoplayer2.l.aj */
/* loaded from: classes.dex */
public final class C1393aj {
    /* renamed from: a */
    public static boolean m5928a(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m5931f(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: f */
    public static boolean m5931f(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    /* renamed from: b */
    public static boolean m5929b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m5932g(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: g */
    public static boolean m5932g(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: c */
    public static String m5930c(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            if (xmlPullParser.getAttributeName(i2).equals(str)) {
                return xmlPullParser.getAttributeValue(i2);
            }
        }
        return null;
    }
}
