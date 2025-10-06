package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzakp implements zzall {
    private final zzajy zza;
    private final zzfi zzb = new zzfi(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzfq zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzakp(zzajy zzajyVar) {
        this.zza = zzajyVar;
    }

    private final void zzd(int i2) {
        this.zzc = i2;
        this.zzd = 0;
    }

    private final boolean zze(zzfj zzfjVar, byte[] bArr, int i2) {
        int min = Math.min(zzfjVar.zza(), i2 - this.zzd);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            zzfjVar.zzH(min);
        } else {
            zzfjVar.zzC(bArr, this.zzd, min);
        }
        int i3 = this.zzd + min;
        this.zzd = i3;
        return i3 == i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.android.gms.internal.ads.zzall
    public final void zza(zzfj zzfjVar, int i2) throws zzcf {
        int i3;
        long j2;
        int i4;
        zzef.zzb(this.zze);
        int i5 = -1;
        int i6 = 2;
        ?? r6 = 0;
        int i7 = 1;
        if ((i2 & 1) != 0) {
            int i8 = this.zzc;
            if (i8 != 0 && i8 != 1) {
                if (i8 != 2) {
                    int i9 = this.zzj;
                    if (i9 != -1) {
                        zzez.zzf("PesReader", "Unexpected start indicator: expected " + i9 + " more bytes");
                    }
                    this.zza.zzc(zzfjVar.zzd() == 0);
                } else {
                    zzez.zzf("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            zzd(1);
        }
        int i10 = i2;
        while (zzfjVar.zza() > 0) {
            int i11 = this.zzc;
            if (i11 == 0) {
                zzfjVar.zzH(zzfjVar.zza());
            } else if (i11 != i7) {
                if (i11 != i6) {
                    int zza = zzfjVar.zza();
                    int i12 = this.zzj;
                    int i13 = i12 == i5 ? 0 : zza - i12;
                    if (i13 > 0) {
                        zza -= i13;
                        zzfjVar.zzF(zzfjVar.zzc() + zza);
                    }
                    this.zza.zza(zzfjVar);
                    int i14 = this.zzj;
                    if (i14 != i5) {
                        int i15 = i14 - zza;
                        this.zzj = i15;
                        if (i15 == 0) {
                            this.zza.zzc(r6);
                            zzd(i7);
                        }
                    }
                } else {
                    if (zze(zzfjVar, this.zzb.zza, Math.min(10, this.zzi)) && zze(zzfjVar, null, this.zzi)) {
                        this.zzb.zzj(r6);
                        if (this.zzf) {
                            this.zzb.zzl(4);
                            long zzd = this.zzb.zzd(3);
                            this.zzb.zzl(i7);
                            int zzd2 = this.zzb.zzd(15) << 15;
                            this.zzb.zzl(i7);
                            long zzd3 = this.zzb.zzd(15);
                            this.zzb.zzl(i7);
                            if (this.zzh || !this.zzg) {
                                i4 = zzd2;
                            } else {
                                this.zzb.zzl(4);
                                this.zzb.zzl(i7);
                                int zzd4 = this.zzb.zzd(15) << 15;
                                this.zzb.zzl(i7);
                                long zzd5 = this.zzb.zzd(15);
                                this.zzb.zzl(i7);
                                i4 = zzd2;
                                this.zze.zzb((this.zzb.zzd(3) << 30) | zzd4 | zzd5);
                                this.zzh = true;
                            }
                            j2 = this.zze.zzb((zzd << 30) | i4 | zzd3);
                        } else {
                            j2 = C7963C.TIME_UNSET;
                        }
                        i10 |= true != this.zzk ? 0 : 4;
                        this.zza.zzd(j2, i10);
                        zzd(3);
                        i5 = -1;
                    }
                }
            } else if (zze(zzfjVar, this.zzb.zza, 9)) {
                this.zzb.zzj(0);
                int zzd6 = this.zzb.zzd(24);
                if (zzd6 != 1) {
                    zzez.zzf("PesReader", "Unexpected start code prefix: " + zzd6);
                    i5 = -1;
                    this.zzj = -1;
                    i3 = 0;
                } else {
                    this.zzb.zzl(8);
                    zzfi zzfiVar = this.zzb;
                    int zzd7 = zzfiVar.zzd(16);
                    zzfiVar.zzl(5);
                    this.zzk = this.zzb.zzn();
                    this.zzb.zzl(2);
                    this.zzf = this.zzb.zzn();
                    this.zzg = this.zzb.zzn();
                    this.zzb.zzl(6);
                    int zzd8 = this.zzb.zzd(8);
                    this.zzi = zzd8;
                    if (zzd7 == 0) {
                        this.zzj = -1;
                    } else {
                        int i16 = (zzd7 - 3) - zzd8;
                        this.zzj = i16;
                        if (i16 < 0) {
                            zzez.zzf("PesReader", "Found negative packet payload size: " + i16);
                            i5 = -1;
                            this.zzj = -1;
                            i3 = 2;
                        }
                    }
                    i5 = -1;
                    i3 = 2;
                }
                zzd(i3);
            } else {
                i5 = -1;
            }
            i6 = 2;
            r6 = 0;
            i7 = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzall
    public final void zzb(zzfq zzfqVar, zzach zzachVar, zzalk zzalkVar) {
        this.zze = zzfqVar;
        this.zza.zzb(zzachVar, zzalkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzall
    public final void zzc() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zze();
    }
}
