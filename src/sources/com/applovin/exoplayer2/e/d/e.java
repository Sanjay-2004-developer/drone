package com.applovin.exoplayer2.e.d;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.e.d.b;
import com.applovin.exoplayer2.l.aj;
import com.applovin.exoplayer2.l.q;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes.dex */
final class e {
    private static final String[] wH = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    private static final String[] wI = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    private static final String[] wJ = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static b E(String str) throws IOException {
        try {
            return F(str);
        } catch (ai | NumberFormatException | XmlPullParserException unused) {
            q.h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static b F(String str) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!aj.b(newPullParser, "x:xmpmeta")) {
            throw ai.c("Couldn't find xmp metadata", null);
        }
        s<b.a> ga = s.ga();
        long j2 = C.TIME_UNSET;
        do {
            newPullParser.next();
            if (aj.b(newPullParser, "rdf:Description")) {
                if (!a(newPullParser)) {
                    return null;
                }
                j2 = b(newPullParser);
                ga = c(newPullParser);
            } else if (aj.b(newPullParser, "Container:Directory")) {
                ga = a(newPullParser, "Container", "Item");
            } else if (aj.b(newPullParser, "GContainer:Directory")) {
                ga = a(newPullParser, "GContainer", "GContainerItem");
            }
        } while (!aj.a(newPullParser, "x:xmpmeta"));
        if (ga.isEmpty()) {
            return null;
        }
        return new b(j2, ga);
    }

    private static boolean a(XmlPullParser xmlPullParser) {
        for (String str : wH) {
            String c2 = aj.c(xmlPullParser, str);
            if (c2 != null) {
                return Integer.parseInt(c2) == 1;
            }
        }
        return false;
    }

    private static long b(XmlPullParser xmlPullParser) {
        for (String str : wI) {
            String c2 = aj.c(xmlPullParser, str);
            if (c2 != null) {
                long parseLong = Long.parseLong(c2);
                return parseLong == -1 ? C.TIME_UNSET : parseLong;
            }
        }
        return C.TIME_UNSET;
    }

    private static s<b.a> c(XmlPullParser xmlPullParser) {
        for (String str : wJ) {
            String c2 = aj.c(xmlPullParser, str);
            if (c2 != null) {
                return s.k(new b.a("image/jpeg", "Primary", 0L, 0L), new b.a(MimeTypes.VIDEO_MP4, "MotionPhoto", Long.parseLong(c2), 0L));
            }
        }
        return s.ga();
    }

    private static s<b.a> a(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        s.a gc = s.gc();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (aj.b(xmlPullParser, str3)) {
                String c2 = aj.c(xmlPullParser, str2 + ":Mime");
                String c3 = aj.c(xmlPullParser, str2 + ":Semantic");
                String c4 = aj.c(xmlPullParser, str2 + ":Length");
                String c5 = aj.c(xmlPullParser, str2 + ":Padding");
                if (c2 == null || c3 == null) {
                    return s.ga();
                }
                gc.t(new b.a(c2, c3, c4 != null ? Long.parseLong(c4) : 0L, c5 != null ? Long.parseLong(c5) : 0L));
            }
        } while (!aj.a(xmlPullParser, str4));
        return gc.gd();
    }
}
