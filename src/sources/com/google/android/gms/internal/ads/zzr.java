package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzr {
    private int zza;
    private int zzb;
    private int zzc;
    private byte[] zzd;
    private int zze;
    private int zzf;

    public zzr() {
        this.zza = -1;
        this.zzb = -1;
        this.zzc = -1;
        this.zze = -1;
        this.zzf = -1;
    }

    /* synthetic */ zzr(zzs zzsVar, zzq zzqVar) {
        this.zza = zzsVar.zzd;
        this.zzb = zzsVar.zze;
        this.zzc = zzsVar.zzf;
        this.zzd = zzsVar.zzg;
        this.zze = zzsVar.zzh;
        this.zzf = zzsVar.zzi;
    }

    public final zzr zza(int i2) {
        this.zzf = i2;
        return this;
    }

    public final zzr zzb(int i2) {
        this.zzb = i2;
        return this;
    }

    public final zzr zzc(int i2) {
        this.zza = i2;
        return this;
    }

    public final zzr zzd(int i2) {
        this.zzc = i2;
        return this;
    }

    public final zzr zze(byte[] bArr) {
        this.zzd = bArr;
        return this;
    }

    public final zzr zzf(int i2) {
        this.zze = i2;
        return this;
    }

    public final zzs zzg() {
        return new zzs(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
