package com.applovin.exoplayer2.p039f;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p024c.C0946h;
import com.applovin.exoplayer2.p039f.C1209l;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1413u;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* renamed from: com.applovin.exoplayer2.f.i */
/* loaded from: classes.dex */
public final class C1206i {

    /* renamed from: Hr */
    public final String f3833Hr;

    /* renamed from: Hs */
    public final MediaCodecInfo.CodecCapabilities f3834Hs;

    /* renamed from: Ht */
    public final boolean f3835Ht;

    /* renamed from: Hu */
    public final boolean f3836Hu;

    /* renamed from: Hv */
    public final boolean f3837Hv;

    /* renamed from: Hw */
    public final boolean f3838Hw;

    /* renamed from: Hx */
    public final boolean f3839Hx;

    /* renamed from: Hy */
    private final boolean f3840Hy;

    /* renamed from: eg */
    public final String f3841eg;

    /* renamed from: hi */
    public final boolean f3842hi;
    public final String name;

    /* renamed from: a */
    public static C1206i m4619a(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new C1206i(str, str2, str3, codecCapabilities, z, z2, z3, (z4 || codecCapabilities == null || !m4620a(codecCapabilities) || m4613M(str)) ? false : true, codecCapabilities != null && m4623c(codecCapabilities), z5 || (codecCapabilities != null && m4625e(codecCapabilities)));
    }

    C1206i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.name = (String) C1383a.checkNotNull(str);
        this.f3841eg = str2;
        this.f3833Hr = str3;
        this.f3834Hs = codecCapabilities;
        this.f3837Hv = z;
        this.f3838Hw = z2;
        this.f3839Hx = z3;
        this.f3835Ht = z4;
        this.f3842hi = z5;
        this.f3836Hu = z6;
        this.f3840Hy = C1413u.m6014aX(str2);
    }

    public String toString() {
        return this.name;
    }

    /* renamed from: jV */
    public MediaCodecInfo.CodecProfileLevel[] m4633jV() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3834Hs;
        return (codecCapabilities == null || codecCapabilities.profileLevels == null) ? new MediaCodecInfo.CodecProfileLevel[0] : this.f3834Hs.profileLevels;
    }

    /* renamed from: l */
    public boolean m4635l(C1468v c1468v) throws C1209l.b {
        if (!m4636m(c1468v)) {
            return false;
        }
        if (this.f3840Hy) {
            if (c1468v.f5513dE <= 0 || c1468v.height <= 0) {
                return true;
            }
            if (C1392ai.acV >= 21) {
                return m4630a(c1468v.f5513dE, c1468v.height, c1468v.f5514dF);
            }
            boolean z = c1468v.f5513dE * c1468v.height <= C1209l.m4741kz();
            if (!z) {
                m4611K("legacyFrameSize, " + c1468v.f5513dE + "x" + c1468v.height);
            }
            return z;
        }
        if (C1392ai.acV >= 21) {
            if (c1468v.f5521dM != -1 && !m4631cS(c1468v.f5521dM)) {
                return false;
            }
            if (c1468v.f5520dL != -1 && !m4632cT(c1468v.f5520dL)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public boolean m4636m(C1468v c1468v) {
        String m6016aZ;
        if (c1468v.f5536dw == null || this.f3841eg == null || (m6016aZ = C1413u.m6016aZ(c1468v.f5536dw)) == null) {
            return true;
        }
        if (!this.f3841eg.equals(m6016aZ)) {
            m4611K("codec.mime " + c1468v.f5536dw + ", " + m6016aZ);
            return false;
        }
        Pair<Integer, Integer> m4742r = C1209l.m4742r(c1468v);
        if (m4742r == null) {
            return true;
        }
        int intValue = ((Integer) m4742r.first).intValue();
        int intValue2 = ((Integer) m4742r.second).intValue();
        if (!this.f3840Hy && intValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] m4633jV = m4633jV();
        if (C1392ai.acV <= 23 && MimeTypes.VIDEO_VP9.equals(this.f3841eg) && m4633jV.length == 0) {
            m4633jV = m4627g(this.f3834Hs);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m4633jV) {
            if (codecProfileLevel.profile == intValue && codecProfileLevel.level >= intValue2) {
                return true;
            }
        }
        m4611K("codec.profileLevel, " + c1468v.f5536dw + ", " + m6016aZ);
        return false;
    }

    /* renamed from: jW */
    public boolean m4634jW() {
        if (C1392ai.acV >= 29 && MimeTypes.VIDEO_VP9.equals(this.f3841eg)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m4633jV()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: n */
    public boolean m4637n(C1468v c1468v) {
        if (this.f3840Hy) {
            return this.f3835Ht;
        }
        Pair<Integer, Integer> m4742r = C1209l.m4742r(c1468v);
        return m4742r != null && ((Integer) m4742r.first).intValue() == 42;
    }

    /* renamed from: a */
    public C0946h m4629a(C1468v c1468v, C1468v c1468v2) {
        int i2 = !C1392ai.m5926r(c1468v.f5539dz, c1468v2.f5539dz) ? 8 : 0;
        if (this.f3840Hy) {
            if (c1468v.f5515dG != c1468v2.f5515dG) {
                i2 |= 1024;
            }
            if (!this.f3835Ht && (c1468v.f5513dE != c1468v2.f5513dE || c1468v.height != c1468v2.height)) {
                i2 |= 512;
            }
            if (!C1392ai.m5926r(c1468v.f5519dK, c1468v2.f5519dK)) {
                i2 |= 2048;
            }
            if (m4614N(this.name) && !c1468v.m6648a(c1468v2)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new C0946h(this.name, c1468v, c1468v2, c1468v.m6648a(c1468v2) ? 3 : 2, 0);
            }
        } else {
            if (c1468v.f5520dL != c1468v2.f5520dL) {
                i2 |= 4096;
            }
            if (c1468v.f5521dM != c1468v2.f5521dM) {
                i2 |= 8192;
            }
            if (c1468v.f5522dN != c1468v2.f5522dN) {
                i2 |= 16384;
            }
            if (i2 == 0 && MimeTypes.AUDIO_AAC.equals(this.f3841eg)) {
                Pair<Integer, Integer> m4742r = C1209l.m4742r(c1468v);
                Pair<Integer, Integer> m4742r2 = C1209l.m4742r(c1468v2);
                if (m4742r != null && m4742r2 != null) {
                    int intValue = ((Integer) m4742r.first).intValue();
                    int intValue2 = ((Integer) m4742r2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C0946h(this.name, c1468v, c1468v2, 3, 0);
                    }
                }
            }
            if (!c1468v.m6648a(c1468v2)) {
                i2 |= 32;
            }
            if (m4615O(this.f3841eg)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new C0946h(this.name, c1468v, c1468v2, 1, 0);
            }
        }
        return new C0946h(this.name, c1468v, c1468v2, 0, i2);
    }

    /* renamed from: a */
    public boolean m4630a(int i2, int i3, double d2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3834Hs;
        if (codecCapabilities == null) {
            m4611K("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m4611K("sizeAndRate.vCaps");
            return false;
        }
        if (m4621a(videoCapabilities, i2, i3, d2)) {
            return true;
        }
        if (i2 >= i3 || !m4616P(this.name) || !m4621a(videoCapabilities, i3, i2, d2)) {
            m4611K("sizeAndRate.support, " + i2 + "x" + i3 + "x" + d2);
            return false;
        }
        m4612L("sizeAndRate.rotated, " + i2 + "x" + i3 + "x" + d2);
        return true;
    }

    /* renamed from: D */
    public Point m4628D(int i2, int i3) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3834Hs;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m4618a(videoCapabilities, i2, i3);
    }

    /* renamed from: cS */
    public boolean m4631cS(int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3834Hs;
        if (codecCapabilities == null) {
            m4611K("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m4611K("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i2)) {
            return true;
        }
        m4611K("sampleRate.support, " + i2);
        return false;
    }

    /* renamed from: cT */
    public boolean m4632cT(int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3834Hs;
        if (codecCapabilities == null) {
            m4611K("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m4611K("channelCount.aCaps");
            return false;
        }
        if (m4617a(this.name, this.f3841eg, audioCapabilities.getMaxInputChannelCount()) >= i2) {
            return true;
        }
        m4611K("channelCount.support, " + i2);
        return false;
    }

    /* renamed from: K */
    private void m4611K(String str) {
        C1409q.m5999f(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "NoSupport [" + str + "] [" + this.name + ", " + this.f3841eg + "] [" + C1392ai.acZ + C7198a.i.f17669e);
    }

    /* renamed from: L */
    private void m4612L(String str) {
        C1409q.m5999f(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedSupport [" + str + "] [" + this.name + ", " + this.f3841eg + "] [" + C1392ai.acZ + C7198a.i.f17669e);
    }

    /* renamed from: a */
    private static int m4617a(String str, String str2, int i2) {
        int i3;
        if (i2 > 1 || ((C1392ai.acV >= 26 && i2 > 0) || MimeTypes.AUDIO_MPEG.equals(str2) || MimeTypes.AUDIO_AMR_NB.equals(str2) || MimeTypes.AUDIO_AMR_WB.equals(str2) || MimeTypes.AUDIO_AAC.equals(str2) || MimeTypes.AUDIO_VORBIS.equals(str2) || MimeTypes.AUDIO_OPUS.equals(str2) || MimeTypes.AUDIO_RAW.equals(str2) || MimeTypes.AUDIO_FLAC.equals(str2) || MimeTypes.AUDIO_ALAW.equals(str2) || MimeTypes.AUDIO_MLAW.equals(str2) || MimeTypes.AUDIO_MSGSM.equals(str2))) {
            return i2;
        }
        if (MimeTypes.AUDIO_AC3.equals(str2)) {
            i3 = 6;
        } else {
            i3 = MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
        }
        C1409q.m6001h(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + i2 + " to " + i3 + C7198a.i.f17669e);
        return i3;
    }

    /* renamed from: a */
    private static boolean m4620a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C1392ai.acV >= 19 && m4622b(codecCapabilities);
    }

    /* renamed from: b */
    private static boolean m4622b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: c */
    private static boolean m4623c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C1392ai.acV >= 21 && m4624d(codecCapabilities);
    }

    /* renamed from: d */
    private static boolean m4624d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: e */
    private static boolean m4625e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C1392ai.acV >= 21 && m4626f(codecCapabilities);
    }

    /* renamed from: f */
    private static boolean m4626f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* renamed from: a */
    private static boolean m4621a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d2) {
        Point m4618a = m4618a(videoCapabilities, i2, i3);
        int i4 = m4618a.x;
        int i5 = m4618a.y;
        if (d2 == -1.0d || d2 < 1.0d) {
            return videoCapabilities.isSizeSupported(i4, i5);
        }
        return videoCapabilities.areSizeAndRateSupported(i4, i5, Math.floor(d2));
    }

    /* renamed from: a */
    private static Point m4618a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C1392ai.m5845N(i2, widthAlignment) * widthAlignment, C1392ai.m5845N(i3, heightAlignment) * heightAlignment);
    }

    /* renamed from: g */
    private static MediaCodecInfo.CodecProfileLevel[] m4627g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int intValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
        int i2 = intValue >= 180000000 ? 1024 : intValue >= 120000000 ? 512 : intValue >= 60000000 ? 256 : intValue >= 30000000 ? 128 : intValue >= 18000000 ? 64 : intValue >= 12000000 ? 32 : intValue >= 7200000 ? 16 : intValue >= 3600000 ? 8 : intValue >= 1800000 ? 4 : intValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i2;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* renamed from: M */
    private static boolean m4613M(String str) {
        return C1392ai.acV <= 22 && ("ODROID-XU3".equals(C1392ai.acY) || "Nexus 10".equals(C1392ai.acY)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str));
    }

    /* renamed from: N */
    private static boolean m4614N(String str) {
        return C1392ai.acY.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* renamed from: O */
    private static boolean m4615O(String str) {
        return MimeTypes.AUDIO_OPUS.equals(str);
    }

    /* renamed from: P */
    private static final boolean m4616P(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(C1392ai.acW)) ? false : true;
    }
}
