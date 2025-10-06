package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzcft implements zzkw {
    private final zzyn zzb = new zzyn(true, 65536);
    private long zzc = 15000000;
    private long zzd = 30000000;
    private long zze = 2500000;
    private long zzf = 5000000;
    private int zzg;
    private boolean zzh;

    zzcft() {
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final long zza() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final void zzb() {
        zzj(false);
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final void zzc() {
        zzj(true);
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final void zzd() {
        zzj(true);
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final /* synthetic */ void zze(zzda zzdaVar, zzuk zzukVar, zzlz[] zzlzVarArr, zzwl zzwlVar, zzxy[] zzxyVarArr) {
        int i2 = 0;
        this.zzg = 0;
        while (true) {
            int length = zzlzVarArr.length;
            if (i2 >= 2) {
                this.zzb.zzf(this.zzg);
                return;
            } else {
                if (zzxyVarArr[i2] != null) {
                    this.zzg += zzlzVarArr[i2].zzb() != 1 ? 131072000 : C7963C.DEFAULT_VIDEO_BUFFER_SIZE;
                }
                i2++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final boolean zzg(long j2, long j3, float f2) {
        boolean z = true;
        char c2 = j3 > this.zzd ? (char) 0 : j3 < this.zzc ? (char) 2 : (char) 1;
        int zza = this.zzb.zza();
        int i2 = this.zzg;
        if (c2 != 2 && (c2 != 1 || !this.zzh || zza >= i2)) {
            z = false;
        }
        this.zzh = z;
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final /* synthetic */ boolean zzh(zzda zzdaVar, zzuk zzukVar, long j2, float f2, boolean z, long j3) {
        long j4 = z ? this.zzf : this.zze;
        return j4 <= 0 || j2 >= j4;
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final zzyn zzi() {
        return this.zzb;
    }

    final void zzj(boolean z) {
        this.zzg = 0;
        this.zzh = false;
        if (z) {
            this.zzb.zze();
        }
    }

    public final synchronized void zzk(int i2) {
        this.zze = i2 * 1000;
    }

    public final synchronized void zzl(int i2) {
        this.zzf = i2 * 1000;
    }

    public final synchronized void zzm(int i2) {
        this.zzd = i2 * 1000;
    }

    public final synchronized void zzn(int i2) {
        this.zzc = i2 * 1000;
    }
}
