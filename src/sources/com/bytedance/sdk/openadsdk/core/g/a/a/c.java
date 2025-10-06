package com.bytedance.sdk.openadsdk.core.g.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.a.a.e;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.g.c.a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: LinearParser.java */
/* loaded from: classes2.dex */
public class c {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0051, code lost:
    
        if (r2.equals("Icons") == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(org.xmlpull.v1.XmlPullParser r8, com.bytedance.sdk.openadsdk.core.g.a r9, int r10, double r11) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
        /*
            r0 = 0
            r1 = 0
        L2:
            int r2 = r8.next()
            r3 = 3
            if (r2 != r3) goto L17
            java.lang.String r2 = r8.getName()
            java.lang.String r4 = "Linear"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L16
            goto L17
        L16:
            return
        L17:
            int r2 = r8.getEventType()
            r4 = 2
            if (r2 == r4) goto L1f
            goto L2
        L1f:
            if (r1 == 0) goto L2e
            java.lang.String r2 = r9.g()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L2e
            com.bytedance.sdk.openadsdk.core.g.a.a.e.a(r8)
        L2e:
            java.lang.String r2 = r8.getName()
            r2.hashCode()
            int r5 = r2.hashCode()
            r6 = 1
            r7 = -1
            switch(r5) {
                case -2049897434: goto L6a;
                case -1927368268: goto L5f;
                case -385055469: goto L54;
                case 70476538: goto L4b;
                case 611554000: goto L40;
                default: goto L3e;
            }
        L3e:
            r3 = -1
            goto L74
        L40:
            java.lang.String r3 = "TrackingEvents"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L49
            goto L3e
        L49:
            r3 = 4
            goto L74
        L4b:
            java.lang.String r4 = "Icons"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L74
            goto L3e
        L54:
            java.lang.String r3 = "MediaFiles"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L5d
            goto L3e
        L5d:
            r3 = 2
            goto L74
        L5f:
            java.lang.String r3 = "Duration"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L68
            goto L3e
        L68:
            r3 = 1
            goto L74
        L6a:
            java.lang.String r3 = "VideoClicks"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L73
            goto L3e
        L73:
            r3 = 0
        L74:
            switch(r3) {
                case 0: goto La4;
                case 1: goto L9b;
                case 2: goto L95;
                case 3: goto L84;
                case 4: goto L7b;
                default: goto L77;
            }
        L77:
            com.bytedance.sdk.openadsdk.core.g.a.a.e.a(r8)
            goto L2
        L7b:
            com.bytedance.sdk.openadsdk.core.g.d r2 = r9.a()
            a(r8, r2)
            goto L2
        L84:
            com.bytedance.sdk.openadsdk.core.g.b r2 = a(r8)
            if (r2 == 0) goto L2
            com.bytedance.sdk.openadsdk.core.g.b r3 = r9.b()
            if (r3 != 0) goto L2
            r9.a(r2)
            goto L2
        L95:
            a(r8, r10, r11, r9)
            r1 = 1
            goto L2
        L9b:
            double r2 = b(r8)
            r9.a(r2)
            goto L2
        La4:
            a(r8, r9)
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.g.a.a.c.a(org.xmlpull.v1.XmlPullParser, com.bytedance.sdk.openadsdk.core.g.a, int, double):void");
    }

    private static String a(XmlPullParser xmlPullParser, int i2, double d2, com.bytedance.sdk.openadsdk.core.g.a aVar) throws IOException, XmlPullParserException {
        double d3 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String attributeValue = xmlPullParser.getAttributeValue(e.f6050g, "type");
                int b2 = e.b(xmlPullParser.getAttributeValue(e.f6050g, "width"));
                int b3 = e.b(xmlPullParser.getAttributeValue(e.f6050g, "height"));
                int b4 = e.b(xmlPullParser.getAttributeValue(e.f6050g, IjkMediaMeta.IJKM_KEY_BITRATE));
                String b5 = e.b(xmlPullParser, "MediaFile");
                if (b2 > 0 && b3 > 0 && com.bytedance.sdk.openadsdk.core.g.c.d.f6133a.contains(attributeValue) && !TextUtils.isEmpty(b5)) {
                    double a2 = com.bytedance.sdk.openadsdk.core.g.c.d.a(i2, d2, b2, b3, b4, attributeValue);
                    if (a2 > d3) {
                        str = b5;
                        i3 = b2;
                        d3 = a2;
                        i4 = b3;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            aVar.d(str);
            aVar.a(i3);
            aVar.b(i4);
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.sdk.openadsdk.core.g.b a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        com.bytedance.sdk.openadsdk.core.g.b bVar;
        ArrayList arrayList;
        a.EnumC0142a enumC0142a;
        com.bytedance.sdk.openadsdk.core.g.b bVar2 = null;
        while (true) {
            int i2 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("Icons")) {
                return bVar2;
            }
            xmlPullParser.next();
            int i3 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Icon")) {
                int b2 = e.b(xmlPullParser.getAttributeValue(e.f6050g, "width"));
                int b3 = e.b(xmlPullParser.getAttributeValue(e.f6050g, "height"));
                if (b2 <= 0 || b2 > 300 || b3 <= 0 || b3 > 300) {
                    bVar = bVar2;
                    e.a(xmlPullParser);
                } else {
                    int a2 = com.bytedance.sdk.openadsdk.core.g.b.a.a(xmlPullParser.getAttributeValue(e.f6050g, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET));
                    int a3 = com.bytedance.sdk.openadsdk.core.g.b.a.a(xmlPullParser.getAttributeValue(e.f6050g, IronSourceConstants.EVENTS_DURATION));
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    e.a aVar = null;
                    String str = null;
                    while (true) {
                        if (xmlPullParser.next() != i2 || !xmlPullParser.getName().equals("Icon")) {
                            ArrayList arrayList4 = arrayList3;
                            ArrayList arrayList5 = arrayList2;
                            if (xmlPullParser.getEventType() != i3) {
                                arrayList2 = arrayList5;
                                arrayList3 = arrayList4;
                                i2 = 3;
                            } else {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                com.bytedance.sdk.openadsdk.core.g.b bVar3 = bVar2;
                                switch (name) {
                                    case "IconViewTracking":
                                        arrayList = arrayList4;
                                        arrayList.add(new c.a(e.b(xmlPullParser, "IconViewTracking")).a());
                                        break;
                                    case "IFrameResource":
                                        if (aVar != null) {
                                            e.a(xmlPullParser);
                                        } else {
                                            aVar = new e.a(e.b(xmlPullParser, "IFrameResource"), a.EnumC0142a.NONE, a.b.IFRAME_RESOURCE);
                                        }
                                        arrayList = arrayList4;
                                        break;
                                    case "StaticResource":
                                        a.EnumC0142a enumC0142a2 = a.EnumC0142a.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(e.f6050g, "creativeType").toLowerCase();
                                        String b4 = (com.bytedance.sdk.openadsdk.core.g.c.a.f6116a.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.g.c.a.f6117b.contains(lowerCase)) ? e.b(xmlPullParser, "StaticResource") : null;
                                        if (com.bytedance.sdk.openadsdk.core.g.c.a.f6116a.contains(lowerCase)) {
                                            enumC0142a = a.EnumC0142a.IMAGE;
                                        } else {
                                            enumC0142a = a.EnumC0142a.JAVASCRIPT;
                                        }
                                        aVar = new e.a(b4, enumC0142a, a.b.STATIC_RESOURCE);
                                        arrayList = arrayList4;
                                        break;
                                    case "IconClicks":
                                        while (true) {
                                            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("IconClicks")) {
                                                arrayList = arrayList4;
                                                break;
                                            } else if (xmlPullParser.getEventType() == 2) {
                                                if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                    str = e.b(xmlPullParser, "IconClickThrough");
                                                } else if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                    arrayList5.add(new c.a(e.b(xmlPullParser, "IconClickTracking")).a());
                                                }
                                            }
                                        }
                                        break;
                                    case "HTMLResource":
                                        if (aVar != null && aVar.f6053c != a.b.IFRAME_RESOURCE) {
                                            e.a(xmlPullParser);
                                        } else {
                                            aVar = new e.a(e.b(xmlPullParser, "HTMLResource"), a.EnumC0142a.NONE, a.b.HTML_RESOURCE);
                                        }
                                        arrayList = arrayList4;
                                        break;
                                    default:
                                        e.a(xmlPullParser);
                                        arrayList = arrayList4;
                                        break;
                                }
                                arrayList3 = arrayList;
                                arrayList2 = arrayList5;
                                bVar2 = bVar3;
                                i2 = 3;
                                i3 = 2;
                            }
                        } else if (aVar != null && (bVar2 == null || TextUtils.isEmpty(bVar2.f()))) {
                            bVar2 = new com.bytedance.sdk.openadsdk.core.g.b(b2, b3, a2, a3, aVar.f6052b, aVar.f6053c, aVar.f6051a, arrayList2, arrayList3, str);
                            e.a(xmlPullParser, "Icons", 3);
                        }
                    }
                }
            } else {
                bVar = bVar2;
            }
            bVar2 = bVar;
        }
    }

    public static double b(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        if (e.b(xmlPullParser, "Duration").split(":").length != 3) {
            return 0.0d;
        }
        try {
            return (Integer.parseInt(r2[0].trim()) * 60 * 60) + (Integer.parseInt(r2[1].trim()) * 60) + Float.parseFloat(r2[2].trim());
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00af, code lost:
    
        if (r0.equals(com.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_UNMUTE) == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(org.xmlpull.v1.XmlPullParser r7, com.bytedance.sdk.openadsdk.core.g.d r8) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.g.a.a.c.a(org.xmlpull.v1.XmlPullParser, com.bytedance.sdk.openadsdk.core.g.d):void");
    }

    private static void a(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.g.a aVar) throws IOException, XmlPullParserException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (name.equals("ClickThrough")) {
                    aVar.c(e.b(xmlPullParser, "ClickThrough"));
                } else if (name.equals("ClickTracking")) {
                    aVar.a().g(e.a(xmlPullParser, "ClickTracking"));
                } else {
                    e.a(xmlPullParser);
                }
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.g.b.c> c(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        return e.a(xmlPullParser, "Tracking");
    }
}
