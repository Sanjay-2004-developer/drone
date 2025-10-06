package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzoo {
    final /* synthetic */ zzop zza;
    private final String zzb;
    private int zzc;
    private long zzd;
    private zzuk zze;
    private boolean zzf;
    private boolean zzg;

    public zzoo(zzop zzopVar, String str, int i2, zzuk zzukVar) {
        this.zza = zzopVar;
        this.zzb = str;
        this.zzc = i2;
        this.zzd = zzukVar == null ? -1L : zzukVar.zzd;
        if (zzukVar == null || !zzukVar.zzb()) {
            return;
        }
        this.zze = zzukVar;
    }

    public final void zzg(int i2, zzuk zzukVar) {
        long zzl;
        if (this.zzd == -1 && i2 == this.zzc && zzukVar != null) {
            zzop zzopVar = this.zza;
            long j2 = zzukVar.zzd;
            zzl = zzopVar.zzl();
            if (j2 >= zzl) {
                this.zzd = j2;
            }
        }
    }

    public final boolean zzj(int i2, zzuk zzukVar) {
        if (zzukVar == null) {
            return i2 == this.zzc;
        }
        zzuk zzukVar2 = this.zze;
        return zzukVar2 == null ? !zzukVar.zzb() && zzukVar.zzd == this.zzd : zzukVar.zzd == zzukVar2.zzd && zzukVar.zzb == zzukVar2.zzb && zzukVar.zzc == zzukVar2.zzc;
    }

    public final boolean zzk(zzmk zzmkVar) {
        zzuk zzukVar = zzmkVar.zzd;
        if (zzukVar == null) {
            return this.zzc != zzmkVar.zzc;
        }
        long j2 = this.zzd;
        if (j2 == -1) {
            return false;
        }
        if (zzukVar.zzd > j2) {
            return true;
        }
        if (this.zze == null) {
            return false;
        }
        zzda zzdaVar = zzmkVar.zzb;
        int zza = zzdaVar.zza(zzukVar.zza);
        int zza2 = zzdaVar.zza(this.zze.zza);
        zzuk zzukVar2 = zzmkVar.zzd;
        if (zzukVar2.zzd < this.zze.zzd || zza < zza2) {
            return false;
        }
        if (zza > zza2) {
            return true;
        }
        if (!zzukVar2.zzb()) {
            int i2 = zzmkVar.zzd.zze;
            return i2 == -1 || i2 > this.zze.zzb;
        }
        zzuk zzukVar3 = zzmkVar.zzd;
        int i3 = zzukVar3.zzb;
        int i4 = zzukVar3.zzc;
        zzuk zzukVar4 = this.zze;
        int i5 = zzukVar4.zzb;
        if (i3 <= i5) {
            return i3 == i5 && i4 > zzukVar4.zzc;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.zzc()) goto L15;
     */
    /* JADX WARN: Incorrect condition in loop: B:19:0x002e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzl(com.google.android.gms.internal.ads.zzda r7, com.google.android.gms.internal.ads.zzda r8) {
        /*
            r6 = this;
            int r0 = r6.zzc
            int r1 = r7.zzc()
            r2 = 0
            r3 = -1
            if (r0 < r1) goto L13
            int r7 = r8.zzc()
            if (r0 >= r7) goto L11
            goto L4a
        L11:
            r0 = -1
            goto L4a
        L13:
            com.google.android.gms.internal.ads.zzop r1 = r6.zza
            com.google.android.gms.internal.ads.zzcz r1 = com.google.android.gms.internal.ads.zzop.zzc(r1)
            r4 = 0
            r7.zze(r0, r1, r4)
            com.google.android.gms.internal.ads.zzop r0 = r6.zza
            com.google.android.gms.internal.ads.zzcz r0 = com.google.android.gms.internal.ads.zzop.zzc(r0)
            int r0 = r0.zzp
        L26:
            com.google.android.gms.internal.ads.zzop r1 = r6.zza
            com.google.android.gms.internal.ads.zzcz r1 = com.google.android.gms.internal.ads.zzop.zzc(r1)
            int r1 = r1.zzq
            if (r0 > r1) goto L11
            java.lang.Object r1 = r7.zzf(r0)
            int r1 = r8.zza(r1)
            if (r1 == r3) goto L47
            com.google.android.gms.internal.ads.zzop r7 = r6.zza
            com.google.android.gms.internal.ads.zzcx r7 = com.google.android.gms.internal.ads.zzop.zzb(r7)
            com.google.android.gms.internal.ads.zzcx r7 = r8.zzd(r1, r7, r2)
            int r0 = r7.zzd
            goto L4a
        L47:
            int r0 = r0 + 1
            goto L26
        L4a:
            r6.zzc = r0
            if (r0 != r3) goto L4f
            return r2
        L4f:
            com.google.android.gms.internal.ads.zzuk r7 = r6.zze
            r0 = 1
            if (r7 != 0) goto L55
            return r0
        L55:
            java.lang.Object r7 = r7.zza
            int r7 = r8.zza(r7)
            if (r7 == r3) goto L5e
            return r0
        L5e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzoo.zzl(com.google.android.gms.internal.ads.zzda, com.google.android.gms.internal.ads.zzda):boolean");
    }
}
