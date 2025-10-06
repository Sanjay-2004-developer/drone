package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzth {
    public static final /* synthetic */ int zza = 0;
    private static final Pattern zzb = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap zzc = new HashMap();
    private static int zzd = -1;

    public static int zza() throws zztb {
        int i2;
        int i3 = zzd;
        if (i3 == -1) {
            zzsn zzc2 = zzc(MimeTypes.VIDEO_H264, false, false);
            if (zzc2 != null) {
                int i4 = 0;
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : zzc2.zzh()) {
                    int i5 = codecProfileLevel.level;
                    if (i5 != 1 && i5 != 2) {
                        switch (i5) {
                            case 8:
                            case 16:
                            case 32:
                                i2 = 101376;
                                break;
                            case 64:
                                i2 = 202752;
                                break;
                            case 128:
                            case 256:
                                i2 = 414720;
                                break;
                            case 512:
                                i2 = 921600;
                                break;
                            case 1024:
                                i2 = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i2 = 2097152;
                                break;
                            case 8192:
                                i2 = 2228224;
                                break;
                            case 16384:
                                i2 = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i2 = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i2 = 35651584;
                                break;
                            default:
                                i2 = -1;
                                break;
                        }
                    } else {
                        i2 = 25344;
                    }
                    i4 = Math.max(i2, i4);
                }
                i3 = Math.max(i4, zzfs.zza >= 21 ? 345600 : 172800);
            } else {
                i3 = 0;
            }
            zzd = i3;
        }
        return i3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c4 A[Catch: NumberFormatException -> 0x02d5, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x02d5, blocks: (B:122:0x0269, B:124:0x027b, B:135:0x0297, B:138:0x02c4), top: B:121:0x0269 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair zzb(com.google.android.gms.internal.ads.zzam r19) {
        /*
            Method dump skipped, instructions count: 2540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzth.zzb(com.google.android.gms.internal.ads.zzam):android.util.Pair");
    }

    public static zzsn zzc(String str, boolean z, boolean z2) throws zztb {
        List zzg = zzg(str, false, false);
        if (zzg.isEmpty()) {
            return null;
        }
        return (zzsn) zzg.get(0);
    }

    public static zzsn zzd() throws zztb {
        return zzc(MimeTypes.AUDIO_RAW, false, false);
    }

    public static String zze(zzam zzamVar) {
        Pair zzb2;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(zzamVar.zzm)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (!"video/dolby-vision".equals(zzamVar.zzm) || (zzb2 = zzb(zzamVar)) == null) {
            return null;
        }
        int intValue = ((Integer) zzb2.first).intValue();
        if (intValue == 16 || intValue == 256) {
            return MimeTypes.VIDEO_H265;
        }
        if (intValue == 512) {
            return MimeTypes.VIDEO_H264;
        }
        return null;
    }

    public static List zzf(zzsu zzsuVar, zzam zzamVar, boolean z, boolean z2) throws zztb {
        String zze = zze(zzamVar);
        return zze == null ? zzfwu.zzl() : zzg(zze, z, z2);
    }

    public static synchronized List zzg(String str, boolean z, boolean z2) throws zztb {
        int i2;
        synchronized (zzth.class) {
            zzsz zzszVar = new zzsz(str, z, z2);
            HashMap hashMap = zzc;
            List list = (List) hashMap.get(zzszVar);
            if (list != null) {
                return list;
            }
            ArrayList zzj = zzj(zzszVar, zzfs.zza >= 21 ? new zztf(z, z2) : new zzte(null));
            if (z && zzj.isEmpty() && (i2 = zzfs.zza) >= 21 && i2 <= 23) {
                zzj = zzj(zzszVar, new zzte(null));
                if (!zzj.isEmpty()) {
                    zzez.zzf("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((zzsn) zzj.get(0)).zza);
                }
            }
            if (MimeTypes.AUDIO_RAW.equals(str)) {
                if (zzfs.zza < 26 && zzfs.zzb.equals("R9") && zzj.size() == 1 && ((zzsn) zzj.get(0)).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                    zzj.add(zzsn.zzc("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false, false));
                }
                zzk(zzj, new zztg() { // from class: com.google.android.gms.internal.ads.zzsw
                    @Override // com.google.android.gms.internal.ads.zztg
                    public final int zza(Object obj) {
                        int i3 = zzth.zza;
                        String str2 = ((zzsn) obj).zza;
                        if (str2.startsWith("OMX.google") || str2.startsWith("c2.android")) {
                            return 1;
                        }
                        return (zzfs.zza >= 26 || !str2.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
                    }
                });
            }
            if (zzfs.zza < 21 && zzj.size() > 1) {
                String str2 = ((zzsn) zzj.get(0)).zza;
                if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                    zzk(zzj, new zztg() { // from class: com.google.android.gms.internal.ads.zzsx
                        @Override // com.google.android.gms.internal.ads.zztg
                        public final int zza(Object obj) {
                            int i3 = zzth.zza;
                            return ((zzsn) obj).zza.startsWith("OMX.google") ? 1 : 0;
                        }
                    });
                }
            }
            if (zzfs.zza < 32 && zzj.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzsn) zzj.get(0)).zza)) {
                zzj.add((zzsn) zzj.remove(0));
            }
            zzfwu zzj2 = zzfwu.zzj(zzj);
            hashMap.put(zzszVar, zzj2);
            return zzj2;
        }
    }

    @RequiresNonNull({"#2.sampleMimeType"})
    public static List zzh(zzsu zzsuVar, zzam zzamVar, boolean z, boolean z2) throws zztb {
        List zzg = zzg(zzamVar.zzm, z, z2);
        List zzf = zzf(zzsuVar, zzamVar, z, z2);
        zzfwr zzfwrVar = new zzfwr();
        zzfwrVar.zzh(zzg);
        zzfwrVar.zzh(zzf);
        return zzfwrVar.zzi();
    }

    public static List zzi(List list, final zzam zzamVar) {
        ArrayList arrayList = new ArrayList(list);
        zzk(arrayList, new zztg() { // from class: com.google.android.gms.internal.ads.zzsy
            @Override // com.google.android.gms.internal.ads.zztg
            public final int zza(Object obj) {
                int i2 = zzth.zza;
                return ((zzsn) obj).zzd(zzam.this) ? 1 : 0;
            }
        });
        return arrayList;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:102|103|(1:105)(2:166|(1:168)(1:169))|106|(1:108)(2:158|(1:165)(1:164))|(4:(2:152|153)|133|(8:136|137|138|139|140|141|142|144)|11)|112|113|114|116|11) */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0272, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0273, code lost:
    
        r1 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0254, code lost:
    
        if (r1.zzb == false) goto L154;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0209 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:95:0x01d8, B:99:0x01ef, B:103:0x0203, B:105:0x0209, B:106:0x0218, B:108:0x0222, B:110:0x024c, B:158:0x0227, B:160:0x0237, B:162:0x023f, B:166:0x020f), top: B:94:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0222 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:95:0x01d8, B:99:0x01ef, B:103:0x0203, B:105:0x0209, B:106:0x0218, B:108:0x0222, B:110:0x024c, B:158:0x0227, B:160:0x0237, B:162:0x023f, B:166:0x020f), top: B:94:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02c1 A[Catch: Exception -> 0x030f, TRY_ENTER, TryCatch #1 {Exception -> 0x030f, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:12:0x0033, B:16:0x0041, B:18:0x0047, B:20:0x004d, B:22:0x0055, B:24:0x005d, B:26:0x0065, B:28:0x006d, B:30:0x0075, B:32:0x007d, B:35:0x0085, B:37:0x008d, B:39:0x0095, B:41:0x009d, B:43:0x00a7, B:45:0x00b1, B:47:0x00bb, B:49:0x00c5, B:51:0x00cf, B:53:0x00d9, B:55:0x00e3, B:57:0x00ed, B:60:0x00f5, B:62:0x00fd, B:64:0x0105, B:66:0x010f, B:68:0x0119, B:70:0x0121, B:72:0x012b, B:74:0x0135, B:76:0x0139, B:78:0x0141, B:80:0x0149, B:82:0x014f, B:84:0x0157, B:86:0x015f, B:88:0x0167, B:119:0x02b9, B:122:0x02c1, B:124:0x02c7, B:127:0x02e1, B:128:0x0302, B:90:0x0171, B:178:0x0176, B:180:0x017e, B:183:0x0189, B:185:0x0191, B:189:0x019c, B:191:0x01a4, B:194:0x01af, B:196:0x01b7, B:199:0x01c2, B:201:0x01ca), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02e1 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0252 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0227 A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:95:0x01d8, B:99:0x01ef, B:103:0x0203, B:105:0x0209, B:106:0x0218, B:108:0x0222, B:110:0x024c, B:158:0x0227, B:160:0x0237, B:162:0x023f, B:166:0x020f), top: B:94:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020f A[Catch: Exception -> 0x02b2, TryCatch #5 {Exception -> 0x02b2, blocks: (B:95:0x01d8, B:99:0x01ef, B:103:0x0203, B:105:0x0209, B:106:0x0218, B:108:0x0222, B:110:0x024c, B:158:0x0227, B:160:0x0237, B:162:0x023f, B:166:0x020f), top: B:94:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.ArrayList zzj(com.google.android.gms.internal.ads.zzsz r23, com.google.android.gms.internal.ads.zztc r24) throws com.google.android.gms.internal.ads.zztb {
        /*
            Method dump skipped, instructions count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzth.zzj(com.google.android.gms.internal.ads.zzsz, com.google.android.gms.internal.ads.zztc):java.util.ArrayList");
    }

    private static void zzk(List list, final zztg zztgVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzsv
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i2 = zzth.zza;
                zztg zztgVar2 = zztg.this;
                return zztgVar2.zza(obj2) - zztgVar2.zza(obj);
            }
        });
    }

    private static boolean zzl(MediaCodecInfo mediaCodecInfo, String str) {
        if (zzfs.zza >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (zzce.zzf(str)) {
            return true;
        }
        String zza2 = zzftf.zza(mediaCodecInfo.getName());
        if (zza2.startsWith("arc.")) {
            return false;
        }
        if (zza2.startsWith("omx.google.") || zza2.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((zza2.startsWith("omx.sec.") && zza2.contains(".sw.")) || zza2.equals("omx.qcom.video.decoder.hevcswvdec") || zza2.startsWith("c2.android.") || zza2.startsWith("c2.google.")) {
            return true;
        }
        return (zza2.startsWith("omx.") || zza2.startsWith("c2.")) ? false : true;
    }
}
