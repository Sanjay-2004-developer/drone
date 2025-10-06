package com.applovin.exoplayer2.p028e.p032d;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p028e.p032d.C1099b;
import com.applovin.exoplayer2.p063l.C1393aj;
import com.applovin.exoplayer2.p063l.C1409q;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.applovin.exoplayer2.e.d.e */
/* loaded from: classes.dex */
final class C1102e {

    /* renamed from: wH */
    private static final String[] f2862wH = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: wI */
    private static final String[] f2863wI = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: wJ */
    private static final String[] f2864wJ = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* renamed from: E */
    public static C1099b m3932E(String str) throws IOException {
        try {
            return m3933F(str);
        } catch (C0891ai | NumberFormatException | XmlPullParserException unused) {
            C1409q.m6001h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* renamed from: F */
    private static C1099b m3933F(String str) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!C1393aj.m5929b(newPullParser, "x:xmpmeta")) {
            throw C0891ai.m2645c("Couldn't find xmp metadata", null);
        }
        AbstractC0992s<C1099b.a> m3514ga = AbstractC0992s.m3514ga();
        long j2 = C7963C.TIME_UNSET;
        do {
            newPullParser.next();
            if (C1393aj.m5929b(newPullParser, "rdf:Description")) {
                if (!m3935a(newPullParser)) {
                    return null;
                }
                j2 = m3936b(newPullParser);
                m3514ga = m3937c(newPullParser);
            } else if (C1393aj.m5929b(newPullParser, "Container:Directory")) {
                m3514ga = m3934a(newPullParser, "Container", "Item");
            } else if (C1393aj.m5929b(newPullParser, "GContainer:Directory")) {
                m3514ga = m3934a(newPullParser, "GContainer", "GContainerItem");
            }
        } while (!C1393aj.m5928a(newPullParser, "x:xmpmeta"));
        if (m3514ga.isEmpty()) {
            return null;
        }
        return new C1099b(j2, m3514ga);
    }

    /* renamed from: a */
    private static boolean m3935a(XmlPullParser xmlPullParser) {
        for (String str : f2862wH) {
            String m5930c = C1393aj.m5930c(xmlPullParser, str);
            if (m5930c != null) {
                return Integer.parseInt(m5930c) == 1;
            }
        }
        return false;
    }

    /* renamed from: b */
    private static long m3936b(XmlPullParser xmlPullParser) {
        for (String str : f2863wI) {
            String m5930c = C1393aj.m5930c(xmlPullParser, str);
            if (m5930c != null) {
                long parseLong = Long.parseLong(m5930c);
                return parseLong == -1 ? C7963C.TIME_UNSET : parseLong;
            }
        }
        return C7963C.TIME_UNSET;
    }

    /* renamed from: c */
    private static AbstractC0992s<C1099b.a> m3937c(XmlPullParser xmlPullParser) {
        for (String str : f2864wJ) {
            String m5930c = C1393aj.m5930c(xmlPullParser, str);
            if (m5930c != null) {
                return AbstractC0992s.m3516k(new C1099b.a("image/jpeg", "Primary", 0L, 0L), new C1099b.a(MimeTypes.VIDEO_MP4, "MotionPhoto", Long.parseLong(m5930c), 0L));
            }
        }
        return AbstractC0992s.m3514ga();
    }

    /* renamed from: a */
    private static AbstractC0992s<C1099b.a> m3934a(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC0992s.a m3515gc = AbstractC0992s.m3515gc();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (C1393aj.m5929b(xmlPullParser, str3)) {
                String m5930c = C1393aj.m5930c(xmlPullParser, str2 + ":Mime");
                String m5930c2 = C1393aj.m5930c(xmlPullParser, str2 + ":Semantic");
                String m5930c3 = C1393aj.m5930c(xmlPullParser, str2 + ":Length");
                String m5930c4 = C1393aj.m5930c(xmlPullParser, str2 + ":Padding");
                if (m5930c == null || m5930c2 == null) {
                    return AbstractC0992s.m3514ga();
                }
                m3515gc.mo3504t(new C1099b.a(m5930c, m5930c2, m5930c3 != null ? Long.parseLong(m5930c3) : 0L, m5930c4 != null ? Long.parseLong(m5930c4) : 0L));
            }
        } while (!C1393aj.m5928a(xmlPullParser, str4));
        return m3515gc.m3522gd();
    }
}
