package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzaia {
    private static final byte[] zza;

    static {
        int i2 = zzfs.zza;
        zza = "OpusHead".getBytes(zzftl.zzc);
    }

    public static zzcb zza(zzahq zzahqVar) {
        zzfw zzfwVar;
        zzahr zzb = zzahqVar.zzb(1751411826);
        zzahr zzb2 = zzahqVar.zzb(1801812339);
        zzahr zzb3 = zzahqVar.zzb(1768715124);
        if (zzb != null && zzb2 != null && zzb3 != null && zzg(zzb.zza) == 1835299937) {
            zzfj zzfjVar = zzb2.zza;
            zzfjVar.zzG(12);
            int zzf = zzfjVar.zzf();
            String[] strArr = new String[zzf];
            for (int i2 = 0; i2 < zzf; i2++) {
                int zzf2 = zzfjVar.zzf();
                zzfjVar.zzH(4);
                strArr[i2] = zzfjVar.zzy(zzf2 - 8, zzftl.zzc);
            }
            zzfj zzfjVar2 = zzb3.zza;
            zzfjVar2.zzG(8);
            ArrayList arrayList = new ArrayList();
            while (zzfjVar2.zza() > 8) {
                int zzc = zzfjVar2.zzc() + zzfjVar2.zzf();
                int zzf3 = zzfjVar2.zzf() - 1;
                if (zzf3 < 0 || zzf3 >= zzf) {
                    zzez.zzf("AtomParsers", "Skipped metadata with unknown key index: " + zzf3);
                } else {
                    String str = strArr[zzf3];
                    int i3 = zzaih.zzb;
                    while (true) {
                        int zzc2 = zzfjVar2.zzc();
                        if (zzc2 >= zzc) {
                            zzfwVar = null;
                            break;
                        }
                        int zzf4 = zzfjVar2.zzf();
                        if (zzfjVar2.zzf() == 1684108385) {
                            int zzf5 = zzfjVar2.zzf();
                            int zzf6 = zzfjVar2.zzf();
                            int i4 = zzf4 - 16;
                            byte[] bArr = new byte[i4];
                            zzfjVar2.zzC(bArr, 0, i4);
                            zzfwVar = new zzfw(str, bArr, zzf6, zzf5);
                            break;
                        }
                        zzfjVar2.zzG(zzc2 + zzf4);
                    }
                    if (zzfwVar != null) {
                        arrayList.add(zzfwVar);
                    }
                }
                zzfjVar2.zzG(zzc);
            }
            if (!arrayList.isEmpty()) {
                return new zzcb(arrayList);
            }
        }
        return null;
    }

    public static zzcb zzb(zzahr zzahrVar) {
        int zzm;
        zzfj zzfjVar = zzahrVar.zza;
        zzfjVar.zzG(8);
        zzcb zzcbVar = new zzcb(C7963C.TIME_UNSET, new zzca[0]);
        while (zzfjVar.zza() >= 8) {
            int zzc = zzfjVar.zzc();
            int zzf = zzfjVar.zzf() + zzc;
            int zzf2 = zzfjVar.zzf();
            zzcb zzcbVar2 = null;
            if (zzf2 == 1835365473) {
                zzfjVar.zzG(zzc);
                zzfjVar.zzH(8);
                zze(zzfjVar);
                while (true) {
                    if (zzfjVar.zzc() >= zzf) {
                        break;
                    }
                    int zzc2 = zzfjVar.zzc();
                    int zzf3 = zzfjVar.zzf() + zzc2;
                    if (zzfjVar.zzf() == 1768715124) {
                        zzfjVar.zzG(zzc2);
                        zzfjVar.zzH(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzfjVar.zzc() < zzf3) {
                            zzca zza2 = zzaih.zza(zzfjVar);
                            if (zza2 != null) {
                                arrayList.add(zza2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zzcbVar2 = new zzcb(arrayList);
                        }
                    } else {
                        zzfjVar.zzG(zzf3);
                    }
                }
                zzcbVar = zzcbVar.zzd(zzcbVar2);
            } else if (zzf2 == 1936553057) {
                zzfjVar.zzG(zzc);
                zzfjVar.zzH(12);
                while (true) {
                    if (zzfjVar.zzc() >= zzf) {
                        break;
                    }
                    int zzc3 = zzfjVar.zzc();
                    int zzf4 = zzfjVar.zzf();
                    if (zzfjVar.zzf() != 1935766900) {
                        zzfjVar.zzG(zzc3 + zzf4);
                    } else if (zzf4 >= 16) {
                        zzfjVar.zzH(4);
                        int i2 = -1;
                        int i3 = 0;
                        for (int i4 = 0; i4 < 2; i4++) {
                            int zzl = zzfjVar.zzl();
                            int zzl2 = zzfjVar.zzl();
                            if (zzl == 0) {
                                i2 = zzl2;
                            } else if (zzl == 1) {
                                i3 = zzl2;
                            }
                        }
                        if (i2 == 12) {
                            zzm = PsExtractor.VIDEO_STREAM_MASK;
                        } else if (i2 == 13) {
                            zzm = 120;
                        } else {
                            if (i2 == 21 && zzfjVar.zza() >= 8 && zzfjVar.zzc() + 8 <= zzf) {
                                int zzf5 = zzfjVar.zzf();
                                int zzf6 = zzfjVar.zzf();
                                if (zzf5 >= 12 && zzf6 == 1936877170) {
                                    zzm = zzfjVar.zzm();
                                }
                            }
                            zzm = -2147483647;
                        }
                        if (zzm != -2147483647) {
                            zzcbVar2 = new zzcb(C7963C.TIME_UNSET, new zzagr(zzm, i3));
                        }
                    }
                }
                zzcbVar = zzcbVar.zzd(zzcbVar2);
            } else if (zzf2 == -1451722374) {
                zzcbVar = zzcbVar.zzd(zzi(zzfjVar));
            }
            zzfjVar.zzG(zzf);
        }
        return zzcbVar;
    }

    public static zzgc zzc(zzfj zzfjVar) {
        long zzs;
        long zzs2;
        zzfjVar.zzG(8);
        if (zzahs.zze(zzfjVar.zzf()) == 0) {
            zzs = zzfjVar.zzt();
            zzs2 = zzfjVar.zzt();
        } else {
            zzs = zzfjVar.zzs();
            zzs2 = zzfjVar.zzs();
        }
        return new zzgc(zzs, zzs2, zzfjVar.zzt());
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e7, code lost:
    
        if (r9 == 0) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0997  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0a03 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List zzd(com.google.android.gms.internal.ads.zzahq r58, com.google.android.gms.internal.ads.zzacu r59, long r60, com.google.android.gms.internal.ads.zzad r62, boolean r63, boolean r64, com.google.android.gms.internal.ads.zzftn r65) throws com.google.android.gms.internal.ads.zzcf {
        /*
            Method dump skipped, instructions count: 2573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaia.zzd(com.google.android.gms.internal.ads.zzahq, com.google.android.gms.internal.ads.zzacu, long, com.google.android.gms.internal.ads.zzad, boolean, boolean, com.google.android.gms.internal.ads.zzftn):java.util.List");
    }

    public static void zze(zzfj zzfjVar) {
        int zzc = zzfjVar.zzc();
        zzfjVar.zzH(4);
        if (zzfjVar.zzf() != 1751411826) {
            zzc += 4;
        }
        zzfjVar.zzG(zzc);
    }

    private static int zzf(zzfj zzfjVar) {
        int zzl = zzfjVar.zzl();
        int i2 = zzl & 127;
        while ((zzl & 128) == 128) {
            zzl = zzfjVar.zzl();
            i2 = (i2 << 7) | (zzl & 127);
        }
        return i2;
    }

    private static int zzg(zzfj zzfjVar) {
        zzfjVar.zzG(16);
        return zzfjVar.zzf();
    }

    private static Pair zzh(zzfj zzfjVar, int i2, int i3) throws zzcf {
        Integer num;
        zzaiq zzaiqVar;
        Pair create;
        int i4;
        int i5;
        byte[] bArr;
        int zzc = zzfjVar.zzc();
        while (zzc - i2 < i3) {
            zzfjVar.zzG(zzc);
            int zzf = zzfjVar.zzf();
            zzaci.zzb(zzf > 0, "childAtomSize must be positive");
            if (zzfjVar.zzf() == 1936289382) {
                int i6 = zzc + 8;
                int i7 = -1;
                int i8 = 0;
                String str = null;
                Integer num2 = null;
                while (i6 - zzc < zzf) {
                    zzfjVar.zzG(i6);
                    int zzf2 = zzfjVar.zzf();
                    int zzf3 = zzfjVar.zzf();
                    if (zzf3 == 1718775137) {
                        num2 = Integer.valueOf(zzfjVar.zzf());
                    } else if (zzf3 == 1935894637) {
                        zzfjVar.zzH(4);
                        str = zzfjVar.zzy(4, zzftl.zzc);
                    } else if (zzf3 == 1935894633) {
                        i7 = i6;
                        i8 = zzf2;
                    }
                    i6 += zzf2;
                }
                if (C7963C.CENC_TYPE_cenc.equals(str) || C7963C.CENC_TYPE_cbc1.equals(str) || C7963C.CENC_TYPE_cens.equals(str) || C7963C.CENC_TYPE_cbcs.equals(str)) {
                    zzaci.zzb(num2 != null, "frma atom is mandatory");
                    zzaci.zzb(i7 != -1, "schi atom is mandatory");
                    int i9 = i7 + 8;
                    while (true) {
                        if (i9 - i7 >= i8) {
                            num = num2;
                            zzaiqVar = null;
                            break;
                        }
                        zzfjVar.zzG(i9);
                        int zzf4 = zzfjVar.zzf();
                        if (zzfjVar.zzf() == 1952804451) {
                            int zze = zzahs.zze(zzfjVar.zzf());
                            zzfjVar.zzH(1);
                            if (zze == 0) {
                                zzfjVar.zzH(1);
                                i4 = 0;
                                i5 = 0;
                            } else {
                                int zzl = zzfjVar.zzl();
                                int i10 = (zzl & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                i4 = zzl & 15;
                                i5 = i10;
                            }
                            boolean z = zzfjVar.zzl() == 1;
                            int zzl2 = zzfjVar.zzl();
                            byte[] bArr2 = new byte[16];
                            zzfjVar.zzC(bArr2, 0, 16);
                            if (z && zzl2 == 0) {
                                int zzl3 = zzfjVar.zzl();
                                byte[] bArr3 = new byte[zzl3];
                                zzfjVar.zzC(bArr3, 0, zzl3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            num = num2;
                            zzaiqVar = new zzaiq(z, str, zzl2, bArr2, i5, i4, bArr);
                        } else {
                            i9 += zzf4;
                        }
                    }
                    zzaci.zzb(zzaiqVar != null, "tenc atom is mandatory");
                    int i11 = zzfs.zza;
                    create = Pair.create(num, zzaiqVar);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            zzc += zzf;
        }
        return null;
    }

    private static zzcb zzi(zzfj zzfjVar) {
        short zzz = zzfjVar.zzz();
        zzfjVar.zzH(2);
        String zzy = zzfjVar.zzy(zzz, zzftl.zzc);
        int max = Math.max(zzy.lastIndexOf(43), zzy.lastIndexOf(45));
        try {
            return new zzcb(C7963C.TIME_UNSET, new zzfz(Float.parseFloat(zzy.substring(0, max)), Float.parseFloat(zzy.substring(max, zzy.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static zzahu zzj(zzfj zzfjVar, int i2) {
        zzfjVar.zzG(i2 + 12);
        zzfjVar.zzH(1);
        zzf(zzfjVar);
        zzfjVar.zzH(2);
        int zzl = zzfjVar.zzl();
        if ((zzl & 128) != 0) {
            zzfjVar.zzH(2);
        }
        if ((zzl & 64) != 0) {
            zzfjVar.zzH(zzfjVar.zzl());
        }
        if ((zzl & 32) != 0) {
            zzfjVar.zzH(2);
        }
        zzfjVar.zzH(1);
        zzf(zzfjVar);
        String zzd = zzce.zzd(zzfjVar.zzl());
        if (MimeTypes.AUDIO_MPEG.equals(zzd) || MimeTypes.AUDIO_DTS.equals(zzd) || MimeTypes.AUDIO_DTS_HD.equals(zzd)) {
            return new zzahu(zzd, null, -1L, -1L);
        }
        zzfjVar.zzH(4);
        long zzt = zzfjVar.zzt();
        long zzt2 = zzfjVar.zzt();
        zzfjVar.zzH(1);
        int zzf = zzf(zzfjVar);
        byte[] bArr = new byte[zzf];
        zzfjVar.zzC(bArr, 0, zzf);
        return new zzahu(zzd, bArr, zzt2 <= 0 ? -1L : zzt2, zzt > 0 ? zzt : -1L);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0353  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.gms.internal.ads.zzais zzk(com.google.android.gms.internal.ads.zzaip r40, com.google.android.gms.internal.ads.zzahq r41, com.google.android.gms.internal.ads.zzacu r42) throws com.google.android.gms.internal.ads.zzcf {
        /*
            Method dump skipped, instructions count: 1505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaia.zzk(com.google.android.gms.internal.ads.zzaip, com.google.android.gms.internal.ads.zzahq, com.google.android.gms.internal.ads.zzacu):com.google.android.gms.internal.ads.zzais");
    }

    private static ByteBuffer zzl() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zzm(com.google.android.gms.internal.ads.zzfj r26, int r27, int r28, int r29, int r30, java.lang.String r31, boolean r32, com.google.android.gms.internal.ads.zzad r33, com.google.android.gms.internal.ads.zzahw r34, int r35) throws com.google.android.gms.internal.ads.zzcf {
        /*
            Method dump skipped, instructions count: 1224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaia.zzm(com.google.android.gms.internal.ads.zzfj, int, int, int, int, java.lang.String, boolean, com.google.android.gms.internal.ads.zzad, com.google.android.gms.internal.ads.zzahw, int):void");
    }
}
