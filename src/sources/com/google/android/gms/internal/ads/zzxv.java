package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzxv extends zzxs {
    private final boolean zze;
    private final zzxk zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final boolean zzo;
    private final boolean zzp;
    private final int zzq;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r2 <= 2.14748365E9f) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        if (r1 >= 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        if (r1 >= 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        if (r1 >= 0.0f) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0065, code lost:
    
        if (r10 >= 0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzxv(int r5, com.google.android.gms.internal.ads.zzdc r6, int r7, com.google.android.gms.internal.ads.zzxk r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzxv.<init>(int, com.google.android.gms.internal.ads.zzdc, int, com.google.android.gms.internal.ads.zzxk, int, int, boolean):void");
    }

    public static /* synthetic */ int zza(zzxv zzxvVar, zzxv zzxvVar2) {
        zzfyd zzfydVar;
        zzfyd zza;
        zzfyd zzfydVar2;
        if (zzxvVar.zze && zzxvVar.zzh) {
            zza = zzxw.zzc;
        } else {
            zzfydVar = zzxw.zzc;
            zza = zzfydVar.zza();
        }
        zzfwj zzj = zzfwj.zzj();
        Integer valueOf = Integer.valueOf(zzxvVar.zzi);
        Integer valueOf2 = Integer.valueOf(zzxvVar2.zzi);
        boolean z = zzxvVar.zzf.zzA;
        zzfydVar2 = zzxw.zzd;
        return zzj.zzc(valueOf, valueOf2, zzfydVar2).zzc(Integer.valueOf(zzxvVar.zzj), Integer.valueOf(zzxvVar2.zzj), zza).zzc(Integer.valueOf(zzxvVar.zzi), Integer.valueOf(zzxvVar2.zzi), zza).zza();
    }

    public static /* synthetic */ int zzd(zzxv zzxvVar, zzxv zzxvVar2) {
        zzfwj zzb = zzfwj.zzj().zzd(zzxvVar.zzh, zzxvVar2.zzh).zzb(zzxvVar.zzl, zzxvVar2.zzl);
        boolean z = zzxvVar.zzm;
        boolean z2 = zzxvVar2.zzm;
        zzfwj zzc = zzb.zzd(true, true).zzd(zzxvVar.zze, zzxvVar2.zze).zzd(zzxvVar.zzg, zzxvVar2.zzg).zzc(Integer.valueOf(zzxvVar.zzk), Integer.valueOf(zzxvVar2.zzk), zzfyd.zzc().zza());
        boolean z3 = zzxvVar.zzo;
        zzfwj zzd = zzc.zzd(z3, zzxvVar2.zzo);
        boolean z4 = zzxvVar.zzp;
        zzfwj zzd2 = zzd.zzd(z4, zzxvVar2.zzp);
        if (z3 && z4) {
            zzd2 = zzd2.zzb(zzxvVar.zzq, zzxvVar2.zzq);
        }
        return zzd2.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzxs
    public final int zzb() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzxs
    public final /* bridge */ /* synthetic */ boolean zzc(zzxs zzxsVar) {
        zzxv zzxvVar = (zzxv) zzxsVar;
        if (!zzfs.zzF(this.zzd.zzm, zzxvVar.zzd.zzm)) {
            return false;
        }
        boolean z = this.zzf.zzK;
        return this.zzo == zzxvVar.zzo && this.zzp == zzxvVar.zzp;
    }
}
