package com.applovin.exoplayer2.p063l;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.l.u */
/* loaded from: classes.dex */
public final class C1413u {
    private static final ArrayList<a> acl = new ArrayList<>();
    private static final Pattern acm = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* renamed from: com.applovin.exoplayer2.l.u$a */
    private static final class a {

        /* renamed from: V */
        public final int f5098V;
        public final String acn;

        /* renamed from: eg */
        public final String f5099eg;
    }

    /* renamed from: fv */
    public static String m6023fv(int i2) {
        if (i2 == 32) {
            return MimeTypes.VIDEO_MP4V;
        }
        if (i2 == 33) {
            return MimeTypes.VIDEO_H264;
        }
        if (i2 == 35) {
            return MimeTypes.VIDEO_H265;
        }
        if (i2 == 64) {
            return MimeTypes.AUDIO_AAC;
        }
        if (i2 == 163) {
            return MimeTypes.VIDEO_VC1;
        }
        if (i2 == 177) {
            return MimeTypes.VIDEO_VP9;
        }
        if (i2 == 165) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i2 == 166) {
            return MimeTypes.AUDIO_E_AC3;
        }
        switch (i2) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return MimeTypes.VIDEO_MPEG2;
            case 102:
            case 103:
            case 104:
                return MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return MimeTypes.AUDIO_MPEG;
            case 106:
                return MimeTypes.VIDEO_MPEG;
            default:
                switch (i2) {
                    case Opcodes.RET /* 169 */:
                    case Opcodes.IRETURN /* 172 */:
                        return MimeTypes.AUDIO_DTS;
                    case Opcodes.TABLESWITCH /* 170 */:
                    case Opcodes.LOOKUPSWITCH /* 171 */:
                        return MimeTypes.AUDIO_DTS_HD;
                    case Opcodes.LRETURN /* 173 */:
                        return MimeTypes.AUDIO_OPUS;
                    case Opcodes.FRETURN /* 174 */:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* renamed from: aW */
    public static boolean m6013aW(String str) {
        return "audio".equals(m6019bc(str));
    }

    /* renamed from: aX */
    public static boolean m6014aX(String str) {
        return "video".equals(m6019bc(str));
    }

    /* renamed from: aY */
    public static boolean m6015aY(String str) {
        return "text".equals(m6019bc(str)) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str);
    }

    /* renamed from: j */
    public static boolean m6024j(String str, String str2) {
        b m6022bf;
        int m6026pb;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
            case "audio/mp4a-latm":
                if (str2 != null && (m6022bf = m6022bf(str2)) != null && (m6026pb = m6022bf.m6026pb()) != 0 && m6026pb != 16) {
                }
                break;
        }
        return false;
    }

    /* renamed from: aZ */
    public static String m6016aZ(String str) {
        b m6022bf;
        String str2 = null;
        if (str == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(str.trim());
        if (lowerCase.startsWith("avc1") || lowerCase.startsWith("avc3")) {
            return MimeTypes.VIDEO_H264;
        }
        if (lowerCase.startsWith("hev1") || lowerCase.startsWith("hvc1")) {
            return MimeTypes.VIDEO_H265;
        }
        if (lowerCase.startsWith("dvav") || lowerCase.startsWith("dva1") || lowerCase.startsWith("dvhe") || lowerCase.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (lowerCase.startsWith("av01")) {
            return "video/av01";
        }
        if (lowerCase.startsWith("vp9") || lowerCase.startsWith("vp09")) {
            return MimeTypes.VIDEO_VP9;
        }
        if (lowerCase.startsWith("vp8") || lowerCase.startsWith("vp08")) {
            return MimeTypes.VIDEO_VP8;
        }
        if (!lowerCase.startsWith("mp4a")) {
            return lowerCase.startsWith("mha1") ? "audio/mha1" : lowerCase.startsWith("mhm1") ? "audio/mhm1" : (lowerCase.startsWith("ac-3") || lowerCase.startsWith("dac3")) ? MimeTypes.AUDIO_AC3 : (lowerCase.startsWith("ec-3") || lowerCase.startsWith("dec3")) ? MimeTypes.AUDIO_E_AC3 : lowerCase.startsWith("ec+3") ? MimeTypes.AUDIO_E_AC3_JOC : (lowerCase.startsWith("ac-4") || lowerCase.startsWith("dac4")) ? "audio/ac4" : lowerCase.startsWith("dtsc") ? MimeTypes.AUDIO_DTS : lowerCase.startsWith("dtse") ? MimeTypes.AUDIO_DTS_EXPRESS : (lowerCase.startsWith("dtsh") || lowerCase.startsWith("dtsl")) ? MimeTypes.AUDIO_DTS_HD : lowerCase.startsWith("dtsx") ? "audio/vnd.dts.uhd;profile=p2" : lowerCase.startsWith("opus") ? MimeTypes.AUDIO_OPUS : lowerCase.startsWith("vorbis") ? MimeTypes.AUDIO_VORBIS : lowerCase.startsWith("flac") ? MimeTypes.AUDIO_FLAC : lowerCase.startsWith("stpp") ? MimeTypes.APPLICATION_TTML : lowerCase.startsWith("wvtt") ? MimeTypes.TEXT_VTT : lowerCase.contains("cea708") ? MimeTypes.APPLICATION_CEA708 : (lowerCase.contains("eia608") || lowerCase.contains("cea608")) ? MimeTypes.APPLICATION_CEA608 : m6020bd(lowerCase);
        }
        if (lowerCase.startsWith("mp4a.") && (m6022bf = m6022bf(lowerCase)) != null) {
            str2 = m6023fv(m6022bf.aco);
        }
        return str2 == null ? MimeTypes.AUDIO_AAC : str2;
    }

    /* renamed from: ba */
    public static int m6017ba(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m6013aW(str)) {
            return 1;
        }
        if (m6014aX(str)) {
            return 2;
        }
        if (m6015aY(str)) {
            return 3;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        return m6021be(str);
    }

    /* renamed from: k */
    public static int m6025k(String str, String str2) {
        b m6022bf;
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (m6022bf = m6022bf(str2)) == null) {
                    return 0;
                }
                return m6022bf.m6026pb();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    /* renamed from: bb */
    public static String m6018bb(String str) {
        str.hashCode();
        switch (str) {
            case "audio/x-flac":
                return MimeTypes.AUDIO_FLAC;
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mp3":
                return MimeTypes.AUDIO_MPEG;
            default:
                return str;
        }
    }

    /* renamed from: bc */
    private static String m6019bc(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    /* renamed from: bd */
    private static String m6020bd(String str) {
        int size = acl.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = acl.get(i2);
            if (str.startsWith(aVar.acn)) {
                return aVar.f5099eg;
            }
        }
        return null;
    }

    /* renamed from: be */
    private static int m6021be(String str) {
        int size = acl.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = acl.get(i2);
            if (str.equals(aVar.f5099eg)) {
                return aVar.f5098V;
            }
        }
        return -1;
    }

    /* renamed from: bf */
    static b m6022bf(String str) {
        Matcher matcher = acm.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) C1383a.checkNotNull(matcher.group(1));
        String group = matcher.group(2);
        try {
            return new b(Integer.parseInt(str2, 16), group != null ? Integer.parseInt(group) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: com.applovin.exoplayer2.l.u$b */
    static final class b {
        public final int aco;
        public final int acp;

        public b(int i2, int i3) {
            this.aco = i2;
            this.acp = i3;
        }

        /* renamed from: pb */
        public int m6026pb() {
            int i2 = this.acp;
            if (i2 == 2) {
                return 10;
            }
            if (i2 == 5) {
                return 11;
            }
            if (i2 == 29) {
                return 12;
            }
            if (i2 == 42) {
                return 16;
            }
            if (i2 != 22) {
                return i2 != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }
}
