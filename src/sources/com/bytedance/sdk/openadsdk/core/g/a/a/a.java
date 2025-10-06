package com.bytedance.sdk.openadsdk.core.g.a.a;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.g.a.a.e;
import com.bytedance.sdk.openadsdk.core.g.c.a;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: CompanionAdsParser.java */
/* loaded from: classes2.dex */
public class a {
    public static com.bytedance.sdk.openadsdk.core.g.c a(Context context, XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        com.bytedance.sdk.openadsdk.core.g.c cVar;
        e.a aVar;
        int i2;
        int i3;
        e.a aVar2;
        a.EnumC0142a enumC0142a;
        e.a aVar3;
        int i4;
        int i5;
        if (context == null) {
            e.a(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i6 = displayMetrics.widthPixels;
        int i7 = displayMetrics.heightPixels;
        int i8 = (int) (i6 / displayMetrics.density);
        int i9 = (int) (i7 / displayMetrics.density);
        float f2 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.g.c cVar2 = null;
        while (true) {
            int i10 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("CompanionAds")) {
                return cVar2;
            }
            xmlPullParser.next();
            int i11 = 2;
            if (xmlPullParser.getEventType() == 2) {
                String str = "Companion";
                if (xmlPullParser.getName().equals("Companion")) {
                    int b2 = e.b(xmlPullParser.getAttributeValue(e.f6050g, "width"));
                    int b3 = e.b(xmlPullParser.getAttributeValue(e.f6050g, "height"));
                    if (b2 < 300 || b3 < 250) {
                        cVar = cVar2;
                        e.a(xmlPullParser);
                        cVar2 = cVar;
                    } else {
                        e.a aVar4 = new e.a();
                        while (true) {
                            if (xmlPullParser.getEventType() != i10 || !xmlPullParser.getName().equals(str)) {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == i11) {
                                    String name = xmlPullParser.getName();
                                    name.hashCode();
                                    com.bytedance.sdk.openadsdk.core.g.c cVar3 = cVar2;
                                    String str2 = str;
                                    switch (name) {
                                        case "IFrameResource":
                                            aVar = aVar4;
                                            i2 = b3;
                                            i3 = b2;
                                            Point a2 = com.bytedance.sdk.openadsdk.core.g.c.a.a(context, i3, i2, a.b.HTML_RESOURCE);
                                            float a3 = com.bytedance.sdk.openadsdk.core.g.c.a(i8, i9, a2.x, a2.y, a.b.IFRAME_RESOURCE, a.EnumC0142a.NONE);
                                            String b4 = e.b(xmlPullParser, "IFrameResource");
                                            if (TextUtils.isEmpty(b4) || a3 <= aVar.f6057g || a3 <= f2) {
                                                e.a(xmlPullParser, "IFrameResource", 3);
                                                break;
                                            } else {
                                                aVar.f6057g = a3;
                                                aVar.a(b4, a.EnumC0142a.NONE, a.b.IFRAME_RESOURCE);
                                                break;
                                            }
                                            break;
                                        case "CompanionClickThrough":
                                            aVar2 = aVar4;
                                            i2 = b3;
                                            i3 = b2;
                                            aVar2.f6054d = e.b(xmlPullParser, "CompanionClickThrough");
                                            aVar = aVar2;
                                            break;
                                        case "TrackingEvents":
                                            aVar2 = aVar4;
                                            i2 = b3;
                                            i3 = b2;
                                            while (true) {
                                                if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                    aVar = aVar2;
                                                    break;
                                                } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                    aVar2.b(e.b(xmlPullParser, "Tracking"));
                                                }
                                            }
                                            break;
                                        case "StaticResource":
                                            aVar2 = aVar4;
                                            int i12 = b3;
                                            i3 = b2;
                                            a.EnumC0142a enumC0142a2 = a.EnumC0142a.NONE;
                                            String lowerCase = xmlPullParser.getAttributeValue(e.f6050g, "creativeType").toLowerCase();
                                            if (com.bytedance.sdk.openadsdk.core.g.c.a.f6116a.contains(lowerCase)) {
                                                enumC0142a = a.EnumC0142a.IMAGE;
                                            } else {
                                                enumC0142a = a.EnumC0142a.JAVASCRIPT;
                                            }
                                            a.EnumC0142a enumC0142a3 = enumC0142a;
                                            Point a4 = com.bytedance.sdk.openadsdk.core.g.c.a.a(context, i3, i12, a.b.STATIC_RESOURCE);
                                            float a5 = com.bytedance.sdk.openadsdk.core.g.c.a(i8, i9, a4.x, a4.y, a.b.STATIC_RESOURCE, enumC0142a3);
                                            String b5 = (com.bytedance.sdk.openadsdk.core.g.c.a.f6116a.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.g.c.a.f6117b.contains(lowerCase)) ? e.b(xmlPullParser, "StaticResource") : null;
                                            if (a5 < aVar2.f6057g || a5 <= f2 || TextUtils.isEmpty(b5)) {
                                                e.a(xmlPullParser, "StaticResource", 3);
                                                i2 = i12;
                                                aVar = aVar2;
                                                break;
                                            } else {
                                                aVar2.f6057g = a5;
                                                aVar2.a(b5, enumC0142a3, a.b.STATIC_RESOURCE);
                                                i2 = i12;
                                                aVar = aVar2;
                                            }
                                            break;
                                        case "CompanionClickTracking":
                                            aVar3 = aVar4;
                                            i4 = b3;
                                            i5 = b2;
                                            aVar3.a(e.b(xmlPullParser, "CompanionClickTracking"));
                                            i3 = i5;
                                            i2 = i4;
                                            aVar = aVar3;
                                            break;
                                        case "HTMLResource":
                                            Point a6 = com.bytedance.sdk.openadsdk.core.g.c.a.a(context, b2, b3, a.b.HTML_RESOURCE);
                                            aVar3 = aVar4;
                                            i4 = b3;
                                            i5 = b2;
                                            float a7 = com.bytedance.sdk.openadsdk.core.g.c.a(i8, i9, a6.x, a6.y, a.b.HTML_RESOURCE, a.EnumC0142a.NONE);
                                            String b6 = e.b(xmlPullParser, "HTMLResource");
                                            if (TextUtils.isEmpty(b6) || a7 <= aVar3.f6057g || a7 <= f2) {
                                                e.a(xmlPullParser, "HTMLResource", 3);
                                                i3 = i5;
                                                i2 = i4;
                                                aVar = aVar3;
                                                break;
                                            } else {
                                                aVar3.f6057g = a7;
                                                aVar3.a(b6, a.EnumC0142a.NONE, a.b.HTML_RESOURCE);
                                                i3 = i5;
                                                i2 = i4;
                                                aVar = aVar3;
                                            }
                                            break;
                                        default:
                                            e.a(xmlPullParser);
                                            aVar = aVar4;
                                            i2 = b3;
                                            i3 = b2;
                                            break;
                                    }
                                    aVar4 = aVar;
                                    b3 = i2;
                                    b2 = i3;
                                    cVar2 = cVar3;
                                    str = str2;
                                    i10 = 3;
                                    i11 = 2;
                                }
                            } else if (!TextUtils.isEmpty(aVar4.f6051a) && aVar4.f6057g >= f2) {
                                cVar2 = new com.bytedance.sdk.openadsdk.core.g.c(b2, b3, aVar4.f6052b, aVar4.f6053c, aVar4.f6051a, aVar4.f6055e, aVar4.f6056f, aVar4.f6054d);
                                f2 = aVar4.f6057g;
                            }
                        }
                    }
                }
            }
            cVar = cVar2;
            cVar2 = cVar;
        }
    }
}
