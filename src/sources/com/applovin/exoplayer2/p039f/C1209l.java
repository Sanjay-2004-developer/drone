package com.applovin.exoplayer2.p039f;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.p039f.C1209l;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1413u;
import com.applovin.exoplayer2.p064m.C1430b;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.applovin.exoplayer2.f.l */
/* loaded from: classes.dex */
public final class C1209l {

    /* renamed from: IS */
    private static final Pattern f3923IS = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: IT */
    private static final HashMap<a, List<C1206i>> f3924IT = new HashMap<>();

    /* renamed from: IU */
    private static int f3925IU = -1;

    /* renamed from: com.applovin.exoplayer2.f.l$c */
    private interface c {
        /* renamed from: a */
        boolean mo4743a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: b */
        boolean mo4744b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: dd */
        MediaCodecInfo mo4745dd(int i2);

        /* renamed from: kA */
        int mo4746kA();

        /* renamed from: kB */
        boolean mo4747kB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.f.l$f */
    interface f<T> {
        int getScore(T t);
    }

    /* renamed from: cW */
    private static int m4725cW(int i2) {
        if (i2 == 1 || i2 == 2) {
            return 25344;
        }
        switch (i2) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    /* renamed from: cX */
    private static int m4726cX(int i2) {
        if (i2 == 66) {
            return 1;
        }
        if (i2 == 77) {
            return 2;
        }
        if (i2 == 88) {
            return 4;
        }
        if (i2 == 100) {
            return 8;
        }
        if (i2 == 110) {
            return 16;
        }
        if (i2 != 122) {
            return i2 != 244 ? -1 : 64;
        }
        return 32;
    }

    /* renamed from: cY */
    private static int m4727cY(int i2) {
        switch (i2) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i2) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i2) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i2) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i2) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* renamed from: cZ */
    private static int m4728cZ(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return i2 != 3 ? -1 : 8;
        }
        return 4;
    }

    /* renamed from: da */
    private static int m4732da(int i2) {
        if (i2 == 10) {
            return 1;
        }
        if (i2 == 11) {
            return 2;
        }
        if (i2 == 20) {
            return 4;
        }
        if (i2 == 21) {
            return 8;
        }
        if (i2 == 30) {
            return 16;
        }
        if (i2 == 31) {
            return 32;
        }
        if (i2 == 40) {
            return 64;
        }
        if (i2 == 41) {
            return 128;
        }
        if (i2 == 50) {
            return 256;
        }
        if (i2 == 51) {
            return 512;
        }
        switch (i2) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    /* renamed from: db */
    private static int m4733db(int i2) {
        switch (i2) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    /* renamed from: dc */
    private static int m4734dc(int i2) {
        int i3 = 17;
        if (i2 != 17) {
            i3 = 20;
            if (i2 != 20) {
                i3 = 23;
                if (i2 != 23) {
                    i3 = 29;
                    if (i2 != 29) {
                        i3 = 39;
                        if (i2 != 39) {
                            i3 = 42;
                            if (i2 != 42) {
                                switch (i2) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i3;
    }

    /* renamed from: com.applovin.exoplayer2.f.l$b */
    public static class b extends Exception {
        private b(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* renamed from: ky */
    public static C1206i m4740ky() throws b {
        return m4712a(MimeTypes.AUDIO_RAW, false, false);
    }

    /* renamed from: a */
    public static C1206i m4712a(String str, boolean z, boolean z2) throws b {
        List<C1206i> decoderInfos = getDecoderInfos(str, z, z2);
        if (decoderInfos.isEmpty()) {
            return null;
        }
        return decoderInfos.get(0);
    }

    public static synchronized List<C1206i> getDecoderInfos(String str, boolean z, boolean z2) throws b {
        c dVar;
        synchronized (C1209l.class) {
            a aVar = new a(str, z, z2);
            HashMap<a, List<C1206i>> hashMap = f3924IT;
            List<C1206i> list = hashMap.get(aVar);
            if (list != null) {
                return list;
            }
            if (C1392ai.acV >= 21) {
                dVar = new e(z, z2);
            } else {
                dVar = new d();
            }
            ArrayList<C1206i> m4714a = m4714a(aVar, dVar);
            if (z && m4714a.isEmpty() && 21 <= C1392ai.acV && C1392ai.acV <= 23) {
                m4714a = m4714a(aVar, new d());
                if (!m4714a.isEmpty()) {
                    C1409q.m6001h("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + m4714a.get(0).name);
                }
            }
            m4716a(str, m4714a);
            List<C1206i> unmodifiableList = Collections.unmodifiableList(m4714a);
            hashMap.put(aVar, unmodifiableList);
            return unmodifiableList;
        }
    }

    /* renamed from: a */
    public static List<C1206i> m4715a(List<C1206i> list, final C1468v c1468v) {
        ArrayList arrayList = new ArrayList(list);
        m4717a(arrayList, new f() { // from class: com.applovin.exoplayer2.f.l$$ExternalSyntheticLambda3
            @Override // com.applovin.exoplayer2.p039f.C1209l.f
            public final int getScore(Object obj) {
                int m4709a;
                m4709a = C1209l.m4709a(C1468v.this, (C1206i) obj);
                return m4709a;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ int m4709a(C1468v c1468v, C1206i c1206i) {
        try {
            return c1206i.m4635l(c1468v) ? 1 : 0;
        } catch (b unused) {
            return -1;
        }
    }

    /* renamed from: kz */
    public static int m4741kz() throws b {
        if (f3925IU == -1) {
            int i2 = 0;
            C1206i m4712a = m4712a(MimeTypes.VIDEO_H264, false, false);
            if (m4712a != null) {
                MediaCodecInfo.CodecProfileLevel[] m4633jV = m4712a.m4633jV();
                int length = m4633jV.length;
                int i3 = 0;
                while (i2 < length) {
                    i3 = Math.max(m4725cW(m4633jV[i2].level), i3);
                    i2++;
                }
                i2 = Math.max(i3, C1392ai.acV >= 21 ? 345600 : 172800);
            }
            f3925IU = i2;
        }
        return f3925IU;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0077, code lost:
    
        if (r3.equals("av01") == false) goto L11;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> m4742r(com.applovin.exoplayer2.C1468v r6) {
        /*
            java.lang.String r0 = r6.f5536dw
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r0 = r6.f5536dw
            java.lang.String r2 = "\\."
            java.lang.String[] r0 = r0.split(r2)
            java.lang.String r2 = "video/dolby-vision"
            java.lang.String r3 = r6.f5539dz
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L1f
            java.lang.String r6 = r6.f5536dw
            android.util.Pair r6 = m4710a(r6, r0)
            return r6
        L1f:
            r2 = 0
            r3 = r0[r2]
            r3.hashCode()
            int r4 = r3.hashCode()
            r5 = -1
            switch(r4) {
                case 3004662: goto L71;
                case 3006243: goto L66;
                case 3006244: goto L5b;
                case 3199032: goto L50;
                case 3214780: goto L45;
                case 3356560: goto L3a;
                case 3624515: goto L2f;
                default: goto L2d;
            }
        L2d:
            r2 = -1
            goto L7a
        L2f:
            java.lang.String r2 = "vp09"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L38
            goto L2d
        L38:
            r2 = 6
            goto L7a
        L3a:
            java.lang.String r2 = "mp4a"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L43
            goto L2d
        L43:
            r2 = 5
            goto L7a
        L45:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L4e
            goto L2d
        L4e:
            r2 = 4
            goto L7a
        L50:
            java.lang.String r2 = "hev1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L59
            goto L2d
        L59:
            r2 = 3
            goto L7a
        L5b:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L64
            goto L2d
        L64:
            r2 = 2
            goto L7a
        L66:
            java.lang.String r2 = "avc1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L6f
            goto L2d
        L6f:
            r2 = 1
            goto L7a
        L71:
            java.lang.String r4 = "av01"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L7a
            goto L2d
        L7a:
            switch(r2) {
                case 0: goto L9a;
                case 1: goto L93;
                case 2: goto L93;
                case 3: goto L8c;
                case 4: goto L8c;
                case 5: goto L85;
                case 6: goto L7e;
                default: goto L7d;
            }
        L7d:
            return r1
        L7e:
            java.lang.String r6 = r6.f5536dw
            android.util.Pair r6 = m4730d(r6, r0)
            return r6
        L85:
            java.lang.String r6 = r6.f5536dw
            android.util.Pair r6 = m4735e(r6, r0)
            return r6
        L8c:
            java.lang.String r6 = r6.f5536dw
            android.util.Pair r6 = m4720b(r6, r0)
            return r6
        L93:
            java.lang.String r6 = r6.f5536dw
            android.util.Pair r6 = m4723c(r6, r0)
            return r6
        L9a:
            java.lang.String r1 = r6.f5536dw
            com.applovin.exoplayer2.m.b r6 = r6.f5519dK
            android.util.Pair r6 = m4711a(r1, r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p039f.C1209l.m4742r(com.applovin.exoplayer2.v):android.util.Pair");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:30|(4:(2:74|75)|55|(9:58|59|60|61|62|63|64|66|67)|9)|34|35|36|38|9) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a9, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0083, code lost:
    
        if (r1.f3926Hu == false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0105 A[Catch: Exception -> 0x0153, TRY_ENTER, TryCatch #5 {Exception -> 0x0153, blocks: (B:3:0x0008, B:5:0x001b, B:9:0x0124, B:10:0x002d, B:13:0x0038, B:41:0x00fd, B:44:0x0105, B:46:0x010b, B:49:0x012e, B:50:0x0151), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012e A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.ArrayList<com.applovin.exoplayer2.p039f.C1206i> m4714a(com.applovin.exoplayer2.p039f.C1209l.a r24, com.applovin.exoplayer2.p039f.C1209l.c r25) throws com.applovin.exoplayer2.p039f.C1209l.b {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p039f.C1209l.m4714a(com.applovin.exoplayer2.f.l$a, com.applovin.exoplayer2.f.l$c):java.util.ArrayList");
    }

    /* renamed from: a */
    private static String m4713a(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals(MimeTypes.AUDIO_ALAC) && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals(MimeTypes.AUDIO_FLAC) && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m4719a(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        if (C1392ai.acV < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (C1392ai.acV < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str) && ("a70".equals(C1392ai.acW) || ("Xiaomi".equals(C1392ai.acX) && C1392ai.acW.startsWith("HM")))) {
            return false;
        }
        if (C1392ai.acV == 16 && "OMX.qcom.audio.decoder.mp3".equals(str) && ("dlxu".equals(C1392ai.acW) || "protou".equals(C1392ai.acW) || "ville".equals(C1392ai.acW) || "villeplus".equals(C1392ai.acW) || "villec2".equals(C1392ai.acW) || C1392ai.acW.startsWith("gee") || "C6602".equals(C1392ai.acW) || "C6603".equals(C1392ai.acW) || "C6606".equals(C1392ai.acW) || "C6616".equals(C1392ai.acW) || "L36h".equals(C1392ai.acW) || "SO-02E".equals(C1392ai.acW))) {
            return false;
        }
        if (C1392ai.acV == 16 && "OMX.qcom.audio.decoder.aac".equals(str) && ("C1504".equals(C1392ai.acW) || "C1505".equals(C1392ai.acW) || "C1604".equals(C1392ai.acW) || "C1605".equals(C1392ai.acW))) {
            return false;
        }
        if (C1392ai.acV < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C1392ai.acX) && (C1392ai.acW.startsWith("zeroflte") || C1392ai.acW.startsWith("zerolte") || C1392ai.acW.startsWith("zenlte") || "SC-05G".equals(C1392ai.acW) || "marinelteatt".equals(C1392ai.acW) || "404SC".equals(C1392ai.acW) || "SC-04G".equals(C1392ai.acW) || "SCV31".equals(C1392ai.acW)))) {
            return false;
        }
        if (C1392ai.acV <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C1392ai.acX) && (C1392ai.acW.startsWith("d2") || C1392ai.acW.startsWith("serrano") || C1392ai.acW.startsWith("jflte") || C1392ai.acW.startsWith("santos") || C1392ai.acW.startsWith("t0"))) {
            return false;
        }
        if (C1392ai.acV <= 19 && C1392ai.acW.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (MimeTypes.AUDIO_E_AC3_JOC.equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* renamed from: a */
    private static void m4716a(String str, List<C1206i> list) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (C1392ai.acV < 26 && C1392ai.acW.equals("R9") && list.size() == 1 && list.get(0).name.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(C1206i.m4619a("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false, false));
            }
            m4717a(list, new f() { // from class: com.applovin.exoplayer2.f.l$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.p039f.C1209l.f
                public final int getScore(Object obj) {
                    int m4729d;
                    m4729d = C1209l.m4729d((C1206i) obj);
                    return m4729d;
                }
            });
        }
        if (C1392ai.acV < 21 && list.size() > 1) {
            String str2 = list.get(0).name;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m4717a(list, new f() { // from class: com.applovin.exoplayer2.f.l$$ExternalSyntheticLambda1
                    @Override // com.applovin.exoplayer2.p039f.C1209l.f
                    public final int getScore(Object obj) {
                        int m4722c;
                        m4722c = C1209l.m4722c((C1206i) obj);
                        return m4722c;
                    }
                });
            }
        }
        if (C1392ai.acV >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).name)) {
            return;
        }
        list.add(list.remove(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ int m4729d(C1206i c1206i) {
        String str = c1206i.name;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (C1392ai.acV >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ int m4722c(C1206i c1206i) {
        return c1206i.name.startsWith("OMX.google") ? 1 : 0;
    }

    /* renamed from: a */
    private static boolean m4718a(MediaCodecInfo mediaCodecInfo) {
        return C1392ai.acV >= 29 && m4721b(mediaCodecInfo);
    }

    /* renamed from: b */
    private static boolean m4721b(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* renamed from: c */
    private static boolean m4724c(MediaCodecInfo mediaCodecInfo) {
        if (C1392ai.acV >= 29) {
            return m4731d(mediaCodecInfo);
        }
        return !m4736e(mediaCodecInfo);
    }

    /* renamed from: d */
    private static boolean m4731d(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* renamed from: e */
    private static boolean m4736e(MediaCodecInfo mediaCodecInfo) {
        if (C1392ai.acV >= 29) {
            return m4737f(mediaCodecInfo);
        }
        String lowerCase = Ascii.toLowerCase(mediaCodecInfo.getName());
        if (lowerCase.startsWith("arc.")) {
            return false;
        }
        return lowerCase.startsWith("omx.google.") || lowerCase.startsWith("omx.ffmpeg.") || (lowerCase.startsWith("omx.sec.") && lowerCase.contains(".sw.")) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.") || !(lowerCase.startsWith("omx.") || lowerCase.startsWith("c2."));
    }

    /* renamed from: f */
    private static boolean m4737f(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* renamed from: g */
    private static boolean m4738g(MediaCodecInfo mediaCodecInfo) {
        if (C1392ai.acV >= 29) {
            return m4739h(mediaCodecInfo);
        }
        String lowerCase = Ascii.toLowerCase(mediaCodecInfo.getName());
        return (lowerCase.startsWith("omx.google.") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.")) ? false : true;
    }

    /* renamed from: h */
    private static boolean m4739h(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* renamed from: a */
    private static Pair<Integer, Integer> m4710a(String str, String[] strArr) {
        if (strArr.length < 3) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f3923IS.matcher(strArr[1]);
        if (!matcher.matches()) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String group = matcher.group(1);
        Integer m4706X = m4706X(group);
        if (m4706X == null) {
            C1409q.m6001h("MediaCodecUtil", "Unknown Dolby Vision profile string: " + group);
            return null;
        }
        String str2 = strArr[2];
        Integer m4707Y = m4707Y(str2);
        if (m4707Y == null) {
            C1409q.m6001h("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
            return null;
        }
        return new Pair<>(m4706X, m4707Y);
    }

    /* renamed from: b */
    private static Pair<Integer, Integer> m4720b(String str, String[] strArr) {
        if (strArr.length < 4) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i2 = 1;
        Matcher matcher = f3923IS.matcher(strArr[1]);
        if (!matcher.matches()) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String group = matcher.group(1);
        if (!"1".equals(group)) {
            if (!"2".equals(group)) {
                C1409q.m6001h("MediaCodecUtil", "Unknown HEVC profile string: " + group);
                return null;
            }
            i2 = 2;
        }
        String str2 = strArr[3];
        Integer m4705W = m4705W(str2);
        if (m4705W == null) {
            C1409q.m6001h("MediaCodecUtil", "Unknown HEVC level string: " + str2);
            return null;
        }
        return new Pair<>(Integer.valueOf(i2), m4705W);
    }

    /* renamed from: c */
    private static Pair<Integer, Integer> m4723c(String str, String[] strArr) {
        int parseInt;
        int i2;
        if (strArr.length < 2) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i2 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                parseInt = Integer.parseInt(strArr[1].substring(4), 16);
            } else if (strArr.length >= 3) {
                int parseInt2 = Integer.parseInt(strArr[1]);
                parseInt = Integer.parseInt(strArr[2]);
                i2 = parseInt2;
            } else {
                C1409q.m6001h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                return null;
            }
            int m4726cX = m4726cX(i2);
            if (m4726cX == -1) {
                C1409q.m6001h("MediaCodecUtil", "Unknown AVC profile: " + i2);
                return null;
            }
            int m4727cY = m4727cY(parseInt);
            if (m4727cY == -1) {
                C1409q.m6001h("MediaCodecUtil", "Unknown AVC level: " + parseInt);
                return null;
            }
            return new Pair<>(Integer.valueOf(m4726cX), Integer.valueOf(m4727cY));
        } catch (NumberFormatException unused) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* renamed from: d */
    private static Pair<Integer, Integer> m4730d(String str, String[] strArr) {
        if (strArr.length < 3) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int parseInt = Integer.parseInt(strArr[1]);
            int parseInt2 = Integer.parseInt(strArr[2]);
            int m4728cZ = m4728cZ(parseInt);
            if (m4728cZ == -1) {
                C1409q.m6001h("MediaCodecUtil", "Unknown VP9 profile: " + parseInt);
                return null;
            }
            int m4732da = m4732da(parseInt2);
            if (m4732da == -1) {
                C1409q.m6001h("MediaCodecUtil", "Unknown VP9 level: " + parseInt2);
                return null;
            }
            return new Pair<>(Integer.valueOf(m4728cZ), Integer.valueOf(m4732da));
        } catch (NumberFormatException unused) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* renamed from: a */
    private static Pair<Integer, Integer> m4711a(String str, String[] strArr, C1430b c1430b) {
        if (strArr.length < 4) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i2 = 1;
        try {
            int parseInt = Integer.parseInt(strArr[1]);
            int parseInt2 = Integer.parseInt(strArr[2].substring(0, 2));
            int parseInt3 = Integer.parseInt(strArr[3]);
            if (parseInt != 0) {
                C1409q.m6001h("MediaCodecUtil", "Unknown AV1 profile: " + parseInt);
                return null;
            }
            if (parseInt3 != 8 && parseInt3 != 10) {
                C1409q.m6001h("MediaCodecUtil", "Unknown AV1 bit depth: " + parseInt3);
                return null;
            }
            if (parseInt3 != 8) {
                i2 = (c1430b == null || !(c1430b.adl != null || c1430b.f5131yk == 7 || c1430b.f5131yk == 6)) ? 2 : 4096;
            }
            int m4733db = m4733db(parseInt2);
            if (m4733db == -1) {
                C1409q.m6001h("MediaCodecUtil", "Unknown AV1 level: " + parseInt2);
                return null;
            }
            return new Pair<>(Integer.valueOf(i2), Integer.valueOf(m4733db));
        } catch (NumberFormatException unused) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    /* renamed from: e */
    private static Pair<Integer, Integer> m4735e(String str, String[] strArr) {
        int m4734dc;
        if (strArr.length != 3) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if (MimeTypes.AUDIO_AAC.equals(C1413u.m6023fv(Integer.parseInt(strArr[1], 16))) && (m4734dc = m4734dc(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(m4734dc), 0);
            }
        } catch (NumberFormatException unused) {
            C1409q.m6001h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ int m4708a(f fVar, Object obj, Object obj2) {
        return fVar.getScore(obj2) - fVar.getScore(obj);
    }

    /* renamed from: a */
    private static <T> void m4717a(List<T> list, final f<T> fVar) {
        Collections.sort(list, new Comparator() { // from class: com.applovin.exoplayer2.f.l$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m4708a;
                m4708a = C1209l.m4708a(C1209l.f.this, obj, obj2);
                return m4708a;
            }
        });
    }

    /* renamed from: com.applovin.exoplayer2.f.l$e */
    private static final class e implements c {

        /* renamed from: IV */
        private final int f3929IV;

        /* renamed from: IW */
        private MediaCodecInfo[] f3930IW;

        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: kB */
        public boolean mo4747kB() {
            return true;
        }

        public e(boolean z, boolean z2) {
            this.f3929IV = (z || z2) ? 1 : 0;
        }

        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: kA */
        public int mo4746kA() {
            m4748kC();
            return this.f3930IW.length;
        }

        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: dd */
        public MediaCodecInfo mo4745dd(int i2) {
            m4748kC();
            return this.f3930IW[i2];
        }

        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: a */
        public boolean mo4743a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: b */
        public boolean mo4744b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        /* renamed from: kC */
        private void m4748kC() {
            if (this.f3930IW == null) {
                this.f3930IW = new MediaCodecList(this.f3929IV).getCodecInfos();
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.f.l$d */
    private static final class d implements c {
        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: b */
        public boolean mo4744b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: kB */
        public boolean mo4747kB() {
            return false;
        }

        private d() {
        }

        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: kA */
        public int mo4746kA() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: dd */
        public MediaCodecInfo mo4745dd(int i2) {
            return MediaCodecList.getCodecInfoAt(i2);
        }

        @Override // com.applovin.exoplayer2.p039f.C1209l.c
        /* renamed from: a */
        public boolean mo4743a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && MimeTypes.VIDEO_H264.equals(str2);
        }
    }

    /* renamed from: com.applovin.exoplayer2.f.l$a */
    private static final class a {

        /* renamed from: Hu */
        public final boolean f3926Hu;

        /* renamed from: eg */
        public final String f3927eg;

        /* renamed from: hi */
        public final boolean f3928hi;

        public a(String str, boolean z, boolean z2) {
            this.f3927eg = str;
            this.f3926Hu = z;
            this.f3928hi = z2;
        }

        public int hashCode() {
            return ((((this.f3927eg.hashCode() + 31) * 31) + (this.f3926Hu ? 1231 : 1237)) * 31) + (this.f3928hi ? 1231 : 1237);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            return TextUtils.equals(this.f3927eg, aVar.f3927eg) && this.f3926Hu == aVar.f3926Hu && this.f3928hi == aVar.f3928hi;
        }
    }

    /* renamed from: W */
    private static Integer m4705W(String str) {
        if (str == null) {
            return null;
        }
        str.hashCode();
        switch (str) {
        }
        return null;
    }

    /* renamed from: X */
    private static Integer m4706X(String str) {
        if (str == null) {
            return null;
        }
        str.hashCode();
        switch (str) {
        }
        return null;
    }

    /* renamed from: Y */
    private static Integer m4707Y(String str) {
        if (str == null) {
            return null;
        }
        str.hashCode();
        switch (str) {
        }
        return null;
    }
}
