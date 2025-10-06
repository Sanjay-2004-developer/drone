package com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.p246g.C2910c;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a.C2904e;
import com.bytedance.sdk.openadsdk.core.p246g.p250c.C2911a;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: CompanionAdsParser.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.a.a.a */
/* loaded from: classes2.dex */
public class C2900a {
    /* renamed from: a */
    public static C2910c m15710a(Context context, XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        C2910c c2910c;
        C2904e.a aVar;
        int i2;
        int i3;
        C2904e.a aVar2;
        C2911a.a aVar3;
        C2904e.a aVar4;
        int i4;
        int i5;
        if (context == null) {
            C2904e.m15725a(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i6 = displayMetrics.widthPixels;
        int i7 = displayMetrics.heightPixels;
        int i8 = (int) (i6 / displayMetrics.density);
        int i9 = (int) (i7 / displayMetrics.density);
        float f2 = Float.MIN_VALUE;
        C2910c c2910c2 = null;
        while (true) {
            int i10 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("CompanionAds")) {
                return c2910c2;
            }
            xmlPullParser.next();
            int i11 = 2;
            if (xmlPullParser.getEventType() == 2) {
                String str = "Companion";
                if (xmlPullParser.getName().equals("Companion")) {
                    int m15727b = C2904e.m15727b(xmlPullParser.getAttributeValue(C2904e.f11004g, "width"));
                    int m15727b2 = C2904e.m15727b(xmlPullParser.getAttributeValue(C2904e.f11004g, "height"));
                    if (m15727b < 300 || m15727b2 < 250) {
                        c2910c = c2910c2;
                        C2904e.m15725a(xmlPullParser);
                        c2910c2 = c2910c;
                    } else {
                        C2904e.a aVar5 = new C2904e.a();
                        while (true) {
                            if (xmlPullParser.getEventType() != i10 || !xmlPullParser.getName().equals(str)) {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == i11) {
                                    String name = xmlPullParser.getName();
                                    name.hashCode();
                                    C2910c c2910c3 = c2910c2;
                                    String str2 = str;
                                    switch (name) {
                                        case "IFrameResource":
                                            aVar = aVar5;
                                            i2 = m15727b2;
                                            i3 = m15727b;
                                            Point m15783a = C2911a.m15783a(context, i3, i2, C2911a.b.HTML_RESOURCE);
                                            float m15771a = C2910c.m15771a(i8, i9, m15783a.x, m15783a.y, C2911a.b.IFRAME_RESOURCE, C2911a.a.NONE);
                                            String m15729b = C2904e.m15729b(xmlPullParser, "IFrameResource");
                                            if (TextUtils.isEmpty(m15729b) || m15771a <= aVar.f11011g || m15771a <= f2) {
                                                C2904e.m15726a(xmlPullParser, "IFrameResource", 3);
                                                break;
                                            } else {
                                                aVar.f11011g = m15771a;
                                                aVar.m15734a(m15729b, C2911a.a.NONE, C2911a.b.IFRAME_RESOURCE);
                                                break;
                                            }
                                            break;
                                        case "CompanionClickThrough":
                                            aVar2 = aVar5;
                                            i2 = m15727b2;
                                            i3 = m15727b;
                                            aVar2.f11008d = C2904e.m15729b(xmlPullParser, "CompanionClickThrough");
                                            aVar = aVar2;
                                            break;
                                        case "TrackingEvents":
                                            aVar2 = aVar5;
                                            i2 = m15727b2;
                                            i3 = m15727b;
                                            while (true) {
                                                if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                    aVar = aVar2;
                                                    break;
                                                } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                    aVar2.m15735b(C2904e.m15729b(xmlPullParser, "Tracking"));
                                                }
                                            }
                                            break;
                                        case "StaticResource":
                                            aVar2 = aVar5;
                                            int i12 = m15727b2;
                                            i3 = m15727b;
                                            C2911a.a aVar6 = C2911a.a.NONE;
                                            String lowerCase = xmlPullParser.getAttributeValue(C2904e.f11004g, "creativeType").toLowerCase();
                                            if (C2911a.f11070a.contains(lowerCase)) {
                                                aVar3 = C2911a.a.IMAGE;
                                            } else {
                                                aVar3 = C2911a.a.JAVASCRIPT;
                                            }
                                            C2911a.a aVar7 = aVar3;
                                            Point m15783a2 = C2911a.m15783a(context, i3, i12, C2911a.b.STATIC_RESOURCE);
                                            float m15771a2 = C2910c.m15771a(i8, i9, m15783a2.x, m15783a2.y, C2911a.b.STATIC_RESOURCE, aVar7);
                                            String m15729b2 = (C2911a.f11070a.contains(lowerCase) || C2911a.f11071b.contains(lowerCase)) ? C2904e.m15729b(xmlPullParser, "StaticResource") : null;
                                            if (m15771a2 < aVar2.f11011g || m15771a2 <= f2 || TextUtils.isEmpty(m15729b2)) {
                                                C2904e.m15726a(xmlPullParser, "StaticResource", 3);
                                                i2 = i12;
                                                aVar = aVar2;
                                                break;
                                            } else {
                                                aVar2.f11011g = m15771a2;
                                                aVar2.m15734a(m15729b2, aVar7, C2911a.b.STATIC_RESOURCE);
                                                i2 = i12;
                                                aVar = aVar2;
                                            }
                                            break;
                                        case "CompanionClickTracking":
                                            aVar4 = aVar5;
                                            i4 = m15727b2;
                                            i5 = m15727b;
                                            aVar4.m15733a(C2904e.m15729b(xmlPullParser, "CompanionClickTracking"));
                                            i3 = i5;
                                            i2 = i4;
                                            aVar = aVar4;
                                            break;
                                        case "HTMLResource":
                                            Point m15783a3 = C2911a.m15783a(context, m15727b, m15727b2, C2911a.b.HTML_RESOURCE);
                                            aVar4 = aVar5;
                                            i4 = m15727b2;
                                            i5 = m15727b;
                                            float m15771a3 = C2910c.m15771a(i8, i9, m15783a3.x, m15783a3.y, C2911a.b.HTML_RESOURCE, C2911a.a.NONE);
                                            String m15729b3 = C2904e.m15729b(xmlPullParser, "HTMLResource");
                                            if (TextUtils.isEmpty(m15729b3) || m15771a3 <= aVar4.f11011g || m15771a3 <= f2) {
                                                C2904e.m15726a(xmlPullParser, "HTMLResource", 3);
                                                i3 = i5;
                                                i2 = i4;
                                                aVar = aVar4;
                                                break;
                                            } else {
                                                aVar4.f11011g = m15771a3;
                                                aVar4.m15734a(m15729b3, C2911a.a.NONE, C2911a.b.HTML_RESOURCE);
                                                i3 = i5;
                                                i2 = i4;
                                                aVar = aVar4;
                                            }
                                            break;
                                        default:
                                            C2904e.m15725a(xmlPullParser);
                                            aVar = aVar5;
                                            i2 = m15727b2;
                                            i3 = m15727b;
                                            break;
                                    }
                                    aVar5 = aVar;
                                    m15727b2 = i2;
                                    m15727b = i3;
                                    c2910c2 = c2910c3;
                                    str = str2;
                                    i10 = 3;
                                    i11 = 2;
                                }
                            } else if (!TextUtils.isEmpty(aVar5.f11005a) && aVar5.f11011g >= f2) {
                                c2910c2 = new C2910c(m15727b, m15727b2, aVar5.f11006b, aVar5.f11007c, aVar5.f11005a, aVar5.f11009e, aVar5.f11010f, aVar5.f11008d);
                                f2 = aVar5.f11011g;
                            }
                        }
                    }
                }
            }
            c2910c = c2910c2;
            c2910c2 = c2910c;
        }
    }
}
