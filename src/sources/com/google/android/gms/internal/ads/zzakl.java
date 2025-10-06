package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzakl implements zzajy {
    private final String zza;
    private final zzfj zzb;
    private final zzfi zzc;
    private zzadk zzd;
    private String zze;
    private zzam zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private long zzk;
    private boolean zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private long zzq;
    private int zzr;
    private long zzs;
    private int zzt;
    private String zzu;

    public zzakl(String str) {
        this.zza = str;
        zzfj zzfjVar = new zzfj(1024);
        this.zzb = zzfjVar;
        byte[] zzI = zzfjVar.zzI();
        this.zzc = new zzfi(zzI, zzI.length);
        this.zzk = C7963C.TIME_UNSET;
    }

    private final int zzf(zzfi zzfiVar) throws zzcf {
        int zza = zzfiVar.zza();
        zzabb zzb = zzabc.zzb(zzfiVar, true);
        this.zzu = zzb.zzc;
        this.zzr = zzb.zza;
        this.zzt = zzb.zzb;
        return zza - zzfiVar.zza();
    }

    private static long zzg(zzfi zzfiVar) {
        return zzfiVar.zzd((zzfiVar.zzd(2) + 1) * 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0154, code lost:
    
        if (r14.zzl == false) goto L88;
     */
    @Override // com.google.android.gms.internal.ads.zzajy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.internal.ads.zzfj r15) throws com.google.android.gms.internal.ads.zzcf {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakl.zza(com.google.android.gms.internal.ads.zzfj):void");
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzb(zzach zzachVar, zzalk zzalkVar) {
        zzalkVar.zzc();
        this.zzd = zzachVar.zzw(zzalkVar.zza(), 1);
        this.zze = zzalkVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzc(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzd(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.zzk = j2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zze() {
        this.zzg = 0;
        this.zzk = C7963C.TIME_UNSET;
        this.zzl = false;
    }
}
