package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzxq extends zzxs implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;

    /* JADX WARN: Multi-variable type inference failed */
    public zzxq(int i2, zzdc zzdcVar, int i3, zzxk zzxkVar, int i4, String str) {
        super(i2, zzdcVar, i3);
        int i5;
        int i6 = 0;
        this.zzf = zzxw.zzn(i4, false);
        int i7 = this.zzd.zze;
        int i8 = zzxkVar.zzy;
        this.zzg = 1 == (i7 & 1);
        this.zzh = (i7 & 2) != 0;
        zzfwu zzm = zzxkVar.zzw.isEmpty() ? zzfwu.zzm("") : zzxkVar.zzw;
        int i9 = 0;
        while (true) {
            if (i9 >= zzm.size()) {
                i9 = Integer.MAX_VALUE;
                i5 = 0;
                break;
            }
            zzam zzamVar = this.zzd;
            String str2 = (String) zzm.get(i9);
            boolean z = zzxkVar.zzz;
            i5 = zzxw.zza(zzamVar, str2, false);
            if (i5 > 0) {
                break;
            } else {
                i9++;
            }
        }
        this.zzi = i9;
        this.zzj = i5;
        int i10 = this.zzd.zzf;
        int i11 = zzxkVar.zzx;
        int bitCount = Integer.bitCount(0);
        this.zzk = bitCount;
        int i12 = this.zzd.zzf;
        this.zzm = false;
        int zza = zzxw.zza(this.zzd, str, zzxw.zzg(str) == null);
        this.zzl = zza;
        boolean z2 = i5 > 0 || (zzxkVar.zzw.isEmpty() && bitCount > 0) || this.zzg || (this.zzh && zza > 0);
        if (zzxw.zzn(i4, zzxkVar.zzS) && z2) {
            i6 = 1;
        }
        this.zze = i6;
    }

    @Override // java.lang.Comparable
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzxq zzxqVar) {
        zzfwj zzb = zzfwj.zzj().zzd(this.zzf, zzxqVar.zzf).zzc(Integer.valueOf(this.zzi), Integer.valueOf(zzxqVar.zzi), zzfyd.zzc().zza()).zzb(this.zzj, zzxqVar.zzj).zzb(this.zzk, zzxqVar.zzk).zzd(this.zzg, zzxqVar.zzg).zzc(Boolean.valueOf(this.zzh), Boolean.valueOf(zzxqVar.zzh), this.zzj == 0 ? zzfyd.zzc() : zzfyd.zzc().zza()).zzb(this.zzl, zzxqVar.zzl);
        if (this.zzk == 0) {
            boolean z = zzxqVar.zzm;
            zzb = zzb.zze(false, false);
        }
        return zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzxs
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzxs
    public final /* bridge */ /* synthetic */ boolean zzc(zzxs zzxsVar) {
        return false;
    }
}
