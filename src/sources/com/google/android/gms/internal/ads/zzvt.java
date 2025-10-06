package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzvt {
    private final zzfj zza = new zzfj(32);
    private zzvs zzb;
    private zzvs zzc;
    private zzvs zzd;
    private long zze;
    private final zzyn zzf;

    public zzvt(zzyn zzynVar) {
        this.zzf = zzynVar;
        zzvs zzvsVar = new zzvs(0L, 65536);
        this.zzb = zzvsVar;
        this.zzc = zzvsVar;
        this.zzd = zzvsVar;
    }

    private final int zzi(int i2) {
        zzvs zzvsVar = this.zzd;
        if (zzvsVar.zzc == null) {
            zzyg zzb = this.zzf.zzb();
            zzvs zzvsVar2 = new zzvs(this.zzd.zzb, 65536);
            zzvsVar.zzc = zzb;
            zzvsVar.zzd = zzvsVar2;
        }
        return Math.min(i2, (int) (this.zzd.zzb - this.zze));
    }

    private static zzvs zzj(zzvs zzvsVar, long j2) {
        while (j2 >= zzvsVar.zzb) {
            zzvsVar = zzvsVar.zzd;
        }
        return zzvsVar;
    }

    private static zzvs zzk(zzvs zzvsVar, long j2, ByteBuffer byteBuffer, int i2) {
        zzvs zzj = zzj(zzvsVar, j2);
        while (i2 > 0) {
            int min = Math.min(i2, (int) (zzj.zzb - j2));
            byteBuffer.put(zzj.zzc.zza, zzj.zza(j2), min);
            i2 -= min;
            j2 += min;
            if (j2 == zzj.zzb) {
                zzj = zzj.zzd;
            }
        }
        return zzj;
    }

    private static zzvs zzl(zzvs zzvsVar, long j2, byte[] bArr, int i2) {
        zzvs zzj = zzj(zzvsVar, j2);
        int i3 = i2;
        while (i3 > 0) {
            int min = Math.min(i3, (int) (zzj.zzb - j2));
            System.arraycopy(zzj.zzc.zza, zzj.zza(j2), bArr, i2 - i3, min);
            i3 -= min;
            j2 += min;
            if (j2 == zzj.zzb) {
                zzj = zzj.zzd;
            }
        }
        return zzj;
    }

    private static zzvs zzm(zzvs zzvsVar, zzib zzibVar, zzvv zzvvVar, zzfj zzfjVar) {
        zzvs zzvsVar2;
        int i2;
        if (zzibVar.zzk()) {
            long j2 = zzvvVar.zzb;
            zzfjVar.zzD(1);
            zzvs zzl = zzl(zzvsVar, j2, zzfjVar.zzI(), 1);
            long j3 = j2 + 1;
            byte b2 = zzfjVar.zzI()[0];
            int i3 = b2 & 128;
            int i4 = b2 & Byte.MAX_VALUE;
            zzhy zzhyVar = zzibVar.zzb;
            byte[] bArr = zzhyVar.zza;
            if (bArr == null) {
                zzhyVar.zza = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean z = i3 != 0;
            zzvsVar2 = zzl(zzl, j3, zzhyVar.zza, i4);
            long j4 = j3 + i4;
            if (z) {
                zzfjVar.zzD(2);
                zzvsVar2 = zzl(zzvsVar2, j4, zzfjVar.zzI(), 2);
                j4 += 2;
                i2 = zzfjVar.zzp();
            } else {
                i2 = 1;
            }
            int[] iArr = zzhyVar.zzd;
            if (iArr == null || iArr.length < i2) {
                iArr = new int[i2];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = zzhyVar.zze;
            if (iArr3 == null || iArr3.length < i2) {
                iArr3 = new int[i2];
            }
            int[] iArr4 = iArr3;
            if (z) {
                int i5 = i2 * 6;
                zzfjVar.zzD(i5);
                zzvsVar2 = zzl(zzvsVar2, j4, zzfjVar.zzI(), i5);
                j4 += i5;
                zzfjVar.zzG(0);
                for (int i6 = 0; i6 < i2; i6++) {
                    iArr2[i6] = zzfjVar.zzp();
                    iArr4[i6] = zzfjVar.zzo();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = zzvvVar.zza - ((int) (j4 - zzvvVar.zzb));
            }
            zzadj zzadjVar = zzvvVar.zzc;
            int i7 = zzfs.zza;
            zzhyVar.zzc(i2, iArr2, iArr4, zzadjVar.zzb, zzhyVar.zza, zzadjVar.zza, zzadjVar.zzc, zzadjVar.zzd);
            long j5 = zzvvVar.zzb;
            int i8 = (int) (j4 - j5);
            zzvvVar.zzb = j5 + i8;
            zzvvVar.zza -= i8;
        } else {
            zzvsVar2 = zzvsVar;
        }
        if (!zzibVar.zze()) {
            zzibVar.zzi(zzvvVar.zza);
            return zzk(zzvsVar2, zzvvVar.zzb, zzibVar.zzc, zzvvVar.zza);
        }
        zzfjVar.zzD(4);
        zzvs zzl2 = zzl(zzvsVar2, zzvvVar.zzb, zzfjVar.zzI(), 4);
        int zzo = zzfjVar.zzo();
        zzvvVar.zzb += 4;
        zzvvVar.zza -= 4;
        zzibVar.zzi(zzo);
        zzvs zzk = zzk(zzl2, zzvvVar.zzb, zzibVar.zzc, zzo);
        zzvvVar.zzb += zzo;
        int i9 = zzvvVar.zza - zzo;
        zzvvVar.zza = i9;
        ByteBuffer byteBuffer = zzibVar.zzf;
        if (byteBuffer == null || byteBuffer.capacity() < i9) {
            zzibVar.zzf = ByteBuffer.allocate(i9);
        } else {
            zzibVar.zzf.clear();
        }
        return zzk(zzk, zzvvVar.zzb, zzibVar.zzf, zzvvVar.zza);
    }

    private final void zzn(int i2) {
        long j2 = this.zze + i2;
        this.zze = j2;
        zzvs zzvsVar = this.zzd;
        if (j2 == zzvsVar.zzb) {
            this.zzd = zzvsVar.zzd;
        }
    }

    public final int zza(zzt zztVar, int i2, boolean z) throws IOException {
        int zzi = zzi(i2);
        zzvs zzvsVar = this.zzd;
        int zza = zztVar.zza(zzvsVar.zzc.zza, zzvsVar.zza(this.zze), zzi);
        if (zza != -1) {
            zzn(zza);
            return zza;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public final long zzb() {
        return this.zze;
    }

    public final void zzc(long j2) {
        zzvs zzvsVar;
        if (j2 != -1) {
            while (true) {
                zzvsVar = this.zzb;
                if (j2 < zzvsVar.zzb) {
                    break;
                }
                this.zzf.zzc(zzvsVar.zzc);
                this.zzb = this.zzb.zzb();
            }
            if (this.zzc.zza < zzvsVar.zza) {
                this.zzc = zzvsVar;
            }
        }
    }

    public final void zzd(zzib zzibVar, zzvv zzvvVar) {
        zzm(this.zzc, zzibVar, zzvvVar, this.zza);
    }

    public final void zze(zzib zzibVar, zzvv zzvvVar) {
        this.zzc = zzm(this.zzc, zzibVar, zzvvVar, this.zza);
    }

    public final void zzf() {
        zzvs zzvsVar = this.zzb;
        if (zzvsVar.zzc != null) {
            this.zzf.zzd(zzvsVar);
            zzvsVar.zzb();
        }
        this.zzb.zze(0L, 65536);
        zzvs zzvsVar2 = this.zzb;
        this.zzc = zzvsVar2;
        this.zzd = zzvsVar2;
        this.zze = 0L;
        this.zzf.zzg();
    }

    public final void zzg() {
        this.zzc = this.zzb;
    }

    public final void zzh(zzfj zzfjVar, int i2) {
        while (i2 > 0) {
            int zzi = zzi(i2);
            zzvs zzvsVar = this.zzd;
            zzfjVar.zzC(zzvsVar.zzc.zza, zzvsVar.zza(this.zze), zzi);
            i2 -= zzi;
            zzn(zzi);
        }
    }
}
