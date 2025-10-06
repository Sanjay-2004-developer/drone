package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzahc {
    public byte[] zzN;
    public zzadl zzT;
    public boolean zzU;
    public zzadk zzW;
    public int zzX;
    private int zzY;
    public String zza;
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public boolean zzg;
    public byte[] zzh;
    public zzadj zzi;
    public byte[] zzj;
    public zzad zzk;
    public int zzl = -1;
    public int zzm = -1;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = -1;
    public int zzq = 0;
    public int zzr = -1;
    public float zzs = 0.0f;
    public float zzt = 0.0f;
    public float zzu = 0.0f;
    public byte[] zzv = null;
    public int zzw = -1;
    public boolean zzx = false;
    public int zzy = -1;
    public int zzz = -1;
    public int zzA = -1;
    public int zzB = 1000;
    public int zzC = 200;
    public float zzD = -1.0f;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public float zzM = -1.0f;
    public int zzO = 1;
    public int zzP = -1;
    public int zzQ = 8000;
    public long zzR = 0;
    public long zzS = 0;
    public boolean zzV = true;
    private String zzZ = "eng";

    protected zzahc() {
    }

    private static Pair zzf(zzfj zzfjVar) throws zzcf {
        try {
            zzfjVar.zzH(16);
            long zzr = zzfjVar.zzr();
            if (zzr == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (zzr == 859189832) {
                return new Pair(MimeTypes.VIDEO_H263, null);
            }
            if (zzr != 826496599) {
                zzez.zzf("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair(MimeTypes.VIDEO_UNKNOWN, null);
            }
            int zzc = zzfjVar.zzc() + 20;
            byte[] zzI = zzfjVar.zzI();
            while (true) {
                int length = zzI.length;
                if (zzc >= length - 4) {
                    throw zzcf.zza("Failed to find FourCC VC1 initialization data", null);
                }
                int i2 = zzc + 1;
                if (zzI[zzc] == 0 && zzI[i2] == 0 && zzI[zzc + 2] == 1 && zzI[zzc + 3] == 15) {
                    return new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(zzI, zzc, length)));
                }
                zzc = i2;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzcf.zza("Error parsing FourCC private data", null);
        }
    }

    private static List zzg(byte[] bArr) throws zzcf {
        int i2;
        int i3;
        try {
            if (bArr[0] != 2) {
                throw zzcf.zza("Error parsing vorbis codec private", null);
            }
            int i4 = 1;
            int i5 = 0;
            while (true) {
                int i6 = bArr[i4];
                i4++;
                i2 = i6 & 255;
                if (i2 != 255) {
                    break;
                }
                i5 += 255;
            }
            int i7 = i5 + i2;
            int i8 = 0;
            while (true) {
                int i9 = bArr[i4];
                i4++;
                i3 = i9 & 255;
                if (i3 != 255) {
                    break;
                }
                i8 += 255;
            }
            int i10 = i8 + i3;
            if (bArr[i4] != 1) {
                throw zzcf.zza("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, i4, bArr2, 0, i7);
            int i11 = i4 + i7;
            if (bArr[i11] != 3) {
                throw zzcf.zza("Error parsing vorbis codec private", null);
            }
            int i12 = i11 + i10;
            if (bArr[i12] != 5) {
                throw zzcf.zza("Error parsing vorbis codec private", null);
            }
            int length = bArr.length - i12;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i12, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzcf.zza("Error parsing vorbis codec private", null);
        }
    }

    private static boolean zzh(zzfj zzfjVar) throws zzcf {
        try {
            int zzj = zzfjVar.zzj();
            if (zzj == 1) {
                return true;
            }
            if (zzj == 65534) {
                zzfjVar.zzG(24);
                if (zzfjVar.zzs() == zzahd.zzf.getMostSignificantBits()) {
                    if (zzfjVar.zzs() == zzahd.zzf.getLeastSignificantBits()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzcf.zza("Error parsing MS/ACM codec private", null);
        }
    }

    @EnsuresNonNull({"codecPrivate"})
    private final byte[] zzi(String str) throws zzcf {
        byte[] bArr = this.zzj;
        if (bArr != null) {
            return bArr;
        }
        throw zzcf.zza("Missing CodecPrivate for codec ".concat(String.valueOf(str)), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x03e4  */
    @org.checkerframework.checker.nullness.qual.EnsuresNonNull({"this.output"})
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"codecId"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zze(com.google.android.gms.internal.ads.zzach r20, int r21) throws com.google.android.gms.internal.ads.zzcf {
        /*
            Method dump skipped, instructions count: 1754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahc.zze(com.google.android.gms.internal.ads.zzach, int):void");
    }
}
