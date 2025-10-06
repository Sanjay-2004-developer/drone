package com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.core.p246g.C2906b;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a.C2904e;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2907a;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import com.bytedance.sdk.openadsdk.core.p246g.p250c.C2911a;
import com.bytedance.sdk.openadsdk.core.p246g.p250c.C2914d;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: LinearParser.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.a.a.c */
/* loaded from: classes2.dex */
public class C2902c {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0051, code lost:
    
        if (r2.equals("Icons") == false) goto L18;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m15716a(org.xmlpull.v1.XmlPullParser r8, com.bytedance.sdk.openadsdk.core.p246g.C2898a r9, int r10, double r11) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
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
            java.lang.String r2 = r9.m15699g()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L2e
            com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a.C2904e.m15725a(r8)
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
            com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a.C2904e.m15725a(r8)
            goto L2
        L7b:
            com.bytedance.sdk.openadsdk.core.g.d r2 = r9.m15680a()
            m15717a(r8, r2)
            goto L2
        L84:
            com.bytedance.sdk.openadsdk.core.g.b r2 = m15713a(r8)
            if (r2 == 0) goto L2
            com.bytedance.sdk.openadsdk.core.g.b r3 = r9.m15688b()
            if (r3 != 0) goto L2
            r9.m15683a(r2)
            goto L2
        L95:
            m15714a(r8, r10, r11, r9)
            r1 = 1
            goto L2
        L9b:
            double r2 = m15718b(r8)
            r9.m15681a(r2)
            goto L2
        La4:
            m15715a(r8, r9)
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a.C2902c.m15716a(org.xmlpull.v1.XmlPullParser, com.bytedance.sdk.openadsdk.core.g.a, int, double):void");
    }

    /* renamed from: a */
    private static String m15714a(XmlPullParser xmlPullParser, int i2, double d2, C2898a c2898a) throws IOException, XmlPullParserException {
        double d3 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String attributeValue = xmlPullParser.getAttributeValue(C2904e.f11004g, "type");
                int m15727b = C2904e.m15727b(xmlPullParser.getAttributeValue(C2904e.f11004g, "width"));
                int m15727b2 = C2904e.m15727b(xmlPullParser.getAttributeValue(C2904e.f11004g, "height"));
                int m15727b3 = C2904e.m15727b(xmlPullParser.getAttributeValue(C2904e.f11004g, IjkMediaMeta.IJKM_KEY_BITRATE));
                String m15729b = C2904e.m15729b(xmlPullParser, "MediaFile");
                if (m15727b > 0 && m15727b2 > 0 && C2914d.f11087a.contains(attributeValue) && !TextUtils.isEmpty(m15729b)) {
                    double m15792a = C2914d.m15792a(i2, d2, m15727b, m15727b2, m15727b3, attributeValue);
                    if (m15792a > d3) {
                        str = m15729b;
                        i3 = m15727b;
                        d3 = m15792a;
                        i4 = m15727b2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            c2898a.m15694d(str);
            c2898a.m15682a(i3);
            c2898a.m15689b(i4);
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static C2906b m15713a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        C2906b c2906b;
        ArrayList arrayList;
        C2911a.a aVar;
        C2906b c2906b2 = null;
        while (true) {
            int i2 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("Icons")) {
                return c2906b2;
            }
            xmlPullParser.next();
            int i3 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Icon")) {
                int m15727b = C2904e.m15727b(xmlPullParser.getAttributeValue(C2904e.f11004g, "width"));
                int m15727b2 = C2904e.m15727b(xmlPullParser.getAttributeValue(C2904e.f11004g, "height"));
                if (m15727b <= 0 || m15727b > 300 || m15727b2 <= 0 || m15727b2 > 300) {
                    c2906b = c2906b2;
                    C2904e.m15725a(xmlPullParser);
                } else {
                    int m15741a = C2907a.m15741a(xmlPullParser.getAttributeValue(C2904e.f11004g, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET));
                    int m15741a2 = C2907a.m15741a(xmlPullParser.getAttributeValue(C2904e.f11004g, IronSourceConstants.EVENTS_DURATION));
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    C2904e.a aVar2 = null;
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
                                C2906b c2906b3 = c2906b2;
                                switch (name) {
                                    case "IconViewTracking":
                                        arrayList = arrayList4;
                                        arrayList.add(new C2909c.a(C2904e.m15729b(xmlPullParser, "IconViewTracking")).m15770a());
                                        break;
                                    case "IFrameResource":
                                        if (aVar2 != null) {
                                            C2904e.m15725a(xmlPullParser);
                                        } else {
                                            aVar2 = new C2904e.a(C2904e.m15729b(xmlPullParser, "IFrameResource"), C2911a.a.NONE, C2911a.b.IFRAME_RESOURCE);
                                        }
                                        arrayList = arrayList4;
                                        break;
                                    case "StaticResource":
                                        C2911a.a aVar3 = C2911a.a.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(C2904e.f11004g, "creativeType").toLowerCase();
                                        String m15729b = (C2911a.f11070a.contains(lowerCase) || C2911a.f11071b.contains(lowerCase)) ? C2904e.m15729b(xmlPullParser, "StaticResource") : null;
                                        if (C2911a.f11070a.contains(lowerCase)) {
                                            aVar = C2911a.a.IMAGE;
                                        } else {
                                            aVar = C2911a.a.JAVASCRIPT;
                                        }
                                        aVar2 = new C2904e.a(m15729b, aVar, C2911a.b.STATIC_RESOURCE);
                                        arrayList = arrayList4;
                                        break;
                                    case "IconClicks":
                                        while (true) {
                                            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("IconClicks")) {
                                                arrayList = arrayList4;
                                                break;
                                            } else if (xmlPullParser.getEventType() == 2) {
                                                if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                    str = C2904e.m15729b(xmlPullParser, "IconClickThrough");
                                                } else if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                    arrayList5.add(new C2909c.a(C2904e.m15729b(xmlPullParser, "IconClickTracking")).m15770a());
                                                }
                                            }
                                        }
                                        break;
                                    case "HTMLResource":
                                        if (aVar2 != null && aVar2.f11007c != C2911a.b.IFRAME_RESOURCE) {
                                            C2904e.m15725a(xmlPullParser);
                                        } else {
                                            aVar2 = new C2904e.a(C2904e.m15729b(xmlPullParser, "HTMLResource"), C2911a.a.NONE, C2911a.b.HTML_RESOURCE);
                                        }
                                        arrayList = arrayList4;
                                        break;
                                    default:
                                        C2904e.m15725a(xmlPullParser);
                                        arrayList = arrayList4;
                                        break;
                                }
                                arrayList3 = arrayList;
                                arrayList2 = arrayList5;
                                c2906b2 = c2906b3;
                                i2 = 3;
                                i3 = 2;
                            }
                        } else if (aVar2 != null && (c2906b2 == null || TextUtils.isEmpty(c2906b2.m15782f()))) {
                            c2906b2 = new C2906b(m15727b, m15727b2, m15741a, m15741a2, aVar2.f11006b, aVar2.f11007c, aVar2.f11005a, arrayList2, arrayList3, str);
                            C2904e.m15726a(xmlPullParser, "Icons", 3);
                        }
                    }
                }
            } else {
                c2906b = c2906b2;
            }
            c2906b2 = c2906b;
        }
    }

    /* renamed from: b */
    public static double m15718b(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        if (C2904e.m15729b(xmlPullParser, "Duration").split(":").length != 3) {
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m15717a(org.xmlpull.v1.XmlPullParser r7, com.bytedance.sdk.openadsdk.core.p246g.C2915d r8) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a.C2902c.m15717a(org.xmlpull.v1.XmlPullParser, com.bytedance.sdk.openadsdk.core.g.d):void");
    }

    /* renamed from: a */
    private static void m15715a(XmlPullParser xmlPullParser, C2898a c2898a) throws IOException, XmlPullParserException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (name.equals("ClickThrough")) {
                    c2898a.m15692c(C2904e.m15729b(xmlPullParser, "ClickThrough"));
                } else if (name.equals("ClickTracking")) {
                    c2898a.m15680a().m15823g(C2904e.m15723a(xmlPullParser, "ClickTracking"));
                } else {
                    C2904e.m15725a(xmlPullParser);
                }
            }
        }
    }

    /* renamed from: c */
    private static List<C2909c> m15719c(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        return C2904e.m15723a(xmlPullParser, "Tracking");
    }
}
